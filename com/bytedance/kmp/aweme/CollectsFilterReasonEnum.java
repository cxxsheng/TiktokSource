package com.bytedance.kmp.aweme;

import X.C2389241IYd;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2389241IYd.class)
/* loaded from: classes49.dex */
public enum CollectsFilterReasonEnum {
    COLLECTS_ABNORMAL_REASON(1),
    COLLECTS_PRIVATE_REASON(2),
    COLLECTS_DELETED_REASON(3),
    COLLECTS_SELF_SEE_REASON(4);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.CollectsFilterReasonEnum.Companion
        public final KSerializer<CollectsFilterReasonEnum> serializer() {
            return new KSerializer<CollectsFilterReasonEnum>() { // from class: X.1IYd
                public final /* synthetic */ C2389231IYc LIZ = new C2389231IYc();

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

    CollectsFilterReasonEnum(int i) {
        this.value = i;
    }
}
