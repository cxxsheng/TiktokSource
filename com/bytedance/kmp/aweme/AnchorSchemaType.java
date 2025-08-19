package com.bytedance.kmp.aweme;

import X.C2389781Ia5;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2389781Ia5.class)
/* loaded from: classes49.dex */
public enum AnchorSchemaType {
    AnchorSchemaType_OpenUrl(0),
    AnchorSchemaType_WebUrl(1),
    AnchorSchemaType_MpUrl(2),
    AnchorSchemaType_CommonDetailPage(3);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.AnchorSchemaType.Companion
        public final KSerializer<AnchorSchemaType> serializer() {
            return new KSerializer<AnchorSchemaType>() { // from class: X.1Ia5
                public final /* synthetic */ C2389771Ia4 LIZ = new C2389771Ia4();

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

    AnchorSchemaType(int i) {
        this.value = i;
    }
}
