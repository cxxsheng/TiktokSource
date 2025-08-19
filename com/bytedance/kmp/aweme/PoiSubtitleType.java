package com.bytedance.kmp.aweme;

import X.C2390801Ibj;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2390801Ibj.class)
/* loaded from: classes49.dex */
public enum PoiSubtitleType {
    DEFAULT_SUBTITLE(0),
    DCD(1),
    VOUCHER(2),
    RANK(3),
    CATEGORY(4);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.PoiSubtitleType.Companion
        public final KSerializer<PoiSubtitleType> serializer() {
            return new KSerializer<PoiSubtitleType>() { // from class: X.1Ibj
                public final /* synthetic */ C2390791Ibi LIZ = new C2390791Ibi();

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

    PoiSubtitleType(int i) {
        this.value = i;
    }
}
