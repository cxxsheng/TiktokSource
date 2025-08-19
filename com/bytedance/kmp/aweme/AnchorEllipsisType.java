package com.bytedance.kmp.aweme;

import X.C2393981Igr;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2393981Igr.class)
/* loaded from: classes49.dex */
public enum AnchorEllipsisType {
    AnchorEllipsisType_End(0),
    AnchorEllipsisType_Middle(1),
    AnchorEllipsisType_Start(2);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.AnchorEllipsisType.Companion
        public final KSerializer<AnchorEllipsisType> serializer() {
            return new KSerializer<AnchorEllipsisType>() { // from class: X.1Igr
                public final /* synthetic */ C2393971Igq LIZ = new C2393971Igq();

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

    AnchorEllipsisType(int i) {
        this.value = i;
    }
}
