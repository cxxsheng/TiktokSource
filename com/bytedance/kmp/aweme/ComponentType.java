package com.bytedance.kmp.aweme;

import X.C1IY5;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Serializable(with = C1IY5.class)
/* loaded from: classes50.dex */
public final class ComponentType {
    public static final /* synthetic */ ComponentType[] $VALUES;
    public static final Companion Companion;
    public static final ComponentType FollowButton;
    public final int value = 1;

    public final int getValue() {
        return this.value;
    }

    public static ComponentType[] values() {
        return (ComponentType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.bytedance.kmp.aweme.ComponentType$Companion] */
    static {
        ComponentType componentType = new ComponentType();
        FollowButton = componentType;
        $VALUES = new ComponentType[]{componentType};
        Companion = new Object() { // from class: com.bytedance.kmp.aweme.ComponentType.Companion
            public final KSerializer<ComponentType> serializer() {
                return new KSerializer<ComponentType>() { // from class: X.1IY5
                    public final /* synthetic */ C1IY9 LIZ = new C1IY9();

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

    public static ComponentType valueOf(String str) {
        return (ComponentType) Enum.valueOf(ComponentType.class, str);
    }
}
