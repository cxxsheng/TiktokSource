package com.bytedance.kmp.aweme;

import X.C2390281Iat;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2390281Iat.class)
/* loaded from: classes49.dex */
public enum CommercePermissionStructV2Status {
    UNKNOWN(-1),
    AUDITING(0),
    VALID(1),
    AD_LINK_NEWEST(10),
    AD_LINK_QUIT(11);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.CommercePermissionStructV2Status.Companion
        public final KSerializer<CommercePermissionStructV2Status> serializer() {
            return new KSerializer<CommercePermissionStructV2Status>() { // from class: X.1Iat
                public final /* synthetic */ C2390271Ias LIZ = new C2390271Ias();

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

    CommercePermissionStructV2Status(int i) {
        this.value = i;
    }
}
