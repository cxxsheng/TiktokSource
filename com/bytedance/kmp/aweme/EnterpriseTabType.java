package com.bytedance.kmp.aweme;

import X.C2390301Iav;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2390301Iav.class)
/* loaded from: classes49.dex */
public enum EnterpriseTabType {
    EnterpriseTabType_DEFAULT(0),
    EnterpriseTabType_SHOP(1),
    EnterpriseTabType_BRAND(2);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.EnterpriseTabType.Companion
        public final KSerializer<EnterpriseTabType> serializer() {
            return new KSerializer<EnterpriseTabType>() { // from class: X.1Iav
                public final /* synthetic */ C2390291Iau LIZ = new C2390291Iau();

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

    EnterpriseTabType(int i) {
        this.value = i;
    }
}
