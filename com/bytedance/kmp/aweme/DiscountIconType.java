package com.bytedance.kmp.aweme;

import X.C2392421IeL;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2392421IeL.class)
/* loaded from: classes49.dex */
public enum DiscountIconType {
    DiscountIconTypeNewUserPrice(1),
    DiscountIconTypeNewUserCoupon(2),
    DiscountIconTypePlatformPrice(3),
    DiscountIconTypePlatformCoupon(4),
    DiscountIconTypeBusinessNewCustomer(5),
    DiscountIconTypeBusinessMember(6),
    DiscountIconTypeSecKill(7),
    DiscountIconTypeDiscount(8),
    DiscountIconTypeOffPeak(9),
    DiscountIconNkaPrice(10),
    DiscountIconHorizontalCard(11);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.DiscountIconType.Companion
        public final KSerializer<DiscountIconType> serializer() {
            return new KSerializer<DiscountIconType>() { // from class: X.1IeL
                public final /* synthetic */ C2392411IeK LIZ = new C2392411IeK();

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

    DiscountIconType(int i) {
        this.value = i;
    }
}
