package com.bytedance.kmp.aweme;

import X.C2390881Ibr;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Serializable(with = C2390881Ibr.class)
/* loaded from: classes49.dex */
public final class AdRevenueShareRitType {
    public static final /* synthetic */ AdRevenueShareRitType[] $VALUES;
    public static final Companion Companion;
    public static final AdRevenueShareRitType ProfileRit;
    public final int value = 1;

    public final int getValue() {
        return this.value;
    }

    public static AdRevenueShareRitType[] values() {
        return (AdRevenueShareRitType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.bytedance.kmp.aweme.AdRevenueShareRitType$Companion] */
    static {
        AdRevenueShareRitType adRevenueShareRitType = new AdRevenueShareRitType();
        ProfileRit = adRevenueShareRitType;
        $VALUES = new AdRevenueShareRitType[]{adRevenueShareRitType};
        Companion = new Object() { // from class: com.bytedance.kmp.aweme.AdRevenueShareRitType.Companion
            public final KSerializer<AdRevenueShareRitType> serializer() {
                return new KSerializer<AdRevenueShareRitType>() { // from class: X.1Ibr
                    public final /* synthetic */ C2390871Ibq LIZ = new C2390871Ibq();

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

    public static AdRevenueShareRitType valueOf(String str) {
        return (AdRevenueShareRitType) Enum.valueOf(AdRevenueShareRitType.class, str);
    }
}
