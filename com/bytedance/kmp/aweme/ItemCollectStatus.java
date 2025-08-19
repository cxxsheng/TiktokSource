package com.bytedance.kmp.aweme;

import X.C2392681Iel;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2392681Iel.class)
/* loaded from: classes49.dex */
public enum ItemCollectStatus {
    Uncollected(0),
    Collected(1);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.ItemCollectStatus.Companion
        public final KSerializer<ItemCollectStatus> serializer() {
            return new KSerializer<ItemCollectStatus>() { // from class: X.1Iel
                public final /* synthetic */ C2392671Iek LIZ = new C2392671Iek();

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

    ItemCollectStatus(int i) {
        this.value = i;
    }
}
