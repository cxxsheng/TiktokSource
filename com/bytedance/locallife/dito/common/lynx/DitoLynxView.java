package com.bytedance.locallife.dito.common.lynx;

import X.C0XNL;
import X.C1539820q41;
import X.C1909630zgU;
import X.C1910160zhL;
import X.C1916390zrO;
import X.C1GFA;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.cube.api.config.CubeConfig;
import com.bytedance.locallife.cube.api.config.CubeInitConfig;
import com.bytedance.locallife.cube.api.config.LynxInitConfig;
import com.bytedance.locallife.cube.api.config.LynxLoadConfig;
import com.bytedance.locallife.cube.api.i.ICubeListener;
import com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.locallife.cube.view.CubeContainerView;
import com.bytedance.locallife.dito.common.model.LynxDitoModel;
import com.bytedance.locallife.dito.common.settings.DitoCommonSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS562S0200000_37;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class DitoLynxView<T extends LynxDitoModel> extends AbsDitoBaseLynxView<T> {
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

    @Override // com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView
    public View getRealView() {
        return getCubeContainerView();
    }

    private final CubeInternalSchemaModel getLoadSchemaModel() {
        return (CubeInternalSchemaModel) this.P0.getValue();
    }

    private final Map<String, Object> getPageQueryItems() {
        return (Map) this.V0.getValue();
    }

    @Override // com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView
    public final IPoiLynxKitDelegate LJJJLL() {
        getCubeContainerView().LIZIZ();
        return getCubeContainerView().getCubeInst();
    }

    @Override // com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView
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

    @Override // com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView, com.bytedance.locallife.dito.core.BaseDitoView
    public final void LJJJI() {
        super.LJJJI();
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUnBindData:");
        sb.append(getLoadSchemaModel().getSchema());
        c1916390zrO.d("dito_component", StringBuilderCache.release(sb));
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

    @Override // com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView, com.bytedance.locallife.dito.core.BaseDitoView
    public final void onDestroy() {
        super.onDestroy();
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDestroy:");
        sb.append(getLoadSchemaModel().getSchema());
        c1916390zrO.d("dito_component", StringBuilderCache.release(sb));
        getCubeContainerView().LJIIJJI();
    }

    @Override // com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView, com.bytedance.locallife.dito.core.BaseDitoView
    public final void LJJIL() throws JSONException {
        Object objLIZJ;
        super.LJJIL();
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBindData:");
        sb.append(getLoadSchemaModel().getSchema());
        sb.append(" precreate:");
        sb.append(getCubeContainerView().LJ());
        c1916390zrO.d("dito_component", StringBuilderCache.release(sb));
        ICubeListener cubeListener = getCubeListener();
        if (cubeListener != null) {
            getCubeContainerView().LIZ(cubeListener);
        }
        T model = getModel();
        Object objLIZJ2 = null;
        if (model != null) {
            objLIZJ = model.LIZJ();
        } else {
            objLIZJ = null;
        }
        if (Intrinsics.areEqual(objLIZJ, this.L0)) {
            return;
        }
        T model2 = getModel();
        if (model2 != null) {
            objLIZJ2 = model2.LIZJ();
        }
        this.L0 = objLIZJ2;
        getCubeContainerView().LJI(getLoadSchemaModel(), new ALambdaS921S0100000_37((DitoLynxView) this, 241));
    }

    public final Map<String, Object> LJLJI() {
        String strLJIIJ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        T model = getModel();
        String str = "";
        if (model == null || (strLJIIJ = model.LJIIJ()) == null) {
            strLJIIJ = "";
        }
        linkedHashMap.put("raw_data", strLJIIJ);
        linkedHashMap.put("preload", Boolean.FALSE);
        C1GFA c1gfa = C1GFA.LIZ;
        CubeInternalSchemaModel loadSchemaModel = getLoadSchemaModel();
        CubeConfig cubeConfig = getCubeContainerView().getCubeConfig();
        c1gfa.getClass();
        linkedHashMap.put("queryItems", C1GFA.LJIIIZ(loadSchemaModel, cubeConfig));
        linkedHashMap.put("ditoPageQueryItems", getDitoViewModel().b.getValue());
        String str2 = getDitoViewModel().z.get("dito_trace_session_id");
        if (str2 != null) {
            str = str2;
        }
        linkedHashMap.put("dito_trace_session_id", str);
        return linkedHashMap;
    }

    @Override // com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView, com.bytedance.locallife.dito.core.BaseDitoView
    public final void onCreate() throws JSONException {
        super.onCreate();
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreate:");
        sb.append(getLoadSchemaModel().getSchema());
        c1916390zrO.d("dito_component", StringBuilderCache.release(sb));
        Activity activityLJJLL = LJJLL();
        if (activityLJJLL != null) {
            CubeContainerView cubeContainerView = getCubeContainerView();
            CubeConfig cubeConfig = new CubeConfig(activityLJJLL, getDitoViewModel().d, new CubeInitConfig(null, null), new LynxInitConfig(null, null, null, null, false, false, "dito_lynx_default_group", false, false, null, false, false, C1539820q41.LIZIZ(), 1073741824, 0, 0, null, true, LynxInitConfig.DEFAULT_THREAD_STRATEGY.id(), false, C1909630zgU.LIZIZ(), false, true), new LynxLoadConfig(false, false, null, null, null, false, false));
            C1909630zgU.LIZ(this, cubeConfig.getLynxLoadConfig());
            CubeContainerView.LIZLLL(cubeContainerView, cubeConfig, getLoadSchemaModel(), false, 12);
            addView(getCubeContainerView());
        }
    }

    public final void setCubeListener(ICubeListener iCubeListener) {
        this.g1 = iCubeListener;
    }

    @Override // com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView
    public final void LJJJLZIJ(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        getCubeContainerView().LJIIIIZZ(id);
    }

    @Override // com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView
    public final LynxBaseUI LJJJJJ(String id) {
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

    @Override // com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView
    public final View LJJJJL(String id) {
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

    @Override // com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView
    public final void LJJJLIIL(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        if (DitoCommonSettings.LIZ().getFixLynxLayoutCallApiError()) {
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
        cubeContainerView2.LJIIIIZZ(id);
    }

    @Override // com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView, com.bytedance.locallife.dito.core.BaseDitoView, com.bytedance.locallife.dito.baseview.RoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.lo.dit.com.ly.dit47", "com_bytedance_locallife_dito_common_lynx_DitoLynxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView
    public final String LJLIIL(String defaultUrl) {
        String string;
        Intrinsics.checkNotNullParameter(defaultUrl, "defaultUrl");
        String strLJLIIL = super.LJLIIL(defaultUrl);
        Object obj = getPageQueryItems().get("lynx_card_params");
        String string2 = null;
        if (obj != null) {
            Uri uri = Uri.parse(strLJLIIL);
            Uri.Builder builderBuildUpon = uri.buildUpon();
            if (obj instanceof String) {
                try {
                    Map map = (Map) GsonProtectorUtils.fromJson(getDitoViewModel().f7976m, (String) obj, new TypeToken<Map<String, Object>>() { // from class: X.01ll
                    }.getType());
                    if (map != null) {
                        builderBuildUpon.clearQuery();
                        Set<String> queryParameterNames = uri.getQueryParameterNames();
                        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "uri.queryParameterNames");
                        for (String str : queryParameterNames) {
                            Object objRemove = map.remove(str);
                            if (objRemove == null || builderBuildUpon.appendQueryParameter(str, objRemove.toString()) == null) {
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
                    CatcherTrace.reportThrowable(e, "c.b.lo.dit.com.ly.dit47", "temur", "org/json/JSONException", ProfileManager.VERSION);
                    builderBuildUpon.appendQueryParameter("lynx_card_params", (String) obj);
                }
            } else {
                builderBuildUpon.appendQueryParameter("lynx_card_params", obj.toString());
            }
            string2 = builderBuildUpon.build().toString();
        }
        if (string2 != null) {
            return string2;
        }
        return strLJLIIL;
    }

    @Override // com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView
    public final void LJJJJZ(String id, MotionEvent ev) {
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

    @Override // X.InterfaceC1912960zlr
    public final void ah(String eventName, Map<String, ? extends Object> map) {
        String str;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        String logTag = getLogTag();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendEvent2Js ");
        T model = getModel();
        JSONObject jSONObjectLJI = null;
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
        c1916390zrO.d(logTag, StringBuilderCache.release(sb));
        CubeContainerView cubeContainerView = getCubeContainerView();
        if (map != null) {
            jSONObjectLJI = C1910160zhL.LJI(map);
        }
        CubeContainerView.LJIILIIL(cubeContainerView, eventName, jSONObjectLJI);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DitoLynxView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.W = attributeSet;
        this.H0 = i;
        this.P0 = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37((DitoLynxView) this, 156));
        this.V0 = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37((DitoLynxView) this, 157));
        this.b1 = LazyKt__LazyJVMKt.lazy(new ALambdaS562S0200000_37(context, (Context) this, 61));
    }
}
