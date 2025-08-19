package com.bytedance.android.monitorV2.lynx;

import X.C1527170pjc;
import X.C1546900qFR;
import X.C1547190qFu;
import X.C1563800qgh;
import X.C1GVW;
import X.C1GWI;
import X.C1GXJ;
import X.C2305641F6p;
import X.C2337721GVz;
import X.C2337951GWw;
import X.C2338221GXx;
import X.C2338311GYg;
import X.InterfaceC2292431EhS;
import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import com.bytedance.android.monitorV2.HybridMultiMonitor;
import com.bytedance.android.monitorV2.entity.ContainerBase;
import com.bytedance.android.monitorV2.entity.ContainerNativeInfo;
import com.bytedance.android.monitorV2.entity.CustomInfo;
import com.bytedance.android.monitorV2.entity.JsbErrorData;
import com.bytedance.android.monitorV2.entity.JsbInfoData;
import com.bytedance.android.monitorV2.entity.NativeCommon;
import com.bytedance.android.monitorV2.event.CommonEvent;
import com.bytedance.android.monitorV2.event.HybridEvent;
import com.bytedance.android.monitorV2.executor.HybridMonitorExecutor;
import com.bytedance.android.monitorV2.hybridSetting.Switches;
import com.bytedance.android.monitorV2.hybridSetting.entity.SwitchConfig;
import com.bytedance.android.monitorV2.logger.MonitorLog;
import com.bytedance.android.monitorV2.lynx.config.LynxViewMonitorConfig;
import com.bytedance.android.monitorV2.lynx.impl.LynxViewDataManager;
import com.bytedance.android.monitorV2.lynx.impl.LynxViewNavigationDataManager;
import com.bytedance.android.monitorV2.standard.ContainerDataCache;
import com.bytedance.android.monitorV2.standard.ContainerError;
import com.bytedance.android.monitorV2.standard.ContainerStandardAction;
import com.bytedance.android.monitorV2.standard.ContainerStandardApi;
import com.bytedance.android.monitorV2.util.ActivityUtil;
import com.bytedance.android.monitorV2.util.ConvertUtil;
import com.bytedance.android.monitorV2.util.ExceptionUtil;
import com.bytedance.android.monitorV2.webview.HybridMonitorDefault;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxView;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS167S0400000_51;
import kotlin.jvm.internal.ALambdaS324S0300000_51;
import kotlin.jvm.internal.ALambdaS576S0200000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class LynxViewMonitor implements ContainerStandardAction {
    public static final Companion Companion = new Companion();
    public static final LynxViewMonitor LIZ;
    public static final long LIZIZ;

    public static final class Companion {

        public enum ErrorCodeCategory {
            JSError(2),
            StaticError(3),
            LepusError(11);

            public final int mainNum;

            public final int getMainNum() {
                return this.mainNum;
            }

            ErrorCodeCategory(int i) {
                this.mainNum = i;
            }
        }

        public final LynxViewMonitor getINSTANCE() {
            return LynxViewMonitor.LIZ;
        }
    }

    @Override // com.bytedance.android.monitorV2.standard.ContainerStandardAction
    public final void handleCollectEvent(View view, String field, Object value) {
        Intrinsics.checkNotNullParameter(field, "field");
        Intrinsics.checkNotNullParameter(value, "value");
    }

    public LynxViewMonitor() {
        new InterfaceC2292431EhS() { // from class: X.1EhR
        };
        ContainerStandardApi.INSTANCE.registerAction("lynx", this);
    }

    public final SwitchConfig LIZIZ() {
        SwitchConfig switchConfig = HybridMultiMonitor.getInstance().getHybridSettingManager().getSwitch();
        Intrinsics.checkNotNullExpressionValue(switchConfig, "getInstance().hybridSettingManager.switch");
        return switchConfig;
    }

    static {
        C2338311GYg.LIZ.getClass();
        LIZ = C2338311GYg.LIZIZ;
        long j = 1000;
        LIZIZ = ((System.currentTimeMillis() * j) * j) - SystemClock.elapsedRealtimeNanos();
    }

    @Override // com.bytedance.android.monitorV2.standard.ContainerStandardAction
    public final C1546900qFR getUnifyInfo(View view) {
        C1546900qFR c1546900qFR;
        if ((view instanceof LynxView) && view != null) {
            LynxViewNavigationDataManager lynxViewNavigationDataManager = LynxViewDataManager.j.LIZ((LynxView) view, null).d;
            if (lynxViewNavigationDataManager == null || (c1546900qFR = lynxViewNavigationDataManager.q) == null) {
                return new C1546900qFR(new NativeCommon());
            }
            return c1546900qFR;
        }
        return new C1546900qFR(new NativeCommon());
    }

    public static void LIZLLL(LynxView lynxView, CustomInfo customInfo) {
        Intrinsics.checkNotNullParameter(customInfo, "customInfo");
        HybridMonitorExecutor.INSTANCE.post(new ALambdaS576S0200000_51(lynxView, customInfo, 34));
    }

    @Override // com.bytedance.android.monitorV2.standard.ContainerStandardAction
    public final void customReport(View view, CustomInfo customInfo) {
        LynxView lynxView;
        Intrinsics.checkNotNullParameter(customInfo, "customInfo");
        if (view instanceof LynxView) {
            lynxView = (LynxView) view;
        } else if (view == null) {
            lynxView = null;
        } else {
            MonitorLog.e("LynxViewMonitor", "customReport: view not match LynxView");
            return;
        }
        LIZLLL(lynxView, customInfo);
    }

    public final void LJI(LynxView lynxView, C1527170pjc errorData) {
        Intrinsics.checkNotNullParameter(errorData, "errorData");
        MonitorLog.i("LynxViewMonitor", "reportJsbFetchError");
        CommonEvent commonEventLIZ = C2337951GWw.LIZ("fetchError", errorData);
        boolean z = !LIZIZ().isLynxEnableFetch();
        commonEventLIZ.LJIIIIZZ(z, HybridEvent.TerminateType.SWITCH_OFF);
        if (z) {
            return;
        }
        LynxViewDataManager.j.LIZIZ(lynxView, commonEventLIZ);
        LynxViewDataManager.j.LIZJ(lynxView, commonEventLIZ, errorData.LJI, errorData.LJFF);
    }

    public final void reportJsbError(LynxView view, JsbErrorData errorData) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(errorData, "errorData");
        MonitorLog.i("LynxViewMonitor", "reportJsbError");
        try {
            CommonEvent commonEventLIZ = C2337951GWw.LIZ("jsbError", errorData);
            boolean zNot = Switches.lynxJsb.not();
            commonEventLIZ.LJIIIIZZ(zNot, HybridEvent.TerminateType.SWITCH_OFF);
            if (zNot) {
                return;
            }
            if (C1563800qgh.LIZJ && (!C1GWI.LIZ)) {
                LynxViewDataManager.j.LIZIZ(view, commonEventLIZ);
                LynxViewDataManager.j.LIZJ(view, commonEventLIZ, errorData.getErrorCode(), errorData.getErrorMessage());
            } else {
                commonEventLIZ.LJFF("jsb_error_extra", errorData.getExtra());
                HybridMonitorExecutor.INSTANCE.runOnUiThread(new ALambdaS324S0300000_51(view, commonEventLIZ, errorData, 18));
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.ly.lyn37", "rjsber", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void reportJsbInfo(LynxView view, JsbInfoData infoData) {
        LynxViewNavigationDataManager lynxViewNavigationDataManager;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(infoData, "infoData");
        C1GXJ c1gxj = LynxViewDataManager.j;
        if (C1563800qgh.LIZJ && (lynxViewNavigationDataManager = c1gxj.LIZ(view, null).d) != null && lynxViewNavigationDataManager.n && !ConvertUtil.isSampleForLynx("jsbPerf", lynxViewNavigationDataManager.f6994m)) {
            return;
        }
        MonitorLog.i("LynxViewMonitor", "reportJsbInfo");
        CommonEvent commonEventLIZ = C2337951GWw.LIZ("jsbPerf", infoData);
        boolean z = !LIZIZ().isLynxEnableJsb();
        commonEventLIZ.LJIIIIZZ(z, HybridEvent.TerminateType.SWITCH_OFF);
        if (z) {
            return;
        }
        LynxViewDataManager.j.LIZIZ(view, commonEventLIZ);
    }

    @Override // com.bytedance.android.monitorV2.standard.ContainerStandardAction
    public final void handleNativeInfo(View view, String type, JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        if (view instanceof LynxView) {
            LIZJ((LynxView) view, type, jsonObject);
        } else {
            MonitorLog.e("LynxViewMonitor", "handleNativeInfo: view not match LynxView");
        }
    }

    public static void LIZJ(LynxView view, String eventType, JSONObject inputJsonObject) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(inputJsonObject, "inputJsonObject");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleNativeInfo: eventTYpe: ");
        sb.append(eventType);
        MonitorLog.i("LynxViewMonitor", StringBuilderCache.release(sb));
        LynxViewDataManager.j.LIZIZ(view, C2337951GWw.LIZ(eventType, new C1GVW(eventType, inputJsonObject)));
    }

    public final void LIZ(LynxView view, String key, String o) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(o, "o");
        if (LynxViewDataManager.j.LIZ(view, null).b.LIZJ() && LIZIZ().isEnableMonitor() && LIZIZ().isLynxEnableMonitor()) {
            LynxViewDataManager.j.LIZ(view, null).LIZIZ().addContext(key, o);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0056, code lost:
    
        if (r5.s.LIZJ.get() != false) goto L12;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    @Override // com.bytedance.android.monitorV2.standard.ContainerStandardAction
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void getPerformance(android.view.View r7, int r8, kotlin.jvm.functions.Function1<? super org.json.JSONObject, kotlin.Unit> r9) {
        /*
            r6 = this;
            java.lang.String r0 = "performanceCallback"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            boolean r0 = r7 instanceof com.lynx.tasm.LynxView
            r1 = 0
            if (r0 == 0) goto L3c
            if (r7 == 0) goto L3c
            X.1GXJ r0 = com.bytedance.android.monitorV2.lynx.impl.LynxViewDataManager.j
            com.lynx.tasm.LynxView r7 = (com.lynx.tasm.LynxView) r7
            com.bytedance.android.monitorV2.lynx.impl.LynxViewDataManager r0 = r0.LIZ(r7, r1)
            r0.getClass()
            com.bytedance.android.monitorV2.lynx.impl.LynxViewNavigationDataManager r5 = r0.d
            if (r5 == 0) goto L30
            if (r8 == 0) goto L58
            r0 = 1
            r3 = 0
            if (r8 != r0) goto L45
            long r1 = r5.u
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 > 0) goto L4e
        L28:
            r5.v = r8
            r5.w = r9
        L2c:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L38
        L30:
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            r9.invoke(r0)
        L38:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L44
        L3c:
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            r9.invoke(r0)
        L44:
            return
        L45:
            r0 = 2
            if (r8 != r0) goto L28
            long r1 = r5.f6995t
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 <= 0) goto L28
        L4e:
            X.0qOC r0 = r5.s
            java.util.concurrent.atomic.AtomicBoolean r0 = r0.LIZJ
            boolean r0 = r0.get()
            if (r0 != 0) goto L28
        L58:
            org.json.JSONObject r0 = r5.LIZIZ()
            r9.invoke(r0)
            goto L2c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.monitorV2.lynx.LynxViewMonitor.getPerformance(android.view.View, int, kotlin.jvm.functions.Function1):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJFF(LynxView view, C2337721GVz lynxNativeErrorData, CommonEvent commonEvent) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(lynxNativeErrorData, "lynxNativeErrorData");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportError: errorCode: ");
        sb.append(lynxNativeErrorData.LIZIZ);
        MonitorLog.i("LynxViewMonitor", StringBuilderCache.release(sb));
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "nativeError";
        ALambdaS576S0200000_51 aLambdaS576S0200000_51 = new ALambdaS576S0200000_51(lynxNativeErrorData, (C2337721GVz) objectRef, (Ref.ObjectRef<String>) 35);
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = 201;
        new ALambdaS167S0400000_51(lynxNativeErrorData, (C2337721GVz) objectRef, (Ref.ObjectRef<String>) intRef, (Ref.IntRef) aLambdaS576S0200000_51, (Function0<Unit>) 12).invoke();
        String str3 = (String) objectRef.element;
        lynxNativeErrorData.eventType = str3;
        Intrinsics.checkNotNullParameter(str3, "<set-?>");
        commonEvent.LIZ = str3;
        commonEvent.LJIILL = lynxNativeErrorData;
        C1GXJ c1gxj = LynxViewDataManager.j;
        Intrinsics.checkNotNull(commonEvent);
        c1gxj.LIZIZ(view, commonEvent);
        LynxViewDataManager.j.LIZJ(view, commonEvent, lynxNativeErrorData.LIZIZ, lynxNativeErrorData.LIZJ);
        if (Intrinsics.areEqual(commonEvent.getEventType(), "js_exception") && !Intrinsics.areEqual(lynxNativeErrorData.LIZ, "lynx_error_custom") && (str = LynxViewDataManager.j.LIZ(view, null).b.LJI) != null && (str2 = lynxNativeErrorData.LIZJ) != null) {
            C1547190qFu.LIZ.LIZ(str).LJIILLIIL(new C2305641F6p(str2, intRef.element), null);
        }
    }

    @Override // com.bytedance.android.monitorV2.standard.ContainerStandardAction
    public final void handleContainerError(View view, String monitorId, ContainerBase base, ContainerError error) {
        Intrinsics.checkNotNullParameter(monitorId, "monitorId");
        Intrinsics.checkNotNullParameter(base, "base");
        Intrinsics.checkNotNullParameter(error, "error");
        MonitorLog.i("LynxViewMonitor", "reportContainerError, errorCode: " + error.getErrCode());
        CommonEvent commonEventLIZ = C2337951GWw.LIZ("containerError", new ContainerNativeInfo());
        commonEventLIZ.LJII = base;
        commonEventLIZ.LJIILLIIL = error.toContainerInfo();
        try {
            if (view == null) {
                new LynxViewMonitorConfig(error.getBiz(), new HybridMonitorDefault());
                C2338221GXx c2338221GXx = new C2338221GXx();
                c2338221GXx.virtualAid = error.getVirtualAid();
                c2338221GXx.LIZ = 999;
                Activity activityByContext = ActivityUtil.getActivityByContext((Context) null);
                if (activityByContext != null) {
                    c2338221GXx.nativePage = activityByContext.getClass().getName();
                }
                commonEventLIZ.LJFF = c2338221GXx;
                LynxViewDataManager.j.LIZIZ(null, commonEventLIZ);
                return;
            }
            commonEventLIZ.LJII(LynxViewDataManager.j.LIZ((LynxView) view, null).LIZIZ());
            commonEventLIZ.LJII = ContainerDataCache.INSTANCE.getContainerBaseByView(view);
            LynxViewDataManager.j.LIZIZ((LynxView) view, commonEventLIZ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.ly.lyn37", "hcon4er", "java/lang/Throwable", ProfileManager.VERSION);
            commonEventLIZ.onEventTerminated(HybridEvent.TerminateType.CATCH_EXCEPTION);
            ExceptionUtil.handleException(th);
        }
    }

    public static void LJ(LynxView lynxView, String str, String str2, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportCustom: eventType: ");
        sb.append(str);
        MonitorLog.i("LynxViewMonitor", StringBuilderCache.release(sb));
        CustomInfo.Builder builder = new CustomInfo.Builder(str);
        builder.setUrl(str2);
        builder.setCategory(jSONObject);
        builder.setMetric(jSONObject2);
        builder.setExtra(jSONObject3);
        builder.setTiming(null);
        builder.setCommon(jSONObject4);
        builder.setSample(i);
        CustomInfo customInfo = builder.build();
        Intrinsics.checkNotNullExpressionValue(customInfo, "customInfo");
        LIZLLL(lynxView, customInfo);
    }
}
