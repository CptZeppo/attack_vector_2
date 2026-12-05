package org.n1.av2.platform.iam.login

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.n1.av2.hacker.skill.SkillType.*
import org.n1.av2.integration.IntegrationTestBase
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.test.context.ActiveProfiles


@ActiveProfiles("test")
class OpenIdConnectPropertiesTest : IntegrationTestBase() {

    @Autowired
    private val properties: OpenIdConnectProperties? = null

    @Test
    fun `get roles mappings`() {
        assertThat(properties?.roles).hasSize(3)
    }

    @Test
    fun `get skillTypes from role HACKER`() {

        val skills = properties?.getSkillsFromRole("HACKER")

        assertThat(skills).hasSize(2)
        assertThat(skills?.map { p -> p.first }).containsExactly(SEARCH_SITE, SCAN)
    }

    @Test
    fun `get skillTypes from role SITE_ADMIN`() {

        val skills = properties?.getSkillsFromRole("SITE_ADMIN")

        assertThat(skills).hasSize(3)
        assertThat(skills?.map { p -> p.first }).containsExactly(SEARCH_SITE, SCAN, CREATE_SITE)
    }

    @Test
    fun `get skill with default values`() {

        val skills = properties?.getSkillsFromRole("EXPERT")

        assertThat(skills).hasSize(4)
        assertThat(skills?.map { p -> p.first }).containsExactly(SEARCH_SITE, SCAN, WEAKEN, STEALTH)
        assertThat(skills?.find { p -> p.first == WEAKEN }?.second).isEqualTo("WORD_SEARCH, PASSWORD, TANGLE, NETWALK, TAR, SWEEPER")
        assertThat(skills?.find { p -> p.first == STEALTH }?.second).isEqualTo("20")
    }

}
