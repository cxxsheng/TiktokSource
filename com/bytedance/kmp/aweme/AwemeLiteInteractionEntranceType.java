package com.bytedance.kmp.aweme;

import X.C1IZL;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C1IZL.class)
/* loaded from: classes49.dex */
public enum AwemeLiteInteractionEntranceType {
    NoEntrance(0),
    NewEntrance(1),
    ReplaceCollection(2),
    BottomButton(3),
    SharingPanel(4);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.AwemeLiteInteractionEntranceType.Companion
        public final KSerializer<AwemeLiteInteractionEntranceType> serializer() {
            return new KSerializer<AwemeLiteInteractionEntranceType>() { // from class: X.1IZL
                public final /* synthetic */ C1IZK LIZ = new C1IZK();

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

    AwemeLiteInteractionEntranceType(int i) {
        this.value = i;
    }
}
