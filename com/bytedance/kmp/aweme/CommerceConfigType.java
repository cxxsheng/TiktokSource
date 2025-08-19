package com.bytedance.kmp.aweme;

import X.C2389821Ia9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2389821Ia9.class)
/* loaded from: classes49.dex */
public enum CommerceConfigType {
    ItemLikeEgg(1),
    ItemCommentEgg(4),
    StickerPendant(6),
    VibrationMaterial(7),
    NewVibrationMaterial(14),
    ThreeDMaterial(16),
    SearchEgg(17);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.CommerceConfigType.Companion
        public final KSerializer<CommerceConfigType> serializer() {
            return new KSerializer<CommerceConfigType>() { // from class: X.1Ia9
                public final /* synthetic */ C2389811Ia8 LIZ = new C2389811Ia8();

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

    CommerceConfigType(int i) {
        this.value = i;
    }
}
