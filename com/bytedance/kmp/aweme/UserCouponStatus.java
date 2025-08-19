package com.bytedance.kmp.aweme;

import X.C2389501IZd;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2389501IZd.class)
/* loaded from: classes49.dex */
public enum UserCouponStatus {
    CanDraw(1),
    HasDraw(2),
    CannotDraw(3),
    HasUse(4);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.UserCouponStatus.Companion
        public final KSerializer<UserCouponStatus> serializer() {
            return new KSerializer<UserCouponStatus>() { // from class: X.1IZd
                public final /* synthetic */ C2389491IZc LIZ = new C2389491IZc();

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

    UserCouponStatus(int i) {
        this.value = i;
    }
}
