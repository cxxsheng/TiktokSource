package kotlinx.serialization.json;

import kotlin.annotation.AnnotationTarget;
import kotlin.annotation.Target;
import kotlin.jvm.internal.Intrinsics;

@Target(allowedTargets = {AnnotationTarget.CLASS})
/* loaded from: classes17.dex */
public @interface JsonClassDiscriminator {

    public /* synthetic */ class Impl implements JsonClassDiscriminator {
        public final /* synthetic */ String discriminator;

        public Impl(String discriminator) {
            Intrinsics.checkNotNullParameter(discriminator, "discriminator");
            this.discriminator = discriminator;
        }

        @Override // kotlinx.serialization.json.JsonClassDiscriminator
        public final /* synthetic */ String discriminator() {
            return this.discriminator;
        }
    }

    String discriminator();
}
