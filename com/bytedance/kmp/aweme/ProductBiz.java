package com.bytedance.kmp.aweme;

import X.C2392721Iep;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2392721Iep.class)
/* loaded from: classes49.dex */
public enum ProductBiz {
    UnknownBiz(0),
    Live(1),
    ShortVideo(2),
    LongVideo(3),
    ShortDrama(4),
    Collection(5);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.ProductBiz.Companion
        public final KSerializer<ProductBiz> serializer() {
            return new KSerializer<ProductBiz>() { // from class: X.1Iep
                public final /* synthetic */ C2392711Ieo LIZ = new C2392711Ieo();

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

    ProductBiz(int i) {
        this.value = i;
    }
}
