package com.bytedance.kmp.aweme;

import X.C2391681Id9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2391681Id9.class)
/* loaded from: classes49.dex */
public enum StickerShootType {
    Sticker_Normal(0),
    Green_Screen(1);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.StickerShootType.Companion
        public final KSerializer<StickerShootType> serializer() {
            return new KSerializer<StickerShootType>() { // from class: X.1Id9
                public final /* synthetic */ C2391671Id8 LIZ = new C2391671Id8();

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

    StickerShootType(int i) {
        this.value = i;
    }
}
