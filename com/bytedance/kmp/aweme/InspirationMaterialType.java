package com.bytedance.kmp.aweme;

import X.C2392021Idh;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2392021Idh.class)
/* loaded from: classes49.dex */
public enum InspirationMaterialType {
    UnknownMaterial(-1),
    EffectMaterial(1),
    VideoTemplateXingTuMaterial(2),
    VideoTemplateVimoMaterial(3),
    VideoTemplatePixelMaterial(4),
    ImageTemplateMaterial(5),
    AigcEffectMaterial(6),
    UlikeTemplate(7),
    UlikeVimoTemplate(8),
    MvTemplate(9);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.InspirationMaterialType.Companion
        public final KSerializer<InspirationMaterialType> serializer() {
            return new KSerializer<InspirationMaterialType>() { // from class: X.1Idh
                public final /* synthetic */ C2392011Idg LIZ = new C2392011Idg();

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

    InspirationMaterialType(int i) {
        this.value = i;
    }
}
