package com.bytedance.kmp.aweme;

import X.C1IYF;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Serializable(with = C1IYF.class)
/* loaded from: classes49.dex */
public final class AnchorGeneralType {
    public static final /* synthetic */ AnchorGeneralType[] $VALUES;
    public static final Companion Companion;
    public static final AnchorGeneralType GENERAL_ANCHOR;
    public final int value = 1;

    public final int getValue() {
        return this.value;
    }

    public static AnchorGeneralType[] values() {
        return (AnchorGeneralType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.bytedance.kmp.aweme.AnchorGeneralType$Companion] */
    static {
        AnchorGeneralType anchorGeneralType = new AnchorGeneralType();
        GENERAL_ANCHOR = anchorGeneralType;
        $VALUES = new AnchorGeneralType[]{anchorGeneralType};
        Companion = new Object() { // from class: com.bytedance.kmp.aweme.AnchorGeneralType.Companion
            public final KSerializer<AnchorGeneralType> serializer() {
                return new KSerializer<AnchorGeneralType>() { // from class: X.1IYF
                    public final /* synthetic */ C1IYE LIZ = new C1IYE();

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

    public static AnchorGeneralType valueOf(String str) {
        return (AnchorGeneralType) Enum.valueOf(AnchorGeneralType.class, str);
    }
}
