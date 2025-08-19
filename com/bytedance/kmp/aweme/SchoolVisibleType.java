package com.bytedance.kmp.aweme;

import X.C2393401Ifv;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2393401Ifv.class)
/* loaded from: classes49.dex */
public enum SchoolVisibleType {
    ALL_VISIBLE(1),
    ALUM_VISIBLE(2),
    SELF_VISIBLE(3);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.SchoolVisibleType.Companion
        public final KSerializer<SchoolVisibleType> serializer() {
            return new KSerializer<SchoolVisibleType>() { // from class: X.1Ifv
                public final /* synthetic */ C2393391Ifu LIZ = new C2393391Ifu();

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

    SchoolVisibleType(int i) {
        this.value = i;
    }
}
