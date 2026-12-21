package org.n1.av2.larp.heracleion

import org.n1.av2.hacker.hacker.Hacker
import org.n1.av2.hacker.hacker.HackerEntityService
import org.n1.av2.platform.iam.user.UserEntity
import org.n1.av2.platform.iam.user.UserEntityRepo
import org.n1.av2.platform.iam.user.UserTag
import org.n1.av2.script.credittransaction.CreditTransactionService
import org.n1.av2.script.credittransaction.CreditTransactionService.UiCreditTransaction
import org.springframework.stereotype.Service


@Service
class HeracleionService(
    private val creditTransactionService: CreditTransactionService,
    private val userEntityRepo: UserEntityRepo,
    private val hackerEntityService: HackerEntityService,
) {
    fun getTransactionForExternalSystem(): List<TransactionsReponse> {
        return userEntityRepo.findAllByTag(UserTag.EXTERNAL_SYSTEM).map { user -> getTransaction(user) }
    }

    private fun getTransaction(user: UserEntity): TransactionsReponse {
        val hacker = hackerEntityService.findForUserId(user.id)
        return TransactionsReponse(user, hacker, creditTransactionService.getUiCreditTransaction(hacker.hackerUserId))
    }
}

class TransactionsReponse(val user: UserEntity, val hacker: Hacker, val transactions: List<UiCreditTransaction>)
