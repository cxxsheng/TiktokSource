package com.bytedance.ug.sdk.luckydog.base.pagecollect;

import X.C11J4;
import X.C19905112ne;
import X.C205009153s;
import X.C205010153t;
import X.C205012153v;
import X.C205013153w;
import X.C205014153x;
import X.C462230Hxi;
import X.C828710WWc;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentName;
import android.os.Build;
import android.os.Bundle;
import android.os.Debug;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper;
import com.bytedance.ug.sdk.luckydog.base.pagecollect.PageMemCollectManager;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttm.player.MediaPlayer;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class PageMemCollectManager extends EmptyLifecycleCallback {
    public static final /* synthetic */ KProperty[] a;
    public static C205013153w b;
    public static ScheduledFuture<?> c;
    public static final C205009153s d;
    public static C205014153x e;
    public static final Lazy f;
    public static final PageMemCollectManager g;

    public static void LJIJI() {
        Boolean boolValueOf;
        LuckyDogLogger.i("PageMemCollectManager", "destroyMemCollectTask....");
        try {
            ScheduledFuture<?> scheduledFuture = c;
            if (scheduledFuture != null) {
                boolValueOf = Boolean.valueOf(scheduledFuture.cancel(true));
            } else {
                boolValueOf = null;
            }
            Result.m1866constructorimpl(boolValueOf);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ba.pagecollect.PageMemCollectManager", "destroyMemCollectTask", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(PageMemCollectManager.class), "mScheduledExecutorService", "getMScheduledExecutorService()Ljava/util/concurrent/ScheduledExecutorService;");
        Reflection.property1(propertyReference1Impl);
        a = new KProperty[]{propertyReference1Impl};
        g = new PageMemCollectManager();
        b = new C205013153w();
        d = new C205009153s();
        e = new C205014153x();
        f = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(87));
    }

    @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback, com.bytedance.ug.sdk.tools.lifecycle.callback.AppStatusCallback
    public final void onEnterBackground(Activity activity) {
        super.onEnterBackground(activity);
    }

    public static void LJIJJLI(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("finishTaskAndClearData....");
        sb.append(str);
        LuckyDogLogger.i("PageMemCollectManager", StringBuilderCache.release(sb));
        b = new C205013153w();
        e = new C205014153x();
        LJIJI();
    }

    @JvmStatic
    public static final void LJIL(Application application) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init PageMemCollectManager And OS Version: ");
        sb.append(Build.VERSION.SDK_INT);
        LuckyDogLogger.i("PageMemCollectManager", StringBuilderCache.release(sb));
        String cache = SharePrefHelper.getInstance().getPref("key_page_collect_config", "");
        Intrinsics.checkExpressionValueIsNotNull(cache, "cache");
        if (cache.length() > 0) {
            PageMemCollectManager pageMemCollectManager = g;
            JSONObject jSONObject = new JSONObject(cache);
            pageMemCollectManager.getClass();
            LJIJJ(jSONObject);
        }
        LifecycleSDK.registerAppLifecycleCallback(g);
        application.registerActivityLifecycleCallbacks(new C11J4() { // from class: X.152V
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity) {
                KProperty[] kPropertyArr = PageMemCollectManager.a;
                PageMemCollectManager.d.getClass();
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStopped(Activity activity) {
                ComponentName componentName = activity.getComponentName();
                Intrinsics.checkExpressionValueIsNotNull(componentName, "activity.componentName");
                String className = componentName.getClassName();
                Intrinsics.checkExpressionValueIsNotNull(className, "activity.componentName.className");
                PageMemCollectManager pageMemCollectManager2 = PageMemCollectManager.g;
                if (PageMemCollectManager.d.LIZJ(className)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onActivityStopped:");
                    sb2.append(className);
                    LuckyDogLogger.i("PageMemCollectManager", StringBuilderCache.release(sb2));
                    pageMemCollectManager2.getClass();
                    PageMemCollectManager.LJIJJLI("onActivityStopped");
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity) {
                ComponentName componentName = activity.getComponentName();
                Intrinsics.checkExpressionValueIsNotNull(componentName, "activity.componentName");
                String className = componentName.getClassName();
                Intrinsics.checkExpressionValueIsNotNull(className, "activity.componentName.className");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onActivityResumed:");
                sb2.append(className);
                LuckyDogLogger.i("PageMemCollectManager", StringBuilderCache.release(sb2));
                PageMemCollectManager pageMemCollectManager2 = PageMemCollectManager.g;
                C205009153s c205009153s = PageMemCollectManager.d;
                if (c205009153s.LIZJ(className) && PageMemCollectManager.b.LJI && c205009153s.LIZ(className).LJIIJJI == 1) {
                    pageMemCollectManager2.getClass();
                    PageMemCollectManager.LJJI(className);
                    PageMemCollectManager.b.LJI = false;
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStarted(Activity activity) {
                if (Build.VERSION.SDK_INT < 29) {
                    ComponentName componentName = activity.getComponentName();
                    Intrinsics.checkExpressionValueIsNotNull(componentName, "activity.componentName");
                    String className = componentName.getClassName();
                    Intrinsics.checkExpressionValueIsNotNull(className, "activity.componentName.className");
                    PageMemCollectManager pageMemCollectManager2 = PageMemCollectManager.g;
                    C205009153s c205009153s = PageMemCollectManager.d;
                    if (c205009153s.LIZJ(className)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onActivityStarted:");
                        sb2.append(className);
                        LuckyDogLogger.i("PageMemCollectManager", StringBuilderCache.release(sb2));
                        pageMemCollectManager2.getClass();
                        PageMemCollectManager.LJJ(className, "nativeScene");
                        PageMemCollectManager.b.LJI = true;
                        if (c205009153s.LIZ(className).LJIIJ == 1) {
                            PageMemCollectManager.LJJI(className);
                        }
                    }
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPreCreated(Activity activity, Bundle bundle) {
                if (Build.VERSION.SDK_INT >= 29) {
                    ComponentName componentName = activity.getComponentName();
                    Intrinsics.checkExpressionValueIsNotNull(componentName, "activity.componentName");
                    String className = componentName.getClassName();
                    Intrinsics.checkExpressionValueIsNotNull(className, "activity.componentName.className");
                    PageMemCollectManager pageMemCollectManager2 = PageMemCollectManager.g;
                    C205009153s c205009153s = PageMemCollectManager.d;
                    if (c205009153s.LIZJ(className)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onActivityPreCreated:");
                        sb2.append(className);
                        LuckyDogLogger.i("PageMemCollectManager", StringBuilderCache.release(sb2));
                        pageMemCollectManager2.getClass();
                        PageMemCollectManager.LJJ(className, "nativeScene");
                        PageMemCollectManager.b.LJI = true;
                        if (c205009153s.LIZ(className).LJIIJ == 1) {
                            PageMemCollectManager.LJJI(className);
                        }
                    }
                }
            }
        });
    }

    public static void LJIJJ(JSONObject jSONObject) {
        C205009153s c205009153s = d;
        c205009153s.getClass();
        boolean z = true;
        if (jSONObject.optInt("mem_collect_enable") != 1) {
            z = false;
        }
        c205009153s.LIZ = z;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("mem_collect_strategies");
        if (jSONArrayOptJSONArray == null) {
            jSONArrayOptJSONArray = new JSONArray();
        }
        int length = jSONArrayOptJSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i);
            Intrinsics.checkExpressionValueIsNotNull(jSONObject2, "this.getJSONObject(i)");
            C205010153t c205010153t = new C205010153t(null);
            c205010153t.LJ = jSONObject2.optLong("interval");
            c205010153t.LJII = jSONObject2.optInt("strategy");
            c205010153t.LJIIIIZZ = jSONObject2.optInt("compare_count");
            c205010153t.LJIIIZ = jSONObject2.optInt("threshold");
            c205010153t.LJFF = jSONObject2.optLong("mem_collect_min_duration");
            c205010153t.LJI = jSONObject2.optLong("mem_collect_duration");
            c205010153t.LJIIJ = jSONObject2.optInt("enable_collect_page_start");
            c205010153t.LJIIJJI = jSONObject2.optInt("enable_collect_page_show");
            JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("native_scenes");
            if (jSONArrayOptJSONArray2 == null) {
                jSONArrayOptJSONArray2 = new JSONArray();
            }
            c205010153t.LIZ = C205009153s.LIZIZ(jSONArrayOptJSONArray2);
            JSONArray jSONArrayOptJSONArray3 = jSONObject2.optJSONArray("fe_scenes");
            if (jSONArrayOptJSONArray3 == null) {
                jSONArrayOptJSONArray3 = new JSONArray();
            }
            c205010153t.LIZIZ = C205009153s.LIZIZ(jSONArrayOptJSONArray3);
            JSONArray jSONArrayOptJSONArray4 = jSONObject2.optJSONArray("router_scenes");
            if (jSONArrayOptJSONArray4 == null) {
                jSONArrayOptJSONArray4 = new JSONArray();
            }
            c205010153t.LIZJ = C205009153s.LIZIZ(jSONArrayOptJSONArray4);
            JSONArray jSONArrayOptJSONArray5 = jSONObject2.optJSONArray("router_scenes_params");
            if (jSONArrayOptJSONArray5 == null) {
                jSONArrayOptJSONArray5 = new JSONArray();
            }
            c205010153t.LIZLLL = C205009153s.LIZIZ(jSONArrayOptJSONArray5);
            c205009153s.LIZIZ.add(c205010153t);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doInitConfig: ");
        sb.append(d);
        LuckyDogLogger.i("PageMemCollectManager", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Type inference failed for: r2v5, types: [T, X.153v] */
    public static void LJJI(final String str) {
        final long j;
        long j2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startMemCollectTask");
        sb.append(str);
        LuckyDogLogger.i("PageMemCollectManager", StringBuilderCache.release(sb));
        C205009153s c205009153s = d;
        C205010153t c205010153tLIZ = c205009153s.LIZ(str);
        C205010153t c205010153tLIZ2 = c205009153s.LIZ(str);
        long j3 = c205010153tLIZ2.LJ;
        if (j3 <= 0) {
            j = 0;
        } else {
            j = c205010153tLIZ2.LJI / j3;
        }
        C205010153t c205010153tLIZ3 = c205009153s.LIZ(str);
        long j4 = c205010153tLIZ3.LJ;
        if (j4 <= 0) {
            j2 = 0;
        } else {
            j2 = c205010153tLIZ3.LJFF / j4;
        }
        if (j > 0 && j2 > 0) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = new C205012153v();
            e.LIZIZ = new C19905112ne(1, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR);
            e.LIZJ = new C19905112ne(3, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR);
            C19905112ne c19905112ne = new C19905112ne(2, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR);
            C205014153x c205014153x = e;
            c205014153x.LIZLLL = c19905112ne;
            c205014153x.LIZ = 0;
            LJIJI();
            Lazy lazy = f;
            KProperty[] kPropertyArr = a;
            c = ((ScheduledExecutorService) lazy.getValue()).scheduleAtFixedRate(new Runnable() { // from class: X.153u
                public CallbackRunnable _d_p;

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:18:0x0117  */
                /* JADX WARN: Removed duplicated region for block: B:21:0x018d  */
                /* JADX WARN: Removed duplicated region for block: B:23:0x0193  */
                /* JADX WARN: Removed duplicated region for block: B:27:0x01d8  */
                /* JADX WARN: Removed duplicated region for block: B:40:0x023a  */
                /* JADX WARN: Removed duplicated region for block: B:52:0x028f  */
                /* JADX WARN: Removed duplicated region for block: B:56:0x029b  */
                /* JADX WARN: Type inference failed for: r6v0, types: [T, X.153v] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() throws org.json.JSONException {
                    /*
                        Method dump skipped, instructions count: 702
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC205011153u.run():void");
                }
            }, 0L, c205010153tLIZ.LJ, TimeUnit.MILLISECONDS);
        }
    }

    public static void LJJ(String str, String str2) {
        if (b.LJFF == 1) {
            LJIJJLI("pageInfoStateUpdate");
        }
        C205013153w c205013153w = new C205013153w();
        C205012153v c205012153v = new C205012153v();
        Debug.getMemoryInfo(new Debug.MemoryInfo());
        c205012153v.LIZIZ = r0.getTotalPss() / 1024;
        c205012153v.LIZ = C462230Hxi.LIZIZ();
        c205012153v.LIZJ = C462230Hxi.LIZJ();
        c205013153w.LJ = c205012153v;
        int iHashCode = str2.hashCode();
        if (iHashCode != -992658675) {
            if (iHashCode != 901151683) {
                if (iHashCode == 1739542197 && str2.equals("nativeScene")) {
                    c205013153w.LIZ = str;
                }
            } else if (str2.equals("routeScene")) {
                String strLIZ = C828710WWc.LIZ(str);
                c205013153w.LIZ = strLIZ;
                c205013153w.LIZJ = str;
                c205013153w.LIZLLL = strLIZ;
            }
        } else if (str2.equals("feScene")) {
            c205013153w.LIZ = C828710WWc.LIZIZ(str);
            String strLIZJ = C828710WWc.LIZJ(str);
            if (strLIZJ == null) {
                strLIZJ = "";
            }
            c205013153w.LIZJ = strLIZJ;
            c205013153w.LIZLLL = c205013153w.LIZ;
        }
        c205013153w.LIZIZ = str2;
        c205013153w.LJFF = 1;
        b = c205013153w;
    }

    public static void LJIJ(String str, int i, C205012153v c205012153v, C205012153v c205012153v2) {
        C19905112ne c19905112ne;
        long j;
        C205014153x c205014153x = e;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    c205014153x.getClass();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getResult error mem type ");
                    sb.append(i);
                    LuckyDogLogger.i("PageMemCollectManager", StringBuilderCache.release(sb));
                    c19905112ne = c205014153x.LIZIZ;
                } else {
                    c19905112ne = c205014153x.LIZJ;
                }
            } else {
                c19905112ne = c205014153x.LIZLLL;
            }
        } else {
            c19905112ne = c205014153x.LIZIZ;
        }
        if (C462230Hxi.LJ() && C462230Hxi.LJFF() && i == 3) {
            e.LIZJ.LIZIZ = true;
            return;
        }
        C205010153t c205010153tLIZ = d.LIZ(str);
        if (c19905112ne.LIZIZ && c205010153tLIZ.LJII == 2) {
            return;
        }
        int i2 = e.LIZ;
        long jLIZ = c205012153v2.LIZ(i);
        long jLIZ2 = c205012153v.LIZ(i);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("checkMemEffective type:");
        sb2.append(i);
        sb2.append("curMemSize:");
        sb2.append(jLIZ2);
        LuckyDogLogger.i("PageMemCollectManager", StringBuilderCache.release(sb2));
        long jLIZ3 = b.LJ.LIZ(i);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("getPageMemSize init mem type:");
        sb3.append(i);
        sb3.append("size:");
        sb3.append(jLIZ3);
        LuckyDogLogger.i("PageMemCollectManager", StringBuilderCache.release(sb3));
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("getPageMemorySize error mem type ");
                    sb4.append(i);
                    LuckyDogLogger.i("PageMemCollectManager", StringBuilderCache.release(sb4));
                    j = c205012153v.LIZIZ;
                } else {
                    j = c205012153v.LIZJ;
                }
            } else {
                j = c205012153v.LIZ;
            }
        } else {
            j = c205012153v.LIZIZ;
        }
        long j2 = j - jLIZ3;
        c19905112ne.LJFF.add(Long.valueOf(j2));
        if (Math.abs(jLIZ2 - jLIZ) <= c205010153tLIZ.LJIIIZ && i2 > 0) {
            int i3 = c19905112ne.LJII + 1;
            c19905112ne.LJII = i3;
            if (i3 >= c205010153tLIZ.LJIIIIZZ) {
                c19905112ne.LIZIZ = true;
                c19905112ne.LJ = j2;
            }
        } else {
            c19905112ne.LJII = 0;
        }
        if (c19905112ne.LIZJ < jLIZ2) {
            c19905112ne.LJI = System.currentTimeMillis();
            c19905112ne.LIZJ = jLIZ2;
            c19905112ne.LIZLLL = j2;
        }
    }
}
