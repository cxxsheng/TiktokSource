package com.ss.android.ugc.aweme.commercialize.service;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class AdViewTagService implements IAdViewTagService {
    public static volatile AdViewTagService LIZIZ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(722));

    public static AdViewTagService LIZLLL() {
        if (LIZIZ == null) {
            synchronized (AdViewTagService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new AdViewTagService();
                }
            }
        }
        return LIZIZ;
    }

    public static IAdViewTagService LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdViewTagService.class, false);
        if (serviceFromMap != null) {
            return (IAdViewTagService) serviceFromMap;
        }
        return LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdViewTagService
    public final void LIZ(View view, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (((Boolean) this.LIZ.getValue()).booleanValue() || jSONObject == null) {
            return;
        }
        try {
            if (!jSONObject.has("refer")) {
                jSONObject.put("refer", "");
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.se.adv8", "seadvtag", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        view.setTag(R.id._7__res_0x7f0a05b0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdViewTagService
    public final void LIZIZ(View view, Aweme aweme, String name, String str) {
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(view, "view");
        if (!((Boolean) this.LIZ.getValue()).booleanValue() && aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("e2e_test", name);
                jSONObject.put("value", awemeRawAdLIZIZ.getCreativeIdStr());
                jSONObject.put("ad_id", awemeRawAdLIZIZ.getAdId());
                jSONObject.put("req_id", aweme.getRequestId());
                jSONObject.put("is_hard_ad", awemeRawAdLIZIZ.isHardAd());
                jSONObject.put("rit", awemeRawAdLIZIZ.getRit());
                if (str == null) {
                    str = "";
                }
                jSONObject.put("refer", str);
                Result.m1866constructorimpl(jSONObject.put("tag", "draw_ad"));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.se.adv8", "seadvtag", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            view.setTag(R.id._7__res_0x7f0a05b0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
    }
}
