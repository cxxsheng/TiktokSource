package com.bytedance.kmp.aweme;

import X.C2391281IcV;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2391281IcV.class)
/* loaded from: classes49.dex */
public enum VerifyStatus {
    UNREVIEWED(0),
    REVIEWED(1),
    REVIEWEDSUCCESS(2),
    REVIEWEDFAIL(3);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.VerifyStatus.Companion
        public final KSerializer<VerifyStatus> serializer() {
            return new KSerializer<VerifyStatus>() { // from class: X.1IcV
                public final /* synthetic */ C2391271IcU LIZ = new C2391271IcU();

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

    VerifyStatus(int i) {
        this.value = i;
    }
}
