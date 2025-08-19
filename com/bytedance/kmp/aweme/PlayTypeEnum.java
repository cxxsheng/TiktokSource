package com.bytedance.kmp.aweme;

import X.C2391421Icj;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2391421Icj.class)
/* loaded from: classes49.dex */
public enum PlayTypeEnum {
    IES_ITEM_TASK(1),
    LIFE_ORDER_TASK(2),
    COLLECT_LIFE_POI_TASK(3),
    MAKE_APPOINTMENT_TASK(4),
    OPEN_TASK(5),
    SCAN_FOLLOW(6),
    OFFLINE_INVITE(7),
    FOLLOW_COUPON(8),
    INVITE_SUPPORT(9),
    COMMENT_TASK(10),
    WRITEOFF_PLAY(11),
    THREE_TASK(12),
    TASK_LIST_LOTTERY(13),
    CUSTOM_TASK_PLAY(14),
    FREE_ORDER(15);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.PlayTypeEnum.Companion
        public final KSerializer<PlayTypeEnum> serializer() {
            return new KSerializer<PlayTypeEnum>() { // from class: X.1Icj
                public final /* synthetic */ C2391411Ici LIZ = new C2391411Ici();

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

    PlayTypeEnum(int i) {
        this.value = i;
    }
}
