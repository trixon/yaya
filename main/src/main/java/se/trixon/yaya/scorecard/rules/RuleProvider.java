/*
 * Copyright 2022 Patrik Karlström <patrik@trixon.se>.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package se.trixon.yaya.scorecard.rules;

import com.fasterxml.jackson.core.JsonProcessingException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import org.openide.util.Exceptions;
import se.trixon.almond.core.SystemHelper;
import se.trixon.yaya.Yaya;

/**
 *
 * @author Patrik Karlström <patrik@trixon.se>
 */
public abstract class RuleProvider {

    private final String mId;

    public RuleProvider(String id) {
        mId = id;
    }

    public String getId() {
        return mId;
    }

    public Rule load() throws JsonProcessingException {
        var rule = Yaya.JSON.readValue(getDefinition(), Rule.class);
        rule.postLoad();

        return rule;
    }

    private String getDefinition() {
        try (var inputStream = getClass().getResourceAsStream("/" + SystemHelper.getPackageAsPath(getClass()) + mId)) {
            if (inputStream == null) {
                System.out.println("Resource not found: " + mId);
                return "";
            }
            return new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException ex) {
            Exceptions.printStackTrace(ex);
            System.out.println("Caused by: " + mId);
        }

        return "";
    }

}
