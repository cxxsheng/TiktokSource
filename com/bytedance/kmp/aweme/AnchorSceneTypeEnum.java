package com.bytedance.kmp.aweme;

import X.C2389541IZh;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2389541IZh.class)
/* loaded from: classes49.dex */
public enum AnchorSceneTypeEnum {
    AnchorSceneTypeEnum_FeedvideoAnchor(1),
    AnchorSceneTypeEnum_CommentTopAnchor(2),
    AnchorSceneTypeEnum_PersonalComment(3),
    AnchorSceneTypeEnum_SearchAnchor(4);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.AnchorSceneTypeEnum.Companion
        public final KSerializer<AnchorSceneTypeEnum> serializer() {
            return new KSerializer<AnchorSceneTypeEnum>() { // from class: X.1IZh
                public final /* synthetic */ C2389531IZg LIZ = new C2389531IZg();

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

    AnchorSceneTypeEnum(int i) {
        this.value = i;
    }
}
