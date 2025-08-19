package com.bytedance.kmp.aweme;

import X.C2390741Ibd;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2390741Ibd.class)
/* loaded from: classes49.dex */
public enum HotDescType {
    HOT_TYPE_UNKNOWN(0),
    HOT_TYPE_POI_RANK_TOP(1),
    HOT_TYPE_SPU_DISCOUNT(2),
    HOT_TYPE_POI_IN_RANK(3),
    HOT_TYPE_POI_HIGHT_LIGHT(4),
    HOT_TYPE_POI_VIEW_COUNT(5);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.HotDescType.Companion
        public final KSerializer<HotDescType> serializer() {
            return new KSerializer<HotDescType>() { // from class: X.1Ibd
                public final /* synthetic */ C2390731Ibc LIZ = new C2390731Ibc();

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

    HotDescType(int i) {
        this.value = i;
    }
}
