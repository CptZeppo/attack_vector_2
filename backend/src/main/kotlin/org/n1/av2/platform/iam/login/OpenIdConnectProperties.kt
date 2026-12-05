package org.n1.av2.platform.iam.login;

import org.n1.av2.hacker.skill.SkillType
import org.springframework.boot.context.properties.ConfigurationProperties
import org.springframework.stereotype.Component

@Component
@ConfigurationProperties(prefix = "open-id-connect")
class OpenIdConnectProperties(
    var roles: Map<String, Map<SkillType, String?>>
) {

    fun getSkillsFromRole(role: String): List<Pair<SkillType, String?>> {
        val skills = roles[role] ?: return emptyList();
        return skills.mapNotNull { skill -> Pair(skill.key, skill.value) }
    }
}

