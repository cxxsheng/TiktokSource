package com.bytedance.kmp.aweme;

import X.C2393821Igb;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2393821Igb.class)
/* loaded from: classes49.dex */
public enum ClipType {
    VideoClip(1),
    ImageClip(2),
    LivePhotoClip(3),
    DefaultClip(4),
    ClipType_ClipRealLivePhoto(5);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.ClipType.Companion
        public final KSerializer<ClipType> serializer() {
            return new KSerializer<ClipType>() { // from class: X.1Igb
                public final /* synthetic */ C2393811Iga LIZ = new C2393811Iga();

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

    ClipType(int i) {
        this.value = i;
    }
}
