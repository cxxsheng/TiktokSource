package com.bytedance.kmp.aweme;

import X.C2391981Idd;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Serializable(with = C2391981Idd.class)
/* loaded from: classes49.dex */
public final class CreatorUserTagType {
    public static final /* synthetic */ CreatorUserTagType[] $VALUES;
    public static final Companion Companion;
    public static final CreatorUserTagType DxNoUpgradedSecond;
    public final int value = 1;

    public final int getValue() {
        return this.value;
    }

    public static CreatorUserTagType[] values() {
        return (CreatorUserTagType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.bytedance.kmp.aweme.CreatorUserTagType$Companion] */
    static {
        CreatorUserTagType creatorUserTagType = new CreatorUserTagType();
        DxNoUpgradedSecond = creatorUserTagType;
        $VALUES = new CreatorUserTagType[]{creatorUserTagType};
        Companion = new Object() { // from class: com.bytedance.kmp.aweme.CreatorUserTagType.Companion
            public final KSerializer<CreatorUserTagType> serializer() {
                return new KSerializer<CreatorUserTagType>() { // from class: X.1Idd
                    public final /* synthetic */ C2391971Idc LIZ = new C2391971Idc();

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

    public static CreatorUserTagType valueOf(String str) {
        return (CreatorUserTagType) Enum.valueOf(CreatorUserTagType.class, str);
    }
}
