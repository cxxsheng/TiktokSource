package com.bytedance.kmp.aweme;

import X.C2393521Ig7;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Serializable(with = C2393521Ig7.class)
/* loaded from: classes49.dex */
public final class LabelAnimationType {
    public static final /* synthetic */ LabelAnimationType[] $VALUES;
    public static final Companion Companion;
    public static final LabelAnimationType VerticalRebroadcast;
    public final int value = 0;

    public final int getValue() {
        return this.value;
    }

    public static LabelAnimationType[] values() {
        return (LabelAnimationType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.bytedance.kmp.aweme.LabelAnimationType$Companion] */
    static {
        LabelAnimationType labelAnimationType = new LabelAnimationType();
        VerticalRebroadcast = labelAnimationType;
        $VALUES = new LabelAnimationType[]{labelAnimationType};
        Companion = new Object() { // from class: com.bytedance.kmp.aweme.LabelAnimationType.Companion
            public final KSerializer<LabelAnimationType> serializer() {
                return new KSerializer<LabelAnimationType>() { // from class: X.1Ig7
                    public final /* synthetic */ C2393511Ig6 LIZ = new C2393511Ig6();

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

    public static LabelAnimationType valueOf(String str) {
        return (LabelAnimationType) Enum.valueOf(LabelAnimationType.class, str);
    }
}
