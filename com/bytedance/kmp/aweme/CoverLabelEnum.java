package com.bytedance.kmp.aweme;

import X.C2391761IdH;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Serializable(with = C2391761IdH.class)
/* loaded from: classes49.dex */
public final class CoverLabelEnum {
    public static final /* synthetic */ CoverLabelEnum[] $VALUES;
    public static final Companion Companion;
    public static final CoverLabelEnum FRIEND_ITEM;
    public final int value = 1;

    public final int getValue() {
        return this.value;
    }

    public static CoverLabelEnum[] values() {
        return (CoverLabelEnum[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.bytedance.kmp.aweme.CoverLabelEnum$Companion] */
    static {
        CoverLabelEnum coverLabelEnum = new CoverLabelEnum();
        FRIEND_ITEM = coverLabelEnum;
        $VALUES = new CoverLabelEnum[]{coverLabelEnum};
        Companion = new Object() { // from class: com.bytedance.kmp.aweme.CoverLabelEnum.Companion
            public final KSerializer<CoverLabelEnum> serializer() {
                return new KSerializer<CoverLabelEnum>() { // from class: X.1IdH
                    public final /* synthetic */ C2391751IdG LIZ = new C2391751IdG();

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
    }

    public static CoverLabelEnum valueOf(String str) {
        return (CoverLabelEnum) Enum.valueOf(CoverLabelEnum.class, str);
    }
}
