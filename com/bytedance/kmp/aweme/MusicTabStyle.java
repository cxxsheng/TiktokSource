package com.bytedance.kmp.aweme;

import X.C1IYP;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C1IYP.class)
/* loaded from: classes49.dex */
public enum MusicTabStyle {
    DEFAULT_MUSIC_TAB(0),
    MUSIC_CARD_TAB(1);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.MusicTabStyle.Companion
        public final KSerializer<MusicTabStyle> serializer() {
            return new KSerializer<MusicTabStyle>() { // from class: X.1IYP
                public final /* synthetic */ C1IYO LIZ = new C1IYO();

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

    MusicTabStyle(int i) {
        this.value = i;
    }
}
