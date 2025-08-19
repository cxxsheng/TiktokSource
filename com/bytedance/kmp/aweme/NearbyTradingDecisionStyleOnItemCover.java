package com.bytedance.kmp.aweme;

import X.C1IZV;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C1IZV.class)
/* loaded from: classes49.dex */
public enum NearbyTradingDecisionStyleOnItemCover {
    NEARBY_TRADING_DECISION_MULTIPART_STYLE(0),
    NEARBY_TRADING_DECISION_PURE_TEXT_STYLE(1);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.NearbyTradingDecisionStyleOnItemCover.Companion
        public final KSerializer<NearbyTradingDecisionStyleOnItemCover> serializer() {
            return new KSerializer<NearbyTradingDecisionStyleOnItemCover>() { // from class: X.1IZV
                public final /* synthetic */ C1IZU LIZ = new C1IZU();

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

    NearbyTradingDecisionStyleOnItemCover(int i) {
        this.value = i;
    }
}
