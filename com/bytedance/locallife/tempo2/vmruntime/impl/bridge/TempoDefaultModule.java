package com.bytedance.locallife.tempo2.vmruntime.impl.bridge;

import X.C1516910pT4;
import X.C1516920pT5;
import X.C1517100pTN;
import X.C1517110pTO;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.tempo2.TempoView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vmsdk.jsbridge.JSMethod;
import com.bytedance.vmsdk.jsbridge.utils.Callback;
import com.bytedance.vmsdk.jsbridge.utils.JavaOnlyMap;
import com.bytedance.vmsdk.jsbridge.utils.ReadableMap;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS20S0300100_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class TempoDefaultModule extends TempoBaseModule {
    public static final C1517110pTO Companion = new Object() { // from class: X.0pTO
    };
    public final WeakReference<TempoView> tempoView;

    /* JADX WARN: Illegal instructions before constructor call */
    public TempoDefaultModule(Context context, Object params) {
        TempoView tempoView;
        C1517100pTN c1517100pTN;
        C1517100pTN c1517100pTN2;
        WeakReference<TempoView> weakReference;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        boolean z = params instanceof C1517100pTN;
        WeakReference<TempoView> weakReference2 = null;
        if (z && (c1517100pTN2 = (C1517100pTN) params) != null && (weakReference = c1517100pTN2.LIZ) != null) {
            tempoView = weakReference.get();
        } else {
            tempoView = null;
        }
        super(tempoView, context);
        if (z && (c1517100pTN = (C1517100pTN) params) != null) {
            weakReference2 = c1517100pTN.LIZ;
        }
        this.tempoView = weakReference2;
    }

    @JSMethod
    public final void updateData(ReadableMap data, Callback updateCallback) {
        TempoView tempoView;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(updateCallback, "updateCallback");
        long jCurrentTimeMillis = System.currentTimeMillis();
        WeakReference<TempoView> weakReference = this.tempoView;
        if (weakReference != null && (tempoView = weakReference.get()) != null) {
            C1516920pT5.LIZ.getClass();
            Map mapLIZIZ = C1516910pT4.LIZIZ((JavaOnlyMap) data);
            TempoView.LJIJJLI(tempoView, mapLIZIZ, null, new ALambdaS20S0300100_31(updateCallback, this, jCurrentTimeMillis, mapLIZIZ, 2), new ALambdaS20S0300100_31(updateCallback, this, jCurrentTimeMillis, mapLIZIZ, 3), true, null, 32);
        } else {
            updateCallback.invoke(101);
            if (getDevToolHelper() == null) {
                return;
            }
            C1516920pT5.LIZ.getClass();
            TempoBaseModule.syncToDevTool$default(this, "updateData", jCurrentTimeMillis, C1516910pT4.LIZIZ((JavaOnlyMap) data), 101, null, null, 48, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.util.ArrayList] */
    @JSMethod
    public final void invokeUI(ReadableMap data, Callback callback) {
        TempoView tempoView;
        Object obj;
        Object objEmptyList;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(callback, "callback");
        long jCurrentTimeMillis = System.currentTimeMillis();
        WeakReference<TempoView> weakReference = this.tempoView;
        if (weakReference != null) {
            tempoView = weakReference.get();
        } else {
            tempoView = null;
        }
        if (tempoView == null) {
            callback.invoke(101, "can't find view");
            if (getDevToolHelper() != null) {
                C1516920pT5.LIZ.getClass();
                TempoBaseModule.syncToDevTool$default(this, "invokeUI", jCurrentTimeMillis, C1516910pT4.LIZIZ((JavaOnlyMap) data), 101, null, null, 48, null);
                return;
            }
            return;
        }
        C1516920pT5.LIZ.getClass();
        Map<String, ? extends Object> mapLIZIZ = C1516910pT4.LIZIZ((JavaOnlyMap) data);
        Object obj2 = ((LinkedHashMap) mapLIZIZ).get("params");
        try {
            if (obj2 instanceof List) {
                Iterable iterable = (Iterable) obj2;
                objEmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
                for (Object obj3 : iterable) {
                    Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
                    objEmptyList.add(tempoView.LJIIJ((Map) obj3));
                }
            } else {
                objEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            Result.m1866constructorimpl(objEmptyList);
            obj = objEmptyList;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.tempo2.vmruntime.im.br.TempoDefaultModule", "invokeUI", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(obj);
        if (thM1869exceptionOrNullimpl == null) {
            List list = (List) obj;
            C1516920pT5.LIZ.getClass();
            callback.invoke(0, C1516910pT4.LJ(list));
            syncToDevTool("invokeUI", jCurrentTimeMillis, mapLIZIZ, 0, null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("res", list)));
            return;
        }
        callback.invoke(100, thM1869exceptionOrNullimpl.getMessage());
        TempoBaseModule.syncToDevTool$default(this, "invokeUI", jCurrentTimeMillis, mapLIZIZ, 100, null, null, 48, null);
    }

    @JSMethod
    public final void setData(String componentId, ReadableMap data, Callback updateCallback) {
        TempoView tempoView;
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(updateCallback, "updateCallback");
        long jCurrentTimeMillis = System.currentTimeMillis();
        WeakReference<TempoView> weakReference = this.tempoView;
        if (weakReference != null && (tempoView = weakReference.get()) != null) {
            if (tempoView != null) {
                C1516920pT5.LIZ.getClass();
                Map mapLIZIZ = C1516910pT4.LIZIZ((JavaOnlyMap) data);
                TempoView.LJIJJLI(tempoView, mapLIZIZ, null, new ALambdaS20S0300100_31(updateCallback, this, jCurrentTimeMillis, mapLIZIZ, 0), new ALambdaS20S0300100_31(updateCallback, this, jCurrentTimeMillis, mapLIZIZ, 1), true, componentId, 2);
                return;
            }
            return;
        }
        updateCallback.invoke(101);
        if (getDevToolHelper() == null) {
            return;
        }
        C1516920pT5.LIZ.getClass();
        TempoBaseModule.syncToDevTool$default(this, "updateData", jCurrentTimeMillis, C1516910pT4.LIZIZ((JavaOnlyMap) data), 101, null, null, 48, null);
    }
}
