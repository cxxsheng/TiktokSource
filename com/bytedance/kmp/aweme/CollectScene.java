package com.bytedance.kmp.aweme;

import X.C1IYH;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Serializable(with = C1IYH.class)
/* loaded from: classes49.dex */
public final class CollectScene {
    public static final /* synthetic */ CollectScene[] $VALUES;
    public static final CollectScene COLLECT_TAB;
    public static final Companion Companion;
    public final int value = 1;

    public final int getValue() {
        return this.value;
    }

    public static CollectScene[] values() {
        return (CollectScene[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.bytedance.kmp.aweme.CollectScene$Companion] */
    static {
        CollectScene collectScene = new CollectScene();
        COLLECT_TAB = collectScene;
        $VALUES = new CollectScene[]{collectScene};
        Companion = new Object() { // from class: com.bytedance.kmp.aweme.CollectScene.Companion
            public final KSerializer<CollectScene> serializer() {
                return new KSerializer<CollectScene>() { // from class: X.1IYH
                    public final /* synthetic */ C1IYG LIZ = new C1IYG();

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

    public static CollectScene valueOf(String str) {
        return (CollectScene) Enum.valueOf(CollectScene.class, str);
    }
}
