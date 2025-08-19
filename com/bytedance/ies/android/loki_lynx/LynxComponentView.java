package com.bytedance.ies.android.loki_lynx;

import X.AbstractC1574070qxG;
import X.C0XNL;
import X.C1519210pWm;
import X.C1519230pWo;
import X.C1519400pX5;
import X.C1553790qQY;
import X.C1565490qjQ;
import X.C1573920qx1;
import X.C1573940qx3;
import X.C1574010qxA;
import X.C1574080qxH;
import X.C1574670qyE;
import X.C1574940qyf;
import X.C1673790tY6;
import X.C2334051GHw;
import X.InterfaceC1519450pXA;
import X.InterfaceC1573960qx5;
import X.InterfaceC1574020qxB;
import X.InterfaceC1574050qxE;
import X.InterfaceC21510018zv;
import X.ViewOnLayoutChangeListenerC1573970qx6;
import android.content.Context;
import android.graphics.Rect;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.loki_api.model.LokiComponentData;
import com.bytedance.ies.android.loki_base.LokiComponentContextHolder;
import com.bytedance.ies.android.loki_base.LokiLogger;
import com.bytedance.ies.android.loki_base.monitor.LokiComponentMonitorSession;
import com.bytedance.ies.android.loki_component.component.AbsComponentView;
import com.bytedance.ies.android.loki_component.resource.ResourceLoader;
import com.bytedance.ies.android.loki_lynx.LynxComponentView;
import com.bytedance.ies.android.loki_lynx.utils.LokiMonitorManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS504S0200000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class LynxComponentView extends AbsComponentView {
    public InterfaceC1573960qx5 j;
    public final Map<View, Rect> k;
    public final C1574010qxA l;

    /* renamed from: m, reason: collision with root package name */
    public final ViewOnLayoutChangeListenerC1573970qx6 f7561m;
    public HashMap n;

    @Override // com.bytedance.ies.android.loki_component.component.AbsComponentView
    public final void _$_clearFindViewByIdCache() {
        HashMap map = this.n;
        if (map != null) {
            map.clear();
        }
    }

    @Override // com.bytedance.ies.android.loki_component.component.AbsComponentView
    public final View _$_findCachedViewById(int i) {
        if (this.n == null) {
            this.n = new HashMap();
        }
        View view = (View) this.n.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
        this.n.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.ies.android.loki_component.component.AbsComponentView
    public final String provideDevTag() {
        return "Loki-Lynx";
    }

    @Override // com.bytedance.ies.android.loki_api.component.IComponentView
    public final View renderView() {
        InterfaceC1573960qx5 interfaceC1573960qx5 = this.j;
        if (interfaceC1573960qx5 != null) {
            return interfaceC1573960qx5.realView();
        }
        return null;
    }

    @Override // com.bytedance.ies.android.loki_component.component.AbsComponentView
    public final synchronized void destroyComponentView() {
        AbsComponentView.mark$default(this, "LynxView被销毁", null, 2, null);
        InterfaceC1573960qx5 interfaceC1573960qx5 = this.j;
        if (interfaceC1573960qx5 != null) {
            interfaceC1573960qx5.destroy();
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
        InterfaceC1573960qx5 interfaceC1573960qx5;
        View viewRealView;
        if (((Boolean) LokiMonitorManager.LJFF.getValue()).booleanValue() && (interfaceC1573960qx5 = this.j) != null && (viewRealView = interfaceC1573960qx5.realView()) != null) {
            ViewParent parent = viewRealView.getParent();
            if (!(parent instanceof ViewGroup)) {
                parent = null;
            }
            ViewGroup viewGroup = (ViewGroup) parent;
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewRealView);
            }
            addView(viewRealView, new FrameLayout.LayoutParams(-1, -1));
            mark("添加LynxView", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("msg", "attach success")));
        }
        LokiComponentMonitorSession componentMonitorSession = getContextHolder().getComponentMonitorSession();
        if (componentMonitorSession != null) {
            componentMonitorSession.componentLoadStart();
        }
        C1519400pX5 c1519400pX5 = getContextHolder().LIZ;
        if (c1519400pX5 != null && (interfaceC21510018zv = (InterfaceC21510018zv) c1519400pX5.LIZ(InterfaceC21510018zv.class)) != null) {
            getContextHolder().LJ.LJIIIIZZ().onStartLoad(interfaceC21510018zv);
            String templateUrl = getData().getTemplateUrl();
            if (templateUrl != null && templateUrl.length() > 0) {
                mark("执行Lynx Load", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("url", templateUrl)));
                InterfaceC1573960qx5 interfaceC1573960qx52 = this.j;
                if (interfaceC1573960qx52 != null) {
                    interfaceC1573960qx52.load(templateUrl);
                    return;
                }
                return;
            }
            setFailReason("lynx template_url is null");
            mark("执行Lynx Load", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("msg", "fail to get url")));
            C1553790qQY c1553790qQYLIZLLL = getContextHolder().LJ.LIZLLL();
            if (c1553790qQYLIZLLL != null) {
                c1553790qQYLIZLLL.LIZIZ(-101, getData().getComponentType(), getFailReason(), getData().getComponentId());
            }
            getContextHolder().LJ.LJIIIIZZ().LJI(interfaceC21510018zv, new C1673790tY6(-101, 1, getFailReason()));
            destroy();
        }
    }

    @Override // com.bytedance.ies.android.loki_component.component.AbsComponentView, com.bytedance.ies.android.loki_api.component.IComponentView
    public final void updateFontScale(float f) {
        InterfaceC1573960qx5 interfaceC1573960qx5 = this.j;
        if (interfaceC1573960qx5 != null) {
            interfaceC1573960qx5.updateFontScale(f);
        }
    }

    @Override // com.bytedance.ies.android.loki_component.component.AbsComponentView, com.bytedance.ies.android.loki_api.component.IComponentView
    public final View findLynxViewByIdSelector(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        InterfaceC1573960qx5 interfaceC1573960qx5 = this.j;
        if (interfaceC1573960qx5 != null) {
            return interfaceC1573960qx5.findLynxViewByIdSelector(id);
        }
        return null;
    }

    @Override // com.bytedance.ies.android.loki_component.component.AbsComponentView, com.bytedance.ies.android.loki_api.component.IComponentView
    public void setGlobalProps(Map<String, ? extends Object> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC1573960qx5 interfaceC1573960qx5 = this.j;
        if (interfaceC1573960qx5 != null) {
            interfaceC1573960qx5.updateGlobalProps(data);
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
                CatcherTrace.reportThrowable(e, "c.b.ie.a.loki_lynx.LynxComponentView", "com_bytedance_ies_android_loki_lynx_LynxComponentView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.ies.android.loki_component.component.AbsComponentView, com.bytedance.ies.android.loki_api.component.IComponentView
    public final boolean setScrollEnable(String name) {
        View viewLIZ;
        Intrinsics.checkNotNullParameter(name, "name");
        InterfaceC1573960qx5 interfaceC1573960qx5 = this.j;
        if (interfaceC1573960qx5 != null && (viewLIZ = interfaceC1573960qx5.LIZ(name)) != null) {
            Rect rectLIZIZ = C2334051GHw.LIZIZ(viewLIZ);
            Rect rectLIZIZ2 = C2334051GHw.LIZIZ(this);
            Rect rect = new Rect();
            rect.left = rectLIZIZ.left - rectLIZIZ2.left;
            rect.right = rectLIZIZ.right - rectLIZIZ2.left;
            int i = rectLIZIZ.bottom;
            int i2 = rectLIZIZ2.top;
            rect.bottom = i - i2;
            rect.top = rectLIZIZ.top - i2;
            this.k.put(viewLIZ, rect);
            viewLIZ.addOnLayoutChangeListener(this.f7561m);
            viewLIZ.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0qx9
                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewAttachedToWindow(View view) {
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View view) {
                    if (view != null) {
                        this.a.k.remove(view);
                    }
                }
            });
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Object objCreateFailure;
        if (motionEvent != null && motionEvent.getAction() == 0) {
            try {
                Iterator it = ((LinkedHashMap) this.k).entrySet().iterator();
                while (it.hasNext()) {
                    Rect rect = (Rect) ((Map.Entry) it.next()).getValue();
                    if (motionEvent.getX() > rect.left && motionEvent.getX() < rect.right && motionEvent.getY() > rect.top && motionEvent.getY() < rect.bottom) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.a.loki_lynx.LynxComponentView", "com_bytedance_ies_android_loki_lynx_LynxComponentView__onInterceptTouchEvent$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                mark("onTouchCheckError", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("err", String.valueOf(thM1869exceptionOrNullimpl.getMessage()))));
            }
        }
        boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.a.loki_lynx.LynxComponentView", "com_bytedance_ies_android_loki_lynx_LynxComponentView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.ies.android.loki_component.component.AbsComponentView
    public final void mark(String process, Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(process, "process");
        C1519230pWo.LIZ(16, "lynx_component_process", process, getContextHolder().LJ.LJI(), null, map);
    }

    @Override // com.bytedance.ies.android.loki_component.component.AbsComponentView, com.bytedance.ies.android.loki_api.component.IComponentView
    public final synchronized void sendEvent(String eventName, Object obj) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        int iHashCode = 0;
        mark("向Lynx发送消息", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("eventName", eventName), TuplesKt.to("params", String.valueOf(obj))));
        Lazy lazy = LokiLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LokiComponentView#sendEvent, 当前hashcode = ");
        sb.append(hashCode());
        sb.append(", ");
        sb.append("lynxView hashcode = ");
        InterfaceC1573960qx5 interfaceC1573960qx5 = this.j;
        if (interfaceC1573960qx5 != null) {
            iHashCode = interfaceC1573960qx5.hashCode();
        }
        sb.append(iHashCode);
        LokiLogger.LIZ("LOKI_DISPATCH_EVENT", StringBuilderCache.release(sb));
        InterfaceC1573960qx5 interfaceC1573960qx52 = this.j;
        if (interfaceC1573960qx52 != null) {
            interfaceC1573960qx52.sendEvent(eventName, obj);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v100, types: [X.0qx6] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0qxA] */
    public LynxComponentView(Context context, LokiComponentContextHolder contextHolder, LokiComponentData data) {
        boolean z;
        Object objCreateFailure;
        Map<? extends String, ? extends Object> mapMapOf;
        boolean z2;
        String queryParameter;
        boolean z3;
        String[] strArrLJ;
        String templateUrl;
        Float fValueOf;
        int iHashCode;
        C1574670qyE c1574670qyE;
        C1574670qyE c1574670qyE2;
        InterfaceC1574050qxE interfaceC1574050qxE;
        C1565490qjQ c1565490qjQ;
        C1565490qjQ c1565490qjQ2;
        super(context, contextHolder, data);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contextHolder, "contextHolder");
        Intrinsics.checkNotNullParameter(data, "data");
        this.k = new LinkedHashMap();
        this.l = new AbstractC1574070qxG() { // from class: X.0qxA
            @Override // X.AbstractC1574070qxG
            public final void LIZ(String str) {
                LynxComponentView lynxComponentView = this.LIZ;
                if (str == null) {
                    str = "";
                }
                lynxComponentView.setFailReason(str);
            }
        };
        new ALambdaS504S0200000_31(this, contextHolder, 22);
        AbsComponentView.mark$default(this, "初始化lynx参数", null, 2, null);
        String componentAccessKey = getData().getComponentAccessKey();
        if (componentAccessKey == null) {
            C1574940qyf data2 = getContextHolder().LJ.getData();
            if (data2 != null && (c1565490qjQ2 = data2.LIZIZ) != null) {
                componentAccessKey = c1565490qjQ2.LIZ;
            } else {
                componentAccessKey = null;
            }
        }
        C1574940qyf data3 = getContextHolder().LJ.getData();
        if (data3 != null && (c1565490qjQ = data3.LIZIZ) != null) {
            z = c1565490qjQ.LIZIZ;
        } else {
            z = false;
        }
        ResourceLoader resourceLoader = new ResourceLoader(new C1565490qjQ(componentAccessKey, 2));
        String businessData = getData().getBusinessData();
        InterfaceC1519450pXA interfaceC1519450pXA = (InterfaceC1519450pXA) C1519210pWm.LIZ(InterfaceC1519450pXA.class);
        List<Object> arrayList = (interfaceC1519450pXA == null || (arrayList = interfaceC1519450pXA.LIZ()) == null) ? new ArrayList<>() : arrayList;
        Iterator<T> it = getContextHolder().LJ.getLynxBehaviors().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        C1565490qjQ c1565490qjQ3 = new C1565490qjQ(componentAccessKey, 2);
        c1565490qjQ3.LIZIZ = z;
        C1573920qx1 c1573920qx1 = new C1573920qx1(c1565490qjQ3, getContextHolder(), arrayList, getData().getTemplateUrl());
        C1574010qxA lynxClientDelegate = this.l;
        Intrinsics.checkNotNullParameter(lynxClientDelegate, "lynxClientDelegate");
        ((ArrayList) c1573920qx1.LJIIIIZZ).add(lynxClientDelegate);
        if (businessData != null) {
            try {
                objCreateFailure = new JSONObject(businessData);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.a.loki_lynx.LynxComponentView", "initLynxParam", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1873isSuccessimpl(objCreateFailure) && (mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("lynx_raw_data", objCreateFailure))) != null) {
                c1573920qx1.LJII.putAll(mapMapOf);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                mark("initLynxParam", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("error", String.valueOf(thM1869exceptionOrNullimpl.getMessage()))));
            }
            Result.m1865boximpl(objCreateFailure);
        }
        String templateUrl2 = getData().getTemplateUrl();
        JSONObject jSONObject = new JSONObject();
        if (templateUrl2 != null && !StringsKt__StringsKt.isBlank(templateUrl2)) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z2) {
            try {
                Uri uri = Uri.parse(templateUrl2);
                Intrinsics.checkNotNullExpressionValue(uri, "this");
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                Intrinsics.checkNotNullExpressionValue(queryParameterNames, "this.queryParameterNames");
                for (String str : queryParameterNames) {
                    jSONObject.put(str, uri.getQueryParameter(str));
                }
                Result.m1866constructorimpl(uri);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.ie.a.loki_lynx_api.LokiLynxInitParams", "gqit", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
            }
        }
        Map<? extends String, ? extends Object> mapMapOf2 = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("queryItems", jSONObject));
        if (mapMapOf2 != null) {
            c1573920qx1.LJII.putAll(mapMapOf2);
        }
        int iOptInt = jSONObject.optInt("lynx_thread", 0);
        C1573940qx3 c1573940qx3 = new C1573940qx3();
        c1573940qx3.LIZIZ = Integer.valueOf(iOptInt);
        c1573920qx1.LJIILIIL = c1573940qx3;
        String templateUrl3 = getData().getTemplateUrl();
        if (templateUrl3 != null && !StringsKt__StringsKt.isBlank(templateUrl3)) {
            try {
                queryParameter = Uri.parse(templateUrl3).getQueryParameter("group");
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.b.ie.a.loki_lynx_api.LokiLynxInitParams", "gqpar1", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure2 = ResultKt.createFailure(th3);
                Result.m1866constructorimpl(objCreateFailure2);
                Result.m1869exceptionOrNullimpl(objCreateFailure2);
            }
        } else {
            queryParameter = null;
        }
        c1573920qx1.LIZ = queryParameter;
        c1573920qx1.LIZLLL = C1573920qx1.LIZ(getData().getTemplateUrl(), "enable_dynamic_v8");
        c1573920qx1.LJ = C1573920qx1.LIZ(getData().getTemplateUrl(), "enable_canvas");
        c1573920qx1.LJFF = C1573920qx1.LIZ(getData().getTemplateUrl(), "enable_canvas_optimize");
        C1574080qxH c1574080qxHLJIIJJI = c1573920qx1.LJIIJ.LJ.LJIIJJI();
        if (c1574080qxHLJIIJJI != null) {
            z3 = c1574080qxHLJIIJJI.LIZJ;
        } else {
            z3 = false;
        }
        c1573920qx1.LIZJ = z3;
        C1574080qxH c1574080qxHLJIIJJI2 = c1573920qx1.LJIIJ.LJ.LJIIJJI();
        if (c1574080qxHLJIIJJI2 == null || (c1574670qyE2 = c1574080qxHLJIIJJI2.LIZLLL) == null || (interfaceC1574050qxE = c1574670qyE2.LJ) == null || (strArrLJ = interfaceC1574050qxE.LIZ(getData().getTemplateUrl())) == null) {
            try {
                templateUrl = getData().getTemplateUrl();
            } catch (Throwable th4) {
                CatcherTrace.reportThrowable(th4, "c.b.ie.a.loki_lynx.LynxComponentView", "generatePreloadJsPath", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th4));
            }
            if (templateUrl != null) {
                Uri uri2 = Uri.parse(templateUrl);
                strArrLJ = LJ(resourceLoader, uri2.getQueryParameter("preload_prefix"), uri2.getQueryParameter("preload_channel"), uri2.getQueryParameter("preload_modules"));
            } else {
                Result.m1866constructorimpl(null);
                strArrLJ = null;
            }
        }
        c1573920qx1.LJI = strArrLJ;
        C1574080qxH c1574080qxHLJIIJJI3 = c1573920qx1.LJIIJ.LJ.LJIIJJI();
        if (c1574080qxHLJIIJJI3 != null && (c1574670qyE = c1574080qxHLJIIJJI3.LIZLLL) != null) {
            fValueOf = Float.valueOf(c1574670qyE.LJFF);
        } else {
            fValueOf = null;
        }
        c1573920qx1.LIZIZ = fValueOf;
        InterfaceC1574020qxB interfaceC1574020qxB = (InterfaceC1574020qxB) C1519210pWm.LIZ(InterfaceC1574020qxB.class);
        this.j = interfaceC1574020qxB != null ? interfaceC1574020qxB.createLynxView(context, c1573920qx1) : null;
        Lazy lazy = LokiLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init componentView, 当前hashcode = ");
        sb.append(hashCode());
        sb.append(", ");
        sb.append("lynxView hashcode = ");
        InterfaceC1573960qx5 interfaceC1573960qx5 = this.j;
        if (interfaceC1573960qx5 != null) {
            iHashCode = interfaceC1573960qx5.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        LokiLogger.LIZ("LynxComponentView", StringBuilderCache.release(sb));
        InterfaceC1573960qx5 interfaceC1573960qx52 = this.j;
        if (interfaceC1573960qx52 != null) {
            mark("创建LynxView", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("msg", "create success")));
            if (!((Boolean) LokiMonitorManager.LJFF.getValue()).booleanValue()) {
                addView(interfaceC1573960qx52.realView(), new FrameLayout.LayoutParams(-1, -1));
                mark("添加LynxView", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("msg", "attach success")));
            }
        } else {
            mark("创建LynxView", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("msg", "create fail")));
        }
        this.f7561m = new View.OnLayoutChangeListener() { // from class: X.0qx6
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                Rect rect;
                if (view != null && (rect = (Rect) ((LinkedHashMap) this.a.k).get(view)) != null) {
                    Rect rectLIZIZ = C2334051GHw.LIZIZ(view);
                    Rect rectLIZIZ2 = C2334051GHw.LIZIZ(this.a);
                    rect.left = rectLIZIZ.left - rectLIZIZ2.left;
                    rect.right = rectLIZIZ.right - rectLIZIZ2.left;
                    int i9 = rectLIZIZ.bottom;
                    int i10 = rectLIZIZ2.top;
                    rect.bottom = i9 - i10;
                    rect.top = rectLIZIZ.top - i10;
                }
            }
        };
    }

    public static String[] LJ(ResourceLoader resourceLoader, String str, String str2, String str3) {
        String absolutePath;
        if (str != null && str3 != null) {
            try {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str3, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
                ArrayList arrayList = new ArrayList();
                int size = listSplit$default.size();
                for (int i = 0; i < size; i++) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append((String) listSplit$default.get(i));
                    File fileLIZIZ = resourceLoader.LIZIZ(StringBuilderCache.release(sb), str2, (String) listSplit$default.get(i));
                    if (fileLIZIZ != null && (absolutePath = fileLIZIZ.getAbsolutePath()) != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("file://");
                        sb2.append(absolutePath);
                        arrayList.add(StringBuilderCache.release(sb2));
                    }
                }
                Object[] array = arrayList.toArray(new String[0]);
                if (array != null) {
                    return (String[]) array;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.a.loki_lynx.LynxComponentView", "gprejspat5", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }
}
