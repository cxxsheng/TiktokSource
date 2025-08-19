package com.bytedance.kmp.aweme;

import X.C1IYV;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C1IYV.class)
/* loaded from: classes49.dex */
public enum SecKillStatus {
    NoSecKill(0),
    SecKillPre(1),
    SecKillActive(2);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.SecKillStatus.Companion
        public final KSerializer<SecKillStatus> serializer() {
            return new KSerializer<SecKillStatus>() { // from class: X.1IYV
                public final /* synthetic */ C1IYU LIZ = new C1IYU();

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

    SecKillStatus(int i) {
        this.value = i;
    }
}
