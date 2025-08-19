package com.bytedance.kmp.aweme;

import X.C2390701IbZ;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Serializable(with = C2390701IbZ.class)
/* loaded from: classes49.dex */
public final class CommonTextStyleEnum {
    public static final /* synthetic */ CommonTextStyleEnum[] $VALUES;
    public static final Companion Companion;
    public static final CommonTextStyleEnum SpecPriceStyle;
    public final int value = 1;

    public final int getValue() {
        return this.value;
    }

    public static CommonTextStyleEnum[] values() {
        return (CommonTextStyleEnum[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.bytedance.kmp.aweme.CommonTextStyleEnum$Companion] */
    static {
        CommonTextStyleEnum commonTextStyleEnum = new CommonTextStyleEnum();
        SpecPriceStyle = commonTextStyleEnum;
        $VALUES = new CommonTextStyleEnum[]{commonTextStyleEnum};
        Companion = new Object() { // from class: com.bytedance.kmp.aweme.CommonTextStyleEnum.Companion
            public final KSerializer<CommonTextStyleEnum> serializer() {
                return new KSerializer<CommonTextStyleEnum>() { // from class: X.1IbZ
                    public final /* synthetic */ C2390691IbY LIZ = new C2390691IbY();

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

    public static CommonTextStyleEnum valueOf(String str) {
        return (CommonTextStyleEnum) Enum.valueOf(CommonTextStyleEnum.class, str);
    }
}
