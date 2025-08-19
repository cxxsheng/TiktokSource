package com.ss.android.ugc.aweme.feed.alien_card.template.util.stats;

import X.C1674270tYs;
import X.C2266311DgQ;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.presenter.IAwemeStatusParamsInjector;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class AlienCardStatsInjector implements IAwemeStatusParamsInjector {
    public static volatile AlienCardStatsInjector LIZ;

    public static AlienCardStatsInjector LIZIZ() {
        if (LIZ == null) {
            synchronized (AlienCardStatsInjector.class) {
                if (LIZ == null) {
                    LIZ = new AlienCardStatsInjector();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.presenter.IAwemeStatusParamsInjector
    public final void LIZ(C2266311DgQ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.LJJJJLI) {
            try {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                JSONArray jSONArrayPoll = C1674270tYs.LIZJ.poll(1L, TimeUnit.SECONDS);
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                JSONObject jSONObject = new JSONObject();
                if (jSONArrayPoll == null) {
                    jSONArrayPoll = new JSONArray();
                }
                jSONObject.put("item_list", jSONArrayPoll);
                params.LJJJJLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                CrashlyticsWrapper.log(4, "AwemeStatsItemListInjector", "cost:" + jElapsedRealtime2 + ", add preFeedCardClientInfo:" + params.LJJJJLL);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ali.tem.uti.sta28.awe47", "inj", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }
}
