package com.bytedance.kmp.aweme;

import X.C2390661IbV;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2390661IbV.class)
/* loaded from: classes49.dex */
public enum AvatarDecorationBtnType {
    AvatarDecorationBtnType_None(0),
    AvatarDecorationBtnType_WebUrl(1),
    AvatarDecorationBtnType_OpenUrl(2),
    AvatarDecorationBtnType_Prepage(3);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.AvatarDecorationBtnType.Companion
        public final KSerializer<AvatarDecorationBtnType> serializer() {
            return new KSerializer<AvatarDecorationBtnType>() { // from class: X.1IbV
                public final /* synthetic */ C2390651IbU LIZ = new C2390651IbU();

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

    AvatarDecorationBtnType(int i) {
        this.value = i;
    }
}
