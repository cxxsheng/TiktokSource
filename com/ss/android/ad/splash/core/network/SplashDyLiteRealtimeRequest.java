package com.ss.android.ad.splash.core.network;

import X.C1544500qBZ;
import X.C18W1;
import X.C18W6;
import X.C18WP;
import X.C18WS;
import X.C18WZ;
import X.C18XO;
import X.C18XQ;
import X.C18YD;
import X.C21331618Tf;
import Y.ACallableS27S1100000_44;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.depend.IMonitorDepend;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.splash.core.event.SplashMonitorEventManager;
import com.ss.android.ad.splash.utils.SplashAdLogger;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.AFLambdaS403S0000000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class SplashDyLiteRealtimeRequest extends AbsSplashRequest {
    public boolean LJFF;
    public final Function1<JSONObject, Unit> LJI = AFLambdaS403S0000000_44.get$arr$(24);
    public final Function0<Unit> LJII = AFLambdaS342S0000000_44.get$arr$(94);

    @Override // com.ss.android.ad.splash.core.network.AbsSplashRequest
    public final boolean LIZIZ() {
        if (C18WS.LIZJ().LIZ() == 4) {
            this.LJFF = true;
        } else {
            this.LJFF = false;
            C18WP c18wpLIZ = C18WP.LIZ();
            if (c18wpLIZ.LIZIZ == 0) {
                c18wpLIZ.LIZIZ = 1;
            }
        }
        C18WP.LIZ().getClass();
        if (this.LJFF) {
            return true;
        }
        SplashAdLogger.REQUEST.d("实时请求", "受到品牌或竞价频控限制");
        return false;
    }

    @Override // com.ss.android.ad.splash.core.network.AbsSplashRequest
    public final void LJ(String adStatus) {
        Intrinsics.checkNotNullParameter(adStatus, "adStatus");
        SplashAdLogger splashAdLogger = SplashAdLogger.REQUEST;
        splashAdLogger.d("SplashDyLiteRealtimeRequest", "preload begins...");
        this.LIZIZ = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            Future futureSubmit = C18WZ.LIZIZ.submit(new ACallableS27S1100000_44(this, adStatus, 5));
            Intrinsics.checkNotNullExpressionValue(futureSubmit, "getNetWorkExecutor().sub…dUrl(), params)\n        }");
            boolean zLIZJ = LIZJ((C18W6) futureSubmit.get(30L, TimeUnit.SECONDS), jCurrentTimeMillis, this.LJI, this.LJII);
            if (zLIZJ && Intrinsics.areEqual("2329", C18WZ.LIZ().LIZIZ())) {
                List<C18YD> list = C18W1.LIZIZ().LJIILIIL;
                C18XQ.LJI().getClass();
                C18XQ.LJIIIIZZ(list);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("实时请求，结果 ：");
            sb.append(zLIZJ);
            splashAdLogger.d("SplashDyLiteRealtimeRequest", StringBuilderCache.release(sb));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.n.SplashDyLiteRealtimeRequest", "realRequestSplash", "java/lang/Exception", ProfileManager.VERSION);
            Lazy<SplashMonitorEventManager> lazy = SplashMonitorEventManager.LJ;
            SplashMonitorEventManager splashMonitorEventManagerLIZ = C21331618Tf.LIZ();
            boolean z = this.LIZ;
            String stackTraceString = Log.getStackTraceString(e);
            splashMonitorEventManagerLIZ.getClass();
            SplashMonitorEventManager.LJ(stackTraceString, z);
            C18XO.LIZ().LIZJ(false);
            SplashAdLogger.REQUEST.aLogE("SplashDyLiteRealtimeRequest", "请求数据失败，原因未知，可能出现了 Exception", e, 0L);
            IMonitorDepend iMonitorDepend = C1544500qBZ.LIZJ;
            if (iMonitorDepend != null) {
                iMonitorDepend.ensureNotReachHere(e, "DyLite RequestSplash", null);
            }
        }
    }
}
