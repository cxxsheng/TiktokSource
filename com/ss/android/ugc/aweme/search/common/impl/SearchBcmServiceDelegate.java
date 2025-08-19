package com.ss.android.ugc.aweme.search.common.impl;

import O.O;
import X.C788400UpX;
import X.C788410UpY;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.search.ecommerce.api.SearchBcmService;
import com.ss.android.ugc.aweme.settings.SearchBcmParamsSettings;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class SearchBcmServiceDelegate implements SearchBcmService {
    public static volatile SearchBcmServiceDelegate LIZ;

    public static SearchBcmServiceDelegate LIZIZ() {
        if (LIZ == null) {
            synchronized (SearchBcmServiceDelegate.class) {
                if (LIZ == null) {
                    LIZ = new SearchBcmServiceDelegate();
                }
            }
        }
        return LIZ;
    }

    public static SearchBcmService LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(SearchBcmService.class, false);
        if (serviceFromMap != null) {
            return (SearchBcmService) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.SearchBcmService
    public final void appendStandardBcmParams(BcmParams bcmParams, String str) {
        Intrinsics.checkNotNullParameter(bcmParams, "bcmParams");
        if (str == null) {
            return;
        }
        try {
            LIZLLL(bcmParams, str, "search_params");
            appendStandardBcmParams(bcmParams, new JSONObject(str));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.im.sea340", "apsta17bcp", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.SearchBcmService
    public final void LIZ(String tag, JSONObject jSONObject) {
        List<String> listLIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        C788400UpX c788400UpX = C788410UpY.LIZ;
        if (c788400UpX.LIZIZ() != 1 || (listLIZ = c788400UpX.LIZ()) == null) {
            return;
        }
        Iterator<String> it = listLIZ.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(tag, it.next())) {
                new StringBuilder();
                TrackerAttributionWrapper.appLogNewUtilsOnEventV3(O.C(tag, "_btm"), jSONObject, "com.ss.android.ugc.aweme.search.common.impl.SearchBcmServiceDelegate", "com.ss.android.ugc.aweme.search.common.impl.SearchBcmServiceDelegate", "hookAppLog", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJZLorg/json/JSONObject;)V", "0");
                return;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.search.ecommerce.api.SearchBcmService
    public final void appendStandardBcmParams(BcmParams bcmParams, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(bcmParams, "bcmParams");
        if (jSONObject == null || !SearchBcmParamsSettings.LIZJ) {
            return;
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        LIZLLL(bcmParams, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "search_params");
        for (String str : SearchBcmParamsSettings.LIZLLL) {
            Object objOpt = jSONObject.opt(str);
            if (objOpt != null) {
                LIZLLL(bcmParams, objOpt, str);
            }
        }
    }

    public static void LIZLLL(BcmParams bcmParams, Object obj, String str) {
        if (obj instanceof String) {
            bcmParams.put(str, (String) obj);
            return;
        }
        if (obj instanceof Integer) {
            bcmParams.put(str, ((Number) obj).intValue());
            return;
        }
        if (obj instanceof Double) {
            bcmParams.put(str, ((Number) obj).doubleValue());
            return;
        }
        if (obj instanceof Long) {
            bcmParams.put(str, ((Number) obj).longValue());
            return;
        }
        if (obj instanceof Float) {
            bcmParams.put(str, ((Number) obj).floatValue());
        } else {
            if (!(obj instanceof Boolean)) {
                return;
            }
            if (((Boolean) obj).booleanValue()) {
                bcmParams.put(str, 1);
            } else {
                bcmParams.put(str, 0);
            }
        }
    }
}
