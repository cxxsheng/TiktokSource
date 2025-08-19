package com.bytedance.kmp.aweme;

import X.C2393701IgP;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2393701IgP.class)
/* loaded from: classes49.dex */
public enum FollowMerchantPlayStatus {
    FollowMerchantPlayStatus_NotStart(0),
    FollowMerchantPlayStatus_NotFollow(10),
    FollowMerchantPlayStatus_CanReward(20),
    FollowMerchantPlayStatus_Rewarded(30),
    FollowMerchantPlayStatus_End(100);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.FollowMerchantPlayStatus.Companion
        public final KSerializer<FollowMerchantPlayStatus> serializer() {
            return new KSerializer<FollowMerchantPlayStatus>() { // from class: X.1IgP
                public final /* synthetic */ C2393691IgO LIZ = new C2393691IgO();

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

    FollowMerchantPlayStatus(int i) {
        this.value = i;
    }
}
