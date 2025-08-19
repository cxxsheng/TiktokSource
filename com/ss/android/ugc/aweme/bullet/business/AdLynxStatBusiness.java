package com.ss.android.ugc.aweme.bullet.business;

import X.C19818112Zc;
import android.app.Activity;
import android.os.Bundle;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.IntegerParam;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import com.ss.android.ugc.aweme.ad.hybrid.api.ILandPageLogService;
import com.ss.android.ugc.aweme.ad.model.AdExtraParamsBundle;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.LandPageLogServiceImpl;
import com.ss.android.ugc.aweme.zhima.BulletBusinessService;
import com.ss.android.ugc.aweme.zhima.IBulletBusiness;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class AdLynxStatBusiness extends BulletBusinessService.Business {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public boolean LIZIZ;
    public boolean LIZJ;
    public long LIZLLL;
    public final List<String> LJ;
    public boolean LJFF;
    public long LJI;
    public final Lazy LJII;

    public final AdExtraParamsBundle LJIIIZ() {
        return this.LIZ.getExtraParams();
    }

    public final Bundle LJIIJ() {
        String strLJI;
        String strLJFF;
        StringParam stringParamLIZLLL;
        String string;
        Bundle bundle = new Bundle();
        AdExtraParamsBundle extraParams = this.LIZ.getExtraParams();
        String strLIZJ = "";
        if (extraParams == null) {
            strLJI = "";
        } else {
            strLJI = extraParams.LJI();
        }
        bundle.putString("bundle_download_app_log_extra", strLJI);
        AdExtraParamsBundle extraParams2 = this.LIZ.getExtraParams();
        if (extraParams2 != null) {
            strLIZJ = extraParams2.LIZJ();
        }
        bundle.putString("aweme_id", strLIZJ);
        AdExtraParamsBundle extraParams3 = this.LIZ.getExtraParams();
        String str = "0";
        if (extraParams3 == null) {
            strLJFF = "0";
        } else {
            strLJFF = extraParams3.LJFF();
        }
        bundle.putString("aweme_group_id", strLJFF);
        AdExtraParamsBundle extraParams4 = this.LIZ.getExtraParams();
        if (extraParams4 != null && (stringParamLIZLLL = extraParams4.LIZLLL()) != null && (string = stringParamLIZLLL.toString()) != null) {
            str = string;
        }
        bundle.putString("aweme_creative_id", str);
        return bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdLynxStatBusiness(IBulletBusiness bulletBusiness) {
        super(bulletBusiness);
        Intrinsics.checkNotNullParameter(bulletBusiness, "bulletBusiness");
        this.LIZLLL = -1L;
        this.LJ = new ArrayList();
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(bulletBusiness, 299));
    }

    public final void LJIILJJIL(boolean z) {
        BooleanParam booleanParamLJIIIIZZ;
        Activity activity;
        AdExtraParamsBundle adExtraParamsBundleLJIIIZ = LJIIIZ();
        if (adExtraParamsBundleLJIIIZ == null || (booleanParamLJIIIIZZ = adExtraParamsBundleLJIIIZ.LJIIIIZZ()) == null || !Intrinsics.areEqual(booleanParamLJIIIIZZ.getValue(), Boolean.TRUE) || (activity = this.LIZ.getActivity()) == null) {
            return;
        }
        if (!this.LJFF) {
            LJIILIIL("stay_page");
        }
        if (z || activity.isFinishing()) {
            if (!this.LIZIZ) {
                LJIIL("load_cancel", "user cancel");
                LJIILIIL(TrackLoadSettingsAtom.TYPE);
            } else {
                if (!this.LIZJ) {
                    return;
                }
                LJIIJJI("load_fail", this.LJ.toString());
            }
        }
    }

    public final void LJIILIIL(String str) {
        String value;
        StringParam stringParamLJII;
        AdExtraParamsBundle extraParams = this.LIZ.getExtraParams();
        if (extraParams == null) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("render_type", "lynx");
        if (Intrinsics.areEqual("load_finish", str)) {
            linkedHashMap.put("duration", Long.valueOf(this.LIZLLL));
        } else if (Intrinsics.areEqual("stay_page", str)) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.LJI;
            this.LJI = 0L;
            if (jCurrentTimeMillis <= 0) {
                return;
            }
            linkedHashMap.put("stay_time", Long.valueOf(jCurrentTimeMillis));
            this.LJFF = true;
        }
        AdExtraParamsBundle adExtraParamsBundleLJIIIZ = LJIIIZ();
        if (adExtraParamsBundleLJIIIZ == null || (stringParamLJII = adExtraParamsBundleLJIIIZ.LJII()) == null || (value = stringParamLJII.getValue()) == null) {
            value = "";
        }
        linkedHashMap.put("channel_name", value);
        C19818112Zc c19818112ZcLIZ = AdLogService.LJI().LIZ("ad_wap_stat", str, extraParams.LIZIZ(), extraParams.LJI(), extraParams.LJFF(), null);
        c19818112ZcLIZ.LIZ(linkedHashMap);
        c19818112ZcLIZ.LJIIIZ();
    }

    public final void LJIIJJI(String str, String str2) {
        String value;
        StringParam stringParamLJII;
        AdExtraParamsBundle extraParams = this.LIZ.getExtraParams();
        if (extraParams == null) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        AdExtraParamsBundle adExtraParamsBundleLJIIIZ = LJIIIZ();
        if (adExtraParamsBundleLJIIIZ == null || (stringParamLJII = adExtraParamsBundleLJIIIZ.LJII()) == null || (value = stringParamLJII.getValue()) == null) {
            value = "";
        }
        linkedHashMap.put("channel_name", value);
        linkedHashMap.put("status", str);
        if (str2 == null) {
            str2 = "";
        }
        linkedHashMap.put("message", str2);
        C19818112Zc c19818112ZcLIZ = AdLogService.LJI().LIZ("lynx_landing_page", "fallback", extraParams.LIZIZ(), extraParams.LJI(), extraParams.LJFF(), null);
        c19818112ZcLIZ.LIZ(linkedHashMap);
        c19818112ZcLIZ.LJIIIZ();
    }

    public final void LJIIL(String eventName, String str) {
        BooleanParam booleanParamLJIIIIZZ;
        String str2;
        String value;
        StringParam stringParamLJII;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        AdExtraParamsBundle extraParams = this.LIZ.getExtraParams();
        if (extraParams != null && (booleanParamLJIIIIZZ = extraParams.LJIIIIZZ()) != null && Intrinsics.areEqual(booleanParamLJIIIIZZ.getValue(), Boolean.TRUE)) {
            Bundle bundleLJIIJ = LJIIJ();
            ILandPageLogService iLandPageLogServiceLJ = LandPageLogServiceImpl.LJ();
            if (iLandPageLogServiceLJ != null && (str2 = (String) this.LJII.getValue()) != null) {
                HashMap map = new HashMap();
                map.put("container", "bullet");
                AdExtraParamsBundle adExtraParamsBundleLJIIIZ = LJIIIZ();
                if (adExtraParamsBundleLJIIIZ == null || (stringParamLJII = adExtraParamsBundleLJIIIZ.LJII()) == null || (value = stringParamLJII.getValue()) == null) {
                    value = "";
                }
                map.put("channel_name", value);
                map.put("event_name", eventName);
                if (str == null) {
                    str = "";
                }
                map.put("message", str);
                AdExtraParamsBundle adExtraParamsBundleLJIIIZ2 = LJIIIZ();
                IntegerParam integerParam = null;
                if (adExtraParamsBundleLJIIIZ2 != null) {
                    IntegerParam integerParam2 = adExtraParamsBundleLJIIIZ2.LJIIL;
                    if (integerParam2 != null) {
                        integerParam = integerParam2;
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("appAdFrom");
                    }
                }
                map.put("enter_from", String.valueOf(integerParam));
                iLandPageLogServiceLJ.LIZLLL(bundleLJIIJ, str2, map);
            }
        }
    }
}
