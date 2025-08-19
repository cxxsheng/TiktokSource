package com.bytedance.kmp.aweme;

import X.C2390141Iaf;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2390141Iaf.class)
/* loaded from: classes49.dex */
public enum PoiServiceType {
    POI_SERVICE_PREORDER(201),
    POI_SERVICE_BOOK(202),
    POI_SERVICE_QUEUE(203),
    POI_SERVICE_SCENIC_TICKET(9001),
    POI_SERVICE_GROUPON(9101);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.PoiServiceType.Companion
        public final KSerializer<PoiServiceType> serializer() {
            return new KSerializer<PoiServiceType>() { // from class: X.1Iaf
                public final /* synthetic */ C2390131Iae LIZ = new C2390131Iae();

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

    PoiServiceType(int i) {
        this.value = i;
    }
}
