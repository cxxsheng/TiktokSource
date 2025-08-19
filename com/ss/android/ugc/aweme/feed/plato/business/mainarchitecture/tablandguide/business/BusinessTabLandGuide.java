package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.business;

import X.InterfaceC1026680ciN;
import android.net.Uri;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.live_ad.utils.LiveAdUtilsKt;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class BusinessTabLandGuide {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(440));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(441));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(442));

    public static Keva LIZIZ() {
        Object value = LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    public static String LIZ(Aweme aweme, String schema) {
        String strLIZJ;
        String strLIZ;
        Intrinsics.checkNotNullParameter(schema, "schema");
        InterfaceC1026680ciN interfaceC1026680ciN = (InterfaceC1026680ciN) LIZIZ.getValue();
        if (interfaceC1026680ciN != null && (strLIZ = interfaceC1026680ciN.LIZ()) != null && strLIZ.length() > 0) {
            schema = strLIZ;
        }
        if (aweme != null) {
            strLIZJ = AwemeRawAdExtensions.LIZJ(aweme);
        } else {
            strLIZJ = "";
        }
        Uri uri = Uri.parse(schema);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        String string = LiveAdUtilsKt.LIZIZ(LiveAdUtilsKt.LIZIZ(LiveAdUtilsKt.LIZIZ(uri, BusinessTabLandGuideEventParamsKey.KEY_CHNID.getValue(), "homepage_hot"), BusinessTabLandGuideEventParamsKey.KEY_CID.getValue(), strLIZJ), BusinessTabLandGuideEventParamsKey.KEY_MASK_IS_GUIDE_TAB.getValue(), ProfileManager.VERSION).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static BcmParams LIZJ(String enterFrom, Aweme aweme, Map grassLogParams) {
        String aid;
        String requestId;
        int adType;
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(grassLogParams, "grassLogParams");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        BcmParams bcmParams = new BcmParams();
        String value = BusinessTabLandGuideEventParamsKey.KEY_GROUP_ID.getValue();
        String strLIZJ = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        bcmParams.put(value, aid);
        bcmParams.put(BusinessTabLandGuideEventParamsKey.KEY_CHNID.getValue(), enterFrom);
        String value2 = BusinessTabLandGuideEventParamsKey.KEY_REQUEST_ID.getValue();
        if (aweme != null) {
            requestId = aweme.getRequestId();
        } else {
            requestId = null;
        }
        bcmParams.put(value2, requestId);
        String value3 = BusinessTabLandGuideEventParamsKey.KEY_CID.getValue();
        if (aweme != null) {
            strLIZJ = AwemeRawAdExtensions.LIZJ(aweme);
        }
        bcmParams.put(value3, strLIZJ);
        String value4 = BusinessTabLandGuideEventParamsKey.KEY_AD_TYPE.getValue();
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            adType = awemeRawAdLIZIZ.getAdType();
        } else {
            adType = 0;
        }
        bcmParams.put(value4, adType);
        bcmParams.put(BusinessTabLandGuideEventParamsKey.KEY_IS_FROM_AD.getValue(), CommonAdDataBaseUtils.LJIIIZ(aweme));
        for (Map.Entry entry : grassLogParams.entrySet()) {
            bcmParams.put((String) entry.getKey(), (String) entry.getValue());
        }
        return bcmParams;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x015f  */
    /* JADX WARN: Type inference failed for: r0v68, types: [T, kotlin.Unit] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(android.view.View r18, com.ss.android.ugc.aweme.feed.model.Aweme r19, java.lang.String r20, java.lang.String r21) {
        /*
            Method dump skipped, instructions count: 644
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.business.BusinessTabLandGuide.LIZLLL(android.view.View, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, java.lang.String):void");
    }
}
