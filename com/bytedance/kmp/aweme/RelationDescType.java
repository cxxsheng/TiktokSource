package com.bytedance.kmp.aweme;

import X.C2391021Ic5;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2391021Ic5.class)
/* loaded from: classes49.dex */
public enum RelationDescType {
    FriendRelation(1),
    FollowerRelation(2),
    FollowingRelation(3),
    ContactRelation(4),
    NoneRelation(5);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.RelationDescType.Companion
        public final KSerializer<RelationDescType> serializer() {
            return new KSerializer<RelationDescType>() { // from class: X.1Ic5
                public final /* synthetic */ C2391011Ic4 LIZ = new C2391011Ic4();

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

    RelationDescType(int i) {
        this.value = i;
    }
}
