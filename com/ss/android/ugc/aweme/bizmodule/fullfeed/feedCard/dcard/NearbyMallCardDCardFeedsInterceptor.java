package com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.dcard;

import X.C09E0;
import X.C1007460cDN;
import X.C781810Ueu;
import X.InterfaceC1659530tB6;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.basic.experiment.setting.Config;
import com.ss.android.ugc.aweme.bizmodule.serviceimpl.NearbyServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbySyncData;
import com.ss.android.ugc.aweme.feed.model.poi.PoiMallCardStruct;
import com.ss.android.ugc.aweme.feed.struct.LifeMallMessageStruct;
import com.ss.android.ugc.aweme.feed.struct.LifeNoticeStruct;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.ugc.aweme.PoiDcardStruct;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyMallCardDCardFeedsInterceptor extends C1007460cDN {
    public static NearbyMallCardDCardFeedsInterceptor LIZIZ() {
        return new NearbyMallCardDCardFeedsInterceptor();
    }

    @Override // X.C1007460cDN, com.ss.android.ugc.aweme.poi.service.IPoiDCardFeedsInterceptor
    public final boolean LIZ(int i, Aweme dcardAweme, InterfaceC1659530tB6 interfaceC1659530tB6, String eventType) {
        String str;
        String str2;
        String mainPoiId;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(dcardAweme, "dcardAweme");
        if (Intrinsics.areEqual(eventType, "homepage_hot")) {
            PoiDcardStruct poiDcardStruct = dcardAweme.poiDcardStruct;
            String str3 = null;
            if (poiDcardStruct != null) {
                str = poiDcardStruct.scene;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, "PoiMallCard_dc")) {
                try {
                    Gson gsonLIZ = C09E0.LIZ();
                    PoiDcardStruct poiDcardStruct2 = dcardAweme.poiDcardStruct;
                    if (poiDcardStruct2 != null) {
                        str2 = poiDcardStruct2.commonBizData;
                    } else {
                        str2 = null;
                    }
                    PoiMallCardStruct poiMallCardStruct = (PoiMallCardStruct) gsonLIZ.fromJson(str2, PoiMallCardStruct.class);
                    dcardAweme.setPoiMallCardStruct(poiMallCardStruct);
                    if (poiMallCardStruct != null) {
                        mainPoiId = poiMallCardStruct.getMainPoiId();
                    } else {
                        mainPoiId = null;
                    }
                    Config config = C781810Ueu.LIZ;
                    String jSONString = FormatExtensionKtKt.toJSONString(new LifeMallMessageStruct(mainPoiId, 1, (System.currentTimeMillis() / 1000) + C781810Ueu.LIZ.getExpirationTime(), null, dcardAweme));
                    PoiDcardStruct poiDcardStruct3 = dcardAweme.poiDcardStruct;
                    if (poiDcardStruct3 != null) {
                        str3 = poiDcardStruct3.dcardId;
                    }
                    LifeNoticeStruct lifeNoticeStruct = new LifeNoticeStruct(1, jSONString, str3, System.currentTimeMillis(), 3, null, null, null, null, null, null, null);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    NearbySyncData nearbySyncData = new NearbySyncData(0L, jCurrentTimeMillis, jCurrentTimeMillis, jCurrentTimeMillis);
                    nearbySyncData.setLinkType("hot_feed");
                    if (interfaceC1659530tB6 instanceof InterfaceC1659530tB6) {
                        interfaceC1659530tB6.feedDataContext().LJIIJ(dcardAweme.getAid(), "none");
                    }
                    lifeNoticeStruct.setNearbyGeneralBubbleSource("alien_card");
                    NearbyServiceImpl.LIZIZ().LJLJJI(lifeNoticeStruct, nearbySyncData);
                    return true;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.fu.fee3.dc.nea163", "intdcarprfee2d", "java/lang/Throwable", ProfileManager.VERSION);
                    CrashlyticsWrapper.log(4, "NearbyMallCardDCardFeedsInterceptor", "failed to parse json.");
                    return false;
                }
            }
            return false;
        }
        return false;
    }
}
