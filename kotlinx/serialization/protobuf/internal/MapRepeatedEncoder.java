package kotlinx.serialization.protobuf.internal;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.protobuf.ProtoBuf;

/* loaded from: classes17.dex */
public final class MapRepeatedEncoder extends ObjectEncoder {
    @Override // kotlinx.serialization.protobuf.internal.ProtobufEncoder, kotlinx.serialization.protobuf.internal.ProtobufTaggedEncoder
    public long getTag(SerialDescriptor serialDescriptor, int i) {
        Intrinsics.checkNotNullParameter(serialDescriptor, "<this>");
        if (i % 2 == 0) {
            return HelpersKt.getIntegerType(this.parentTag).getSignature$kotlinx_serialization_protobuf() | 0 | 1;
        }
        return 2 | 0 | HelpersKt.getIntegerType(this.parentTag).getSignature$kotlinx_serialization_protobuf();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapRepeatedEncoder(ProtoBuf proto, long j, ProtobufWriter parentWriter, SerialDescriptor descriptor) {
        super(proto, j, parentWriter, null, descriptor, 8, null);
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(parentWriter, "parentWriter");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
    }
}
