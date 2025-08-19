package com.bytedance.kmp.aweme;

import X.C2389221IYb;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Serializable(with = C2389221IYb.class)
/* loaded from: classes49.dex */
public final class AnchorPanelActionType {
    public static final /* synthetic */ AnchorPanelActionType[] $VALUES;
    public static final Companion Companion;
    public static final AnchorPanelActionType SHOOT;
    public final int value = 1;

    public final int getValue() {
        return this.value;
    }

    public static AnchorPanelActionType[] values() {
        return (AnchorPanelActionType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.bytedance.kmp.aweme.AnchorPanelActionType$Companion] */
    static {
        AnchorPanelActionType anchorPanelActionType = new AnchorPanelActionType();
        SHOOT = anchorPanelActionType;
        $VALUES = new AnchorPanelActionType[]{anchorPanelActionType};
        Companion = new Object() { // from class: com.bytedance.kmp.aweme.AnchorPanelActionType.Companion
            public final KSerializer<AnchorPanelActionType> serializer() {
                return new KSerializer<AnchorPanelActionType>() { // from class: X.1IYb
                    public final /* synthetic */ C2389211IYa LIZ = new C2389211IYa();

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

    public static AnchorPanelActionType valueOf(String str) {
        return (AnchorPanelActionType) Enum.valueOf(AnchorPanelActionType.class, str);
    }
}
