package com.bytedance.pia.core.tracing;

import X.C1GB8;
import X.C1GBK;
import X.C1GDZ;
import X.C2380191Hzi;
import X.RunnableC2332791GDa;
import android.util.LruCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pia.core.setting.Config;
import com.bytedance.pia.core.tracing.OnlineTracing;
import com.bytedance.pia.core.utils.GsonUtils;
import com.bytedance.pia.core.utils.ThreadUtil;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class OnlineTracing {
    public static final C1GB8 LJIIZILJ = new C1GB8();
    public static final List<String> LJIJ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"RD", "WRD", "PF", "FR3", "PPS", "LCP", "FMP", "FCP", "NBS"});
    public static final LruCache<String, Long> LJIJI = new LruCache<>(5);
    public final Lazy LIZ;
    public boolean LIZIZ;
    public volatile boolean LIZJ;
    public int LIZLLL;
    public C1GDZ LJ;
    public RunnableC2332791GDa LJFF;
    public String LJI;
    public String LJII;
    public String LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;
    public int LJIIL;
    public int LJIILIIL;
    public final ConcurrentHashMap<String, List<Long>> LJIILJJIL;
    public final ConcurrentHashMap<String, String> LJIILL;
    public final long LJIILLIIL;

    public final boolean LIZLLL() {
        return ((Boolean) this.LIZ.getValue()).booleanValue();
    }

    public final void LIZIZ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (this.LJIILLIIL > 0) {
            this.LJIILJJIL.put(name, CollectionsKt__CollectionsKt.mutableListOf(Long.valueOf(System.currentTimeMillis() - this.LJIILLIIL)));
        }
    }

    public OnlineTracing(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(285));
        this.LIZLLL = -1;
        this.LJI = GeckoXAdapter.INVALID_BUCKET_ID;
        this.LJII = "csr";
        this.LJIIIZ = -1;
        this.LJIIJ = -1;
        this.LJIIJJI = -1;
        this.LJIIL = -1;
        this.LJIILIIL = -1;
        this.LJIILJJIL = new ConcurrentHashMap<>();
        this.LJIILL = new ConcurrentHashMap<>();
        this.LJIILLIIL = LJIIZILJ.LIZ(name);
    }

    public static void LIZJ(JSONObject jSONObject) {
        double dOptDouble = jSONObject.optDouble("dr_NBS", 0.0d);
        if (dOptDouble > 0.0d) {
            double dOptDouble2 = jSONObject.optDouble("dr_FMP", 0.0d);
            if (dOptDouble2 > 0.0d) {
                Lazy lazy = GsonUtils.LIZ;
                GsonUtils.LJ("dr_NFMP", Double.valueOf(dOptDouble2 + dOptDouble), jSONObject);
            }
            double dOptDouble3 = jSONObject.optDouble("dr_FCP", 0.0d);
            if (dOptDouble3 > 0.0d) {
                Lazy lazy2 = GsonUtils.LIZ;
                GsonUtils.LJ("dr_NFCP", Double.valueOf(dOptDouble3 + dOptDouble), jSONObject);
            }
            double dOptDouble4 = jSONObject.optDouble("dr_LCP", 0.0d);
            if (dOptDouble4 > 0.0d) {
                Lazy lazy3 = GsonUtils.LIZ;
                GsonUtils.LJ("dr_NLCP", Double.valueOf(dOptDouble4 + dOptDouble), jSONObject);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.1GDZ, java.lang.Object, java.lang.Runnable] */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.1GDa, java.lang.Object, java.lang.Runnable] */
    public final void LJI(int i) {
        RunnableC2332791GDa runnableC2332791GDa;
        if (LIZLLL()) {
            return;
        }
        if (i != 0) {
            if (i != 1) {
                if (i == 2 && (runnableC2332791GDa = this.LJFF) != null) {
                    Lazy lazy = ThreadUtil.LIZ;
                    QmiHandler.removeCallbacks2(ThreadUtil.LIZ(), runnableC2332791GDa);
                    return;
                }
                return;
            }
            C1GDZ c1gdz = this.LJ;
            if (c1gdz == null) {
                return;
            }
            Lazy lazy2 = ThreadUtil.LIZ;
            QmiHandler.removeCallbacks2(ThreadUtil.LIZ(), c1gdz);
            return;
        }
        System.currentTimeMillis();
        ?? r3 = new Runnable() { // from class: X.1GDZ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIIIZ = 3;
            }
        };
        this.LJ = r3;
        Intrinsics.checkNotNull(r3);
        Lazy lazy3 = ThreadUtil.LIZ;
        ThreadUtil.LIZ().postDelayed(r3, 1000L);
        ?? r32 = new Runnable() { // from class: X.1GDa
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                OnlineTracing onlineTracing = this.a;
                if (onlineTracing.LJIIIZ != 3) {
                    onlineTracing.LJIIIZ = 7;
                }
            }
        };
        this.LJFF = r32;
        Intrinsics.checkNotNull(r32);
        ThreadUtil.LIZ().postDelayed(r32, PageSessionHandleDelay.DEFAULT);
    }

    public final void LJFF(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LJIILL.put(key, value);
    }

    public final void LIZ(long j, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
        String upperCase = name.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        for (String str : LJIJ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('.');
            sb.append(str);
            if (StringsKt__StringsKt.contains$default((CharSequence) upperCase, (CharSequence) StringBuilderCache.release(sb), false, 2, (Object) null)) {
                List<Long> arrayList = this.LJIILJJIL.get(str);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    this.LJIILJJIL.put(str, arrayList);
                }
                arrayList.add(Long.valueOf(j));
            }
        }
    }

    public final void LJ(final String html, final C2380191Hzi c2380191Hzi, final String str, final Config config) {
        Intrinsics.checkNotNullParameter(html, "html");
        if (LIZLLL()) {
            return;
        }
        if (this.LIZJ) {
            if (c2380191Hzi != null) {
                try {
                    c2380191Hzi.close();
                    return;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.pi.co.tracing.OnlineTracing", "parseHTML", "java/lang/Throwable", ProfileManager.VERSION);
                    C1GBK.LIZLLL(6, "online monitor close html error", null);
                    return;
                }
            }
            return;
        }
        this.LIZJ = true;
        ThreadUtil.LIZLLL(new Runnable() { // from class: X.1GBv
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:33:0x00a1  */
            /* JADX WARN: Removed duplicated region for block: B:44:0x00ca  */
            /* JADX WARN: Removed duplicated region for block: B:51:0x00ec  */
            /* JADX WARN: Removed duplicated region for block: B:63:0x011b  */
            /* JADX WARN: Removed duplicated region for block: B:64:0x011e  */
            /* JADX WARN: Removed duplicated region for block: B:66:0x0123  */
            /* JADX WARN: Removed duplicated region for block: B:73:0x0136  */
            /* JADX WARN: Removed duplicated region for block: B:74:0x013a  */
            /* JADX WARN: Removed duplicated region for block: B:91:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 350
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC2332481GBv.run():void");
            }
        });
    }
}
