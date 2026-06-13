/*
 * Copyright MapStruct Authors.
 *
 * Licensed under the Apache License version 2.0, available at http://www.apache.org/licenses/LICENSE-2.0
 */
package org.mapstruct.ap.test.nullcheck.strategy;

import org.junit.jupiter.api.extension.RegisterExtension;
import org.mapstruct.ap.testutil.IssueKey;
import org.mapstruct.ap.testutil.ProcessorTest;
import org.mapstruct.ap.testutil.WithClasses;
import org.mapstruct.ap.testutil.runner.GeneratedSource;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Tests that {@link org.mapstruct.NullValueCheckStrategy#ALWAYS} does not cause source getters
 * to be invoked twice (once in the null-guard condition, once in the setter call).
 */
@IssueKey("4030")
@WithClasses({
    Issue4030Dto.class,
    Issue4030Entity.class,
    Issue4030Mapper.class
})
public class Issue4030Test {

    @RegisterExtension
    final GeneratedSource generatedSource = new GeneratedSource().addComparisonToFixtureFor(
        Issue4030Mapper.class
    );

    @ProcessorTest
    public void nullSourceFieldsAreNotCopied() {
        Issue4030Dto dto = new Issue4030Dto();
        dto.setName( "Alice" );

        Issue4030Entity entity = Issue4030Mapper.INSTANCE.map( dto );

        assertThat( entity.getName() ).isEqualTo( "Alice" );
        assertThat( entity.getEmail() ).isNull();
    }

    @ProcessorTest
    public void nonNullSourceFieldsAreCopied() {
        Issue4030Dto dto = new Issue4030Dto();
        dto.setName( "Alice" );
        dto.setEmail( "alice@example.com" );

        Issue4030Entity entity = Issue4030Mapper.INSTANCE.map( dto );

        assertThat( entity.getName() ).isEqualTo( "Alice" );
        assertThat( entity.getEmail() ).isEqualTo( "alice@example.com" );
    }
}
