package com.bytedance.kmp.aweme;

import X.C2390401Ib5;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2390401Ib5.class)
/* loaded from: classes49.dex */
public enum RedPackUserStatusType {
    CanDone(0),
    RedpackNoTimes(1),
    ConsumerNoTimes(2),
    RedpackSelf(3),
    RedpackHasDone(4),
    RedpackNotFount(5),
    ConsumeSuccess(6);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.RedPackUserStatusType.Companion
        public final KSerializer<RedPackUserStatusType> serializer() {
            return new KSerializer<RedPackUserStatusType>() { // from class: X.1Ib5
                public final /* synthetic */ C2390391Ib4 LIZ = new C2390391Ib4();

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

    RedPackUserStatusType(int i) {
        this.value = i;
    }
}
