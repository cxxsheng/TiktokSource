package com.bytedance.kmp.aweme;

import X.C2390021IaT;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Serializable(with = C2390021IaT.class)
/* loaded from: classes49.dex */
public final class AnchorShowType {
    public static final /* synthetic */ AnchorShowType[] $VALUES;
    public static final Companion Companion;
    public static final AnchorShowType WIKIEDIA;
    public final int value = 0;

    public final int getValue() {
        return this.value;
    }

    public static AnchorShowType[] values() {
        return (AnchorShowType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.bytedance.kmp.aweme.AnchorShowType$Companion] */
    static {
        AnchorShowType anchorShowType = new AnchorShowType();
        WIKIEDIA = anchorShowType;
        $VALUES = new AnchorShowType[]{anchorShowType};
        Companion = new Object() { // from class: com.bytedance.kmp.aweme.AnchorShowType.Companion
            public final KSerializer<AnchorShowType> serializer() {
                return new KSerializer<AnchorShowType>() { // from class: X.1IaT
                    public final /* synthetic */ C2390011IaS LIZ = new C2390011IaS();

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

    public static AnchorShowType valueOf(String str) {
        return (AnchorShowType) Enum.valueOf(AnchorShowType.class, str);
    }
}
