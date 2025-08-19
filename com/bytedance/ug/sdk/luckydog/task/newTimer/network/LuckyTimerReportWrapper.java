package com.bytedance.ug.sdk.luckydog.task.newTimer.network;

import X.C1139700fef;
import X.C20473214x5;
import X.C20473814xB;
import X.C20479914yA;
import X.C20481114yM;
import X.InterfaceC20472614wz;
import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.util.LuckyDogEventHelper;
import com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper;
import com.bytedance.ug.sdk.luckydog.task.newTimer.network.LuckyTimerReportWrapper;
import com.bytedance.ug.sdk.luckyhost.api.api.timer.LuckyTimerStatus;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback;
import com.google.gson.Gson;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class LuckyTimerReportWrapper extends EmptyLifecycleCallback {
    public final String a = "LuckyTimerReportWrapper";
    public volatile float b;
    public final AtomicLong c;
    public float d;
    public final LinkedList<Integer> e;
    public boolean f;
    public boolean g;
    public final AtomicBoolean h;
    public boolean i;
    public float j;
    public float k;
    public final AtomicLong l;

    /* renamed from: m, reason: collision with root package name */
    public final float f8134m;
    public final String n;
    public final String o;
    public final String p;
    public final C20473814xB q;
    public final C20479914yA r;
    public final C20481114yM s;

    public final void LJIJJ(float f) throws JSONException {
        try {
            SharePrefHelper sharePrefHelper = SharePrefHelper.getInstance();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("lucky_cache_increment_");
            sb.append(this.q.LJFF());
            JSONObject jSONObject = new JSONObject(sharePrefHelper.getPref(StringBuilderCache.release(sb), ""));
            jSONObject.put("cache_timer_interval", Float.valueOf(f));
            SharePrefHelper sharePrefHelper2 = SharePrefHelper.getInstance();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("lucky_cache_increment_");
            sb2.append(this.q.LJFF());
            sharePrefHelper2.setPref(StringBuilderCache.release(sb2), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.ta.newTimer.n.LuckyTimerReportWrapper", "setCacheIncTime", "java/lang/Exception", ProfileManager.VERSION);
            String str = this.a;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("setCacheIncTime(), interval = ");
            sb3.append(f);
            sb3.append(", ");
            sb3.append(e.getMessage());
            LuckyDogLogger.e(str, StringBuilderCache.release(sb3));
        }
    }

    @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback, com.bytedance.ug.sdk.tools.lifecycle.callback.AppStatusCallback
    public final void onEnterBackground(Activity activity) {
        super.onEnterBackground(activity);
        if (this.q.LJ() != null && !this.q.LIZ()) {
            C1139700fef c1139700fefLJ = this.q.LJ();
            if (c1139700fefLJ != null) {
                if (c1139700fefLJ.LIZ() < c1139700fefLJ.LJI() || c1139700fefLJ.LJI() == -1) {
                    if (this.b != 0.0f) {
                        LJIJI(this, this.b, false, "onEnterBackground");
                        return;
                    }
                    return;
                }
            } else {
                throw new TypeCastException("null cannot be cast to non-null type com.bytedance.ug.sdk.luckyhost.api.api.timer.TimerConfig");
            }
        }
        LifecycleSDK.unRegisterAppLifecycleCallback(this);
    }

    public final void LJIJ(float f) throws JSONException {
        float f2 = this.j + f;
        this.j = f2;
        if (f2 >= this.f8134m) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("cache_timer_interval", Float.valueOf(this.b));
            this.j = 0.0f;
            jSONObject.put("expire_at", new ALambdaS872S0100000_41(this, 131).invoke());
            if (this.q.LJFF() != null) {
                SharePrefHelper sharePrefHelper = SharePrefHelper.getInstance();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("lucky_cache_increment_");
                sb.append(this.q.LJFF());
                sharePrefHelper.setPref(StringBuilderCache.release(sb), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                String pref = SharePrefHelper.getInstance().getPref("lucky_cache_keys", "");
                if (pref != null && pref.length() != 0) {
                    List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) StringsKt__StringsKt.split$default((CharSequence) pref, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null));
                    String strLJFF = this.q.LJFF();
                    if (strLJFF != null && !mutableList.contains(strLJFF)) {
                        mutableList.add(strLJFF);
                        SharePrefHelper.getInstance().setPref("lucky_cache_keys", CollectionsKt___CollectionsKt.joinToString$default(mutableList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                        return;
                    }
                    return;
                }
                SharePrefHelper.getInstance().setPref("lucky_cache_keys", this.q.LJFF());
            }
        }
    }

    public static void LJIJI(final LuckyTimerReportWrapper luckyTimerReportWrapper, final float f, final boolean z, String str) {
        boolean z2;
        synchronized (luckyTimerReportWrapper) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (!luckyTimerReportWrapper.h.get() && jCurrentTimeMillis - luckyTimerReportWrapper.l.get() >= 1000) {
                String str2 = luckyTimerReportWrapper.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("report incrTime = ");
                sb.append(f);
                sb.append(", isAdjust = ");
                sb.append(z);
                sb.append(", from = ");
                sb.append(str);
                LuckyDogLogger.i(str2, StringBuilderCache.release(sb));
                luckyTimerReportWrapper.h.set(true);
                luckyTimerReportWrapper.l.set(jCurrentTimeMillis);
                C20473214x5 c20473214x5 = C20473214x5.c;
                String str3 = luckyTimerReportWrapper.p;
                int i = (int) f;
                final Function2 function2 = null;
                InterfaceC20472614wz interfaceC20472614wz = new InterfaceC20472614wz() { // from class: X.14y8
                    @Override // X.InterfaceC20472614wz
                    public final void LIZIZ(C14SZ c14sz) throws JSONException {
                        C1139700fef c1139700fefLJ = this.LIZ.q.LJ();
                        if (c1139700fefLJ != null) {
                            c1139700fefLJ.LJIIIIZZ(c14sz.LIZ());
                        }
                        this.LIZ.q.LJI(c14sz.LIZIZ());
                        Function2 function22 = function2;
                        if (function22 != null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("report success = ");
                            sb2.append(f);
                            function22.invoke(0, StringBuilderCache.release(sb2));
                        }
                        if (z) {
                            this.LIZ.d = c14sz.LIZ();
                        }
                        this.LIZ.b = 0.0f;
                        LuckyTimerReportWrapper luckyTimerReportWrapper2 = this.LIZ;
                        luckyTimerReportWrapper2.LJIJJ(luckyTimerReportWrapper2.b);
                        C1139700fef c1139700fefLJ2 = this.LIZ.q.LJ();
                        if (c1139700fefLJ2 != null) {
                            if (c14sz.LIZIZ()) {
                                C20479914yA c20479914yA = this.LIZ.r;
                                LuckyTimerStatus luckyTimerStatus = LuckyTimerStatus.TASK_TIMER_EXPIRE;
                                c20479914yA.LJ(luckyTimerStatus);
                                this.LIZ.s.LIZJ(luckyTimerStatus);
                                InterfaceC20473014x3 interfaceC20473014x3 = (InterfaceC20473014x3) C1127650fLE.LIZ(InterfaceC20473014x3.class);
                                if (interfaceC20473014x3 != null) {
                                    interfaceC20473014x3.LIZ(this.LIZ.p, false);
                                }
                                Gson gson = C1155680g4R.LIZ;
                                C1155680g4R.LIZJ("LuckyDogTimerComponent", "上报时长成功, 任务已过期", MapsKt__MapsKt.mapOf(TuplesKt.to("task_key", this.LIZ.n), TuplesKt.to("process", Float.valueOf(this.LIZ.d))), null);
                                return;
                            }
                            if (c14sz.LIZ() >= c1139700fefLJ2.LJI() && c1139700fefLJ2.LJI() != -1) {
                                C20479914yA c20479914yA2 = this.LIZ.r;
                                LuckyTimerStatus luckyTimerStatus2 = LuckyTimerStatus.TASK_TIME_END;
                                c20479914yA2.LJ(luckyTimerStatus2);
                                this.LIZ.s.LIZJ(luckyTimerStatus2);
                                InterfaceC20473014x3 interfaceC20473014x32 = (InterfaceC20473014x3) C1127650fLE.LIZ(InterfaceC20473014x3.class);
                                if (interfaceC20473014x32 != null) {
                                    interfaceC20473014x32.LIZ(this.LIZ.p, true);
                                }
                                Gson gson2 = C1155680g4R.LIZ;
                                C1155680g4R.LIZJ("LuckyDogTimerComponent", "上报时长成功, 任务已完成", MapsKt__MapsKt.mapOf(TuplesKt.to("task_key", this.LIZ.n), TuplesKt.to("process", Float.valueOf(this.LIZ.d))), null);
                                return;
                            }
                            Gson gson3 = C1155680g4R.LIZ;
                            C1155680g4R.LIZJ("LuckyDogTimerComponent", "上报时长成功", MapsKt__MapsKt.mapOf(TuplesKt.to("task_key", this.LIZ.n), TuplesKt.to("process", Float.valueOf(this.LIZ.d))), null);
                        }
                    }

                    @Override // X.InterfaceC20472614wz
                    public final void LIZ(int i2, int i3, String str4) throws JSONException {
                        long jLIZJ;
                        Function2 function22 = function2;
                        if (function22 != null) {
                            function22.invoke(Integer.valueOf(i2), str4);
                        }
                        LuckyTimerReportWrapper luckyTimerReportWrapper2 = this.LIZ;
                        if (!luckyTimerReportWrapper2.q.LIZ()) {
                            C1139700fef c1139700fefLJ = luckyTimerReportWrapper2.q.LJ();
                            if (c1139700fefLJ != null) {
                                jLIZJ = c1139700fefLJ.LIZJ();
                            } else {
                                jLIZJ = -1;
                            }
                            if (!luckyTimerReportWrapper2.i && jLIZJ > 0 && C20484914yy.B.LJIL() > jLIZJ * 1000) {
                                LuckyDogEventHelper.LJ("expire_request_fail", "expire_request_fail", luckyTimerReportWrapper2.p, luckyTimerReportWrapper2.n, luckyTimerReportWrapper2.o);
                                luckyTimerReportWrapper2.i = true;
                            }
                        }
                        this.LIZ.LJIJJ(i3);
                        LuckyTimerReportWrapper luckyTimerReportWrapper3 = this.LIZ;
                        if (luckyTimerReportWrapper3.g) {
                            C20479914yA c20479914yA = luckyTimerReportWrapper3.r;
                            LuckyTimerStatus luckyTimerStatus = LuckyTimerStatus.TASK_TIMER_REPORT_FAILED;
                            c20479914yA.LJ(luckyTimerStatus);
                            this.LIZ.s.LIZJ(luckyTimerStatus);
                        }
                        LuckyTimerReportWrapper luckyTimerReportWrapper4 = this.LIZ;
                        luckyTimerReportWrapper4.r.getClass();
                        Gson gson = C1155680g4R.LIZ;
                        C1155680g4R.LIZJ("LuckyDogTimerComponent", "上报时长失败", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("task_key", luckyTimerReportWrapper4.n)), null);
                    }
                };
                if (!luckyTimerReportWrapper.f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                c20473214x5.getClass();
                C20473214x5.LJJIFFI(str3, jCurrentTimeMillis, i, interfaceC20472614wz, z2);
                luckyTimerReportWrapper.h.set(false);
                return;
            }
            String str4 = luckyTimerReportWrapper.a;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("report retrun, isRequesting = ");
            sb2.append(luckyTimerReportWrapper.h);
            sb2.append(", incrTime = ");
            sb2.append(f);
            LuckyDogLogger.i(str4, StringBuilderCache.release(sb2));
        }
    }

    public LuckyTimerReportWrapper(String str, String str2, C20473814xB c20473814xB, C20479914yA c20479914yA, C20481114yM c20481114yM) {
        float fOptLong;
        List<Integer> listLIZLLL;
        this.o = str;
        this.p = str2;
        this.q = c20473814xB;
        this.r = c20479914yA;
        this.s = c20481114yM;
        try {
            SharePrefHelper sharePrefHelper = SharePrefHelper.getInstance();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("lucky_cache_increment_");
            sb.append(c20473814xB.LJFF());
            fOptLong = new JSONObject(sharePrefHelper.getPref(StringBuilderCache.release(sb), "")).optLong("cache_timer_interval", 0L);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.ta.newTimer.n.LuckyTimerReportWrapper", "getCacheIncTime", "java/lang/Exception", ProfileManager.VERSION);
            fOptLong = 0.0f;
        }
        this.b = fOptLong;
        this.c = new AtomicLong(86400000L);
        this.d = this.q.LJ() != null ? r0.LIZ() : 0.0f;
        this.e = new LinkedList<>();
        this.h = new AtomicBoolean(false);
        this.l = new AtomicLong(0L);
        this.f8134m = SharePrefHelper.getInstance().getPref("progress_persist_interval_ts", 30);
        this.n = this.q.LJFF();
        LifecycleSDK.registerAppLifecycleCallback(this);
        this.d += this.b;
        C1139700fef c1139700fefLJ = this.q.LJ();
        if (c1139700fefLJ != null && (listLIZLLL = c1139700fefLJ.LIZLLL()) != null && !listLIZLLL.isEmpty()) {
            List<Integer> listLIZLLL2 = c1139700fefLJ.LIZLLL();
            if (listLIZLLL2 == null) {
                Intrinsics.throwNpe();
            }
            Iterator<Integer> it = listLIZLLL2.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                if (iIntValue >= c1139700fefLJ.LIZ()) {
                    this.e.add(Integer.valueOf(iIntValue));
                }
            }
        }
    }
}
