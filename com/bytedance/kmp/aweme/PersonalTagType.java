package com.bytedance.kmp.aweme;

import X.C2390561IbL;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2390561IbL.class)
/* loaded from: classes49.dex */
public enum PersonalTagType {
    QualificationAuthorizationTag(0),
    GenderAndAge(1),
    IpLocation(2),
    Location(3),
    School(4),
    Achievement(5),
    RealName(6),
    Job(7),
    CraftsmanRank(8),
    UnknownTag(999);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.PersonalTagType.Companion
        public final KSerializer<PersonalTagType> serializer() {
            return new KSerializer<PersonalTagType>() { // from class: X.1IbL
                public final /* synthetic */ C2390551IbK LIZ = new C2390551IbK();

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

    PersonalTagType(int i) {
        this.value = i;
    }
}
