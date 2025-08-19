package com.bytedance.kmp.aweme;

import X.C2389901IaH;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2389901IaH.class)
/* loaded from: classes49.dex */
public enum OfflineInfoType {
    WEBSITE(1),
    DOWNLOAD_LINK(2),
    PHONE(3),
    ADDRESS(4),
    MICRO_APP(5),
    MICRO_GAME(6),
    OPEN_URL(7),
    POI_BOOKING(8),
    LOCATION(9),
    OPEN_TIME(10),
    QUALIFICATION(11),
    STAFF(12),
    E_QUALIFICATION(13),
    EMPLOYEE_CERT(101),
    ENTERPRISE_NAME_CARD(102),
    REAL_NAME(9900),
    JOB(9901),
    IP_LOCATION(9999);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.OfflineInfoType.Companion
        public final KSerializer<OfflineInfoType> serializer() {
            return new KSerializer<OfflineInfoType>() { // from class: X.1IaH
                public final /* synthetic */ C2389891IaG LIZ = new C2389891IaG();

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

    OfflineInfoType(int i) {
        this.value = i;
    }
}
