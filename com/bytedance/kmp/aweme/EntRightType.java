package com.bytedance.kmp.aweme;

import X.C2389841IaB;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2389841IaB.class)
/* loaded from: classes49.dex */
public enum EntRightType {
    EntRightTypeUnknown(0),
    EntRightTypeAdCharge(1),
    EntRightTypeSeriesVIP(2),
    EntRightTypeCharge(3),
    EntRightTypeOwner(4),
    EntRightTypePreAccess(5),
    EntRightType_NewIAAFree(9),
    EntRightType_SubscribeMemberFree(11),
    EntRightType_NewIAAClickFreeWatchBtn(10),
    EntRightType_NewIAAFreeInSeriesAweme(12),
    EntRightType_FriendGift(13),
    EntRightType_OpenGift(14),
    EntRightType_IAPPlatformLimitFree(15);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.EntRightType.Companion
        public final KSerializer<EntRightType> serializer() {
            return new KSerializer<EntRightType>() { // from class: X.1IaB
                public final /* synthetic */ C2389831IaA LIZ = new C2389831IaA();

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

    EntRightType(int i) {
        this.value = i;
    }
}
