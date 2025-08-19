package com.bytedance.kmp.aweme;

import X.C2389721IZz;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2389721IZz.class)
/* loaded from: classes49.dex */
public enum SeriesMaterialType {
    SeriesMaterialTypeUnknown(0),
    AuthorMain(101),
    AuthorClip(102),
    PlatformHighlight_SingleEpisode(201),
    PlatformMerge_AllFree(202),
    PlatformMerge_Part(203),
    PlatformHighlight_PartDisorder(204),
    PlatformHighlight_MixCut(205);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.SeriesMaterialType.Companion
        public final KSerializer<SeriesMaterialType> serializer() {
            return new KSerializer<SeriesMaterialType>() { // from class: X.1IZz
                public final /* synthetic */ C2389711IZy LIZ = new C2389711IZy();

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

    SeriesMaterialType(int i) {
        this.value = i;
    }
}
