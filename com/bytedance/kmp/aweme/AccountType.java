package com.bytedance.kmp.aweme;

import X.C1IYD;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C1IYD.class)
/* loaded from: classes49.dex */
public enum AccountType {
    PERSONAL_ACCOUNT(0),
    PRO_ACCOUNT(1),
    CREATOR_ACCOUNT(2),
    BUSINESS_ACCOUNT(3);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.AccountType.Companion
        public final KSerializer<AccountType> serializer() {
            return new KSerializer<AccountType>() { // from class: X.1IYD
                public final /* synthetic */ C1IYC LIZ = new C1IYC();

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

    AccountType(int i) {
        this.value = i;
    }
}
