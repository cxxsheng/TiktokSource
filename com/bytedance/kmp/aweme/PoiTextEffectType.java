package com.bytedance.kmp.aweme;

import X.C2391001Ic3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2391001Ic3.class)
/* loaded from: classes49.dex */
public enum PoiTextEffectType {
    PoiTextEffectType_None(0),
    PoiTextEffectType_HighLight(1);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.PoiTextEffectType.Companion
        public final KSerializer<PoiTextEffectType> serializer() {
            return new KSerializer<PoiTextEffectType>() { // from class: X.1Ic3
                public final /* synthetic */ C2390991Ic2 LIZ = new C2390991Ic2();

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

    PoiTextEffectType(int i) {
        this.value = i;
    }
}
