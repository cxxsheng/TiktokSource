package com.bytedance.kmp.aweme;

import X.C2389681IZv;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2389681IZv.class)
/* loaded from: classes49.dex */
public enum PoiServiceButtonActionTypeEnum {
    PoiServiceButtonActionType_DEFAULT(0),
    PoiServiceButtonActionType_Back(1);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.PoiServiceButtonActionTypeEnum.Companion
        public final KSerializer<PoiServiceButtonActionTypeEnum> serializer() {
            return new KSerializer<PoiServiceButtonActionTypeEnum>() { // from class: X.1IZv
                public final /* synthetic */ C2389671IZu LIZ = new C2389671IZu();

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

    PoiServiceButtonActionTypeEnum(int i) {
        this.value = i;
    }
}
