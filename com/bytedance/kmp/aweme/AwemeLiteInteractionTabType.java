package com.bytedance.kmp.aweme;

import X.C2389801Ia7;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2389801Ia7.class)
/* loaded from: classes49.dex */
public enum AwemeLiteInteractionTabType {
    NoTab(0),
    NewTab(1);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.AwemeLiteInteractionTabType.Companion
        public final KSerializer<AwemeLiteInteractionTabType> serializer() {
            return new KSerializer<AwemeLiteInteractionTabType>() { // from class: X.1Ia7
                public final /* synthetic */ C2389791Ia6 LIZ = new C2389791Ia6();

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

    AwemeLiteInteractionTabType(int i) {
        this.value = i;
    }
}
