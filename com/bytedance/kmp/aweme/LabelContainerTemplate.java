package com.bytedance.kmp.aweme;

import X.C2393881Igh;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2393881Igh.class)
/* loaded from: classes49.dex */
public enum LabelContainerTemplate {
    ContainerText(0),
    ContainerImageText(1),
    ContainerImage(2),
    ContainerTextImage(3),
    ContainerImageTextImage(4);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.LabelContainerTemplate.Companion
        public final KSerializer<LabelContainerTemplate> serializer() {
            return new KSerializer<LabelContainerTemplate>() { // from class: X.1Igh
                public final /* synthetic */ C2393871Igg LIZ = new C2393871Igg();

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

    LabelContainerTemplate(int i) {
        this.value = i;
    }
}
