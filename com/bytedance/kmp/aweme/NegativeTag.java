package com.bytedance.kmp.aweme;

import X.C2389661IZt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2389661IZt.class)
/* loaded from: classes49.dex */
public enum NegativeTag {
    SocialAtmoRisk(1),
    YanghaoNarrow(2);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.NegativeTag.Companion
        public final KSerializer<NegativeTag> serializer() {
            return new KSerializer<NegativeTag>() { // from class: X.1IZt
                public final /* synthetic */ C2389651IZs LIZ = new C2389651IZs();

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

    NegativeTag(int i) {
        this.value = i;
    }
}
