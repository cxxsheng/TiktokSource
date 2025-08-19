package com.bytedance.kmp.aweme;

import X.C2390861Ibp;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2390861Ibp.class)
/* loaded from: classes49.dex */
public enum VerificationBadgeType {
    BADGE_EMPTY(0),
    BADGE_MTCERT(1),
    BADGE_ORIGINAL_MUSICIAN(2),
    BADGE_EFFECT_CREATOR(3),
    BADGE_CERT_PERSONAL(4),
    BADGE_CERT_ORGANIZATION(5),
    BADGE_CERT_BUSINESS(6);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.VerificationBadgeType.Companion
        public final KSerializer<VerificationBadgeType> serializer() {
            return new KSerializer<VerificationBadgeType>() { // from class: X.1Ibp
                public final /* synthetic */ C2390851Ibo LIZ = new C2390851Ibo();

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

    VerificationBadgeType(int i) {
        this.value = i;
    }
}
