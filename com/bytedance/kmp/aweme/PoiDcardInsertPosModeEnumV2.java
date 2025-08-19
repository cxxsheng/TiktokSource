package com.bytedance.kmp.aweme;

import X.C2392501IeT;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2392501IeT.class)
/* loaded from: classes49.dex */
public enum PoiDcardInsertPosModeEnumV2 {
    AbsoluteV2(0),
    RelativeToCurrentV2(1),
    RelativeToPayloadV2(2),
    RelativeToCardTypeOtherwiseCurrentNextV2(3);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.PoiDcardInsertPosModeEnumV2.Companion
        public final KSerializer<PoiDcardInsertPosModeEnumV2> serializer() {
            return new KSerializer<PoiDcardInsertPosModeEnumV2>() { // from class: X.1IeT
                public final /* synthetic */ C2392491IeS LIZ = new C2392491IeS();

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

    PoiDcardInsertPosModeEnumV2(int i) {
        this.value = i;
    }
}
