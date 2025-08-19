package com.bytedance.ies.android.loki_sheo;

import O.O;
import X.C1517800pUV;
import X.C1519230pWo;
import X.C1519400pX5;
import X.C1561200qcV;
import X.C1575300qzF;
import X.InterfaceC21510018zv;
import android.content.Context;
import android.view.View;
import com.bytedance.android.ad.sheo.SheoLifecycle;
import com.bytedance.android.ad.sheo.api.ISHEngine;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.loki_base.LokiComponentContextHolder;
import com.bytedance.ies.android.loki_base.init_params.LokiNativeDSLInitParams;
import com.bytedance.ies.android.loki_base.monitor.LokiComponentMonitorSession;
import com.bytedance.ies.android.loki_base.view.AbsNativeDSLRenderView;
import com.bytedance.ies.android.loki_sheo.LokiSheoView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.InputStream;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS207S1100000_31;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* loaded from: classes26.dex */
public final class LokiSheoView extends AbsNativeDSLRenderView {
    public ISHEngine LIZIZ;
    public View LIZJ;
    public final Lazy LIZLLL;
    public Function1<? super View, Unit> LJ;
    public String LJFF;
    public final C1575300qzF LJI;
    public final Context LJII;
    public final LokiNativeDSLInitParams LJIIIIZZ;

    @Override // com.bytedance.ies.android.loki_base.view.AbsNativeDSLRenderView
    public final String getTAG() {
        return this.LJFF;
    }

    @Override // com.bytedance.ies.android.loki_base.view.AbsNativeDSLRenderView
    public final View realView() {
        return this.LIZJ;
    }

    @Override // com.bytedance.ies.android.loki_base.view.AbsNativeDSLRenderView
    public final void destroy() {
        ISHEngine iSHEngine = this.LIZIZ;
        if (iSHEngine != null) {
            iSHEngine.release();
        }
    }

    @Override // com.bytedance.ies.android.loki_base.view.AbsNativeDSLRenderView
    public final void onHide() {
        LIZ(this, "SheoView隐藏");
    }

    @Override // com.bytedance.ies.android.loki_base.view.AbsNativeDSLRenderView
    public final void onShow() {
        LIZ(this, "SheoView展示");
    }

    @Override // com.bytedance.ies.android.loki_base.view.AbsNativeDSLRenderView
    public final void setTAG(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJFF = str;
    }

    @Override // com.bytedance.ies.android.loki_base.view.AbsNativeDSLRenderView
    public final void load(Function1<? super View, Unit> onLoadComplete) {
        InterfaceC21510018zv interfaceC21510018zv;
        Intrinsics.checkNotNullParameter(onLoadComplete, "onLoadComplete");
        LokiComponentMonitorSession componentMonitorSession = this.LJIIIIZZ.getContextHolder().getComponentMonitorSession();
        if (componentMonitorSession != null) {
            componentMonitorSession.loadTemplateStart();
        }
        LokiComponentContextHolder contextHolder = this.LJIIIIZZ.getContextHolder();
        C1519400pX5 c1519400pX5 = contextHolder.LIZ;
        if (c1519400pX5 != null && (interfaceC21510018zv = (InterfaceC21510018zv) c1519400pX5.LIZ(InterfaceC21510018zv.class)) != null) {
            contextHolder.LJ.LJIIIIZZ().onStartLoadTemplate(interfaceC21510018zv);
        }
        this.LJ = onLoadComplete;
        C1517800pUV.LIZ.post(new Runnable() { // from class: X.0wKl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LokiSheoView lokiSheoView = this.a;
                ((InterfaceC1574630qyA) lokiSheoView.LIZLLL.getValue()).LIZJ(new C1575270qzC(lokiSheoView), lokiSheoView.LJIIIIZZ.getTemplateUrl());
            }
        });
    }

    public final void LIZIZ(C1561200qcV c1561200qcV) {
        try {
            this.LJIIIIZZ.getContextHolder().LIZ(c1561200qcV.LIZLLL.transform());
            InputStream inputStreamLIZIZ = c1561200qcV.LIZIZ();
            if (inputStreamLIZIZ != null) {
                Throwable th = null;
                try {
                    byte[] bArr = new byte[inputStreamLIZIZ.available()];
                    inputStreamLIZIZ.read(bArr);
                    C1517800pUV.LIZIZ(new ALambdaS207S1100000_31(this, new String(bArr, Charsets.UTF_8), 11));
                    CloseableKt.closeFinally(inputStreamLIZIZ, null);
                } finally {
                }
            } else {
                logError("sheo resource stream is NULL");
                triggerDSLRenderDowngrade("sheo resource stream is NULL");
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ie.a.loki_sheo.LokiSheoView", "readResourceInfo", "java/lang/Throwable", ProfileManager.VERSION);
            logError(O.C("sheo resource transform error: ", th2.getMessage()));
            String message = th2.getMessage();
            if (message == null) {
                message = "sheo resource transform error";
            }
            triggerDSLRenderDowngrade(message);
        }
    }

    public static void LIZ(LokiSheoView lokiSheoView, String str) {
        C1519230pWo.LIZ(16, "sheo_component_process", str, lokiSheoView.LJIIIIZZ.getContextHolder().LJ.LJI(), null, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0qzF] */
    public LokiSheoView(Context context, LokiNativeDSLInitParams initParams) {
        super(initParams);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(initParams, "initParams");
        this.LJII = context;
        this.LJIIIIZZ = initParams;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 186));
        this.LJFF = "LokiSheoView";
        this.LJI = new SheoLifecycle() { // from class: X.0qzF
            @Override // com.bytedance.android.ad.sheo.SheoLifecycle
            public final void onLayoutFinish() {
            }

            @Override // com.bytedance.android.ad.sheo.SheoLifecycle
            public final void onNodeTreeFinish() {
            }

            @Override // com.bytedance.android.ad.sheo.SheoLifecycle
            public final void onRenderFirstScreen() {
                LokiComponentMonitorSession componentMonitorSession = this.LIZ.LJIIIIZZ.getContextHolder().getComponentMonitorSession();
                if (componentMonitorSession != null) {
                    componentMonitorSession.renderFirstScreenFinish();
                }
            }

            @Override // com.bytedance.android.ad.sheo.SheoLifecycle
            public final void onTemplateParseFinish() {
                LokiComponentMonitorSession componentMonitorSession = this.LIZ.LJIIIIZZ.getContextHolder().getComponentMonitorSession();
                if (componentMonitorSession != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - componentMonitorSession.LJII;
                    C1519420pX7 c1519420pX7LIZ = componentMonitorSession.LJJIIJ.LIZ(componentMonitorSession.LJJIII, componentMonitorSession.LJJIFFI, "sheo_template_parse_finish", componentMonitorSession.LJJII);
                    c1519420pX7LIZ.LIZ(Long.valueOf(jCurrentTimeMillis), "sheo_template_parse_duration");
                    c1519420pX7LIZ.LIZJ();
                    componentMonitorSession.LJIIL.add("template_parse_finish");
                }
            }
        };
    }
}
