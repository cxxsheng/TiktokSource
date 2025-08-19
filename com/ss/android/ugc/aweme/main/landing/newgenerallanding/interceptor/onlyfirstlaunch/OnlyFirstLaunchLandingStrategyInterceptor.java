package com.ss.android.ugc.aweme.main.landing.newgenerallanding.interceptor.onlyfirstlaunch;

import X.C1BSE;
import X.C1BSH;
import X.C1DEZ;
import X.C2256731DEm;
import X.C2256741DEn;
import X.C2256751DEo;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.util.NumberOperationKt;
import com.ss.android.ugc.aweme.homepage.land.interceptor.BaseGeneralLandingStrategyInterceptor;
import com.ss.android.ugc.aweme.homepage.land.router.IRouteListener;
import com.ss.android.ugc.aweme.main.landing.LandingStrategyType;
import com.ss.android.ugc.aweme.main.landing.SplashAdAvoidType;
import com.ss.android.ugc.aweme.main.landing.boot.IBootLandingService;
import com.ss.android.ugc.aweme.main.landing.newgenerallanding.interceptor.onlyfirstlaunch.LandingFrequencyLocalData;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class OnlyFirstLaunchLandingStrategyInterceptor implements BaseGeneralLandingStrategyInterceptor {
    public static volatile OnlyFirstLaunchLandingStrategyInterceptor LIZLLL;
    public C2256741DEn LIZ;
    public C2256751DEo LIZIZ;
    public final C2256731DEm LIZJ = new IRouteListener() { // from class: X.1DEm
        @Override // com.ss.android.ugc.aweme.homepage.land.router.IRouteListener
        public final void onSuccess(String tabId, IRouteListener.SuccessType type) throws JSONException {
            JSONObject jSONObject;
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            Intrinsics.checkNotNullParameter(type, "type");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSuccess, targetId:");
            sb.append(tabId);
            sb.append(", scene:");
            sb.append(type);
            C1BSE.LIZ("CommonLaunchLandingStrategyInterceptor", StringBuilderCache.release(sb));
            C2256741DEn c2256741DEn = this.a.LIZ;
            if (c2256741DEn != null) {
                String str = LandingFrequencyLocalData.LIZ;
                String uid = c2256741DEn.LIZ;
                String landingId = c2256741DEn.LIZIZ;
                int iLIZ = c2256741DEn.LIZ();
                Intrinsics.checkNotNullParameter(uid, "uid");
                Intrinsics.checkNotNullParameter(landingId, "landingId");
                try {
                    jSONObject = new JSONObject(((Keva) LandingFrequencyLocalData.LIZIZ.getValue()).getString(landingId + '_' + uid, ""));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mai.lan2.new21.int2.onl3.lan16", "ucou10", "java/lang/Exception", ProfileManager.VERSION);
                    jSONObject = new JSONObject();
                }
                int iOptInt = 0;
                if (jSONObject.optInt("landing_period", -1) == iLIZ) {
                    iOptInt = jSONObject.optInt("landing_counts", 0);
                }
                jSONObject.put("landing_period", iLIZ);
                int i = iOptInt + 1;
                jSONObject.put("landing_counts", i);
                String TAG = LandingFrequencyLocalData.LIZ;
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                String msg = "updateCount() landingId:" + landingId + ", period:" + iLIZ + ", currentCount:" + i;
                Intrinsics.checkNotNullParameter(msg, "msg");
                C1BSH.LIZIZ.LIZLLL(TAG, msg);
                ((Keva) LandingFrequencyLocalData.LIZIZ.getValue()).storeString(landingId + '_' + uid, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            }
        }

        @Override // com.ss.android.ugc.aweme.homepage.land.router.IRouteListener
        public final void Lx(Bundle bundle, String str, String str2) {
            C1013620cNJ.LIZ(str, str2, bundle);
        }

        @Override // com.ss.android.ugc.aweme.homepage.land.router.IRouteListener
        public final void onFailed(String tabId, String url, IRouteListener.FailType type) {
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(type, "type");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onFailed, targetId:");
            sb.append(tabId);
            sb.append(", scene:");
            sb.append(type);
            C1BSE.LIZ("CommonLaunchLandingStrategyInterceptor", StringBuilderCache.release(sb));
        }
    };

    public static OnlyFirstLaunchLandingStrategyInterceptor LJ() {
        if (LIZLLL == null) {
            synchronized (OnlyFirstLaunchLandingStrategyInterceptor.class) {
                if (LIZLLL == null) {
                    LIZLLL = new OnlyFirstLaunchLandingStrategyInterceptor();
                }
            }
        }
        return LIZLLL;
    }

    @Override // X.C1BSF
    public final SplashAdAvoidType LIZIZ() {
        return SplashAdAvoidType.ShowSplashAd;
    }

    @Override // com.ss.android.ugc.aweme.homepage.land.interceptor.BaseGeneralLandingStrategyInterceptor
    public final IRouteListener LIZJ() {
        return this.LIZJ;
    }

    @Override // X.C1BSI
    public final LandingStrategyType LJII() {
        return LandingStrategyType.OnlyFirstLaunchLandingStrategyInterceptor;
    }

    @Override // X.C1BSF
    public final void onClear() {
        C1BSE.LIZ("CommonLaunchLandingStrategyInterceptor", "onClear");
        this.LIZ = null;
        this.LIZIZ = null;
    }

    @Override // X.C1BSF
    public final void LIZLLL(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // X.C1BSI
    public final String LIZ(IBootLandingService landingService, C1DEZ c1dez) {
        String strLJFF;
        boolean z;
        Integer num;
        Integer num2;
        Integer num3;
        Map<String, Object> mapLIZJ;
        JSONObject jSONObject;
        int iOptInt;
        boolean z2;
        Map<String, Object> mapLIZJ2;
        Object obj;
        Map<String, Object> mapLIZJ3;
        Object obj2;
        Map<String, Object> mapLIZJ4;
        Object obj3;
        Intrinsics.checkNotNullParameter(landingService, "landingService");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handle, tabId: ");
        if (c1dez != null) {
            strLJFF = c1dez.LJFF();
        } else {
            strLJFF = null;
        }
        sb.append(strLJFF);
        sb.append(", strategy: ");
        sb.append(c1dez);
        C1BSE.LIZ("CommonLaunchLandingStrategyInterceptor", StringBuilderCache.release(sb));
        String curUserId = AccountProxyService.userService().getCurUserId();
        boolean z3 = false;
        if (curUserId != null && curUserId.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            C1BSE.LIZ("CommonLaunchLandingStrategyInterceptor", "handle uid is null or empty");
        }
        if (c1dez != null && (mapLIZJ4 = c1dez.LIZJ()) != null && (obj3 = mapLIZJ4.get("period")) != null) {
            num = NumberOperationKt.toInt(obj3);
        } else {
            num = null;
        }
        if (c1dez != null && (mapLIZJ3 = c1dez.LIZJ()) != null && (obj2 = mapLIZJ3.get("offset")) != null) {
            num2 = NumberOperationKt.toInt(obj2);
        } else {
            num2 = null;
        }
        if (c1dez != null && (mapLIZJ2 = c1dez.LIZJ()) != null && (obj = mapLIZJ2.get("limit_counts")) != null) {
            num3 = NumberOperationKt.toInt(obj);
        } else {
            num3 = null;
        }
        if (num != null && num2 != null && num3 != null) {
            this.LIZIZ = new C2256751DEo(num.intValue(), num2.intValue(), num3.intValue());
            Intrinsics.checkNotNull(curUserId);
            String type = LandingStrategyType.OnlyFirstLaunchLandingStrategyInterceptor.getType();
            C2256751DEo c2256751DEo = this.LIZIZ;
            Intrinsics.checkNotNull(c2256751DEo);
            C2256741DEn c2256741DEn = new C2256741DEn(curUserId, type, c2256751DEo);
            this.LIZ = c2256741DEn;
            String str = LandingFrequencyLocalData.LIZ;
            String uid = c2256741DEn.LIZ;
            String landingId = c2256741DEn.LIZIZ;
            int iLIZ = c2256741DEn.LIZ();
            Intrinsics.checkNotNullParameter(uid, "uid");
            Intrinsics.checkNotNullParameter(landingId, "landingId");
            try {
                jSONObject = new JSONObject(((Keva) LandingFrequencyLocalData.LIZIZ.getValue()).getString(landingId + '_' + uid, ""));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mai.lan2.new21.int2.onl3.lan16", "gcucou10", "java/lang/Exception", ProfileManager.VERSION);
                jSONObject = new JSONObject();
            }
            if (jSONObject.optInt("landing_period", -1) == iLIZ) {
                iOptInt = jSONObject.optInt("landing_counts", 0);
            } else {
                iOptInt = 0;
            }
            String TAG = LandingFrequencyLocalData.LIZ;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            String msg = "getCount() landingId:" + landingId + ", period:" + iLIZ + ", historyCount:" + iOptInt;
            Intrinsics.checkNotNullParameter(msg, "msg");
            C1BSH.LIZIZ.LIZLLL(TAG, msg);
            if (iOptInt >= c2256741DEn.LIZJ.LIZ()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                z3 = true;
            }
            if (z3) {
                C1BSE.LIZ("CommonLaunchLandingStrategyInterceptor", "handle, hasReachLandingLimits return");
                return null;
            }
            return c1dez.LJFF();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("handle, invalid strategyConfig: ");
        if (c1dez != null) {
            mapLIZJ = c1dez.LIZJ();
        } else {
            mapLIZJ = null;
        }
        sb2.append(mapLIZJ);
        sb2.append(", period: ");
        sb2.append(num);
        sb2.append(", offset: ");
        sb2.append(num2);
        sb2.append(", limitCounts: ");
        sb2.append(num3);
        C1BSE.LIZ("CommonLaunchLandingStrategyInterceptor", StringBuilderCache.release(sb2));
        return null;
    }
}
