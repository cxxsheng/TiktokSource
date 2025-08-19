package com.ss.android.ugc.aweme.commercialize.splash;

import X.AnonymousClass1980;
import X.C18TJ;
import X.C938320aPr;
import X.C951990alu;
import android.app.Application;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.IAwesomeSplashShowUtilsService;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public class AwesomeSplashShowUtilsServiceImpl implements IAwesomeSplashShowUtilsService {
    public static volatile AwesomeSplashShowUtilsServiceImpl LIZ;

    public static AwesomeSplashShowUtilsServiceImpl LIZJ() {
        if (LIZ == null) {
            synchronized (AwesomeSplashShowUtilsServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new AwesomeSplashShowUtilsServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.IAwesomeSplashShowUtilsService
    public final Aweme LIZ(List list) {
        return C951990alu.LIZ("refresh", list);
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.IAwesomeSplashShowUtilsService
    public final boolean LIZIZ(Aweme aweme, List<Aweme> list) throws JSONException {
        String aid;
        String str;
        boolean z = false;
        if (list != null && aweme != null && list.size() != 0) {
            Iterator<Aweme> it = list.iterator();
            while (it.hasNext()) {
                Aweme next = it.next();
                if (next != null && next.isAd()) {
                    C938320aPr.LIZIZ.LIZJ(34, next);
                    if (TextUtils.equals(next.getAid(), aweme.getAid())) {
                        if (aweme.getAid() != null) {
                            aid = aweme.getAid();
                        } else {
                            aid = "";
                        }
                        C18TJ.LJ(10011);
                        Integer numLJIIJ = SplashAdServices.getSplashAdService().getPreloadManager().LJIIJ(aweme);
                        Application application = ApplicationHolder.getApplication();
                        JSONObject jSONObject = new JSONObject();
                        JSONObject jSONObject2 = new JSONObject();
                        try {
                            jSONObject2.put("ad_show_fail_type", "8");
                            if (!TextUtils.isEmpty(null)) {
                                jSONObject2.put("ad_show_fail_type2_reason", (Object) null);
                            }
                            if (SplashAdServices.LJII().isColdStart()) {
                                str = ProfileManager.VERSION;
                            } else {
                                str = "2";
                            }
                            jSONObject2.put("awemelaunch", str);
                            if (numLJIIJ != null) {
                                jSONObject2.put("load_type", numLJIIJ.intValue());
                            }
                            jSONObject.put("ad_extra_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.spl.awe56", "gsfaext1j", "org/json/JSONException", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(e);
                        }
                        AnonymousClass1980.LIZ.getClass();
                        AnonymousClass1980.LJIILL(application, aweme, jSONObject);
                        AnonymousClass1980.onRawAdEvent(application, "show_failed", aweme, jSONObject);
                        SplashAdLogger splashAdLogger = SplashAdLogger.INSERT;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("checkRepeatAweme 有重复数据，删除awemeList里元素 aid ");
                        sb.append(aid);
                        splashAdLogger.i(StringBuilderCache.release(sb));
                        it.remove();
                        z = true;
                    }
                }
            }
        }
        return z;
    }
}
