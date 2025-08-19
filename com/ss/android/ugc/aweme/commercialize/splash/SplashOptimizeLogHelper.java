package com.ss.android.ugc.aweme.commercialize.splash;

import X.AnonymousClass1980;
import X.C1257210iiC;
import X.C1975207hj;
import android.content.Context;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.IBiddingTopViewService;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashOptimizeLogHelper;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.splash.SplashOptimizeLogHelper;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import java.util.HashMap;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class SplashOptimizeLogHelper implements ISplashOptimizeLogHelper {
    public static volatile SplashOptimizeLogHelper LJIIJ;
    public long LIZJ;
    public long LIZLLL;
    public boolean LJ;
    public int LJI;
    public long LJII;
    public int LJIIIIZZ;
    public long LJIIIZ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SplashOptimizeLogHelper$topViewService$2) new Function0<IBiddingTopViewService>() { // from class: com.ss.android.ugc.aweme.commercialize.splash.SplashOptimizeLogHelper$topViewService$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ IBiddingTopViewService invoke() {
            return SplashAdServices.LIZ();
        }
    });
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new Function0<Long>() { // from class: com.ss.android.ugc.aweme.commercialize.splash.SplashOptimizeLogHelper$appHotStartTime$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Long invoke() {
            ((IBiddingTopViewService) this.this$0.LIZ.getValue()).LIZ();
            return 0L;
        }
    });
    public boolean LJFF = true;

    public static SplashOptimizeLogHelper LJIIJ() {
        if (LJIIJ == null) {
            synchronized (SplashOptimizeLogHelper.class) {
                if (LJIIJ == null) {
                    LJIIJ = new SplashOptimizeLogHelper();
                }
            }
        }
        return LJIIJ;
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashOptimizeLogHelper
    public final void LIZJ() {
        this.LJFF = false;
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashOptimizeLogHelper
    public final void LJII() {
        this.LJ = true;
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashOptimizeLogHelper
    public final long LIZIZ() {
        return this.LIZJ;
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashOptimizeLogHelper
    public final boolean LJ() {
        return this.LJ;
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashOptimizeLogHelper
    public final long LJFF() {
        return this.LIZLLL;
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashOptimizeLogHelper
    public final long getAppStartTime() {
        return C1257210iiC.LIZJ;
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashOptimizeLogHelper
    public final boolean isColdStart() {
        return this.LJFF;
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashOptimizeLogHelper
    public final void LJIIIZ() {
        this.LIZJ = 0L;
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashOptimizeLogHelper
    public final void LIZLLL(long j) {
        this.LIZLLL = j;
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashOptimizeLogHelper
    public final void LIZ(final Context context, final Aweme aweme) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LIZJ = jCurrentTimeMillis;
        final long j = jCurrentTimeMillis - this.LIZLLL;
        final long j2 = jCurrentTimeMillis - C1257210iiC.LIZJ;
        final long jLongValue = jCurrentTimeMillis - ((Number) this.LIZIZ.getValue()).longValue();
        Task.call(new Callable(context, aweme, j, this, j2, jLongValue) { // from class: X.0tiJ
            public final /* synthetic */ Context a;
            public final /* synthetic */ Aweme b;
            public final /* synthetic */ long c;
            public final /* synthetic */ SplashOptimizeLogHelper d;
            public final /* synthetic */ long e;

            @Override // java.util.concurrent.Callable
            public final Object call() throws JSONException {
                Boolean boolValueOf;
                Boolean boolValueOf2;
                AwemeRawAd awemeRawAdLIZIZ;
                int i;
                Context context2 = this.a;
                Aweme aweme2 = this.b;
                long j3 = this.c;
                if (CommonAdDataBaseUtils.LJJJ(aweme2) && SplashAdServices.LJII().LJFF() != 0) {
                    if (!SplashAdServices.LJII().isColdStart()) {
                        i = 2;
                    } else {
                        i = 1;
                    }
                    SplashAdServices.LJII().LIZLLL(0L);
                    HashMap map = new HashMap();
                    map.put("splashduration", String.valueOf(j3));
                    map.put("awemelaunch", String.valueOf(i));
                    HashMap map2 = new HashMap();
                    map2.put("ad_extra_data", GsonProtectorUtils.toJson(new Gson(), map));
                    AnonymousClass1980.onRawAdEvent(context2, "splash_show", aweme2, AnonymousClass1980.LJIILJJIL(context2, aweme2, map2, false));
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("duration", j3);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.fee", "lawe1sploati", "org/json/JSONException", ProfileManager.VERSION);
                    }
                    TerminalMonitor.monitorStatusRate("awesome_splash_loading_time", 0, jSONObject);
                }
                ((IBiddingTopViewService) this.d.LIZ.getValue()).LIZJ();
                if (this.d.LJFF) {
                    Context context3 = this.a;
                    Aweme aweme3 = this.b;
                    long j4 = this.e;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("logFeedAwemeFirstView is ad = ");
                    Long creativeId = null;
                    if (aweme3 != null) {
                        boolValueOf = Boolean.valueOf(aweme3.isAd());
                    } else {
                        boolValueOf = null;
                    }
                    sb.append(boolValueOf);
                    StringBuilderCache.release(sb);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("logFeedAwemeFirstView is ad = ");
                    if (aweme3 != null) {
                        boolValueOf2 = Boolean.valueOf(aweme3.isAd());
                    } else {
                        boolValueOf2 = null;
                    }
                    sb2.append(boolValueOf2);
                    AdALogHelper.LIZIZ("awesome_splash_log", StringBuilderCache.release(sb2));
                    if (CommonAdDataBaseUtils.LJJJ(aweme3)) {
                        AnonymousClass1980.LIZ.getClass();
                        if (AnonymousClass1980.LJLIIL() && AnonymousClass1980.LJJ(context3, aweme3)) {
                            JSONObject jSONObjectLJII = AnonymousClass1980.LJII(null, null, j4);
                            AnonymousClass1980.LJIILL(context3, aweme3, jSONObjectLJII);
                            AnonymousClass1980.onRawAdEvent(context3, "first_view", aweme3, jSONObjectLJII);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("log awesome splash first_view, tag = draw_ad, cid = ");
                            if (aweme3 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme3)) != null) {
                                creativeId = awemeRawAdLIZIZ.getCreativeId();
                            }
                            sb3.append(creativeId);
                            StringBuilderCache.release(sb3);
                        }
                    } else {
                        AnonymousClass1980.LIZ.getClass();
                        if (AnonymousClass1980.LJLIIL()) {
                            JSONObject jSONObjectLJII2 = AnonymousClass1980.LJII(null, null, j4);
                            C19818112Zc c19818112ZcLIZJ = AdLogService.LJI().LIZJ("splash_ad", "first_view", GeckoXAdapter.INVALID_BUCKET_ID, null, "0", "umeng", Boolean.FALSE, null);
                            c19818112ZcLIZJ.LJIIJ(jSONObjectLJII2);
                            c19818112ZcLIZJ.LJIIIZ();
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        }, MobClickHelper.getExecutorService());
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashOptimizeLogHelper
    public final void LJI(Context context, Aweme aweme) {
        if (this.LJFF) {
            return;
        }
        if (C1975207hj.LIZ(aweme)) {
            if (CommonAdDataBaseUtils.LJJJ(aweme)) {
                this.LJI = 1;
                this.LJII = System.currentTimeMillis();
                return;
            }
            int i = this.LJI;
            if (1 <= i && i < 10) {
                HashMap map = new HashMap();
                map.put("adsgap", String.valueOf(this.LJI - 1));
                map.put("gaptime", String.valueOf(System.currentTimeMillis() - this.LJII));
                HashMap map2 = new HashMap();
                map2.put("ad_extra_data", GsonProtectorUtils.toJson(new Gson(), map));
                AnonymousClass1980.onRawAdEvent(context, "feed_firstshow", aweme, AnonymousClass1980.LJIILJJIL(context, aweme, map2, false));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("log awesome splash hot first show gap adsgap = ");
                sb.append((String) map.get("adsgap"));
                sb.append(" gaptime = ");
                sb.append((String) map.get("gaptime"));
                StringBuilderCache.release(sb);
            }
            this.LJI = 0;
            return;
        }
        int i2 = this.LJI;
        if (1 <= i2 && i2 < 10) {
            this.LJI = i2 + 1;
        } else {
            this.LJI = 0;
            this.LJII = 0L;
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashOptimizeLogHelper
    public final void LJIIIIZZ(Context context, Aweme aweme) {
        if (C1975207hj.LIZ(aweme) && !CommonAdDataBaseUtils.LJJJ(aweme)) {
            this.LJIIIIZZ = 1;
            this.LJIIIZ = System.currentTimeMillis();
            return;
        }
        if (CommonAdDataBaseUtils.LJJJ(aweme)) {
            int i = this.LJIIIIZZ;
            if (1 <= i && i < 10) {
                HashMap map = new HashMap();
                map.put("adsgap", String.valueOf(this.LJIIIIZZ - 1));
                map.put("gaptime", String.valueOf(System.currentTimeMillis() - this.LJIIIZ));
                HashMap map2 = new HashMap();
                map2.put("ad_extra_data", GsonProtectorUtils.toJson(new Gson(), map));
                AnonymousClass1980.onRawAdEvent(context, "feed_lastshow", aweme, AnonymousClass1980.LJIILJJIL(context, aweme, map2, false));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("log awesome splash hot last show gap adsgap = ");
                sb.append((String) map.get("adsgap"));
                sb.append(" gaptime = ");
                sb.append((String) map.get("gaptime"));
                StringBuilderCache.release(sb);
                this.LJIIIIZZ = 0;
                return;
            }
            return;
        }
        int i2 = this.LJIIIIZZ;
        if (1 <= i2 && i2 < 10) {
            this.LJIIIIZZ = i2 + 1;
        } else {
            this.LJIIIIZZ = 0;
            this.LJIIIZ = 0L;
        }
    }
}
