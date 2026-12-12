package cc.kertaskerja.kepegawaian.config;

import org.springframework.aot.hint.MemberCategory;
import org.springframework.aot.hint.RuntimeHints;
import org.springframework.aot.hint.RuntimeHintsRegistrar;
import org.springframework.aot.hint.TypeReference;

public class KeycloakRuntimeHints implements RuntimeHintsRegistrar {

    @Override
    public void registerHints(
            RuntimeHints hints,
            ClassLoader classLoader
    ) {
        hints.reflection().registerType(
                TypeReference.of(
                    "org.keycloak.admin.client.spi.ResteasyClientClassicProvider"
                ),
                MemberCategory.INVOKE_PUBLIC_CONSTRUCTORS
        );
    }
};
