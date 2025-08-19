package com.bytedance.kmp.aweme;

import X.C2389281IYh;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2389281IYh.class)
/* loaded from: classes49.dex */
public enum FollowingListSecondaryInformationStructSecondaryInformationPriority {
    SecondaryInformationPriority_InLive(1),
    SecondaryInformationPriority_OnLine(2),
    SecondaryInformationPriority_RecentlyOnline(3),
    SecondaryInformationPriority_RecentlyInLive(4),
    SecondaryInformationPriority_HasNewProduct(5),
    SecondaryInformationPriority_HasNewPublish(6),
    SecondaryInformationPriority_Signature(7),
    SecondaryInformationPriority_RemarkName(8),
    SecondaryInformationPriority_IsCancel(9),
    SecondaryInformationPriority_OftenWatch(12),
    SecondaryInformationPriority_ShopSaleMsg(13),
    SecondaryInformationPriority_RecentFollow(14),
    SecondaryInformationPriority_FansGroupLabel(15),
    SecondaryInformationPriority_IsInvalid(16);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.FollowingListSecondaryInformationStructSecondaryInformationPriority.Companion
        public final KSerializer<FollowingListSecondaryInformationStructSecondaryInformationPriority> serializer() {
            return new KSerializer<FollowingListSecondaryInformationStructSecondaryInformationPriority>() { // from class: X.1IYh
                public final /* synthetic */ C2389271IYg LIZ = new C2389271IYg();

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

    FollowingListSecondaryInformationStructSecondaryInformationPriority(int i) {
        this.value = i;
    }
}
