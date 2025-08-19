package com.bytedance.kmp.aweme;

import X.C2390181Iaj;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2390181Iaj.class)
/* loaded from: classes49.dex */
public enum ShowInfoBarType {
    NONE(0),
    VPA(1),
    VPA_RELATED(2);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.ShowInfoBarType.Companion
        public final KSerializer<ShowInfoBarType> serializer() {
            return new KSerializer<ShowInfoBarType>() { // from class: X.1Iaj
                public final /* synthetic */ C2390171Iai LIZ = new C2390171Iai();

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

    ShowInfoBarType(int i) {
        this.value = i;
    }
}
