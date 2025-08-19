package com.bytedance.kmp.aweme;

import X.C2390001IaR;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Serializable(with = C2390001IaR.class)
/* loaded from: classes49.dex */
public final class AdAwemeSource {
    public static final /* synthetic */ AdAwemeSource[] $VALUES;
    public static final Companion Companion;
    public static final AdAwemeSource USER_POST;
    public final int value = 1;

    public final int getValue() {
        return this.value;
    }

    public static AdAwemeSource[] values() {
        return (AdAwemeSource[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.bytedance.kmp.aweme.AdAwemeSource$Companion] */
    static {
        AdAwemeSource adAwemeSource = new AdAwemeSource();
        USER_POST = adAwemeSource;
        $VALUES = new AdAwemeSource[]{adAwemeSource};
        Companion = new Object() { // from class: com.bytedance.kmp.aweme.AdAwemeSource.Companion
            public final KSerializer<AdAwemeSource> serializer() {
                return new KSerializer<AdAwemeSource>() { // from class: X.1IaR
                    public final /* synthetic */ C2389991IaQ LIZ = new C2389991IaQ();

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

    public static AdAwemeSource valueOf(String str) {
        return (AdAwemeSource) Enum.valueOf(AdAwemeSource.class, str);
    }
}
