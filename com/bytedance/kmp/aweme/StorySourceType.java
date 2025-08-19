package com.bytedance.kmp.aweme;

import X.C2391901IdV;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2391901IdV.class)
/* loaded from: classes49.dex */
public enum StorySourceType {
    STORY_SOURCE_TYPE_NONE(0),
    STORY_SOURCE_TYPE_MUSIC_SHARE(1),
    STORY_SOURCE_TYPE_SELF_VIDEO_SHARE(2),
    STORY_SOURCE_TYPE_OTHER_VIDEO_SHARE(3),
    STORY_SOURCE_TYPE_NEW_CITY_CHECK_IN(4),
    STORY_SOURCE_TYPE_BIRTHDAY_VIDEO(5),
    STORY_SOURCE_TYPE_BACKGROUND_IMAGE(6),
    STORY_SOURCE_TYPE_AVATAR_VIDEO(7),
    STORY_SOURCE_TYPE_SIGNATURE_VIDEO(8),
    STORY_SOURCE_TYPE_NEWCOMER_REGISTRATION(9),
    STORY_SOURCE_TYPE_COMMODITY_SHARE(10);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.StorySourceType.Companion
        public final KSerializer<StorySourceType> serializer() {
            return new KSerializer<StorySourceType>() { // from class: X.1IdV
                public final /* synthetic */ C2391891IdU LIZ = new C2391891IdU();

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

    StorySourceType(int i) {
        this.value = i;
    }
}
