package com.bytedance.kmp.aweme;

import X.C2392541IeX;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2392541IeX.class)
/* loaded from: classes49.dex */
public enum RetryPolicy {
    CannotRetry(1),
    DirectRetry(2),
    WithUserInputRetry(3),
    WithoutUserInputRetry(4);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.RetryPolicy.Companion
        public final KSerializer<RetryPolicy> serializer() {
            return new KSerializer<RetryPolicy>() { // from class: X.1IeX
                public final /* synthetic */ C2392531IeW LIZ = new C2392531IeW();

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

    RetryPolicy(int i) {
        this.value = i;
    }
}
