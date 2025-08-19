package com.bytedance.kmp.aweme;

import X.C2390321Iax;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2390321Iax.class)
/* loaded from: classes49.dex */
public enum HideFollowingFollowerListType {
    NOT_HIDE(0),
    HIDE(1);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.HideFollowingFollowerListType.Companion
        public final KSerializer<HideFollowingFollowerListType> serializer() {
            return new KSerializer<HideFollowingFollowerListType>() { // from class: X.1Iax
                public final /* synthetic */ C2390311Iaw LIZ = new C2390311Iaw();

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

    HideFollowingFollowerListType(int i) {
        this.value = i;
    }
}
