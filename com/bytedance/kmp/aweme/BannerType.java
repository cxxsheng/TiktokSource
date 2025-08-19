package com.bytedance.kmp.aweme;

import X.C2390461IbB;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Serializable(with = C2390461IbB.class)
/* loaded from: classes49.dex */
public final class BannerType {
    public static final /* synthetic */ BannerType[] $VALUES;
    public static final Companion Companion;
    public static final BannerType DISLIKE;
    public final int value = 1;

    public final int getValue() {
        return this.value;
    }

    public static BannerType[] values() {
        return (BannerType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.bytedance.kmp.aweme.BannerType$Companion] */
    static {
        BannerType bannerType = new BannerType();
        DISLIKE = bannerType;
        $VALUES = new BannerType[]{bannerType};
        Companion = new Object() { // from class: com.bytedance.kmp.aweme.BannerType.Companion
            public final KSerializer<BannerType> serializer() {
                return new KSerializer<BannerType>() { // from class: X.1IbB
                    public final /* synthetic */ C2390451IbA LIZ = new C2390451IbA();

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

    public static BannerType valueOf(String str) {
        return (BannerType) Enum.valueOf(BannerType.class, str);
    }
}
