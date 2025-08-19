package com.bytedance.kmp.aweme;

import X.C2393921Igl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Serializable(with = C2393921Igl.class)
/* loaded from: classes49.dex */
public final class PublishTipSceneType {
    public static final /* synthetic */ PublishTipSceneType[] $VALUES;
    public static final Companion Companion;
    public static final PublishTipSceneType IMAGE_CHANLLENGE;
    public final int value = 0;

    public final int getValue() {
        return this.value;
    }

    public static PublishTipSceneType[] values() {
        return (PublishTipSceneType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.bytedance.kmp.aweme.PublishTipSceneType$Companion] */
    static {
        PublishTipSceneType publishTipSceneType = new PublishTipSceneType();
        IMAGE_CHANLLENGE = publishTipSceneType;
        $VALUES = new PublishTipSceneType[]{publishTipSceneType};
        Companion = new Object() { // from class: com.bytedance.kmp.aweme.PublishTipSceneType.Companion
            public final KSerializer<PublishTipSceneType> serializer() {
                return new KSerializer<PublishTipSceneType>() { // from class: X.1Igl
                    public final /* synthetic */ C2393911Igk LIZ = new C2393911Igk();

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

    public static PublishTipSceneType valueOf(String str) {
        return (PublishTipSceneType) Enum.valueOf(PublishTipSceneType.class, str);
    }
}
