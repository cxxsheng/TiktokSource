package com.bytedance.kmp.aweme;

import X.C2391801IdL;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Serializable(with = C2391801IdL.class)
/* loaded from: classes49.dex */
public final class InspirationDetailScene {
    public static final /* synthetic */ InspirationDetailScene[] $VALUES;
    public static final Companion Companion;
    public static final InspirationDetailScene InspirationDetailSceneLoraPhotoWall;
    public final int value = 1;

    public final int getValue() {
        return this.value;
    }

    public static InspirationDetailScene[] values() {
        return (InspirationDetailScene[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.bytedance.kmp.aweme.InspirationDetailScene$Companion] */
    static {
        InspirationDetailScene inspirationDetailScene = new InspirationDetailScene();
        InspirationDetailSceneLoraPhotoWall = inspirationDetailScene;
        $VALUES = new InspirationDetailScene[]{inspirationDetailScene};
        Companion = new Object() { // from class: com.bytedance.kmp.aweme.InspirationDetailScene.Companion
            public final KSerializer<InspirationDetailScene> serializer() {
                return new KSerializer<InspirationDetailScene>() { // from class: X.1IdL
                    public final /* synthetic */ C2391791IdK LIZ = new C2391791IdK();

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

    public static InspirationDetailScene valueOf(String str) {
        return (InspirationDetailScene) Enum.valueOf(InspirationDetailScene.class, str);
    }
}
