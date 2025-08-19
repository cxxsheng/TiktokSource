package com.ss.android.ugc.aweme.ad.base.log;

import X.C017F;
import X.C0HL8;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ad.base.exp.AdALogLevelExp;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.ad.base.trace.ComponentTraceHelper;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS224S1100000_50;
import kotlin.jvm.internal.ALambdaS225S1100000_51;
import kotlin.jvm.internal.ALambdaS49S2000000_51;
import kotlin.jvm.internal.ALambdaS78S2100000_40;
import kotlin.jvm.internal.ALambdaS84S2100000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class AdALogHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(243));
    public static final Lazy<ALog.LogInstance> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(62));
    public static final LinkedBlockingQueue<Pair<Function0<Unit>, Function0<Unit>>> LIZJ = new LinkedBlockingQueue<>();
    public static final AtomicBoolean LIZLLL = new AtomicBoolean(false);

    public static void LJFF() {
        Object objCreateFailure;
        if (EnableAdALogQueueOpt.LIZ() && LIZLLL.compareAndSet(false, true)) {
            try {
                ((ExecutorService) LIZ.getValue()).execute(new Runnable() { // from class: X.1Gvh
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws InterruptedException {
                        while (true) {
                            Pair<Function0<Unit>, Function0<Unit>> pairTake = AdALogHelper.LIZJ.take();
                            AdALogHelper.LJII(pairTake.getFirst(), pairTake.getSecond());
                        }
                    }
                });
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.ba.log.ada3", "ensequin", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                LIZLLL.set(false);
            }
        }
    }

    public static String LJIIIZ(String str) {
        boolean z;
        int i = 0;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSplit$default) {
            if (((String) obj).length() != 0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        Iterator it = arrayList.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (Intrinsics.areEqual(next, ComponentTraceHelper.CommonProcess.BIND.getProcess())) {
                arrayList2.add(Integer.valueOf(i2));
            } else if (Intrinsics.areEqual(next, ComponentTraceHelper.CommonProcess.UN_BIND.getProcess())) {
                arrayList3.add(Integer.valueOf(i2));
            } else if (Intrinsics.areEqual(next, ComponentTraceHelper.CommonProcess.SELECTED.getProcess())) {
                arrayList4.add(Integer.valueOf(i2));
            } else if (Intrinsics.areEqual(next, ComponentTraceHelper.CommonProcess.UN_SELECTED.getProcess())) {
                arrayList5.add(Integer.valueOf(i2));
            }
            i2 = i3;
        }
        if (arrayList2.size() != arrayList3.size()) {
            return "bind与unbind数量不匹配";
        }
        if (arrayList4.size() != arrayList5.size()) {
            return "select与unselect数量不匹配";
        }
        Integer num = (Integer) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList2);
        if (num != null && num.intValue() == 0) {
            Iterator it2 = arrayList3.iterator();
            int i4 = 0;
            while (it2.hasNext()) {
                Object next2 = it2.next();
                int i5 = i4 + 1;
                if (i4 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                int iIntValue = ((Number) next2).intValue();
                if (i5 < arrayList2.size()) {
                    int i6 = iIntValue + 1;
                    Integer num2 = (Integer) arrayList2.get(i5);
                    if (num2 == null || i6 != num2.intValue()) {
                        return "unbind的下一个节点不是bind";
                    }
                }
                if (i4 == arrayList2.size() - 1 && iIntValue != arrayList.size() - 1) {
                    return "最后一个unbind后还发生了其他生命周期";
                }
                i4 = i5;
            }
            Iterator it3 = arrayList5.iterator();
            while (it3.hasNext()) {
                Object next3 = it3.next();
                int i7 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                int iIntValue2 = ((Number) next3).intValue();
                if (i7 < arrayList4.size()) {
                    if (iIntValue2 < ((Number) arrayList4.get(i)).intValue()) {
                        return "同一次生命周期中，unselect在select的前面";
                    }
                    if (iIntValue2 > ((Number) arrayList4.get(i7)).intValue()) {
                        return "跨生命周期中，unselect在select后";
                    }
                }
                i = i7;
            }
            return null;
        }
        return "首个bind的index不是0";
    }

    public static void LJII(Function0 function0, Function0 function02) {
        if (function0 != null) {
            function0.invoke();
        }
        if (function02 != null) {
            function02.invoke();
        }
    }

    @JvmStatic
    public static final void LIZIZ(String str, String str2) {
        if (!AdALogLevelExp.LIZ(2)) {
            return;
        }
        if (((Boolean) EnableAdALogDebug2Info.LIZIZ.getValue()).booleanValue()) {
            LJIIIIZZ(str, str2);
            return;
        }
        LJI(new ALambdaS49S2000000_51(str, str2, 1), new ALambdaS49S2000000_51(str, str2, 2), new ALambdaS49S2000000_51(str, str2, 3));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ad_alog");
        sb.append(str);
        StringBuilderCache.release(sb);
        if (C017F.LIZ()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("D/");
            sb2.append(str);
            sb2.append(": ");
            sb2.append(str2);
            C0HL8.LIZ(StringBuilderCache.release(sb2));
        }
    }

    @JvmStatic
    public static final void LIZJ(String str, String str2) {
        if (!AdALogLevelExp.LIZ(5)) {
            return;
        }
        LJI(new ALambdaS49S2000000_51(str, str2, 4), new ALambdaS49S2000000_51(str, str2, 5), new ALambdaS49S2000000_51(str, str2, 6));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ad_alog");
        sb.append(str);
        StringBuilderCache.release(sb);
        if (C017F.LIZ()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("E/");
            sb2.append(str);
            sb2.append(": ");
            sb2.append(str2);
            C0HL8.LIZ(StringBuilderCache.release(sb2));
        }
    }

    @JvmStatic
    public static final void LJ(String str, Throwable th) {
        if (!AdALogLevelExp.LIZ(5)) {
            return;
        }
        LJI(new ALambdaS225S1100000_51(str, th, 9), new ALambdaS224S1100000_50(str, th, 6), new ALambdaS225S1100000_51(str, th, 10));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ad_alog");
        sb.append(str);
        StringBuilderCache.release(sb);
        th.getMessage();
        if (C017F.LIZ()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("E/");
            sb2.append(str);
            sb2.append(": \n");
            sb2.append(Log.getStackTraceString(th));
            C0HL8.LIZ(StringBuilderCache.release(sb2));
        }
    }

    @JvmStatic
    public static final void LJIIIIZZ(String str, String str2) {
        if (!AdALogLevelExp.LIZ(3)) {
            return;
        }
        LJI(new ALambdaS49S2000000_51(str, str2, 7), new ALambdaS49S2000000_51(str, str2, 8), new ALambdaS49S2000000_51(str, str2, 9));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ad_alog");
        sb.append(str);
        StringBuilderCache.release(sb);
        if (C017F.LIZ()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("I/");
            sb2.append(str);
            sb2.append(": ");
            sb2.append(str2);
            C0HL8.LIZ(StringBuilderCache.release(sb2));
        }
    }

    @JvmStatic
    public static final void LJIIJ(String str, String str2) {
        if (!AdALogLevelExp.LIZ(1)) {
            return;
        }
        LJI(new ALambdaS49S2000000_51(str, str2, 10), new ALambdaS49S2000000_51(str, str2, 11), new ALambdaS49S2000000_51(str, str2, 12));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ad_alog");
        sb.append(str);
        StringBuilderCache.release(sb);
        if (C017F.LIZ()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("V/");
            sb2.append(str);
            sb2.append(": ");
            sb2.append(str2);
            C0HL8.LIZ(StringBuilderCache.release(sb2));
        }
    }

    @JvmStatic
    public static final void LJIIJJI(String str, String str2) {
        if (!AdALogLevelExp.LIZ(4)) {
            return;
        }
        LJI(new ALambdaS49S2000000_51(str, str2, 13), new ALambdaS49S2000000_51(str, str2, 14), new ALambdaS49S2000000_51(str, str2, 15));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ad_alog");
        sb.append(str);
        StringBuilderCache.release(sb);
        if (C017F.LIZ()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("W/");
            sb2.append(str);
            sb2.append(": ");
            sb2.append(str2);
            C0HL8.LIZ(StringBuilderCache.release(sb2));
        }
    }

    public static void LIZ(String str, String str2) {
        Object objCreateFailure;
        String strOptString;
        String strOptString2;
        try {
            objCreateFailure = Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ad_component_trace_monitor", 31744, false));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.ba.log.adc22", "ena", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = bool;
        }
        if (((Boolean) objCreateFailure).booleanValue() && Intrinsics.areEqual(str, "component_trace") && str2 != null && str2.length() != 0) {
            try {
                JSONObject jSONObject = new JSONObject(str2);
                if (Intrinsics.areEqual(jSONObject.optString("report_method", "0"), "0") && (strOptString = jSONObject.optString("component_data", "")) != null && strOptString.length() != 0) {
                    JSONObject jSONObject2 = new JSONObject(strOptString);
                    Iterator<String> itKeys = jSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        if (!Intrinsics.areEqual(next, "AdFeedLifecycleDelegate")) {
                            JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject(next);
                            if (jSONObjectOptJSONObject != null) {
                                strOptString2 = jSONObjectOptJSONObject.optString("trace");
                            } else {
                                strOptString2 = null;
                            }
                            String strLJIIIZ = LJIIIZ(strOptString2);
                            if (strLJIIIZ != null) {
                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder.appendParam("error_component", next);
                                eventMapBuilderNewBuilder.appendParam("error_trace", strOptString2);
                                eventMapBuilderNewBuilder.appendParam("creative_id", jSONObject.optString("creative_id", ""));
                                eventMapBuilderNewBuilder.appendParam("ad_id", jSONObject.optString("ad_id", ""));
                                eventMapBuilderNewBuilder.appendParam("group_id", jSONObject.optString("group_id", ""));
                                eventMapBuilderNewBuilder.appendParam("error_msg", strLJIIIZ);
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("ad_component_trace_error", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ad.base.log.AdALogHelper", "com.ss.android.ugc.aweme.ad.base.log.AdALogHelper", "checkAdTrace", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "0");
                                return;
                            }
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.ba.log.ada3", "chadtra1", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e, "checkAdTrace Error");
            }
        }
    }

    @JvmStatic
    public static final void LIZLLL(String str, String str2, Throwable th) {
        String message;
        if (!AdALogLevelExp.LIZ(5)) {
            return;
        }
        LJI(new ALambdaS84S2100000_51(str, str2, th, 0), new ALambdaS78S2100000_40(str, str2, th, 0), new ALambdaS84S2100000_51(str, str2, th, 1));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ad_alog");
        sb.append(str);
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        if (th == null || (message = th.getMessage()) == null) {
            message = "";
        }
        sb2.append(message);
        sb2.append(" \n ");
        sb2.append(str2);
        StringBuilderCache.release(sb2);
        if (C017F.LIZ()) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("E/");
            sb3.append(str);
            sb3.append(": ");
            sb3.append(str2);
            sb3.append("\n ");
            sb3.append(Log.getStackTraceString(th));
            C0HL8.LIZ(StringBuilderCache.release(sb3));
        }
    }

    public static void LJI(final Function0 function0, Function0 function02, final Function0 function03) {
        Object objCreateFailure;
        if (!((Boolean) AdALogHelperSettings.LIZ.getValue()).booleanValue()) {
            LJII(function02, function03);
            return;
        }
        Lazy<ALog.LogInstance> lazy = LIZIZ;
        if (lazy.isInitialized() && lazy.getValue() == null) {
            LJII(function02, function03);
            return;
        }
        if (lazy.isInitialized() && ((Boolean) EnableAdALogThreadDisable.LIZIZ.getValue()).booleanValue()) {
            LJII(function0, function03);
            return;
        }
        if (EnableAdALogQueueOpt.LIZ()) {
            try {
                LJFF();
                LIZJ.put(new Pair<>(function0, function03));
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.ba.log.ada3", "enssafalr", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                ((ExecutorService) LIZ.getValue()).execute(new Runnable() { // from class: X.1Gvi
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Lazy lazy2 = AdALogHelper.LIZ;
                        AdALogHelper.LJII(function0, function03);
                    }
                });
            }
            Result.m1865boximpl(objCreateFailure);
            return;
        }
        ((ExecutorService) LIZ.getValue()).execute(new Runnable() { // from class: X.1Gvj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Lazy lazy2 = AdALogHelper.LIZ;
                AdALogHelper.LJII(function0, function03);
            }
        });
    }
}
