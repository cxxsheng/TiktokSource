package com.bytedance.kmp.aweme;

import X.C1IYT;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C1IYT.class)
/* loaded from: classes49.dex */
public enum PunishType {
    NoPublish(0),
    Unpass(1),
    AuthorSee(2),
    Unrecommend(3),
    Inreviewing(4),
    MusicCopyright(5),
    ReviewFriendSee(6),
    TrafficSuppress(8),
    UserJoint(10),
    Edu(12);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.PunishType.Companion
        public final KSerializer<PunishType> serializer() {
            return new KSerializer<PunishType>() { // from class: X.1IYT
                public final /* synthetic */ C1IYS LIZ = new C1IYS();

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

    PunishType(int i) {
        this.value = i;
    }
}
