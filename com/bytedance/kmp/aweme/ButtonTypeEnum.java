package com.bytedance.kmp.aweme;

import X.C2391961Idb;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2391961Idb.class)
/* loaded from: classes49.dex */
public enum ButtonTypeEnum {
    ButtonActive(0),
    ButtonNegative(1);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.ButtonTypeEnum.Companion
        public final KSerializer<ButtonTypeEnum> serializer() {
            return new KSerializer<ButtonTypeEnum>() { // from class: X.1Idb
                public final /* synthetic */ C2391951Ida LIZ = new C2391951Ida();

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

    ButtonTypeEnum(int i) {
        this.value = i;
    }
}
