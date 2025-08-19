package com.bytedance.kmp.aweme;

import X.C2392121Idr;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Serializable(with = C2392121Idr.class)
/* loaded from: classes49.dex */
public final class SubSpuIconType {
    public static final /* synthetic */ SubSpuIconType[] $VALUES;
    public static final SubSpuIconType COMBO_SUB_PRODUCT;
    public static final Companion Companion;
    public final int value = 1;

    public final int getValue() {
        return this.value;
    }

    public static SubSpuIconType[] values() {
        return (SubSpuIconType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.bytedance.kmp.aweme.SubSpuIconType$Companion] */
    static {
        SubSpuIconType subSpuIconType = new SubSpuIconType();
        COMBO_SUB_PRODUCT = subSpuIconType;
        $VALUES = new SubSpuIconType[]{subSpuIconType};
        Companion = new Object() { // from class: com.bytedance.kmp.aweme.SubSpuIconType.Companion
            public final KSerializer<SubSpuIconType> serializer() {
                return new KSerializer<SubSpuIconType>() { // from class: X.1Idr
                    public final /* synthetic */ C2392111Idq LIZ = new C2392111Idq();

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

    public static SubSpuIconType valueOf(String str) {
        return (SubSpuIconType) Enum.valueOf(SubSpuIconType.class, str);
    }
}
