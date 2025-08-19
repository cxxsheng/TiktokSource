package com.bytedance.kmp.aweme;

import X.C2390901Ibt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2390901Ibt.class)
/* loaded from: classes49.dex */
public enum BonusTypeV2 {
    BonusTypeV2_NewYear21(1),
    BonusTypeV2_SpringFestival21(2);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.BonusTypeV2.Companion
        public final KSerializer<BonusTypeV2> serializer() {
            return new KSerializer<BonusTypeV2>() { // from class: X.1Ibt
                public final /* synthetic */ C2390891Ibs LIZ = new C2390891Ibs();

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

    BonusTypeV2(int i) {
        this.value = i;
    }
}
