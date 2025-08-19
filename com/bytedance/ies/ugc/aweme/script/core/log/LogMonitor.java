package com.bytedance.ies.ugc.aweme.script.core.log;

import X.C1868830ycg;
import X.C1869040yd1;
import X.InterfaceC1869030yd0;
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
    public static final C1869040yd1 Companion = new Object() { // from class: X.0yd1
    };
    public final JSONObject commonInfos;
    public final boolean debugSwitch;
    public final CopyOnWriteArrayList<InterfaceC1869030yd0> iLogs;
    public final ThreadPoolExecutor tempoThreadPoolExecutor;

    public final boolean getDebugSwitch() {
        return this.debugSwitch;
    }

    public final ThreadPoolExecutor getTempoThreadPoolExecutor() {
        return this.tempoThreadPoolExecutor;
    }

    public final void addILog(InterfaceC1869030yd0 interfaceC1869030yd0) {
        if (interfaceC1869030yd0 != null) {
            this.iLogs.add(interfaceC1869030yd0);
        }
    }

    public final void addILogs(Collection<? extends InterfaceC1869030yd0> collection) {
        if (collection != null) {
            this.iLogs.addAll(collection);
        }
    }

    public final void logExpressionDebug(Function0<String> msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        logDebug("expression", msg);
    }

    public final void logLoadDebug(Function0<String> msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        logDebug(TrackLoadSettingsAtom.TYPE, msg);
    }

    public final void logTempoBridgeDebug(Function0<String> msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        logDebug("method", msg);
    }

    public final void updateCommonInfo(Pair<String, String>... params) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        for (Pair<String, String> pair : params) {
            this.commonInfos.put((String) pair.first, pair.second);
        }
    }

    private final JSONObject mergeParams(List<Pair<String, String>> list) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.commonInfos));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                jSONObject.put((String) pair.first, pair.second);
            }
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.scr8.co.log.LogMonitor", "merp", "java/lang/Exception", ProfileManager.VERSION);
            return new JSONObject();
        }
    }

    public LogMonitor(boolean z, ThreadPoolExecutor tempoThreadPoolExecutor) {
        Intrinsics.checkNotNullParameter(tempoThreadPoolExecutor, "tempoThreadPoolExecutor");
        this.debugSwitch = z;
        this.tempoThreadPoolExecutor = tempoThreadPoolExecutor;
        this.commonInfos = new JSONObject();
        this.iLogs = new CopyOnWriteArrayList<>();
    }

    public final void logDebug(String tag, Function0<String> msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (!this.debugSwitch) {
            return;
        }
        Thread it = ThreadMethodProxy.currentThread();
        Intrinsics.checkNotNullExpressionValue(it, "it");
        String name = it.getName();
        Intrinsics.checkNotNullExpressionValue(name, "it.name");
        final ALambdaS102S1300000_37 aLambdaS102S1300000_37 = new ALambdaS102S1300000_37(this, tag, msg, new C1868830ycg(name, it.getId()), 1);
        this.tempoThreadPoolExecutor.execute(new Runnable() { // from class: X.0lDF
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

    public final void logTempoBridgeError(int i, String msg, Pair<String, String>... params) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(params, "params");
        logError("method", i, msg, (Pair[]) Arrays.copyOf(params, params.length));
    }

    public final void logTempoBridgeInfo(int i, String msg, Pair<String, String>... params) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(params, "params");
        logInfo("method", i, msg, (Pair[]) Arrays.copyOf(params, params.length));
    }

    public final void logTempoBridgeWarn(int i, String msg, Pair<String, String>... params) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(params, "params");
        logWarn("method", i, msg, (Pair[]) Arrays.copyOf(params, params.length));
    }

    public final void logError(String tag, int i, String msg, Pair<String, String>... params) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(params, "params");
        Thread it = ThreadMethodProxy.currentThread();
        Intrinsics.checkNotNullExpressionValue(it, "it");
        String name = it.getName();
        Intrinsics.checkNotNullExpressionValue(name, "it.name");
        final ALambdaS5S2301000_37 aLambdaS5S2301000_37 = new ALambdaS5S2301000_37(this, tag, i, params, msg, new C1868830ycg(name, it.getId()), 0);
        this.tempoThreadPoolExecutor.execute(new Runnable() { // from class: X.0lDG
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
        Thread it = ThreadMethodProxy.currentThread();
        Intrinsics.checkNotNullExpressionValue(it, "it");
        String name = it.getName();
        Intrinsics.checkNotNullExpressionValue(name, "it.name");
        final ALambdaS5S2301000_37 aLambdaS5S2301000_37 = new ALambdaS5S2301000_37(this, tag, i, params, msg, new C1868830ycg(name, it.getId()), 1);
        this.tempoThreadPoolExecutor.execute(new Runnable() { // from class: X.0lDH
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
        Thread it = ThreadMethodProxy.currentThread();
        Intrinsics.checkNotNullExpressionValue(it, "it");
        String name = it.getName();
        Intrinsics.checkNotNullExpressionValue(name, "it.name");
        final ALambdaS5S2301000_37 aLambdaS5S2301000_37 = new ALambdaS5S2301000_37(this, tag, i, params, msg, new C1868830ycg(name, it.getId()), 2);
        this.tempoThreadPoolExecutor.execute(new Runnable() { // from class: X.0lDI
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
