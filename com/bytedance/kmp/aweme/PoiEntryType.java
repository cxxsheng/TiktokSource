package com.bytedance.kmp.aweme;

import X.C2392921If9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2392921If9.class)
/* loaded from: classes49.dex */
public enum PoiEntryType {
    ENTRY_TYPE_UNKNOWN(0),
    ENTRY_TYPE_POI_DETAIL(1),
    ENTRY_TYPE_LIFE_MALL(2);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.PoiEntryType.Companion
        public final KSerializer<PoiEntryType> serializer() {
            return new KSerializer<PoiEntryType>() { // from class: X.1If9
                public final /* synthetic */ C2392911If8 LIZ = new C2392911If8();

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

    PoiEntryType(int i) {
        this.value = i;
    }
}
