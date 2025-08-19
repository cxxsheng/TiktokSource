package com.bytedance.kmp.aweme;

import X.C2391821IdN;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2391821IdN.class)
/* loaded from: classes49.dex */
public enum MateAddPermission {
    MateAddPermission_ALL(0),
    MateAddPermission_FOLLOWING(1),
    MateAddPermission_FANS(2),
    MateAddPermission_MUTUAL_FOLLOW(3);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.MateAddPermission.Companion
        public final KSerializer<MateAddPermission> serializer() {
            return new KSerializer<MateAddPermission>() { // from class: X.1IdN
                public final /* synthetic */ C2391811IdM LIZ = new C2391811IdM();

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

    MateAddPermission(int i) {
        this.value = i;
    }
}
