package com.bytedance.kmp.aweme;

import X.C2389261IYf;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2389261IYf.class)
/* loaded from: classes49.dex */
public enum EducationType {
    COLLEGE_STUDENT(1),
    GRADUATE_STUDENT(2),
    SPECIALTY_STUDENT(3),
    UNDERGRADUATE_STUDENT(4),
    DR_STUDENT(5);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.EducationType.Companion
        public final KSerializer<EducationType> serializer() {
            return new KSerializer<EducationType>() { // from class: X.1IYf
                public final /* synthetic */ C2389251IYe LIZ = new C2389251IYe();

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

    EducationType(int i) {
        this.value = i;
    }
}
