package org.n1.av2.larp.heracleion

import org.springframework.context.annotation.Profile
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

@Profile("heracleion")
@RestController
class HeracleionRestController(
    private val heracleionService: HeracleionService,
) {

    @GetMapping("/api/admin/heracleion/transactions")
    fun getTransactionsExternalSystem(): List<TransactionsReponse> {
        val response = heracleionService.getTransactionForExternalSystem()
        return response
    }
}
