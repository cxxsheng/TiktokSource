package com.bytedance.kmp.aweme;

import X.C1IZP;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C1IZP.class)
/* loaded from: classes49.dex */
public enum EndorsementType {
    EmployeeRelation(1),
    QualificationAuthorization(2),
    MCNAuthorization(3),
    WikiDoc(4),
    HighFollowingTag(5),
    AI(6),
    Qualification(7);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.EndorsementType.Companion
        public final KSerializer<EndorsementType> serializer() {
            return new KSerializer<EndorsementType>() { // from class: X.1IZP
                public final /* synthetic */ C1IZO LIZ = new C1IZO();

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

    EndorsementType(int i) {
        this.value = i;
    }
}
