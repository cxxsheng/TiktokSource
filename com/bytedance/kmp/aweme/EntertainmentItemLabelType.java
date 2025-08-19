package com.bytedance.kmp.aweme;

import X.C2390921Ibv;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2390921Ibv.class)
/* loaded from: classes49.dex */
public enum EntertainmentItemLabelType {
    EntertainmentItemLabelTypeUnknown(0),
    AdChargeNotUnlocked(1),
    AdChargeUnlocked(2),
    SeriesVIPNotPaid(3),
    SeriesVIPPaid(4),
    SeriesVIPCoverLabel(5),
    PreAccessVideoLabelNotUnlocked(6),
    PreAccessVideoLabelUnlocked(7),
    PreAccessCoverLabelNotUnlocked(8),
    PreAccessCoverLabelUnlocked(9),
    EntertainmentItemLabelType_WatchForFreeVideoLabel(10),
    EntertainmentItemLabelType_WatchForFreeCoverLabel(11),
    EntertainmentItemLabelType_IAPUnPaidVideoLabel(12),
    EntertainmentItemLabelType_IAPUnPaidCoverLabel(13),
    EntertainmentItemLabelType_IAPPaidVideoLabel(14),
    EntertainmentItemLabelType_IAPPaidCoverLabel(15);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.EntertainmentItemLabelType.Companion
        public final KSerializer<EntertainmentItemLabelType> serializer() {
            return new KSerializer<EntertainmentItemLabelType>() { // from class: X.1Ibv
                public final /* synthetic */ C2390911Ibu LIZ = new C2390911Ibu();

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

    EntertainmentItemLabelType(int i) {
        this.value = i;
    }
}
