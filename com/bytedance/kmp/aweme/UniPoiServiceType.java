package com.bytedance.kmp.aweme;

import X.C2389401IYt;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Serializable(with = C2389401IYt.class)
/* loaded from: classes49.dex */
public enum UniPoiServiceType {
    UniPoiServiceType_ClaimerType(10),
    UniPoiServiceType_BookType(20),
    UniPoiServiceType_QueueType(30),
    UniPoiServiceType_HomeStayType(40),
    UniPoiServiceType_CouponType(50),
    UniPoiServiceType_AppClaimerType(100),
    UniPoiServiceType_PreOrderType(110),
    UniPoiServiceType_GroupOn(120),
    UniPoiServiceType_ScenicTicket(130),
    UniPoiServiceType_CommerceStore(140),
    UniPoiServiceType_ADCard(150),
    UniPoiServiceType_ADSpuCard(BalanceExecutionNormalLow.ID),
    UniPoiServiceType_Reserve(170),
    UniPoiServiceType_ExtCoupon(180),
    UniPoiServiceType_DeliveryService(BuildConfig.VERSION_CODE),
    UniPoiServiceType_PresaleGroupon(CameraPositionSearchWaitTime.DEFAULT);

    public static final Companion Companion = new Object() { // from class: com.bytedance.kmp.aweme.UniPoiServiceType.Companion
        public final KSerializer<UniPoiServiceType> serializer() {
            return new KSerializer<UniPoiServiceType>() { // from class: X.1IYt
                public final /* synthetic */ C2389391IYs LIZ = new C2389391IYs();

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

    UniPoiServiceType(int i) {
        this.value = i;
    }
}
