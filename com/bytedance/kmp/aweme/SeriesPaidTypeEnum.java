package com.bytedance.kmp.aweme;

import X.C2389961IaN;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2389961IaN.class)
/* loaded from: classes49.dex */
public enum SeriesPaidTypeEnum {
    IAP(1),
    IAA(2),
    VIP(3),
    PreAccessSee(4),
    AdInsert(5),
    TransFree(6),
    NewIAA(7);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.SeriesPaidTypeEnum.Companion
        public final KSerializer<SeriesPaidTypeEnum> serializer() {
            return new KSerializer<SeriesPaidTypeEnum>() { // from class: X.1IaN
                public final /* synthetic */ C2389951IaM LIZ = new C2389951IaM();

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

    SeriesPaidTypeEnum(int i) {
        this.value = i;
    }
}
