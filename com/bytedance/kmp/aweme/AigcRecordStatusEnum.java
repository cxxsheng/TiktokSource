package com.bytedance.kmp.aweme;

import X.C2393021IfJ;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2393021IfJ.class)
/* loaded from: classes49.dex */
public enum AigcRecordStatusEnum {
    AigcRecordStatusNormal(0),
    AigcRecordStatusDeleted(1),
    AigcRecordStatusCancelled(2);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.AigcRecordStatusEnum.Companion
        public final KSerializer<AigcRecordStatusEnum> serializer() {
            return new KSerializer<AigcRecordStatusEnum>() { // from class: X.1IfJ
                public final /* synthetic */ C2393011IfI LIZ = new C2393011IfI();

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

    AigcRecordStatusEnum(int i) {
        this.value = i;
    }
}
