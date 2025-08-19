package com.bytedance.kmp.aweme;

import X.C1IYR;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.xiaomi.camera.sdk.BuildConfig;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C1IYR.class)
/* loaded from: classes49.dex */
public enum PoiProductType {
    Hotel(1),
    House(2),
    ScenicTicket(90),
    GroupOn(91),
    CommerceEntity(20),
    CommerceVirtual(21),
    PresaleGroupon(30),
    TravelFollowUp(92),
    OneDayTrip(93),
    Waimi(100),
    Presale(94),
    Delivery(101),
    TimesCard(96),
    Ele(102),
    ShowTicket(115),
    CEC(118),
    ELE_PRESALE(119),
    CalenderTicket(113),
    CalenderRoom(114),
    CalenderPackage(116),
    GroupAppointment(120),
    ClueCollector(BuildConfig.VERSION_CODE),
    MarketingAssets(130),
    Aggregate(140),
    SuperSkuMaster(141),
    KtvBook(150),
    PickUp(151),
    StoredCard(BalanceExecutionNormalLow.ID);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.PoiProductType.Companion
        public final KSerializer<PoiProductType> serializer() {
            return new KSerializer<PoiProductType>() { // from class: X.1IYR
                public final /* synthetic */ C1IYQ LIZ = new C1IYQ();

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

    PoiProductType(int i) {
        this.value = i;
    }
}
