package com.bytedance.kmp.aweme;

import X.C2390821Ibl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2390821Ibl.class)
/* loaded from: classes49.dex */
public enum RelatedRecRelationType {
    SINGLE_FOLLOW(1),
    MUTUAL_FOLLOW(2),
    COLLECT_ITEM(3),
    COMMENT_RELATION(4);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.RelatedRecRelationType.Companion
        public final KSerializer<RelatedRecRelationType> serializer() {
            return new KSerializer<RelatedRecRelationType>() { // from class: X.1Ibl
                public final /* synthetic */ C2390811Ibk LIZ = new C2390811Ibk();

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

    RelatedRecRelationType(int i) {
        this.value = i;
    }
}
