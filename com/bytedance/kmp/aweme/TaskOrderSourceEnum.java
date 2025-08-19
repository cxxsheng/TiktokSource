package com.bytedance.kmp.aweme;

import X.C2393201Ifb;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2393201Ifb.class)
/* loaded from: classes49.dex */
public enum TaskOrderSourceEnum {
    TaskOrderSourceEnum_QrCode(1),
    TaskOrderSourceEnum_Message(2),
    TaskOrderSourceEnum_TaskSquare(3),
    TaskOrderSourceEnum_LifeLarkH5(4),
    TaskOrderSourceEnum_WeChat(5),
    TaskOrderSourceEnum_DouyinIM(6),
    TaskOrderSourceEnum_Cupid(10);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.TaskOrderSourceEnum.Companion
        public final KSerializer<TaskOrderSourceEnum> serializer() {
            return new KSerializer<TaskOrderSourceEnum>() { // from class: X.1Ifb
                public final /* synthetic */ C2393191Ifa LIZ = new C2393191Ifa();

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

    TaskOrderSourceEnum(int i) {
        this.value = i;
    }
}
