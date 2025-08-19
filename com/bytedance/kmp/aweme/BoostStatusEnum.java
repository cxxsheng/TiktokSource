package com.bytedance.kmp.aweme;

import X.C2391101IcD;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2391101IcD.class)
/* loaded from: classes49.dex */
public enum BoostStatusEnum {
    NoBoost(0),
    InProgress(1),
    Finished(2);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.BoostStatusEnum.Companion
        public final KSerializer<BoostStatusEnum> serializer() {
            return new KSerializer<BoostStatusEnum>() { // from class: X.1IcD
                public final /* synthetic */ C2391091IcC LIZ = new C2391091IcC();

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

    BoostStatusEnum(int i) {
        this.value = i;
    }
}
