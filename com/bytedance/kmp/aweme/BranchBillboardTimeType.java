package com.bytedance.kmp.aweme;

import X.C2391321IcZ;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2391321IcZ.class)
/* loaded from: classes49.dex */
public enum BranchBillboardTimeType {
    HOUR_BILL(0),
    WEEK_BILL(1);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.BranchBillboardTimeType.Companion
        public final KSerializer<BranchBillboardTimeType> serializer() {
            return new KSerializer<BranchBillboardTimeType>() { // from class: X.1IcZ
                public final /* synthetic */ C2391311IcY LIZ = new C2391311IcY();

                @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
                public final SerialDescriptor getDescriptor() {
                    return this.LIZ.LIZJ;
                }

                @Override // kotlinx.serialization.DeserializationStrategy
                public final Object deserialize(Decoder decoder) {
                    Intrinsics.checkNotNullParameter(decoder, "decoder");
                    return this.LIZ.deserialize(decoder);
                }

                @Override // kotlinx.serialization.SerializationStrategy
                public final void serialize(Encoder encoder, Object value) {
                    Intrinsics.checkNotNullParameter(encoder, "encoder");
                    Intrinsics.checkNotNullParameter(value, "value");
                    this.LIZ.serialize(encoder, value);
                }
            };
        }
    };
    public final int value;

    public final int getValue() {
        return this.value;
    }

    BranchBillboardTimeType(int i) {
        this.value = i;
    }
}
