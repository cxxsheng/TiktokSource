package com.bytedance.locallife.dito.common.lynx;

import X.C1910160zhL;
import X.C1910780ziL;
import X.C1916390zrO;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.locallife.cube.api.config.CubeContext;
import com.bytedance.locallife.cube.api.config.LynxLoadConfig;
import com.bytedance.locallife.cube.api.i.ICubeListener;
import com.bytedance.locallife.cube.api.model.CubeLynxError;
import com.bytedance.locallife.dito.common.settings.DitoCommonSettings;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.dito.data.DitoNode;
import com.bytedance.locallife.dito.data.DitoPageInfo;
import com.bytedance.locallife.dito.model.BaseDitoModel;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public class DitoCubeListener extends ICubeListener.Base {
    public final BaseDitoView<?> a;
    public final String b;
    public final boolean c;
    public final boolean d;

    public DitoCubeListener() {
        throw null;
    }

    public final BaseDitoView<?> getDitoView() {
        return this.a;
    }

    public final BaseDitoModel<?> LIZ() {
        return this.a.getModel();
    }

    @Override // com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
    public final void afterRender() {
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("afterRender:");
        sb.append(this.b);
        c1916390zrO.i("DitoLynxView", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
    public final void beforeLoadTemplate() {
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("beforeLoadTemplate:");
        sb.append(this.b);
        c1916390zrO.i("DitoLynxView", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
    public final void beforeReadTemplate() {
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("beforeReadTemplate:");
        sb.append(this.b);
        c1916390zrO.i("DitoLynxView", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
    public final void beforeRender() {
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("beforeRender:");
        sb.append(this.b);
        c1916390zrO.i("DitoLynxView", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
    public final void onLynxViewAndJSRuntimeDestroy() {
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLynxViewAndJSRuntimeDestroy url:");
        sb.append(this.b);
        c1916390zrO.d("DitoLynxView", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
    public final void onLynxViewClientDestroy() {
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLynxViewClientDestroy:");
        sb.append(this.b);
        c1916390zrO.d("DitoLynxView", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
    public final void loadTemplateReady(ResourceInfo resourceInfo) {
        Intrinsics.checkNotNullParameter(resourceInfo, "resourceInfo");
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadTemplateReady:");
        sb.append(this.b);
        c1916390zrO.i("DitoLynxView", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
    public void onFirstScreen(CubeContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFirstScreen url:");
        sb.append(this.b);
        c1916390zrO.d("DitoLynxView", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
    public void onPageUpdate(CubeContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageUpdate url:");
        sb.append(this.b);
        c1916390zrO.i("DitoLynxView", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
    public final void onRuntimeReady(CubeContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRuntimeReady url:");
        sb.append(this.b);
        c1916390zrO.i("DitoLynxView", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
    public void loadTemplateError(Throwable th) {
        String message;
        C1910780ziL c1910780ziL;
        String message2;
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadTemplateError:");
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        c1916390zrO.e("DitoLynxView", StringBuilderCache.release(sb));
        BaseDitoModel<?> baseDitoModelLIZ = LIZ();
        if (baseDitoModelLIZ != null && (c1910780ziL = baseDitoModelLIZ.LJI) != null) {
            if (th == null || (message2 = th.getMessage()) == null) {
                message2 = "load template failed";
            }
            C1910160zhL.LJFF(c1910780ziL, message2, "load_template_failed");
        }
    }

    @Override // com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
    public final void onBeforeLoadTransformLynxKitParams(LynxLoadConfig lynxLoadConfig) {
        Intrinsics.checkNotNullParameter(lynxLoadConfig, "lynxLoadConfig");
        if (!this.c) {
            BaseDitoModel<?> baseDitoModelLIZ = LIZ();
            boolean z = false;
            if (baseDitoModelLIZ != null && C1910160zhL.LJ(baseDitoModelLIZ)) {
                z = true;
            }
            Map<String, Object> initData = lynxLoadConfig.getInitData();
            if (initData != null) {
                initData.put("dito_is_create_from_default_view", Boolean.valueOf(z));
            }
        }
    }

    @Override // com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
    public final void onBeforeUpdateData(Map<String, Object> data) {
        BaseDitoModel<?> baseDitoModelLIZ;
        DitoNode ditoNode;
        Map<String, Object> btmParams;
        Intrinsics.checkNotNullParameter(data, "data");
        if (!this.c) {
            BaseDitoModel<?> baseDitoModelLIZ2 = LIZ();
            boolean z = false;
            if (baseDitoModelLIZ2 != null && C1910160zhL.LJ(baseDitoModelLIZ2)) {
                z = true;
            }
            data.put("dito_is_create_from_default_view", Boolean.valueOf(z));
        }
        if (this.d && (baseDitoModelLIZ = LIZ()) != null && (ditoNode = baseDitoModelLIZ.LIZIZ.LIZ) != null && (btmParams = ditoNode.getBtmParams()) != null) {
            data.put("btmParams", btmParams);
        }
    }

    @Override // com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
    public final void onDataUpdated(CubeContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDataUpdated url:");
        sb.append(this.b);
        c1916390zrO.i("DitoLynxView", StringBuilderCache.release(sb));
        LIZIZ(null, context, null);
    }

    @Override // com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
    public void onLoadSuccess(CubeContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadSuccess url:");
        sb.append(this.b);
        c1916390zrO.d("DitoLynxView", StringBuilderCache.release(sb));
        LIZIZ(null, context, null);
    }

    @Override // com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
    public void beforeUpdateProps(Map<String, Object> globalProps) {
        String id;
        boolean z;
        Intrinsics.checkNotNullParameter(globalProps, "globalProps");
        super.beforeUpdateProps(globalProps);
        if (!this.c) {
            if (!Intrinsics.areEqual(globalProps.get("dito_is_ever_create_from_default_view"), Boolean.TRUE) && !C1910160zhL.LJ(LIZ())) {
                z = false;
            } else {
                z = true;
            }
            globalProps.put("dito_is_ever_create_from_default_view", Boolean.valueOf(z));
        }
        BaseDitoModel<?> baseDitoModelLIZ = LIZ();
        if (baseDitoModelLIZ != null) {
            Pair[] pairArr = new Pair[3];
            pairArr[0] = TuplesKt.to("dito_node_tag", baseDitoModelLIZ.LIZIZ.LIZIZ);
            pairArr[1] = TuplesKt.to("dito_is_create_from_default_view", Boolean.valueOf(C1910160zhL.LJ(baseDitoModelLIZ)));
            DitoPageInfo ditoPageInfo = baseDitoModelLIZ.LIZ.f;
            if (ditoPageInfo == null || (id = ditoPageInfo.getId()) == null) {
                id = "";
            }
            pairArr[2] = TuplesKt.to("dito_page_entity_id", id);
            Map<? extends String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            if (mapMutableMapOf != null) {
                if (this.c) {
                    mapMutableMapOf.remove("dito_is_create_from_default_view");
                    mapMutableMapOf.remove("dito_is_ever_create_from_default_view");
                }
                globalProps.putAll(mapMutableMapOf);
            }
        }
    }

    @Override // com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
    public final void onFirstLoadPerfReady(CubeContext context, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFirstLoadPerfReady url:");
        sb.append(this.b);
        c1916390zrO.i("DitoLynxView", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
    public final void onPageStart(String str, CubeContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageStart url:");
        sb.append(str);
        c1916390zrO.i("DitoLynxView", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
    public final void onTimingSetup(CubeContext context, Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onTimingSetup url:");
        sb.append(this.b);
        c1916390zrO.d("DitoLynxView", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
    public final void onLoadUriSucceed(String uri, CubeContext context) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(context, "context");
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadUriSucceed uri:");
        sb.append(uri);
        c1916390zrO.d("DitoLynxView", StringBuilderCache.release(sb));
        LIZIZ(null, context, null);
    }

    @Override // com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
    public final void onReceivedError(CubeContext context, CubeLynxError cubeLynxError) {
        String message;
        Intrinsics.checkNotNullParameter(context, "context");
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReceivedError url:");
        if (cubeLynxError != null) {
            message = cubeLynxError.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        c1916390zrO.w("DitoLynxView", StringBuilderCache.release(sb));
        LIZIZ("lynx_error", context, cubeLynxError);
    }

    public DitoCubeListener(BaseDitoView ditoView, boolean z, int i) {
        BaseDitoModel model;
        DitoNode ditoNode;
        Map<String, String> template;
        String str = null;
        if ((i & 2) != 0 && (model = ditoView.getModel()) != null && (ditoNode = model.LIZIZ.LIZ) != null && (template = ditoNode.getTemplate()) != null) {
            str = template.get("url");
        }
        z = (i & 4) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(ditoView, "ditoView");
        this.a = ditoView;
        this.b = str;
        this.c = z;
        this.d = DitoCommonSettings.LIZ().getEnableBtmParamsToLynxData();
    }

    @Override // com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
    public final void afterReadTemplate(String url, byte[] lynxFile, IBulletLifeCycle listener) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(lynxFile, "lynxFile");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("afterReadTemplate:");
        sb.append(url);
        c1916390zrO.i("DitoLynxView", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
    public void onLoadUriFailed(String uri, CubeContext context, Throwable cause) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cause, "cause");
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadUriFailed uri:");
        sb.append(uri);
        sb.append(",cause:");
        sb.append(cause.getMessage());
        c1916390zrO.e("DitoLynxView", StringBuilderCache.release(sb));
        LIZIZ("load_uri_failed", context, cause);
    }

    public final void LIZIZ(String str, CubeContext cubeContext, Throwable th) {
        C1910780ziL c1910780ziL;
        Long lValueOf;
        C1910780ziL c1910780ziL2;
        C1910780ziL c1910780ziL3;
        C1910780ziL c1910780ziL4;
        Map<String, ? extends Object> map;
        BaseDitoModel<?> baseDitoModelLIZ = LIZ();
        if (baseDitoModelLIZ == null || (c1910780ziL4 = baseDitoModelLIZ.LJI) == null || (map = c1910780ziL4.LIZ) == null || !map.containsKey("geckoId")) {
            BaseDitoModel<?> baseDitoModelLIZ2 = LIZ();
            String statisticFrom = null;
            if (baseDitoModelLIZ2 != null && (c1910780ziL = baseDitoModelLIZ2.LJI) != null) {
                Pair[] pairArr = new Pair[2];
                ResourceInfo resourceInfo = cubeContext.LJIILLIIL;
                if (resourceInfo != null) {
                    lValueOf = Long.valueOf(resourceInfo.getVersion());
                } else {
                    lValueOf = null;
                }
                pairArr[0] = TuplesKt.to("geckoId", lValueOf);
                ResourceInfo resourceInfo2 = cubeContext.LJIILLIIL;
                if (resourceInfo2 != null) {
                    statisticFrom = resourceInfo2.getStatisticFrom();
                }
                pairArr[1] = TuplesKt.to("resFrom", statisticFrom);
                c1910780ziL.LIZ = MapsKt__MapsKt.mapOf(pairArr);
            }
        }
        if (th != null) {
            String str2 = "";
            if (th instanceof CubeLynxError) {
                BaseDitoModel<?> baseDitoModelLIZ3 = LIZ();
                if (baseDitoModelLIZ3 != null && (c1910780ziL3 = baseDitoModelLIZ3.LJI) != null) {
                    String message = th.getMessage();
                    if (message != null) {
                        str2 = message;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("lynx_");
                    sb.append(((CubeLynxError) th).getErrorCode());
                    C1910160zhL.LJFF(c1910780ziL3, str2, StringBuilderCache.release(sb));
                    return;
                }
                return;
            }
            BaseDitoModel<?> baseDitoModelLIZ4 = LIZ();
            if (baseDitoModelLIZ4 == null || (c1910780ziL2 = baseDitoModelLIZ4.LJI) == null) {
                return;
            }
            String message2 = th.getMessage();
            if (message2 != null) {
                str2 = message2;
            }
            C1910160zhL.LJFF(c1910780ziL2, str2, str);
        }
    }

    @Override // com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
    public final void onTimingUpdate(CubeContext context, Map<String, Object> map, Map<String, Long> map2, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onTimingUpdate url:");
        sb.append(this.b);
        c1916390zrO.i("DitoLynxView", StringBuilderCache.release(sb));
    }
}
