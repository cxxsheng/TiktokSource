package com.bytedance.kmp.aweme;

import X.C2392281Ie7;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2392281Ie7.class)
/* loaded from: classes49.dex */
public enum PoiDcardActionEnumV2 {
    InsertV2(0),
    RemoveV2(1);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.PoiDcardActionEnumV2.Companion
        public final KSerializer<PoiDcardActionEnumV2> serializer() {
            return new KSerializer<PoiDcardActionEnumV2>() { // from class: X.1Ie7
                public final /* synthetic */ C2392271Ie6 LIZ = new C2392271Ie6();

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

    PoiDcardActionEnumV2(int i) {
        this.value = i;
    }
}
