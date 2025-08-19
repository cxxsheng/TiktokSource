package com.bytedance.kmp.aweme;

import X.C2392941IfB;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Serializable(with = C2392941IfB.class)
/* loaded from: classes49.dex */
public final class ProfileRankLabelType {
    public static final /* synthetic */ ProfileRankLabelType[] $VALUES;
    public static final Companion Companion;
    public static final ProfileRankLabelType ProfileRankLabelSelectAuthor;
    public final int value = 2;

    public final int getValue() {
        return this.value;
    }

    public static ProfileRankLabelType[] values() {
        return (ProfileRankLabelType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.bytedance.kmp.aweme.ProfileRankLabelType$Companion] */
    static {
        ProfileRankLabelType profileRankLabelType = new ProfileRankLabelType();
        ProfileRankLabelSelectAuthor = profileRankLabelType;
        $VALUES = new ProfileRankLabelType[]{profileRankLabelType};
        Companion = new Object() { // from class: com.bytedance.kmp.aweme.ProfileRankLabelType.Companion
            public final KSerializer<ProfileRankLabelType> serializer() {
                return new KSerializer<ProfileRankLabelType>() { // from class: X.1IfB
                    public final /* synthetic */ C2392931IfA LIZ = new C2392931IfA();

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

    public static ProfileRankLabelType valueOf(String str) {
        return (ProfileRankLabelType) Enum.valueOf(ProfileRankLabelType.class, str);
    }
}
