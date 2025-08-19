package com.bytedance.kmp.aweme;

import X.C2391241IcR;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2391241IcR.class)
/* loaded from: classes49.dex */
public enum RelationDynamicLabelShowType {
    LABEL_RELATION(0),
    LABEL_NORMAL(1),
    LABEL_CUSTOM_COLOR(2);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.RelationDynamicLabelShowType.Companion
        public final KSerializer<RelationDynamicLabelShowType> serializer() {
            return new KSerializer<RelationDynamicLabelShowType>() { // from class: X.1IcR
                public final /* synthetic */ C2391231IcQ LIZ = new C2391231IcQ();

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

    RelationDynamicLabelShowType(int i) {
        this.value = i;
    }
}
