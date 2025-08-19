package com.bytedance.kmp.aweme;

import X.C1IYX;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C1IYX.class)
/* loaded from: classes49.dex */
public enum TrendsMaterialSource {
    TrendsMaterialSourceHot(1),
    TrendsMaterialSourceOperation(2),
    TrendsMaterialSourceVideo(3);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.TrendsMaterialSource.Companion
        public final KSerializer<TrendsMaterialSource> serializer() {
            return new KSerializer<TrendsMaterialSource>() { // from class: X.1IYX
                public final /* synthetic */ C1IYW LIZ = new C1IYW();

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

    TrendsMaterialSource(int i) {
        this.value = i;
    }
}
