package com.bytedance.kmp.aweme;

import X.C2393321Ifn;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2393321Ifn.class)
/* loaded from: classes49.dex */
public enum LabelActionEnum {
    Schema(0),
    ClientHandle(1),
    OpenCommentList(2),
    UnreadMentionCommentList(3),
    SchoolCircleDetail(4),
    LabelActionEnum_TabGuideHandle(5),
    LabelActionEnum_SelectWeeklyRecommend(6);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.LabelActionEnum.Companion
        public final KSerializer<LabelActionEnum> serializer() {
            return new KSerializer<LabelActionEnum>() { // from class: X.1Ifn
                public final /* synthetic */ C2393311Ifm LIZ = new C2393311Ifm();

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

    LabelActionEnum(int i) {
        this.value = i;
    }
}
