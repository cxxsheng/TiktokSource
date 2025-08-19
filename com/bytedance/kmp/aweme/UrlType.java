package com.bytedance.kmp.aweme;

import X.C1IZF;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C1IZF.class)
/* loaded from: classes49.dex */
public enum UrlType {
    JUMP_DETAIL(1),
    JUMP_ORDER(2),
    JUMP_POI_PRODUCT(3),
    JUMP_PRODUCTS_DETAIL(100);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.UrlType.Companion
        public final KSerializer<UrlType> serializer() {
            return new KSerializer<UrlType>() { // from class: X.1IZF
                public final /* synthetic */ C1IZE LIZ = new C1IZE();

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

    UrlType(int i) {
        this.value = i;
    }
}
