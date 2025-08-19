package kotlinx.serialization.protobuf;

import kotlin.annotation.AnnotationTarget;
import kotlin.annotation.Target;

@Target(allowedTargets = {AnnotationTarget.PROPERTY})
/* loaded from: classes17.dex */
public @interface ProtoNumber {

    public /* synthetic */ class Impl implements ProtoNumber {
        public final /* synthetic */ int number;

        public Impl(int i) {
            this.number = i;
        }

        @Override // kotlinx.serialization.protobuf.ProtoNumber
        public final /* synthetic */ int number() {
            return this.number;
        }
    }

    int number();
}
