package com.bytedance.kmp.aweme;

import X.C2391481Icp;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2391481Icp.class)
/* loaded from: classes49.dex */
public enum StarBillboardType {
    SHILI(1),
    GUOMIN(2),
    XINXING(3);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.StarBillboardType.Companion
        public final KSerializer<StarBillboardType> serializer() {
            return new KSerializer<StarBillboardType>() { // from class: X.1Icp
                public final /* synthetic */ C2391471Ico LIZ = new C2391471Ico();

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

    StarBillboardType(int i) {
        this.value = i;
    }
}
