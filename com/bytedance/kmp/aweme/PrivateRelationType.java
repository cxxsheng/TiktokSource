package com.bytedance.kmp.aweme;

import X.C2392301Ie9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2392301Ie9.class)
/* loaded from: classes49.dex */
public enum PrivateRelationType {
    PrivateRelationType_NotShow24Story(1),
    PrivateRelationType_NotSee24Story(2),
    PrivateRelationType_ReverseNotShow24Story(3);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.PrivateRelationType.Companion
        public final KSerializer<PrivateRelationType> serializer() {
            return new KSerializer<PrivateRelationType>() { // from class: X.1Ie9
                public final /* synthetic */ C2392291Ie8 LIZ = new C2392291Ie8();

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

    PrivateRelationType(int i) {
        this.value = i;
    }
}
