package com.bytedance.kmp.aweme;

import X.C2394041Igx;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Serializable(with = C2394041Igx.class)
/* loaded from: classes49.dex */
public final class FollowerListSecondaryInformationStructSecondaryInformationEnum {
    public static final /* synthetic */ FollowerListSecondaryInformationStructSecondaryInformationEnum[] $VALUES;
    public static final Companion Companion;
    public static final FollowerListSecondaryInformationStructSecondaryInformationEnum SecondaryInformationEnum_CreateTime;
    public final int value = 1;

    public final int getValue() {
        return this.value;
    }

    public static FollowerListSecondaryInformationStructSecondaryInformationEnum[] values() {
        return (FollowerListSecondaryInformationStructSecondaryInformationEnum[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.bytedance.kmp.aweme.FollowerListSecondaryInformationStructSecondaryInformationEnum$Companion] */
    static {
        FollowerListSecondaryInformationStructSecondaryInformationEnum followerListSecondaryInformationStructSecondaryInformationEnum = new FollowerListSecondaryInformationStructSecondaryInformationEnum();
        SecondaryInformationEnum_CreateTime = followerListSecondaryInformationStructSecondaryInformationEnum;
        $VALUES = new FollowerListSecondaryInformationStructSecondaryInformationEnum[]{followerListSecondaryInformationStructSecondaryInformationEnum};
        Companion = new Object() { // from class: com.bytedance.kmp.aweme.FollowerListSecondaryInformationStructSecondaryInformationEnum.Companion
            public final KSerializer<FollowerListSecondaryInformationStructSecondaryInformationEnum> serializer() {
                return new KSerializer<FollowerListSecondaryInformationStructSecondaryInformationEnum>() { // from class: X.1Igx
                    public final /* synthetic */ C2394031Igw LIZ = new C2394031Igw();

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

    public static FollowerListSecondaryInformationStructSecondaryInformationEnum valueOf(String str) {
        return (FollowerListSecondaryInformationStructSecondaryInformationEnum) Enum.valueOf(FollowerListSecondaryInformationStructSecondaryInformationEnum.class, str);
    }
}
