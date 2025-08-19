package com.bytedance.ies.android.loki_component.component;

import X.C0XNL;
import X.C1517800pUV;
import X.C1519210pWm;
import X.C1519400pX5;
import X.C1544500qBZ;
import X.C1574080qxH;
import X.C1574420qxp;
import X.InterfaceC1553780qQX;
import X.InterfaceC21510018zv;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.bytedance.ies.android.loki_api.component.IComponentView;
import com.bytedance.ies.android.loki_api.model.LokiComponentData;
import com.bytedance.ies.android.loki_api.model.LokiLayoutParams;
import com.bytedance.ies.android.loki_base.LokiComponentContextHolder;
import com.bytedance.ies.android.loki_base.LokiLogger;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public abstract class AbsComponentView extends FrameLayout implements IComponentView {
    public final Map<View, Set<View.OnLayoutChangeListener>> a;
    public int b;
    public String c;
    public final Lazy d;
    public final Lazy e;
    public final Context f;
    public final LokiComponentContextHolder g;
    public LokiComponentData h;
    public HashMap i;

    private final TextView getDevTagView() {
        return (TextView) this.d.getValue();
    }

    private final FrameLayout.LayoutParams getDevTagViewLP() {
        return (FrameLayout.LayoutParams) this.e.getValue();
    }

    public abstract void LIZLLL();

    public void _$_clearFindViewByIdCache() {
        HashMap map = this.i;
        if (map != null) {
            map.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this.i == null) {
            this.i = new HashMap();
        }
        View view = (View) this.i.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
        this.i.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public abstract void destroyComponentView();

    public abstract void mark(String str, Map<String, Object> map);

    public abstract String provideDevTag();

    @Override // X.InterfaceC1574920qyd
    public View realView() {
        return this;
    }

    @Override // com.bytedance.ies.android.loki_api.component.IComponentView
    public void updateFontScale(float f) {
    }

    public final LokiComponentContextHolder getContextHolder() {
        return this.g;
    }

    public final Context getCtx() {
        return this.f;
    }

    public final LokiComponentData getData() {
        return this.h;
    }

    @Override // com.bytedance.ies.android.loki_api.component.IComponentView
    public String getFailReason() {
        return this.c;
    }

    @Override // X.InterfaceC1574920qyd
    public final void LIZIZ() {
        mark$default(this, "组件被添加到槽位上", null, 2, null);
    }

    @Override // X.InterfaceC1574920qyd
    public C1574080qxH getComponentConfig() {
        return this.g.LJ.LJIIJJI();
    }

    @Override // X.InterfaceC1574920qyd
    public void refreshLayout() {
        C1517800pUV.LIZIZ(new Function0<Unit>() { // from class: com.bytedance.ies.android.loki_component.component.AbsComponentView.refreshLayout.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                try {
                    AbsComponentView.mark$default(AbsComponentView.this, "重新刷新布局信息", null, 2, null);
                    for (Map.Entry entry : ((LinkedHashMap) AbsComponentView.this.a).entrySet()) {
                        Iterator it = ((Iterable) entry.getValue()).iterator();
                        while (it.hasNext()) {
                            ((View.OnLayoutChangeListener) it.next()).onLayoutChange((View) entry.getKey(), 0, 0, 0, 0, 0, 0, 0, 0);
                        }
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.a.lok24.com3.AbsComponentView$refreshLayout$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.bytedance.ies.android.loki_api.component.IComponentView
    public final void load() {
        Boolean visible;
        LIZLLL();
        LokiLayoutParams layout = this.h.getLayout();
        if (layout != null) {
            visible = layout.getVisible();
        } else {
            visible = null;
        }
        if (Intrinsics.areEqual(visible, Boolean.TRUE)) {
            LIZ();
        }
    }

    @Override // com.bytedance.ies.android.loki_api.component.IComponentView
    public final void LIZ() {
        IHostContextDepend iHostContextDepend;
        if (C1519210pWm.LIZ(InterfaceC1553780qQX.class) != null && (iHostContextDepend = C1544500qBZ.LIZLLL) != null && iHostContextDepend.isDebuggable()) {
            ViewParent parent = getDevTagView().getParent();
            if (!(parent instanceof ViewGroup)) {
                parent = null;
            }
            ViewGroup viewGroup = (ViewGroup) parent;
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, getDevTagView());
            }
            addView(getDevTagView(), getDevTagViewLP());
        }
    }

    @Override // X.InterfaceC1574920qyd
    public void clearLayoutChangeListener() {
        for (Map.Entry entry : ((LinkedHashMap) this.a).entrySet()) {
            Iterator it = ((Iterable) entry.getValue()).iterator();
            while (it.hasNext()) {
                ((View) entry.getKey()).removeOnLayoutChangeListener((View.OnLayoutChangeListener) it.next());
            }
        }
        ((LinkedHashMap) this.a).clear();
    }

    @Override // com.bytedance.ies.android.loki_api.component.IComponentView
    public void destroy() {
        InterfaceC21510018zv interfaceC21510018zv;
        if (this.b != -1) {
            this.b = -1;
            if (getLayoutParams() instanceof RelativeLayout.LayoutParams) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new RelativeLayout.LayoutParams(0, 0));
            }
            destroyComponentView();
            C1519400pX5 c1519400pX5 = this.g.LIZ;
            if (c1519400pX5 != null && (interfaceC21510018zv = (InterfaceC21510018zv) c1519400pX5.LIZ(InterfaceC21510018zv.class)) != null) {
                this.g.LJ.LJIIIIZZ().LIZLLL(interfaceC21510018zv);
            }
        }
    }

    @Override // X.InterfaceC1574920qyd
    public LokiLayoutParams getLokiLayoutParams() {
        LokiLayoutParams layout = this.h.getLayout();
        if (layout == null) {
            return new LokiLayoutParams("", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, "", null, null);
        }
        return layout;
    }

    @Override // com.bytedance.ies.android.loki_api.component.IComponentView
    public View findLynxViewByIdSelector(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return null;
    }

    public final void setData(LokiComponentData lokiComponentData) {
        Intrinsics.checkNotNullParameter(lokiComponentData, "<set-?>");
        this.h = lokiComponentData;
    }

    @Override // com.bytedance.ies.android.loki_api.component.IComponentView
    public void setFailReason(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.c = reason;
    }

    @Override // com.bytedance.ies.android.loki_api.component.IComponentView
    public void setGlobalProps(Map<String, ? extends Object> data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // com.bytedance.ies.android.loki_api.component.IComponentView
    public boolean setScrollEnable(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return false;
    }

    @Override // com.bytedance.ies.android.loki_api.component.IComponentView
    public void updateData(LokiComponentData newData) {
        Intrinsics.checkNotNullParameter(newData, "newData");
        this.h = newData;
    }

    @Override // X.InterfaceC1574920qyd
    public final List<String> LIZJ(String str) {
        Map<String, List<String>> mapLIZIZ;
        if (str == null || (mapLIZIZ = this.g.LJ.LIZIZ()) == null) {
            return null;
        }
        return mapLIZIZ.get(str);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.a.lok24.com3.abs103", "com_bytedance_ies_android_loki_component_component_AbsComponentView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.ies.android.loki_api.component.IComponentView
    public void setVisible(boolean z) {
        InterfaceC21510018zv interfaceC21510018zv;
        C1519400pX5 c1519400pX5 = this.g.LIZ;
        if (c1519400pX5 != null && (interfaceC21510018zv = (InterfaceC21510018zv) c1519400pX5.LIZ(InterfaceC21510018zv.class)) != null) {
            interfaceC21510018zv.onEvent(new C1574420qxp(z));
        } else {
            Lazy lazy = LokiLogger.LIZ;
            LokiLogger.LIZIZ("AbsComponentView", "setVisible fail, component is NULL", null);
        }
    }

    public void sendEvent(String eventName, Object obj) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }

    @Override // com.bytedance.ies.android.loki_api.component.IComponentView
    public void triggerUGViewFunc(String viewId, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(viewId, "viewId");
    }

    @Override // com.bytedance.ies.android.loki_api.component.IComponentView
    public void updateData(String businessData, Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(businessData, "businessData");
        this.h.setBusinessData(businessData);
        this.h.setHostData(map);
    }

    public void attachRealRenderingView(View view, String attachViewProcessTag) {
        Intrinsics.checkNotNullParameter(attachViewProcessTag, "attachViewProcessTag");
        if (view != null) {
            mark(attachViewProcessTag, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("msg", "render view create success, attaching...")));
            addView(view, new FrameLayout.LayoutParams(-1, -1));
        } else {
            mark(attachViewProcessTag, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("msg", "render view is NULL")));
        }
    }

    @Override // X.InterfaceC1574920qyd
    public void saveLayoutChangeListener(View anchorView, View.OnLayoutChangeListener layoutChangeListener) {
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(layoutChangeListener, "layoutChangeListener");
        if (!this.a.containsKey(anchorView)) {
            this.a.put(anchorView, new HashSet());
        }
        Set set = (Set) ((LinkedHashMap) this.a).get(anchorView);
        if (set != null) {
            set.add(layoutChangeListener);
        }
    }

    @Override // com.bytedance.ies.android.loki_api.component.IComponentView
    public void changeUGProgressBarText(String id, Float f, String text) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(text, "text");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsComponentView(Context ctx, LokiComponentContextHolder contextHolder, LokiComponentData data) {
        super(ctx);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(contextHolder, "contextHolder");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f = ctx;
        this.g = contextHolder;
        this.h = data;
        this.a = new LinkedHashMap();
        this.b = 1;
        this.c = "load_timeout";
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 136));
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(118));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void mark$default(AbsComponentView absComponentView, String str, Map map, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                map = null;
            }
            absComponentView.mark(str, map);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: mark");
    }
}
