package com.bytedance.kmp.aweme;

import X.C2393421Ifx;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2393421Ifx.class)
/* loaded from: classes49.dex */
public enum TaskStatusEnum {
    WaitingUploadVideo(1),
    UploadedVideo(2),
    WaitingReservation(5),
    WaitingCheckin(6),
    CptLimit(7);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.TaskStatusEnum.Companion
        public final KSerializer<TaskStatusEnum> serializer() {
            return new KSerializer<TaskStatusEnum>() { // from class: X.1Ifx
                public final /* synthetic */ C2393411Ifw LIZ = new C2393411Ifw();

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

    TaskStatusEnum(int i) {
        this.value = i;
    }
}
