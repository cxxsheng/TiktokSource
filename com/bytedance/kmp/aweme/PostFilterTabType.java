package com.bytedance.kmp.aweme;

import X.C2391221IcP;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2391221IcP.class)
/* loaded from: classes49.dex */
public enum PostFilterTabType {
    PostFilterAll(0),
    PostFilterTimeSortImages(1),
    PostFilterTimeSortVideos(2);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.PostFilterTabType.Companion
        public final KSerializer<PostFilterTabType> serializer() {
            return new KSerializer<PostFilterTabType>() { // from class: X.1IcP
                public final /* synthetic */ C2391211IcO LIZ = new C2391211IcO();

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

    PostFilterTabType(int i) {
        this.value = i;
    }
}
