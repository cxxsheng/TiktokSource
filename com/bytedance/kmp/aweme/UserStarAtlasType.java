package com.bytedance.kmp.aweme;

import X.C2389741Ia1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2389741Ia1.class)
/* loaded from: classes49.dex */
public enum UserStarAtlasType {
    STAR_ATLAS_NONE(0),
    STAR_ATLAS_USER(1);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.UserStarAtlasType.Companion
        public final KSerializer<UserStarAtlasType> serializer() {
            return new KSerializer<UserStarAtlasType>() { // from class: X.1Ia1
                public final /* synthetic */ C2389731Ia0 LIZ = new C2389731Ia0();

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
    public final int value;

    public final int getValue() {
        return this.value;
    }

    UserStarAtlasType(int i) {
        this.value = i;
    }
}
