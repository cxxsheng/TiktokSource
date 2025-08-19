package com.bytedance.kmp.aweme;

import X.C2393481Ig3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Serializable(with = C2393481Ig3.class)
/* loaded from: classes49.dex */
public final class DitoSchemaType {
    public static final /* synthetic */ DitoSchemaType[] $VALUES;
    public static final Companion Companion;
    public static final DitoSchemaType Dito;
    public final int value = 1;

    public final int getValue() {
        return this.value;
    }

    public static DitoSchemaType[] values() {
        return (DitoSchemaType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.bytedance.kmp.aweme.DitoSchemaType$Companion] */
    static {
        DitoSchemaType ditoSchemaType = new DitoSchemaType();
        Dito = ditoSchemaType;
        $VALUES = new DitoSchemaType[]{ditoSchemaType};
        Companion = new Object() { // from class: com.bytedance.kmp.aweme.DitoSchemaType.Companion
            public final KSerializer<DitoSchemaType> serializer() {
                return new KSerializer<DitoSchemaType>() { // from class: X.1Ig3
                    public final /* synthetic */ C2393471Ig2 LIZ = new C2393471Ig2();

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

    public static DitoSchemaType valueOf(String str) {
        return (DitoSchemaType) Enum.valueOf(DitoSchemaType.class, str);
    }
}
