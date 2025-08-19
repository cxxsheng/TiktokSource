package com.bytedance.kmp.aweme;

import X.C2393141IfV;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2393141IfV.class)
/* loaded from: classes49.dex */
public enum PoiInfoStructStyle {
    NORMAL(0),
    RANK(1),
    DISTANCE(2);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.PoiInfoStructStyle.Companion
        public final KSerializer<PoiInfoStructStyle> serializer() {
            return new KSerializer<PoiInfoStructStyle>() { // from class: X.1IfV
                public final /* synthetic */ C2393131IfU LIZ = new C2393131IfU();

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

    PoiInfoStructStyle(int i) {
        this.value = i;
    }
}
