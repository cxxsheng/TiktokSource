package com.bytedance.kmp.aweme;

import X.C2391641Id5;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2391641Id5.class)
/* loaded from: classes49.dex */
public enum PoiAwemeTagRateBottomBarType {
    UNKNOWN_POI_AWEME_TAG_RATE_BOTTOM_BAR_TYPE(0),
    TEXT_PLUS_ATTITUDES_OPTIONS(1),
    NORMAL_TEXT_PLUS_RATE_LINK(2),
    TEXT_WITH_POI_NAME_PLUS_RATE_LINK(3);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.PoiAwemeTagRateBottomBarType.Companion
        public final KSerializer<PoiAwemeTagRateBottomBarType> serializer() {
            return new KSerializer<PoiAwemeTagRateBottomBarType>() { // from class: X.1Id5
                public final /* synthetic */ C2391631Id4 LIZ = new C2391631Id4();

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

    PoiAwemeTagRateBottomBarType(int i) {
        this.value = i;
    }
}
