/*
 * Copyright MapStruct Authors.
 *
 * Licensed under the Apache License version 2.0, available at http://www.apache.org/licenses/LICENSE-2.0
 */
package org.mapstruct.ap.test.nullcheck.strategy;

import javax.annotation.processing.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-13T18:00:00+0200",
    comments = "version: , compiler: javac, environment: Java 21 (N/A)"
)
public class Issue4030MapperImpl implements Issue4030Mapper {

    @Override
    public Issue4030Entity map(Issue4030Dto source) {
        if ( source == null ) {
            return null;
        }

        Issue4030Entity issue4030Entity = new Issue4030Entity();

        String name = source.getName();
        if ( name != null ) {
            issue4030Entity.setName( name );
        }
        String email = source.getEmail();
        if ( email != null ) {
            issue4030Entity.setEmail( email );
        }

        return issue4030Entity;
    }
}
