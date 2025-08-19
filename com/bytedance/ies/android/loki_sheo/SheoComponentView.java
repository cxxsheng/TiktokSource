package com.bytedance.ies.android.loki_sheo;

import X.C0XNL;
import X.C1519230pWo;
import X.C1519400pX5;
import X.InterfaceC21510018zv;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sheo.api.ISHEngine;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.loki_api.model.LokiComponentData;
import com.bytedance.ies.android.loki_base.LokiComponentContextHolder;
import com.bytedance.ies.android.loki_base.init_params.LokiNativeDSLInitParamsKt;
import com.bytedance.ies.android.loki_base.monitor.LokiComponentMonitorSession;
import com.bytedance.ies.android.loki_component.component.AbsComponentView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.HashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class SheoComponentView extends AbsComponentView {
    public LokiSheoView j;
    public HashMap k;

    @Override // com.bytedance.ies.android.loki_component.component.AbsComponentView
    public final void _$_clearFindViewByIdCache() {
        HashMap map = this.k;
        if (map != null) {
            map.clear();
        }
    }

    @Override // com.bytedance.ies.android.loki_component.component.AbsComponentView
    public final View _$_findCachedViewById(int i) {
        if (this.k == null) {
            this.k = new HashMap();
        }
        View view = (View) this.k.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
        this.k.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.ies.android.loki_component.component.AbsComponentView
    public final String provideDevTag() {
        return "Loki-Sheo";
    }

    @Override // com.bytedance.ies.android.loki_api.component.IComponentView
    public final View renderView() {
        LokiSheoView lokiSheoView = this.j;
        if (lokiSheoView != null) {
            return lokiSheoView.LIZJ;
        }
        return null;
    }

    @Override // com.bytedance.ies.android.loki_component.component.AbsComponentView
    public final void destroyComponentView() {
        AbsComponentView.mark$default(this, "销毁SheoView", null, 2, null);
        LokiSheoView lokiSheoView = this.j;
        if (lokiSheoView != null) {
            lokiSheoView.destroy();
        }
        ViewParent parent = getParent();
        if (!(parent instanceof ViewGroup)) {
            parent = null;
        }
        ViewGroup viewGroup = (ViewGroup) parent;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this);
        }
        this.j = null;
    }

    @Override // com.bytedance.ies.android.loki_component.component.AbsComponentView
    public final void LIZLLL() {
        InterfaceC21510018zv interfaceC21510018zv;
        AbsComponentView.mark$default(this, "执行 Sheo Load", null, 2, null);
        LokiComponentMonitorSession componentMonitorSession = getContextHolder().getComponentMonitorSession();
        if (componentMonitorSession != null) {
            componentMonitorSession.componentLoadStart();
        }
        C1519400pX5 c1519400pX5 = getContextHolder().LIZ;
        if (c1519400pX5 != null && (interfaceC21510018zv = (InterfaceC21510018zv) c1519400pX5.LIZ(InterfaceC21510018zv.class)) != null) {
            getContextHolder().LJ.LJIIIIZZ().onStartLoad(interfaceC21510018zv);
            LokiSheoView lokiSheoView = this.j;
            if (lokiSheoView != null) {
                lokiSheoView.load(new ALambdaS915S0100000_31(this, 67));
            }
        }
    }

    @Override // com.bytedance.ies.android.loki_component.component.AbsComponentView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.a.loki_sheo.SheoComponentView", "com_bytedance_ies_android_loki_sheo_SheoComponentView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.ies.android.loki_component.component.AbsComponentView
    public final void mark(String process, Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(process, "process");
        C1519230pWo.LIZ(16, "sheo_component_process", process, getContextHolder().LJ.LJI(), null, map);
    }

    @Override // com.bytedance.ies.android.loki_component.component.AbsComponentView, com.bytedance.ies.android.loki_api.component.IComponentView
    public final void sendEvent(String eventName, Object obj) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        mark("向Sheo发送消息", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("eventName", eventName), TuplesKt.to("params", String.valueOf(obj))));
        LokiSheoView lokiSheoView = this.j;
        if (lokiSheoView != null) {
            if (!(obj instanceof JSONObject)) {
                obj = null;
            }
            JSONObject jSONObject = (JSONObject) obj;
            ISHEngine iSHEngine = lokiSheoView.LIZIZ;
            if (iSHEngine != null) {
                iSHEngine.sendEvent(eventName, jSONObject);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SheoComponentView(Context ctx, LokiComponentContextHolder contextHolder, LokiComponentData data) {
        super(ctx, contextHolder, data);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(contextHolder, "contextHolder");
        Intrinsics.checkNotNullParameter(data, "data");
        AbsComponentView.mark$default(this, "初始化Sheo参数", null, 2, null);
        this.j = new LokiSheoView(ctx, LokiNativeDSLInitParamsKt.generateNativeDSLInitParams(getContextHolder()));
    }
}
