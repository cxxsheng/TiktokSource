package com.bytedance.kmp.aweme;

import X.C1IZ1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C1IZ1.class)
/* loaded from: classes49.dex */
public enum EffectActionType {
    Action_Del(0),
    Action_Add(1);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.EffectActionType.Companion
        public final KSerializer<EffectActionType> serializer() {
            return new KSerializer<EffectActionType>() { // from class: X.1IZ1
                public final /* synthetic */ C1IZ0 LIZ = new C1IZ0();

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

    EffectActionType(int i) {
        this.value = i;
    }
}
