package com.bytedance.kmp.aweme;

import X.C2394111Ih4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2394111Ih4.class)
/* loaded from: classes49.dex */
public enum MusicTabSelfSwitch {
    OLD_LOGIC(0),
    NEW_LOGIC(1);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.MusicTabSelfSwitch.Companion
        public final KSerializer<MusicTabSelfSwitch> serializer() {
            return new KSerializer<MusicTabSelfSwitch>() { // from class: X.1Ih4
                public final /* synthetic */ C2394071Ih0 LIZ = new C2394071Ih0();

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

    MusicTabSelfSwitch(int i) {
        this.value = i;
    }
}
