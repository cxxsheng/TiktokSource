package kotlinx.serialization.json;

import kotlin.annotation.AnnotationTarget;
import kotlin.annotation.Target;
import kotlin.jvm.internal.Intrinsics;

@Target(allowedTargets = {AnnotationTarget.PROPERTY})
/* loaded from: classes17.dex */
public @interface JsonNames {

    public /* synthetic */ class Impl implements JsonNames {
        public final /* synthetic */ String[] names;

        public Impl(String[] names) {
            Intrinsics.checkNotNullParameter(names, "names");
            this.names = names;
        }

        @Override // kotlinx.serialization.json.JsonNames
        public final /* synthetic */ String[] names() {
            return this.names;
        }
    }

    String[] names();
}
