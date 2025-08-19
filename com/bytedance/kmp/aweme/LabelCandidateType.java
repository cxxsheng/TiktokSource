package com.bytedance.kmp.aweme;

import X.C2393721IgR;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2393721IgR.class)
/* loaded from: classes49.dex */
public enum LabelCandidateType {
    StaticLabel(0),
    DynamicLabels(1),
    LabelCandidateType_NonTemplateLabel(2);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.LabelCandidateType.Companion
        public final KSerializer<LabelCandidateType> serializer() {
            return new KSerializer<LabelCandidateType>() { // from class: X.1IgR
                public final /* synthetic */ C2393711IgQ LIZ = new C2393711IgQ();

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

    LabelCandidateType(int i) {
        this.value = i;
    }
}
