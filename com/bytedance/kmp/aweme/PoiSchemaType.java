package com.bytedance.kmp.aweme;

import X.C1IZ9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C1IZ9.class)
/* loaded from: classes49.dex */
public enum PoiSchemaType {
    POI_SCHEMA_Default(0),
    POI_SCHEMA_HTTP(1),
    POI_SCHEMA_MICRO_APP(2),
    POI_SCHEMA_AWEME(3),
    POI_SCHEMA_LYNX(4),
    POI_SCHEMA_ANCHOR(5);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.PoiSchemaType.Companion
        public final KSerializer<PoiSchemaType> serializer() {
            return new KSerializer<PoiSchemaType>() { // from class: X.1IZ9
                public final /* synthetic */ C1IZ8 LIZ = new C1IZ8();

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

    PoiSchemaType(int i) {
        this.value = i;
    }
}
