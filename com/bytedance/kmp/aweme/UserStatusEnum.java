package com.bytedance.kmp.aweme;

import X.C2390201Ial;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2390201Ial.class)
/* loaded from: classes49.dex */
public enum UserStatusEnum {
    UserStatusUnknown(-1),
    AllPublic(0),
    Private(1),
    FriendSee(2),
    PublicAndDontShare(3),
    PartSee(4),
    CloseFriendSee(5),
    FriendSeeAndDontShare(146),
    FriendSeeAndMutualCFSee(161),
    FriendSeeAndForwardCFSee(162),
    MateSee(163),
    MateSeeAndDontShare(164);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.UserStatusEnum.Companion
        public final KSerializer<UserStatusEnum> serializer() {
            return new KSerializer<UserStatusEnum>() { // from class: X.1Ial
                public final /* synthetic */ C2390191Iak LIZ = new C2390191Iak();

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

    UserStatusEnum(int i) {
        this.value = i;
    }
}
