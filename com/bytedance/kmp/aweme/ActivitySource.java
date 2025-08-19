package com.bytedance.kmp.aweme;

import X.C2389421IYv;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Serializable(with = C2389421IYv.class)
/* loaded from: classes49.dex */
public final class ActivitySource {
    public static final /* synthetic */ ActivitySource[] $VALUES;
    public static final Companion Companion;
    public static final ActivitySource Namek;
    public final int value = 1;

    public final int getValue() {
        return this.value;
    }

    public static ActivitySource[] values() {
        return (ActivitySource[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.bytedance.kmp.aweme.ActivitySource$Companion] */
    static {
        ActivitySource activitySource = new ActivitySource();
        Namek = activitySource;
        $VALUES = new ActivitySource[]{activitySource};
        Companion = new Object() { // from class: com.bytedance.kmp.aweme.ActivitySource.Companion
            public final KSerializer<ActivitySource> serializer() {
                return new KSerializer<ActivitySource>() { // from class: X.1IYv
                    public final /* synthetic */ C2389411IYu LIZ = new C2389411IYu();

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

    public static ActivitySource valueOf(String str) {
        return (ActivitySource) Enum.valueOf(ActivitySource.class, str);
    }
}
