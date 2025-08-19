package com.bytedance.ies.android.loki_component;

import X.AbstractC1574710qyI;
import X.C12ZD;
import X.C1517800pUV;
import X.C1519210pWm;
import X.C1519420pX7;
import X.C1553790qQY;
import X.C1574080qxH;
import X.C1574420qxp;
import X.C1574430qxq;
import X.C1574880qyZ;
import X.InterfaceC1553780qQX;
import X.InterfaceC1574910qyc;
import X.InterfaceC1575030qyo;
import X.InterfaceC21510018zv;
import X.RunnableC1575000qyl;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.android.dynamic.LiveDynamicPageFetchType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.loki_api.component.IComponentView;
import com.bytedance.ies.android.loki_api.model.LokiComponentData;
import com.bytedance.ies.android.loki_api.model.LokiLayoutParams;
import com.bytedance.ies.android.loki_base.ILokiContextHolder;
import com.bytedance.ies.android.loki_base.LokiComponentContextHolder;
import com.bytedance.ies.android.loki_base.monitor.LokiComponentMonitorSession;
import com.bytedance.ies.android.loki_component.locator.LokiLayoutModifier;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS556S0200000_31;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class LokiComponent implements InterfaceC21510018zv {
    public volatile boolean LIZ;
    public boolean LIZIZ;
    public IComponentView LIZJ;
    public boolean LIZLLL;
    public String LJ;
    public LokiComponentContextHolder LJFF;
    public InterfaceC1575030qyo LJI;
    public final RunnableC1575000qyl LJII;
    public final ILokiContextHolder LJIIIIZZ;
    public LokiComponentData LJIIIZ;

    @Override // X.InterfaceC21510018zv
    public final LokiComponentData LJIIIZ() {
        return this.LJIIIZ;
    }

    @Override // X.InterfaceC21510018zv
    public final boolean LJII() {
        if (this.LIZ && this.LIZIZ) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC21510018zv
    public final C1574080qxH getComponentConfig() {
        C1574080qxH c1574080qxHLJIIJJI = this.LJIIIIZZ.LJIIJJI();
        if (c1574080qxHLJIIJJI == null) {
            return C1574080qxH.LJI;
        }
        return c1574080qxHLJIIJJI;
    }

    @Override // X.InterfaceC21510018zv
    public final void render() {
        C1517800pUV.LIZIZ(new ALambdaS862S0100000_31(this, 135));
    }

    @Override // X.InterfaceC21510018zv
    public final boolean LIZIZ() {
        LokiLayoutParams layout;
        LokiLayoutParams layout2 = this.LJIIIZ.getLayout();
        if (layout2 == null || layout2.getRenderMode() != 1 || (layout = this.LJIIIZ.getLayout()) == null || layout.getRenderDelayTime() <= 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC21510018zv
    public final void LIZJ() {
        int renderDelayTime;
        TransmitHandler transmitHandler = C1517800pUV.LIZ;
        RunnableC1575000qyl runnableC1575000qyl = this.LJII;
        LokiLayoutParams layout = this.LJIIIZ.getLayout();
        if (layout != null) {
            renderDelayTime = layout.getRenderDelayTime();
        } else {
            renderDelayTime = 0;
        }
        transmitHandler.postDelayed(runnableC1575000qyl, renderDelayTime);
    }

    @Override // X.InterfaceC21510018zv
    public final boolean LJIIIIZZ() {
        LokiLayoutParams layout = this.LJIIIZ.getLayout();
        if (layout != null && layout.getRenderMode() == 2) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC21510018zv
    public final IComponentView LJIIJ() {
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            LJIIL();
        }
        return this.LIZJ;
    }

    @Override // X.InterfaceC21510018zv
    public final void LJIIJJI() {
        LokiLayoutParams layout = this.LJIIIZ.getLayout();
        if (layout != null) {
            onEvent(new C1574430qxq(layout));
        }
    }

    public final void LJIIL() {
        if (!this.LIZ) {
            synchronized (this) {
                if (!this.LIZ) {
                    LJIILIIL();
                }
            }
        }
    }

    @Override // X.InterfaceC21510018zv
    public final boolean LIZ() {
        LokiLayoutParams layout = this.LJIIIZ.getLayout();
        if (layout == null || layout.getRenderMode() != 0) {
            LokiLayoutParams layout2 = this.LJIIIZ.getLayout();
            if (layout2 != null && layout2.getRenderMode() == 1) {
                LokiLayoutParams layout3 = this.LJIIIZ.getLayout();
                if (layout3 != null && layout3.getRenderDelayTime() != 0) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }

    @Override // X.InterfaceC21510018zv
    public final void destroy() {
        String failReason;
        IComponentView iComponentView = this.LIZJ;
        if (iComponentView != null) {
            failReason = iComponentView.getFailReason();
        } else {
            failReason = null;
        }
        this.LJ = failReason;
        this.LIZLLL = false;
        InterfaceC1553780qQX interfaceC1553780qQX = (InterfaceC1553780qQX) C1519210pWm.LIZ(InterfaceC1553780qQX.class);
        if (interfaceC1553780qQX != null) {
            this.LJIIIZ.getComponentId();
            interfaceC1553780qQX.LIZIZ();
        }
        C1517800pUV.LIZIZ(new ALambdaS862S0100000_31(this, 132));
    }

    public final void LJIILJJIL() {
        C1553790qQY c1553790qQYLIZLLL = this.LJIIIIZZ.LIZLLL();
        if (c1553790qQYLIZLLL != null) {
            C1519420pX7 c1519420pX7LIZ = c1553790qQYLIZLLL.LIZ(Integer.valueOf(this.LJIIIZ.getComponentType()), this.LJIIIZ.getComponentId(), "async_create_component_result", this.LJIIIZ.getTemplateUrl());
            c1519420pX7LIZ.LIZ(Boolean.valueOf(this.LIZ), "is_init");
            Thread threadCurrentThread = ThreadMethodProxy.currentThread();
            Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
            Intrinsics.checkNotNullExpressionValue(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "Looper.getMainLooper()");
            c1519420pX7LIZ.LIZ(Boolean.valueOf(Intrinsics.areEqual(threadCurrentThread, ThreadMethodProxy.getLooperThread(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper))), "is_main_thread");
            c1519420pX7LIZ.LIZJ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILIIL() {
        /*
            Method dump skipped, instructions count: 428
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.android.loki_component.LokiComponent.LJIILIIL():void");
    }

    @Override // X.InterfaceC21510018zv
    public final boolean LIZLLL(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return Intrinsics.areEqual(this.LJIIIZ.getType(), type);
    }

    @Override // X.InterfaceC21510018zv
    public final void setGlobalProps(Map<String, ? extends Object> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        IComponentView iComponentView = this.LIZJ;
        if (iComponentView != null) {
            iComponentView.setGlobalProps(data);
        }
    }

    @Override // X.InterfaceC21510018zv
    public final void LJFF(Function2<? super Boolean, ? super String, Unit> resultCallback) {
        Intrinsics.checkNotNullParameter(resultCallback, "resultCallback");
        Boolean boolValueOf = Boolean.valueOf(this.LIZLLL);
        String failReason = this.LJ;
        if (failReason == null) {
            IComponentView iComponentView = this.LIZJ;
            if (iComponentView != null) {
                failReason = iComponentView.getFailReason();
            } else {
                failReason = null;
            }
        }
        resultCallback.invoke(boolValueOf, failReason);
    }

    @Override // X.InterfaceC21510018zv
    public final boolean LJI(Integer num) {
        if (num == null) {
            return false;
        }
        num.intValue();
        if (this.LJIIIZ.getComponentIndex() != num.intValue()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC21510018zv
    public final void LJ(Function2<? super Boolean, ? super String, Unit> function2) {
        int iLJIILLIIL;
        C12ZD c12zd = C12ZD.LIZLLL;
        C1574880qyZ c1574880qyZLIZ = c12zd.LIZ();
        if (c1574880qyZLIZ != null && c1574880qyZLIZ.LJIILJJIL()) {
            int componentType = 1 << this.LJIIIZ.getComponentType();
            C1574880qyZ c1574880qyZLIZ2 = c12zd.LIZ();
            if (c1574880qyZLIZ2 != null) {
                iLJIILLIIL = c1574880qyZLIZ2.LJIILLIIL();
            } else {
                iLJIILLIIL = 0;
            }
            if ((iLJIILLIIL & componentType) == componentType) {
                C1517800pUV.LIZ(new ALambdaS556S0200000_31(this, function2, 23));
                return;
            } else {
                C1517800pUV.LIZIZ(new ALambdaS556S0200000_31(this, function2, 24));
                return;
            }
        }
        C1517800pUV.LIZIZ(new ALambdaS850S0100000_19(function2, (Function2<? super LiveDynamicPageFetchType, ? super Function0<Unit>, Unit>) 57));
    }

    @Override // X.InterfaceC21510018zv
    public <T> void onEvent(AbstractC1574710qyI<T> event) {
        IComponentView iComponentView;
        InterfaceC1575030qyo interfaceC1575030qyo;
        InterfaceC1574910qyc interfaceC1574910qycLIZJ;
        LokiComponentMonitorSession componentMonitorSession;
        Intrinsics.checkNotNullParameter(event, "event");
        if ((event instanceof C1574420qxp) && Boolean.valueOf(((C1574420qxp) event).LIZ).booleanValue() && !this.LIZLLL) {
            this.LIZLLL = true;
            this.LJIIIIZZ.LJIIIIZZ().LIZJ(this);
            LokiComponentContextHolder lokiComponentContextHolder = this.LJFF;
            if (lokiComponentContextHolder != null && (componentMonitorSession = lokiComponentContextHolder.getComponentMonitorSession()) != null) {
                componentMonitorSession.LJJIIJ.LIZ(componentMonitorSession.LJJIII, componentMonitorSession.LJJIFFI, "show_finish", componentMonitorSession.LJJII).LIZJ();
                componentMonitorSession.LJIIL.add("show_finish");
            }
        }
        if (LokiLayoutModifier.LIZJ.contains(event.getClass()) && (iComponentView = this.LIZJ) != null && (interfaceC1575030qyo = this.LJI) != null && (interfaceC1574910qycLIZJ = interfaceC1575030qyo.LIZJ()) != null) {
            interfaceC1574910qycLIZJ.LIZ(iComponentView, event);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0qyl] */
    public LokiComponent(ILokiContextHolder contextHolder, LokiComponentData componentData) {
        Intrinsics.checkNotNullParameter(contextHolder, "contextHolder");
        Intrinsics.checkNotNullParameter(componentData, "componentData");
        this.LJIIIIZZ = contextHolder;
        this.LJIIIZ = componentData;
        this.LJII = new Runnable() { // from class: X.0qyl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.render();
            }
        };
    }

    @Override // X.InterfaceC21510018zv
    public final void updateData(String businessData, Map<String, Object> map) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(businessData, "businessData");
        this.LJIIIZ.setBusinessData(businessData);
        this.LJIIIZ.setHostData(map);
        IComponentView iComponentView = this.LIZJ;
        if (iComponentView != null) {
            iComponentView.updateData(businessData, map);
        }
        try {
            objCreateFailure = new JSONObject(businessData);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.a.lok24.lok1", "ud", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1873isSuccessimpl(objCreateFailure)) {
            setGlobalProps(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("lynx_raw_data", objCreateFailure)));
        }
    }
}
