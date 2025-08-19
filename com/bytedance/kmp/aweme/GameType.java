package com.bytedance.kmp.aweme;

import X.C1IZR;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Serializable(with = C1IZR.class)
/* loaded from: classes49.dex */
public final class GameType {
    public static final /* synthetic */ GameType[] $VALUES;
    public static final GameType CATCH_FRUIT;
    public static final Companion Companion;
    public final int value = 1;

    public final int getValue() {
        return this.value;
    }

    public static GameType[] values() {
        return (GameType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.bytedance.kmp.aweme.GameType$Companion] */
    static {
        GameType gameType = new GameType();
        CATCH_FRUIT = gameType;
        $VALUES = new GameType[]{gameType};
        Companion = new Object() { // from class: com.bytedance.kmp.aweme.GameType.Companion
            public final KSerializer<GameType> serializer() {
                return new KSerializer<GameType>() { // from class: X.1IZR
                    public final /* synthetic */ C1IZQ LIZ = new C1IZQ();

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

    public static GameType valueOf(String str) {
        return (GameType) Enum.valueOf(GameType.class, str);
    }
}
