package kotlinx.serialization.protobuf;

import kotlin.annotation.AnnotationTarget;
import kotlin.annotation.Target;
import kotlin.jvm.internal.Intrinsics;

@Target(allowedTargets = {AnnotationTarget.PROPERTY})
/* loaded from: classes17.dex */
public @interface ProtoType {

    public /* synthetic */ class Impl implements ProtoType {
        public final /* synthetic */ ProtoIntegerType type;

        public Impl(ProtoIntegerType type) {
            Intrinsics.checkNotNullParameter(type, "type");
            this.type = type;
        }

        @Override // kotlinx.serialization.protobuf.ProtoType
        public final /* synthetic */ ProtoIntegerType type() {
            return this.type;
        }
    }

    ProtoIntegerType type();
}
