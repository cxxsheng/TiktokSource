package com.bytedance.ies.ugc.aweme.dito.lynx;

import X.C0XNL;
import X.C1914810zoq;
import X.C1916670zrq;
import X.C1GFB;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.util.ScreenUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.cube.CubeContainerView;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeConfig;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeInitConfig;
import com.bytedance.ies.ugc.aweme.cube.api.config.LynxInitConfig;
import com.bytedance.ies.ugc.aweme.cube.api.config.LynxLoadConfig;
import com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.ies.ugc.aweme.dito.config.AwemeDitoSettings;
import com.bytedance.ies.ugc.aweme.dito.model.LynxDitoStringDataModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS562S0200000_37;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class DitoLynxView<T extends LynxDitoStringDataModel> extends AbsDitoBaseLynxView<T> {
    public final int H0;
    public Object L0;
    public final Lazy P0;
    public final Lazy V0;
    public final AttributeSet W;
    public final Lazy b1;
    public ICubeListener g1;

    public final AttributeSet getAttrs() {
        return this.W;
    }

    public final int getDefStyleAttr() {
        return this.H0;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView
    public View getRealView() {
        return getCubeContainerView();
    }

    private final CubeInternalSchemaModel getLoadSchemaModel() {
        return (CubeInternalSchemaModel) this.P0.getValue();
    }

    private final Map<String, Object> getPageQueryItems() {
        return (Map) this.V0.getValue();
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView
    public final IPoiLynxKitDelegate LJJLIIIJ() {
        getCubeContainerView().LIZIZ();
        return getCubeContainerView().getCubeInst();
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView
    public String getContainerID() {
        return getCubeContainerView().getContainerID();
    }

    public CubeContainerView getCubeContainerView() {
        return (CubeContainerView) this.b1.getValue();
    }

    public final ICubeListener getCubeListener() {
        ICubeListener iCubeListener = this.g1;
        if (iCubeListener == null) {
            if (getModel() != null) {
                DitoCubeListener ditoCubeListener = new DitoCubeListener(this, false, 6);
                this.g1 = ditoCubeListener;
                return ditoCubeListener;
            }
            return null;
        }
        return iCubeListener;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView, com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJJJJL() {
        super.LJJJJJL();
        C1916670zrq c1916670zrq = C1916670zrq.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUnBindData:");
        sb.append(getLoadSchemaModel().getSchema());
        c1916670zrq.d("dito_component", StringBuilderCache.release(sb));
        ICubeListener cubeListener = getCubeListener();
        if (cubeListener != null) {
            CubeContainerView cubeContainerView = getCubeContainerView();
            cubeContainerView.getClass();
            IPoiLynxKitDelegate iPoiLynxKitDelegate = cubeContainerView.d;
            if (iPoiLynxKitDelegate != null) {
                iPoiLynxKitDelegate.removeCubeListener(cubeListener);
            } else {
                ((ArrayList) cubeContainerView.f).remove(cubeListener);
            }
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView, com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onDestroy() {
        super.onDestroy();
        C1916670zrq c1916670zrq = C1916670zrq.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDestroy:");
        sb.append(getLoadSchemaModel().getSchema());
        c1916670zrq.d("dito_component", StringBuilderCache.release(sb));
        getCubeContainerView().LJIIJ();
    }

    public final Map<String, Object> LJLJJLL() {
        String strLJIIJ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        T model = getModel();
        String str = "";
        if (model == null || (strLJIIJ = model.LJIIJ()) == null) {
            strLJIIJ = "";
        }
        linkedHashMap.put("raw_data", strLJIIJ);
        linkedHashMap.put("preload", Boolean.FALSE);
        C1GFB c1gfb = C1GFB.LIZ;
        CubeInternalSchemaModel loadSchemaModel = getLoadSchemaModel();
        CubeConfig cubeConfig = getCubeContainerView().getCubeConfig();
        c1gfb.getClass();
        linkedHashMap.put("queryItems", C1GFB.LJIIIZ(loadSchemaModel, cubeConfig));
        linkedHashMap.put("ditoPageQueryItems", getDitoViewModel().b.getValue());
        String str2 = getDitoViewModel().y.get("dito_trace_session_id");
        if (str2 != null) {
            str = str2;
        }
        linkedHashMap.put("dito_trace_session_id", str);
        return linkedHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0063  */
    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView, com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJI() {
        /*
            r4 = this;
            super.LJJJJI()
            X.0zrq r3 = X.C1916670zrq.LIZ
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onBindData:"
            r2.append(r0)
            com.bytedance.ies.ugc.aweme.cube.api.model.CubeInternalSchemaModel r0 = r4.getLoadSchemaModel()
            java.lang.String r0 = r0.getSchema()
            r2.append(r0)
            java.lang.String r0 = " precreate:"
            r2.append(r0)
            com.bytedance.ies.ugc.aweme.cube.CubeContainerView r0 = r4.getCubeContainerView()
            r0.LIZIZ()
            com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate r0 = r0.d
            if (r0 == 0) goto L63
            com.bytedance.ies.ugc.aweme.cube.api.config.CubeContext r0 = r0.getCubeContext()
            if (r0 == 0) goto L63
            boolean r1 = r0.LJIIIIZZ
            r0 = 1
            if (r1 != r0) goto L63
        L34:
            r2.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            java.lang.String r0 = "dito_component"
            r3.d(r0, r1)
            com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener r1 = r4.getCubeListener()
            if (r1 == 0) goto L4d
            com.bytedance.ies.ugc.aweme.cube.CubeContainerView r0 = r4.getCubeContainerView()
            r0.LIZ(r1)
        L4d:
            com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel r0 = r4.getModel()
            r2 = 0
            if (r0 == 0) goto L61
            java.lang.Object r1 = r0.LIZJ()
        L58:
            java.lang.Object r0 = r4.L0
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L65
            return
        L61:
            r1 = r2
            goto L58
        L63:
            r0 = 0
            goto L34
        L65:
            com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel r0 = r4.getModel()
            if (r0 == 0) goto L6f
            java.lang.Object r2 = r0.LIZJ()
        L6f:
            r4.L0 = r2
            com.bytedance.ies.ugc.aweme.cube.CubeContainerView r3 = r4.getCubeContainerView()
            com.bytedance.ies.ugc.aweme.cube.api.model.CubeInternalSchemaModel r2 = r4.getLoadSchemaModel()
            kotlin.jvm.internal.ALambdaS921S0100000_37 r1 = new kotlin.jvm.internal.ALambdaS921S0100000_37
            r0 = 146(0x92, float:2.05E-43)
            r1.<init>(r4, r0)
            r3.LJFF(r2, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.dito.lynx.DitoLynxView.LJJJJI():void");
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView, com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onCreate() {
        super.onCreate();
        C1916670zrq c1916670zrq = C1916670zrq.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreate:");
        sb.append(getLoadSchemaModel().getSchema());
        c1916670zrq.d("dito_component", StringBuilderCache.release(sb));
        Activity activityLJL = LJL();
        if (activityLJL != null) {
            CubeContainerView cubeContainerView = getCubeContainerView();
            CubeConfig cubeConfig = new CubeConfig(activityLJL, getDitoViewModel().d, new CubeInitConfig(null, null), new LynxInitConfig(null, null, false, false, "dito_lynx_default_group", false, false, null, false, false, ScreenUtil.INSTANCE.getScreenWidth(), 1073741824, 0, 0, null, true, LynxInitConfig.DEFAULT_THREAD_STRATEGY.id(), false, C1914810zoq.LIZIZ(), false, true), new LynxLoadConfig(false, false, null, null, null, false, false));
            C1914810zoq.LIZ(this, cubeConfig.getLynxLoadConfig());
            CubeContainerView.LIZLLL(cubeContainerView, cubeConfig, getLoadSchemaModel(), false, 12);
            addView(getCubeContainerView());
        }
    }

    public final void setCubeListener(ICubeListener iCubeListener) {
        this.g1 = iCubeListener;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView
    public final void LJJLIIIJILLIZJL(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        getCubeContainerView().LJII(id);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView
    public final LynxBaseUI LJJJLIIL(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        CubeContainerView cubeContainerView = getCubeContainerView();
        cubeContainerView.getClass();
        cubeContainerView.LIZIZ();
        IPoiLynxKitDelegate iPoiLynxKitDelegate = cubeContainerView.d;
        if (iPoiLynxKitDelegate != null) {
            return iPoiLynxKitDelegate.findLynxUIById(id);
        }
        return null;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView
    public final View LJJJLZIJ(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        CubeContainerView cubeContainerView = getCubeContainerView();
        cubeContainerView.getClass();
        cubeContainerView.LIZIZ();
        IPoiLynxKitDelegate iPoiLynxKitDelegate = cubeContainerView.d;
        if (iPoiLynxKitDelegate != null) {
            return iPoiLynxKitDelegate.findViewByIdSelector(id);
        }
        return null;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView
    public final void LJJLIIIIJ(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        if (AwemeDitoSettings.LIZ().getFixLynxLayoutCallApiError()) {
            CubeContainerView cubeContainerView = getCubeContainerView();
            if (cubeContainerView != null) {
                cubeContainerView.LIZIZ();
                IPoiLynxKitDelegate iPoiLynxKitDelegate = cubeContainerView.d;
                if (iPoiLynxKitDelegate != null) {
                    iPoiLynxKitDelegate.layoutLynxUI(id);
                    return;
                }
                return;
            }
            return;
        }
        CubeContainerView cubeContainerView2 = getCubeContainerView();
        if (cubeContainerView2 == null) {
            return;
        }
        cubeContainerView2.LJII(id);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView, com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.dit.ly.dit47", "com_bytedance_ies_ugc_aweme_dito_lynx_DitoLynxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView
    public final String LJLJJI(String defaultUrl) {
        String string;
        Intrinsics.checkNotNullParameter(defaultUrl, "defaultUrl");
        String strLJLJJI = super.LJLJJI(defaultUrl);
        Object obj = getPageQueryItems().get("lynx_card_params");
        if (obj != null) {
            Uri uri = Uri.parse(strLJLJJI);
            Uri.Builder builderBuildUpon = uri.buildUpon();
            if (obj instanceof String) {
                try {
                    Map map = (Map) GsonProtectorUtils.fromJson(getDitoViewModel().n, (String) obj, new TypeToken<Map<String, Object>>() { // from class: X.01le
                    }.getType());
                    if (map != null) {
                        builderBuildUpon.clearQuery();
                        Set<String> queryParameterNames = uri.getQueryParameterNames();
                        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
                        for (String str : queryParameterNames) {
                            Object objRemove = map.remove(str);
                            if (objRemove != null) {
                                builderBuildUpon.appendQueryParameter(str, objRemove.toString());
                            } else {
                                builderBuildUpon.appendQueryParameter(str, uri.getQueryParameter(str));
                            }
                        }
                        for (Map.Entry entry : map.entrySet()) {
                            String str2 = (String) entry.getKey();
                            Object value = entry.getValue();
                            if (value != null) {
                                string = value.toString();
                            } else {
                                string = null;
                            }
                            builderBuildUpon.appendQueryParameter(str2, string);
                        }
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.dit.ly.dit47", "temur", "org/json/JSONException", ProfileManager.VERSION);
                    builderBuildUpon.appendQueryParameter("lynx_card_params", (String) obj);
                }
            } else {
                builderBuildUpon.appendQueryParameter("lynx_card_params", obj.toString());
            }
            String string2 = builderBuildUpon.build().toString();
            if (string2 != null) {
                return string2;
            }
        }
        return strLJLJJI;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView
    public final void LJJLI(String id, MotionEvent ev) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(ev, "ev");
        CubeContainerView cubeContainerView = getCubeContainerView();
        cubeContainerView.getClass();
        cubeContainerView.LIZIZ();
        IPoiLynxKitDelegate iPoiLynxKitDelegate = cubeContainerView.d;
        if (iPoiLynxKitDelegate != null) {
            iPoiLynxKitDelegate.hitTest(id, ev);
        }
    }

    @Override // X.InterfaceC1912950zlq
    public final void ah(String eventName, Map<String, ? extends Object> map) {
        String str;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        C1916670zrq c1916670zrq = C1916670zrq.LIZ;
        String logTag = getLogTag();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendEvent2Js ");
        T model = getModel();
        JSONObject jSONObject = null;
        if (model != null) {
            str = model.LIZIZ.LIZIZ;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(',');
        sb.append(eventName);
        sb.append(',');
        sb.append(map);
        c1916670zrq.d(logTag, StringBuilderCache.release(sb));
        CubeContainerView cubeContainerView = getCubeContainerView();
        if (map != null) {
            jSONObject = FormatExtensionKtKt.toJSONObject(map);
        }
        CubeContainerView.LJIIL(cubeContainerView, eventName, jSONObject);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DitoLynxView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.W = attributeSet;
        this.H0 = i;
        this.P0 = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37((DitoLynxView) this, 100));
        this.V0 = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37((DitoLynxView) this, 101));
        this.b1 = LazyKt__LazyJVMKt.lazy(new ALambdaS562S0200000_37(context, (Context) this, 43));
    }
}
