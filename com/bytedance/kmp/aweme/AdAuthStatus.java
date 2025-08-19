package com.bytedance.kmp.aweme;

import X.C2389521IZf;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2389521IZf.class)
/* loaded from: classes49.dex */
public enum AdAuthStatus {
    AD_AUTH_DISABLED(0),
    AD_AUTH_UNAUTHORIZED(1),
    AD_AUTH_AUTHORIZED(2),
    AD_AUTH_DENIED(3);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.AdAuthStatus.Companion
        public final KSerializer<AdAuthStatus> serializer() {
            return new KSerializer<AdAuthStatus>() { // from class: X.1IZf
                public final /* synthetic */ C2389511IZe LIZ = new C2389511IZe();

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

    AdAuthStatus(int i) {
        this.value = i;
    }
}
