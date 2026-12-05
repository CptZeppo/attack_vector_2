package org.n1.av2.platform.iam.login

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.n1.av2.hacker.skill.SkillType.*
import org.n1.av2.integration.IntegrationTestBase
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.test.context.ActiveProfiles



@ActiveProfiles("heracleion")
class OpenIdConnectPropertiesHeracleionTest : IntegrationTestBase() {

    @Autowired
    private val properties: OpenIdConnectProperties? = null

    @Test
    fun `get roles mappings`() {
        assertThat(properties?.roles).hasSize(6)
    }

    @Test
    fun `get skillTypes from role NOOB`() {

        val skills = properties?.getSkillsFromRole("NOOB")

        assertThat(skills).hasSize(2)
        assertThat(skills?.map { p -> p.first }).containsExactly(SEARCH_SITE, SCAN)
    }

    @Test
    fun `get skillTypes from role DOXER`() {

        val skills = properties?.getSkillsFromRole("DOXER")

        assertThat(skills).hasSize(3)
        assertThat(skills?.map { p -> p.first }).containsExactly(SEARCH_SITE, SCAN, SCRIPT_CREDITS)
    }

    @Test
    fun `get skillTypes from role HACKTIVISTE`() {

        val skills = properties?.getSkillsFromRole("HACKTIVISTE")

        assertThat(skills).hasSize(5)
        assertThat(skills?.map { p -> p.first }).containsExactly(SEARCH_SITE, SCAN, SCRIPT_CREDITS, STEALTH, WEAKEN)
        assertThat(skills?.find { p -> p.first == SCRIPT_CREDITS }?.second).isEqualTo("0")
        assertThat(skills?.find { p -> p.first == WEAKEN }?.second).isEqualTo("WORD_SEARCH, PASSWORD, TANGLE, NETWALK, TAR, SWEEPER")
        assertThat(skills?.find { p -> p.first == STEALTH }?.second).isEqualTo("20")
    }

    @Test
    fun `get skillTypes from role CRYPTOLOGISTE`() {

        val skills = properties?.getSkillsFromRole("CRYPTOLOGISTE")

        assertThat(skills).hasSize(5)
        assertThat(skills?.map { p -> p.first }).containsExactly(SEARCH_SITE, SCAN, SCRIPT_CREDITS, STEALTH, WEAKEN)
        assertThat(skills?.find { p -> p.first == SCRIPT_CREDITS }?.second).isEqualTo("0")
        assertThat(skills?.find { p -> p.first == WEAKEN }?.second).isEqualTo("WORD_SEARCH, PASSWORD, TANGLE, NETWALK, TAR, SWEEPER")
        assertThat(skills?.find { p -> p.first == STEALTH }?.second).isEqualTo("30")
    }

}
