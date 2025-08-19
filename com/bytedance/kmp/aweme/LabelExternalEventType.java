package com.bytedance.kmp.aweme;

import X.C1IYN;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Serializable(with = C1IYN.class)
/* loaded from: classes49.dex */
public final class LabelExternalEventType {
    public static final /* synthetic */ LabelExternalEventType[] $VALUES;
    public static final Companion Companion;
    public static final LabelExternalEventType LEETBlock;
    public final int value = 1;

    public final int getValue() {
        return this.value;
    }

    public static LabelExternalEventType[] values() {
        return (LabelExternalEventType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.bytedance.kmp.aweme.LabelExternalEventType$Companion] */
    static {
        LabelExternalEventType labelExternalEventType = new LabelExternalEventType();
        LEETBlock = labelExternalEventType;
        $VALUES = new LabelExternalEventType[]{labelExternalEventType};
        Companion = new Object() { // from class: com.bytedance.kmp.aweme.LabelExternalEventType.Companion
            public final KSerializer<LabelExternalEventType> serializer() {
                return new KSerializer<LabelExternalEventType>() { // from class: X.1IYN
                    public final /* synthetic */ C1IYM LIZ = new C1IYM();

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

    public static LabelExternalEventType valueOf(String str) {
        return (LabelExternalEventType) Enum.valueOf(LabelExternalEventType.class, str);
    }
}
