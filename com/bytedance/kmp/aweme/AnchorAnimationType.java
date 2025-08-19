package com.bytedance.kmp.aweme;

import X.C2393641IgJ;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2393641IgJ.class)
/* loaded from: classes49.dex */
public enum AnchorAnimationType {
    AnchorAnimationType_Default(0),
    AnchorAnimationType_Double(1);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.AnchorAnimationType.Companion
        public final KSerializer<AnchorAnimationType> serializer() {
            return new KSerializer<AnchorAnimationType>() { // from class: X.1IgJ
                public final /* synthetic */ C2393631IgI LIZ = new C2393631IgI();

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

    AnchorAnimationType(int i) {
        this.value = i;
    }
}
