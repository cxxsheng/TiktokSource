package com.bytedance.locallife.tempo2.log;

import X.C1869220ydJ;
import X.C1869230ydK;
import X.InterfaceC1869210ydI;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS102S1300000_37;
import kotlin.jvm.internal.ALambdaS5S2301000_37;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class LogMonitor {
    public static final C1869220ydJ Companion = new Object() { // from class: X.0ydJ
    };
    public final JSONObject commonInfo;
    public final boolean debugSwitch;
    public final CopyOnWriteArrayList<InterfaceC1869210ydI> iLogs;
    public final ThreadPoolExecutor tempoThreadPoolExecutor;

    public final boolean getDebugSwitch() {
        return this.debugSwitch;
    }

    public final void addILog(InterfaceC1869210ydI interfaceC1869210ydI) {
        if (interfaceC1869210ydI == null) {
            return;
        }
        this.iLogs.add(interfaceC1869210ydI);
    }

    public final void addILogs(Collection<? extends InterfaceC1869210ydI> collection) {
        if (collection == null) {
            return;
        }
        this.iLogs.addAll(collection);
    }

    public final void logExpressionDebug(Function0<String> msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        logDebug("expression", msg);
    }

    public final void logLoadDebug(Function0<String> msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        logDebug(TrackLoadSettingsAtom.TYPE, msg);
    }

    public final void logVMDebug(Function0<String> msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        logDebug("vm", msg);
    }

    public final void updateCommonInfo(Pair<String, String>... params) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        for (Pair<String, String> pair : params) {
            this.commonInfo.put((String) pair.first, pair.second);
        }
    }

    private final JSONObject mergeParams(List<Pair<String, String>> list) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.commonInfo));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                jSONObject.put((String) pair.first, pair.second);
            }
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.tempo2.log.LogMonitor", "merp", "java/lang/Exception", ProfileManager.VERSION);
            return new JSONObject();
        }
    }

    public LogMonitor(boolean z, ThreadPoolExecutor tempoThreadPoolExecutor) {
        Intrinsics.checkNotNullParameter(tempoThreadPoolExecutor, "tempoThreadPoolExecutor");
        this.debugSwitch = z;
        this.tempoThreadPoolExecutor = tempoThreadPoolExecutor;
        this.commonInfo = new JSONObject();
        this.iLogs = new CopyOnWriteArrayList<>();
    }

    public final void logDebug(String tag, Function0<String> msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (!this.debugSwitch) {
            return;
        }
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        String name = threadCurrentThread.getName();
        Intrinsics.checkNotNullExpressionValue(name, "it.name");
        final ALambdaS102S1300000_37 aLambdaS102S1300000_37 = new ALambdaS102S1300000_37(this, (LogMonitor) tag, (String) msg, (Function0<String>) new C1869230ydK(name, threadCurrentThread.getId()), (C1869230ydK) 2);
        this.tempoThreadPoolExecutor.execute(new Runnable() { // from class: X.0JaT
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                aLambdaS102S1300000_37.invoke();
            }
        });
    }

    public final void logExpressionError(int i, String msg, Pair<String, String>... params) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(params, "params");
        logError("expression", i, msg, (Pair[]) Arrays.copyOf(params, params.length));
    }

    public final void logExpressionInfo(int i, String msg, Pair<String, String>... params) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(params, "params");
        logInfo("expression", i, msg, (Pair[]) Arrays.copyOf(params, params.length));
    }

    public final void logExpressionWarn(int i, String msg, Pair<String, String>... params) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(params, "params");
        logWarn("expression", i, msg, (Pair[]) Arrays.copyOf(params, params.length));
    }

    public final void logLoadError(int i, String msg, Pair<String, String>... params) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(params, "params");
        logError(TrackLoadSettingsAtom.TYPE, i, msg, (Pair[]) Arrays.copyOf(params, params.length));
    }

    public final void logLoadInfo(int i, String msg, Pair<String, String>... params) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(params, "params");
        logInfo(TrackLoadSettingsAtom.TYPE, i, msg, (Pair[]) Arrays.copyOf(params, params.length));
    }

    public final void logLoadWarn(int i, String msg, Pair<String, String>... params) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(params, "params");
        logWarn(TrackLoadSettingsAtom.TYPE, i, msg, (Pair[]) Arrays.copyOf(params, params.length));
    }

    public final void logPreloadError(int i, String msg, Pair<String, String>... params) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(params, "params");
        logError("preload", i, msg, (Pair[]) Arrays.copyOf(params, params.length));
    }

    public final void logUpdateError(int i, String msg, Pair<String, String>... params) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(params, "params");
        logError("update", i, msg, (Pair[]) Arrays.copyOf(params, params.length));
    }

    public final void logVMError(int i, String msg, Pair<String, String>... params) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(params, "params");
        logError("vm", i, msg, (Pair[]) Arrays.copyOf(params, params.length));
    }

    public final void logVMInfo(int i, String msg, Pair<String, String>... params) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(params, "params");
        logInfo("vm", i, msg, (Pair[]) Arrays.copyOf(params, params.length));
    }

    public final void logVMWarn(int i, String msg, Pair<String, String>... params) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(params, "params");
        logWarn("vm", i, msg, (Pair[]) Arrays.copyOf(params, params.length));
    }

    public final void logError(String tag, int i, String msg, Pair<String, String>... params) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(params, "params");
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        String name = threadCurrentThread.getName();
        Intrinsics.checkNotNullExpressionValue(name, "it.name");
        final ALambdaS5S2301000_37 aLambdaS5S2301000_37 = new ALambdaS5S2301000_37(this, (LogMonitor) tag, (String) i, (int) params, (Pair<String, String>[]) msg, (String) new C1869230ydK(name, threadCurrentThread.getId()), (C1869230ydK) 3);
        this.tempoThreadPoolExecutor.execute(new Runnable() { // from class: X.0JaU
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                aLambdaS5S2301000_37.invoke();
            }
        });
    }

    public final void logInfo(String tag, int i, String msg, Pair<String, String>... params) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(params, "params");
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        String name = threadCurrentThread.getName();
        Intrinsics.checkNotNullExpressionValue(name, "it.name");
        final ALambdaS5S2301000_37 aLambdaS5S2301000_37 = new ALambdaS5S2301000_37(this, (LogMonitor) tag, (String) i, (int) params, (Pair<String, String>[]) msg, (String) new C1869230ydK(name, threadCurrentThread.getId()), (C1869230ydK) 4);
        this.tempoThreadPoolExecutor.execute(new Runnable() { // from class: X.0JaV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                aLambdaS5S2301000_37.invoke();
            }
        });
    }

    public final void logWarn(String tag, int i, String msg, Pair<String, String>... params) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(params, "params");
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        String name = threadCurrentThread.getName();
        Intrinsics.checkNotNullExpressionValue(name, "it.name");
        final ALambdaS5S2301000_37 aLambdaS5S2301000_37 = new ALambdaS5S2301000_37(this, (LogMonitor) tag, (String) i, (int) params, (Pair<String, String>[]) msg, (String) new C1869230ydK(name, threadCurrentThread.getId()), (C1869230ydK) 5);
        this.tempoThreadPoolExecutor.execute(new Runnable() { // from class: X.0JaW
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                aLambdaS5S2301000_37.invoke();
            }
        });
    }

    public final void mergeParams(String str, int i, String str2, Pair<String, String>[] pairArr, Function1<? super JSONObject, Unit> function1) {
        List<Pair<String, String>> mutableList = ArraysKt___ArraysKt.toMutableList(pairArr);
        mutableList.add(new Pair<>("code", String.valueOf(i)));
        mutableList.add(new Pair<>("tag", str));
        mutableList.add(new Pair<>("type", str2));
        function1.invoke(mergeParams(mutableList));
    }
}
