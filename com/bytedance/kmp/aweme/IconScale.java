package com.bytedance.kmp.aweme;

import X.C2391381Icf;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Serializable(with = C2391381Icf.class)
/* loaded from: classes49.dex */
public final class IconScale {
    public static final /* synthetic */ IconScale[] $VALUES;
    public static final Companion Companion;
    public static final IconScale IconScaleDefault;
    public final int value = 0;

    public final int getValue() {
        return this.value;
    }

    public static IconScale[] values() {
        return (IconScale[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.bytedance.kmp.aweme.IconScale$Companion] */
    static {
        IconScale iconScale = new IconScale();
        IconScaleDefault = iconScale;
        $VALUES = new IconScale[]{iconScale};
        Companion = new Object() { // from class: com.bytedance.kmp.aweme.IconScale.Companion
            public final KSerializer<IconScale> serializer() {
                return new KSerializer<IconScale>() { // from class: X.1Icf
                    public final /* synthetic */ C2391371Ice LIZ = new C2391371Ice();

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

    public static IconScale valueOf(String str) {
        return (IconScale) Enum.valueOf(IconScale.class, str);
    }
}
