package com.bytedance.kmp.aweme;

import X.C1IZX;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C1IZX.class)
/* loaded from: classes49.dex */
public enum PoiSearchTagTypeEnum {
    PoiSearchTagRecommend(1),
    PoiSearchTagFulfillTask(2);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.PoiSearchTagTypeEnum.Companion
        public final KSerializer<PoiSearchTagTypeEnum> serializer() {
            return new KSerializer<PoiSearchTagTypeEnum>() { // from class: X.1IZX
                public final /* synthetic */ C1IZW LIZ = new C1IZW();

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

    PoiSearchTagTypeEnum(int i) {
        this.value = i;
    }
}
