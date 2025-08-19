package com.bytedance.kmp.aweme;

import X.C2393861Igf;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2393861Igf.class)
/* loaded from: classes49.dex */
public enum FollowStatus {
    NoRelationStatus(0),
    FollowingStatus(1),
    FollowEachOtherStatus(2),
    FollowRequestStatus(4);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.FollowStatus.Companion
        public final KSerializer<FollowStatus> serializer() {
            return new KSerializer<FollowStatus>() { // from class: X.1Igf
                public final /* synthetic */ C2393851Ige LIZ = new C2393851Ige();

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

    FollowStatus(int i) {
        this.value = i;
    }
}
