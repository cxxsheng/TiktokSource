package com.bytedance.kmp.aweme;

import X.C2389981IaP;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2389981IaP.class)
/* loaded from: classes49.dex */
public enum UserStateEnum {
    DefaultState(0),
    NoLogin(1),
    NoSubscribe(2),
    SubscribeWithNoJoin(3),
    SubscribeWithJoin(4),
    UnKnownState(999);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.UserStateEnum.Companion
        public final KSerializer<UserStateEnum> serializer() {
            return new KSerializer<UserStateEnum>() { // from class: X.1IaP
                public final /* synthetic */ C2389971IaO LIZ = new C2389971IaO();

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

    UserStateEnum(int i) {
        this.value = i;
    }
}
