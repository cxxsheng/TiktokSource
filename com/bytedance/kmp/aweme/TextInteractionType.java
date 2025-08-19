package com.bytedance.kmp.aweme;

import X.C2393781IgX;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2393781IgX.class)
/* loaded from: classes49.dex */
public enum TextInteractionType {
    TEXT_INTERACTION_MENTION(1),
    TEXT_INTERACTION_HASHTAG(2),
    TEXT_INTERACTION_HOTSPOTTAG(3);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.TextInteractionType.Companion
        public final KSerializer<TextInteractionType> serializer() {
            return new KSerializer<TextInteractionType>() { // from class: X.1IgX
                public final /* synthetic */ C2393771IgW LIZ = new C2393771IgW();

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

    TextInteractionType(int i) {
        this.value = i;
    }
}
