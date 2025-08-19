package com.bytedance.android.monitorV2.lynx.impl;

import X.C1554950qSQ;
import X.C155R;
import X.C1GXJ;
import X.C1GYN;
import X.C2337721GVz;
import X.C2337811GWi;
import X.C2337951GWw;
import X.C2338221GXx;
import android.net.Uri;
import android.view.View;
import com.bytedance.android.monitorV2.event.CommonEvent;
import com.bytedance.android.monitorV2.event.HybridEvent;
import com.bytedance.android.monitorV2.hybridSetting.Switches;
import com.bytedance.android.monitorV2.hybridSetting.entity.BidInfo;
import com.bytedance.android.monitorV2.logger.MonitorLog;
import com.bytedance.android.monitorV2.lynx.LynxViewMonitor;
import com.bytedance.android.monitorV2.lynx.config.LynxViewMonitorConfig;
import com.bytedance.android.monitorV2.util.JsonUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.LynxViewClient;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class LynxViewDataManager extends C1GYN implements View.OnAttachStateChangeListener {
    public static final C1GXJ j = new C1GXJ();
    public static final Lazy<LynxViewDataManager> k = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(55));
    public static final WeakHashMap<View, LynxViewDataManager> l = new WeakHashMap<>();

    /* renamed from: m, reason: collision with root package name */
    public static final WeakHashMap<View, LynxViewDataManager> f6993m = new WeakHashMap<>();
    public static final WeakHashMap<String, LynxViewDataManager> n = new WeakHashMap<>();
    public LynxViewMonitorConfig b;
    public WeakReference<LynxViewClient> c;
    public LynxViewNavigationDataManager d;
    public boolean e;
    public boolean f;
    public boolean g;
    public String h;
    public final Lazy i;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
    }

    public final C2338221GXx LIZIZ() {
        return (C2338221GXx) this.i.getValue();
    }

    public final LynxView LIZJ() {
        LynxView lynxView = this.a.get();
        if (lynxView == null) {
            MonitorLog.e("LynxViewDataManager", "get webView from weakRef: null");
        }
        return lynxView;
    }

    public final boolean LIZLLL() {
        if (Switches.monitor.isEnabled() && Switches.lynxMonitor.isEnabled() && this.b.LIZJ()) {
            return true;
        }
        return false;
    }

    public final void onDestroy() {
        if (!LIZLLL()) {
            return;
        }
        LynxView lynxViewLIZJ = LIZJ();
        if (lynxViewLIZJ != null) {
            LynxProxy.LIZ(lynxViewLIZJ);
        }
        LynxViewNavigationDataManager lynxViewNavigationDataManager = this.d;
        if (lynxViewNavigationDataManager != null) {
            lynxViewNavigationDataManager.onDestroy();
        }
        LynxView lynxViewLIZJ2 = LIZJ();
        if (lynxViewLIZJ2 != null) {
            lynxViewLIZJ2.removeOnAttachStateChangeListener(this);
        }
    }

    @Override // X.C1GYN
    public void onEventPost(HybridEvent event) {
        LynxViewNavigationDataManager lynxViewNavigationDataManager;
        Intrinsics.checkNotNullParameter(event, "event");
        if (LIZLLL() && (lynxViewNavigationDataManager = this.d) != null) {
            lynxViewNavigationDataManager.onEventPost(event);
        }
    }

    public LynxViewDataManager(LynxView lynxView) {
        LynxView lynxViewLIZJ;
        C155R c155r;
        super(lynxView);
        String DEFAULT = BidInfo.DEFAULT;
        Intrinsics.checkNotNullExpressionValue(DEFAULT, "DEFAULT");
        this.b = new LynxViewMonitorConfig(DEFAULT);
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 152));
        C1554950qSQ c1554950qSQ = C2337811GWi.LIZIZ;
        if ((c1554950qSQ != null && (c155r = (C155R) c1554950qSQ.LIZ(C155R.class)) != null && c155r.LIZJ()) || (lynxViewLIZJ = LIZJ()) == null) {
            return;
        }
        lynxViewLIZJ.addOnAttachStateChangeListener(this);
    }

    public final void LJ(C2337721GVz data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (!LIZLLL()) {
            return;
        }
        String str = LIZIZ().url;
        if (str == null || str.length() == 0) {
            LIZIZ().url = JsonUtils.safeOptStr(JsonUtils.safeToJsonOb(data.LIZJ), "url");
        }
        LynxView lynxViewLIZJ = LIZJ();
        if (lynxViewLIZJ != null) {
            LynxViewMonitor instance = LynxViewMonitor.Companion.getINSTANCE();
            CommonEvent commonEventLIZ = C2337951GWw.LIZ("nativeError", data);
            instance.getClass();
            LynxViewMonitor.LJFF(lynxViewLIZJ, data, commonEventLIZ);
        }
        int i = data.LIZIZ;
        if (i == 100 || i == 103) {
            if (this.d == null) {
                this.d = new LynxViewNavigationDataManager(this);
            }
            LynxViewNavigationDataManager lynxViewNavigationDataManager = this.d;
            if (lynxViewNavigationDataManager != null) {
                lynxViewNavigationDataManager.LJII(data);
            }
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Object objCreateFailure;
        LynxViewNavigationDataManager lynxViewNavigationDataManager;
        LynxView lynxView;
        Intrinsics.checkNotNullParameter(v, "v");
        if (!LIZLLL()) {
            return;
        }
        try {
            String templateUrl = null;
            if ((v instanceof LynxView) && (lynxView = (LynxView) v) != null) {
                templateUrl = lynxView.getTemplateUrl();
            }
            objCreateFailure = Boolean.valueOf(Intrinsics.areEqual(Uri.parse(templateUrl).getQueryParameter("disable_final_detect_when_detached"), ProfileManager.VERSION));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.ly.im.lyn53", "dis4fin3det1whdet2", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = bool;
        }
        if (!((Boolean) objCreateFailure).booleanValue() && (lynxViewNavigationDataManager = this.d) != null) {
            lynxViewNavigationDataManager.onDestroy();
        }
    }
}
