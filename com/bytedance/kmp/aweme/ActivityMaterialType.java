package com.bytedance.kmp.aweme;

import X.C1IYZ;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C1IYZ.class)
/* loaded from: classes49.dex */
public enum ActivityMaterialType {
    GIF(0),
    LOTTIE(1);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.ActivityMaterialType.Companion
        public final KSerializer<ActivityMaterialType> serializer() {
            return new KSerializer<ActivityMaterialType>() { // from class: X.1IYZ
                public final /* synthetic */ C1IYY LIZ = new C1IYY();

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

    ActivityMaterialType(int i) {
        this.value = i;
    }
}
