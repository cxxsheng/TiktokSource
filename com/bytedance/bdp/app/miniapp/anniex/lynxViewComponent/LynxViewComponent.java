package com.bytedance.bdp.app.miniapp.anniex.lynxViewComponent;

import X.C0J45;
import X.C0JPQ;
import X.C0JPR;
import X.C490090J3s;
import X.C894320Yvz;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.bdp.app.miniapp.anniex.AnnieContainerContextService;
import com.bytedance.bdp.app.miniapp.anniex.AnnieContainerContextService.BdpAnnieXLynxModelBuilder;
import com.bytedance.bdp.app.miniapp.anniex.lynxViewComponent.LynxViewComponent;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfigParser;
import com.bytedance.bdp.app.miniapp.pkg.config.PathConfig;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.utils.NativeDimenUtil;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.CallbackDataHelper;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.json.JsonFieldConstraintException;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.model.Response;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unisus.uniservice.base_bundle.BaseBundleModel;
import com.bytedance.unisus.uniservice.base_bundle.IBaseBundleVersionInfo;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.behavior.ImageInterceptor;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import com.tt.miniapp.component.nativeview.StatefulNativeComponent;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.view.webcore.AbsoluteLayout;
import com.tt.miniapphost.util.JsonBuilder;
import com.tt.option.ext.WebEventCallback;
import java.util.Map;
import javax.xml.transform.Transformer;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class LynxViewComponent extends StatefulNativeComponent {
    public C0JPQ a;

    @Override // com.tt.miniapp.component.nativeview.StatefulNativeComponent, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxViewComponent(MiniAppContext miniAppContext) {
        super(miniAppContext);
        Intrinsics.checkNotNullParameter(miniAppContext, "miniAppContext");
    }

    public final void LIZ(JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("operateLynxView: ");
        sb.append(data);
        BdpLogger.i("LynxViewComponent", StringBuilderCache.release(sb));
        BdpPool.postMain(new ALambdaS536S0200000_11(data, this, 13));
    }

    @Override // com.tt.miniapp.component.nativeview.StatefulNativeComponent
    public final void onPagePause(LifecycleOwner owner) {
        C490090J3s c490090J3s;
        Intrinsics.checkNotNullParameter(owner, "owner");
        BdpLogger.i("LynxViewComponent", "onPagePause");
        super.onPagePause(owner);
        C0JPQ c0jpq = this.a;
        if (c0jpq != null && (c490090J3s = c0jpq.d) != null) {
            c490090J3s.LJII.onHide();
        }
    }

    @Override // com.tt.miniapp.component.nativeview.StatefulNativeComponent
    public final void onPageResume(LifecycleOwner owner) throws JSONException {
        C490090J3s c490090J3s;
        Intrinsics.checkNotNullParameter(owner, "owner");
        BdpLogger.i("LynxViewComponent", "onPageResume");
        super.onPageResume(owner);
        C0JPQ c0jpq = this.a;
        if (c0jpq != null && (c490090J3s = c0jpq.d) != null) {
            c490090J3s.LJII.onShow();
        }
    }

    @Override // com.tt.miniapp.component.nativeview.StatefulNativeComponent, com.tt.miniapp.component.nativeview.BaseNativeComponent
    public final void onDestroy(WebEventCallback webEventCallback) throws JSONException {
        BdpLogger.i("LynxViewComponent", "onDestroy");
        super.onDestroy(webEventCallback);
        C0JPQ c0jpq = this.a;
        if (c0jpq != null) {
            C490090J3s c490090J3s = c0jpq.d;
            if (c490090J3s != null) {
                c490090J3s.LJII.destroy();
                ((AnnieContainerContextService) c490090J3s.LIZ.getService(AnnieContainerContextService.class)).unRegisterLynxView(c490090J3s);
            }
            JSONObject jSONObjectLIZIZ = C0J45.LIZIZ(c0jpq.b.getEmbedId(), "onDestroy");
            LynxViewComponent lynxViewComponent = c0jpq.b;
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZIZ);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "data.toString()");
            lynxViewComponent.publishEventToWebView("onLynxViewEvent", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            C490090J3s c490090J3s2 = c0jpq.d;
            if (c490090J3s2 != null) {
                ((AnnieContainerContextService) c0jpq.c.getService(AnnieContainerContextService.class)).removeContainerId2EmbedId(c490090J3s2.LJIIIIZZ);
            }
        }
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public final void onUpdateView(ParamsProvider updateProperties, WebEventCallback webEventCallback) {
        Intrinsics.checkNotNullParameter(updateProperties, "updateProperties");
        BdpLogger.i("LynxViewComponent", "onUpdateView");
        C0JPQ c0jpq = this.a;
        if (c0jpq != null) {
            if (DebugUtil.DEBUG) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateView ");
                sb.append(updateProperties);
                BdpLogger.i("DiggingLynxView", StringBuilderCache.release(sb));
            }
            if (c0jpq.getMLynxViewModel() == null) {
                C0JPQ.LIZ(webEventCallback, 1003, 10402, "internal error", 91, "F");
                return;
            }
            C0JPR mLynxViewModel = c0jpq.getMLynxViewModel();
            if (mLynxViewModel != null) {
                try {
                    JSONObject jSONObjectAsJsonObj = updateProperties.asJsonObj();
                    JSONObject jSONObjectOptJSONObject = jSONObjectAsJsonObj.optJSONObject("position");
                    if (jSONObjectOptJSONObject != null) {
                        if (jSONObjectOptJSONObject.has("left")) {
                            mLynxViewModel.LJFF = NativeDimenUtil.convertRxToPx(jSONObjectOptJSONObject.optInt("left"));
                        }
                        if (jSONObjectOptJSONObject.has("top")) {
                            mLynxViewModel.LJI = NativeDimenUtil.convertRxToPx(jSONObjectOptJSONObject.optInt("top"));
                        }
                    } else {
                        mLynxViewModel.LJ = false;
                    }
                    if (jSONObjectAsJsonObj.has("zIndex")) {
                        mLynxViewModel.LJIIJ = true;
                        mLynxViewModel.LJIIIZ = jSONObjectAsJsonObj.optInt("zIndex");
                    } else {
                        mLynxViewModel.LJIIJ = false;
                    }
                    if (jSONObjectAsJsonObj.has("fixed")) {
                        mLynxViewModel.LJIIL = true;
                        mLynxViewModel.LJIIJJI = jSONObjectAsJsonObj.optBoolean("fixed");
                    } else {
                        mLynxViewModel.LJIIL = false;
                    }
                    if (jSONObjectAsJsonObj.has("isInScrollView")) {
                        mLynxViewModel.LJIILIIL = jSONObjectAsJsonObj.optBoolean("isInScrollView");
                    }
                    C0JPR mLynxViewModel2 = c0jpq.getMLynxViewModel();
                    if (mLynxViewModel2 == null) {
                        C0JPQ.LIZ(webEventCallback, 1001, 10402, "update failed", 1, "F");
                        return;
                    }
                    ViewGroup.LayoutParams layoutParams = c0jpq.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.tt.miniapp.view.webcore.AbsoluteLayout.LayoutParams");
                    AbsoluteLayout.LayoutParams layoutParams2 = (AbsoluteLayout.LayoutParams) layoutParams;
                    if (mLynxViewModel2.LJ) {
                        int webScrollX = mLynxViewModel2.LJFF;
                        int webScrollY = mLynxViewModel2.LJI;
                        if (!mLynxViewModel2.LJIILIIL) {
                            webScrollX -= c0jpq.getContainer().getWebScrollX();
                            webScrollY -= c0jpq.getContainer().getWebScrollY();
                        }
                        layoutParams2.x = webScrollX;
                        layoutParams2.y = webScrollY;
                    }
                    if (mLynxViewModel2.LJIIJ) {
                        layoutParams2.zIndex = mLynxViewModel2.LJIIIZ;
                    }
                    if (mLynxViewModel2.LJIIL) {
                        layoutParams2.isFixed = mLynxViewModel2.LJIIJJI;
                    }
                    c0jpq.requestLayout();
                    int i = mLynxViewModel2.LJII;
                    int i2 = mLynxViewModel2.LJIIIIZZ;
                    if (webEventCallback == null) {
                        return;
                    }
                    JsonBuilder jsonBuilder = new JsonBuilder(webEventCallback.buildErrorMsg("ok"));
                    JsonBuilder jsonBuilder2 = new JsonBuilder();
                    jsonBuilder2.put("viewId", Integer.valueOf(c0jpq.getMComponent().getComponentId()));
                    jsonBuilder2.put("width", Integer.valueOf(NativeDimenUtil.convertPxToRx(i)));
                    jsonBuilder2.put("height", Integer.valueOf(NativeDimenUtil.convertPxToRx(i2)));
                    jsonBuilder.put("data", jsonBuilder2.build());
                    webEventCallback.invokeHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jsonBuilder.build()));
                    return;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.ann1.lyn32.lyn27", "u", "java/lang/Throwable", ProfileManager.VERSION);
                    BdpLogger.e("LynxViewModel", th);
                }
            }
            C0JPQ.LIZ(webEventCallback, 1001, 20000, "update failed", 1, "D");
        }
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [com.tt.miniapp.view.webcore.AbsoluteLayout, com.tt.option.ext.WebEventCallback, java.lang.Object] */
    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public final View onCreateView(Context context, AbsoluteLayout absoluteLayout, ParamsProvider properties, WebEventCallback webEventCallback) {
        String pagePath;
        Map map;
        String str;
        IBaseBundleVersionInfo versionInfo;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Map map2;
        AbsoluteLayout container = absoluteLayout;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(properties, "properties");
        BdpLogger.i("LynxViewComponent", "onCreateView: ");
        C0JPQ c0jpq = new C0JPQ(container, this, getMiniAppContext());
        try {
            C0JPR c0jpr = new C0JPR(properties);
            c0jpq.e = c0jpr;
            String str2 = c0jpr.LIZ;
            JsonUtils.Companion companion = JsonUtils.Companion;
            JSONObject jSONObject = c0jpr.LIZJ;
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            Map<String, Object> mapJsonToMap = companion.jsonToMap(jSONObject);
            AnnieContainerContextService annieContainerContextService = (AnnieContainerContextService) c0jpq.c.getService(AnnieContainerContextService.class);
            AppbrandSinglePage page = c0jpq.b.getPage();
            if (page != null) {
                pagePath = page.getPagePath();
            } else {
                pagePath = null;
            }
            Intrinsics.checkNotNull(pagePath);
            AppConfig appConfigCache = ((AbsPkgSource) c0jpq.c.getService(AbsPkgSource.class)).getAppConfigCache(pagePath);
            Intrinsics.checkNotNull(appConfigCache);
            if (DebugUtil.DEBUG) {
                Object[] objArr = new Object[1];
                StringBuilder sb = StringBuilderCache.get();
                sb.append("pathConfig: ");
                PathConfig pathConfig = appConfigCache.getPathConfig(pagePath);
                if (pathConfig != null) {
                    map2 = (Map) pathConfig.LJIILLIIL.getValue();
                } else {
                    map2 = null;
                }
                sb.append(map2);
                objArr[0] = StringBuilderCache.release(sb);
                BdpLogger.i("BasicLynxView", objArr);
            }
            PathConfig pathConfig2 = appConfigCache.getPathConfig(pagePath);
            if (pathConfig2 != null && (map = (Map) pathConfig2.LJIILLIIL.getValue()) != null && (str = (String) map.get(str2)) != null) {
                BaseBundleModel baseBundle = ((JsRuntimeService) c0jpq.c.getService(JsRuntimeService.class)).getBaseBundle();
                if (baseBundle != null) {
                    versionInfo = baseBundle.getBaseBundleModel().getVersionInfo();
                } else {
                    versionInfo = null;
                }
                String appId = c0jpq.c.getAppInfo().getAppId();
                String str3 = "";
                if (appId == null) {
                    appId = "";
                }
                String url = AppConfigParser.LIZ(str, appId, versionInfo);
                AnnieContainerContextService.BdpAnnieXLynxModelBuilder bdpAnnieXLynxModelBuilder = annieContainerContextService.new BdpAnnieXLynxModelBuilder();
                Intrinsics.checkNotNullParameter(url, "url");
                bdpAnnieXLynxModelBuilder.LIZ = url;
                JSONObject jSONObject2 = c0jpr.LIZIZ;
                if (jSONObject2 != null && (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2)) != null) {
                    str3 = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                }
                TemplateData templateDataFromString = TemplateData.fromString(str3);
                Intrinsics.checkNotNullExpressionValue(templateDataFromString, "fromString(jsonString)");
                templateDataFromString.updateWithTemplateData(bdpAnnieXLynxModelBuilder.LIZIZ);
                bdpAnnieXLynxModelBuilder.LIZIZ = templateDataFromString;
                bdpAnnieXLynxModelBuilder.LIZIZ(mapJsonToMap);
                bdpAnnieXLynxModelBuilder.LIZLLL = "lynxComponent";
                AnnieXLynxModel annieXLynxModelLIZ = bdpAnnieXLynxModelBuilder.LIZ();
                final MiniAppContext miniAppContext = c0jpq.c;
                final LynxViewComponent lynxViewComponent = c0jpq.b;
                C490090J3s c490090J3sCreateAnnieLynxView = annieContainerContextService.createAnnieLynxView(annieXLynxModelLIZ, new C894320Yvz(miniAppContext, lynxViewComponent) { // from class: X.0J44
                    public static final /* synthetic */ int d = 0;
                    public final LynxViewComponent a;
                    public boolean b;
                    public boolean c;

                    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void loadImage(Context context2, String str4, String str5, float f, float f2, Transformer transformer, ImageInterceptor.CompletionHandler handler) {
                        Intrinsics.checkNotNullParameter(context2, "context");
                        Intrinsics.checkNotNullParameter(handler, "handler");
                    }

                    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onDataUpdated(AnnieXLynxView annieXLynxView) {
                    }

                    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onFirstLoadPerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject3) {
                    }

                    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onModuleMethodInvoked(String str4, String str5, int i) {
                    }

                    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onPageUpdate(AnnieXLynxView annieXLynxView) {
                    }

                    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onReceivedError(AnnieXLynxView annieXLynxView, LynxError lynxError) {
                    }

                    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onReceivedError(AnnieXLynxView annieXLynxView, String str4) {
                    }

                    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onScrollStart(LynxViewClient.ScrollInfo scrollInfo) {
                    }

                    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onScrollStop(LynxViewClient.ScrollInfo scrollInfo) {
                    }

                    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onUpdatePerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject3) {
                    }

                    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onFirstScreen(AnnieXLynxView annieXLynxView) {
                        if (DebugUtil.DEBUG) {
                            BdpLogger.i("LynxComponentLifeCycle", "onFirstScreen");
                        }
                    }

                    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onRuntimeReady(AnnieXLynxView annieXLynxView) throws JSONException {
                        if (DebugUtil.DEBUG) {
                            BdpLogger.i("LynxComponentLifeCycle", "onRuntimeReady");
                        }
                        JSONObject jSONObjectLIZIZ = C0J45.LIZIZ(this.a.getEmbedId(), "onReady");
                        LynxViewComponent lynxViewComponent2 = this.a;
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZIZ);
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "data.toString()");
                        lynxViewComponent2.publishEventToWebView("onLynxViewEvent", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
                    }

                    @Override // X.C894320Yvz
                    public final void LIZIZ(Response response) {
                        Intrinsics.checkNotNullParameter(response, "response");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onTemplateReady isPreloaded: ");
                        sb2.append(response.LJIIJJI);
                        sb2.append(" originFrom:");
                        sb2.append(response.LJIIL);
                        sb2.append(" isRequestReused=");
                        sb2.append(response.getOriginFrom());
                        sb2.append(" isCache=");
                        sb2.append(response.isCache());
                        BdpLogger.i("LynxComponentLifeCycle", StringBuilderCache.release(sb2));
                    }

                    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onTimingSetup(Map<String, Object> map3) {
                        Map map4;
                        Long l;
                        if (DebugUtil.DEBUG) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("onTimingSetup: ");
                            sb2.append(map3);
                            BdpLogger.i("LynxComponentLifeCycle", StringBuilderCache.release(sb2));
                        }
                        if (map3 != null && !this.b) {
                            Object obj = map3.get("setup_timing");
                            if ((obj instanceof Map) && (map4 = (Map) obj) != null) {
                                Object obj2 = map4.get("draw_end");
                                if ((obj2 instanceof Long) && (l = (Long) obj2) != null && l.longValue() > 0) {
                                    this.b = true;
                                    BdpLogger.i("LynxComponentLifeCycle", "report FP");
                                }
                            }
                        }
                    }

                    {
                        Intrinsics.checkNotNullParameter(miniAppContext, "appContext");
                        Intrinsics.checkNotNullParameter(lynxViewComponent, "component");
                        this.a = lynxViewComponent;
                    }

                    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onLoadUriSuccess(Uri uri, AnnieXLynxView annieXLynxView) {
                        if (DebugUtil.DEBUG) {
                            BdpLogger.i("LynxComponentLifeCycle", "onLoadUriSuccess");
                        }
                    }

                    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onPageStart(AnnieXLynxView annieXLynxView, String str4) {
                        if (DebugUtil.DEBUG) {
                            BdpLogger.i("LynxComponentLifeCycle", "onPageStart");
                        }
                    }

                    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onLoadStart(Uri uri, AnnieXLynxView annieXLynxView) {
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        BdpLogger.i("LynxComponentLifeCycle", "onLoadStart");
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C0J45.LIZIZ(this.a.getEmbedId(), "onLoad"));
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "createLifeCycleMessage(c…TATUS_ON_LOAD).toString()");
                        this.a.publishEventToWebView("onLynxViewEvent", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
                    }

                    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onTemplateReady(String resFrom, boolean z) {
                        Intrinsics.checkNotNullParameter(resFrom, "resFrom");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onTemplateReady resFrom: ");
                        sb2.append(resFrom);
                        sb2.append(" isFromMemory ");
                        sb2.append(z);
                        BdpLogger.i("LynxComponentLifeCycle", StringBuilderCache.release(sb2));
                    }

                    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onLoadFail(Uri uri, Throwable e) throws JSONException {
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        Intrinsics.checkNotNullParameter(e, "e");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onLoadFail: ");
                        sb2.append(e);
                        BdpLogger.w("LynxComponentLifeCycle", StringBuilderCache.release(sb2));
                        JSONObject jSONObjectLIZ = C0J45.LIZ(this.a.getEmbedId(), e.toString());
                        LynxViewComponent lynxViewComponent2 = this.a;
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZ);
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "errData.toString()");
                        lynxViewComponent2.publishEventToWebView("onLynxViewEvent", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C0J45.LIZIZ(this.a.getEmbedId(), "onError"));
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3, "createLifeCycleMessage(c…ATUS_ON_ERROR).toString()");
                        this.a.publishEventToWebView("onLynxViewEvent", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3);
                    }

                    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onLoadFailed(AnnieXLynxView annieXLynxView, String str4) throws JSONException {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onLoadFailed: ");
                        sb2.append(str4);
                        BdpLogger.w("LynxComponentLifeCycle", StringBuilderCache.release(sb2));
                        String embedId = this.a.getEmbedId();
                        if (str4 == null) {
                            str4 = "";
                        }
                        JSONObject jSONObjectLIZ = C0J45.LIZ(embedId, str4);
                        LynxViewComponent lynxViewComponent2 = this.a;
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZ);
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "errData.toString()");
                        lynxViewComponent2.publishEventToWebView("onLynxViewEvent", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C0J45.LIZIZ(this.a.getEmbedId(), "onError"));
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3, "createLifeCycleMessage(c…ATUS_ON_ERROR).toString()");
                        this.a.publishEventToWebView("onLynxViewEvent", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3);
                    }

                    @Override // X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onTimingUpdate(Map<String, Object> map3, Map<String, Long> map4, String str4) {
                        Map map5;
                        Map map6;
                        Long l;
                        if (DebugUtil.DEBUG) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("onTimingUpdate: timing-");
                            sb2.append(map3);
                            sb2.append(", update-");
                            sb2.append(map4);
                            BdpLogger.i("LynxComponentLifeCycle", StringBuilderCache.release(sb2));
                        }
                        if (map3 != null && !this.c) {
                            Object obj = map3.get("update_timings");
                            if ((obj instanceof Map) && (map5 = (Map) obj) != null) {
                                Object obj2 = map5.get("__lynx_timing_actual_fmp");
                                if ((obj2 instanceof Map) && (map6 = (Map) obj2) != null) {
                                    Object obj3 = map6.get("draw_end");
                                    if ((obj3 instanceof Long) && (l = (Long) obj3) != null && l.longValue() > 0) {
                                        this.c = true;
                                        BdpLogger.i("LynxComponentLifeCycle", "report FMP LCP");
                                    }
                                }
                            }
                        }
                    }
                });
                c0jpq.d = c490090J3sCreateAnnieLynxView;
                c0jpq.LIZIZ(c0jpr, c490090J3sCreateAnnieLynxView);
                ((AnnieContainerContextService) c0jpq.c.getService(AnnieContainerContextService.class)).addContainerId2EmbedId(annieXLynxModelLIZ.getSessionId(), c0jpq.b.getEmbedId());
                C490090J3s c490090J3s = c0jpq.d;
                if (c490090J3s != null) {
                    c490090J3s.LIZIZ();
                }
                if (webEventCallback != null) {
                    webEventCallback.invokeHandler(ApiCallbackData.Builder.Companion.createOk("insertLynxView").toString());
                }
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("cannot find lynx schema: ");
                sb2.append(str2);
                BdpLogger.e("BasicLynxView", StringBuilderCache.release(sb2));
                if (webEventCallback != null) {
                    webEventCallback.invokeHandler(CallbackDataHelper.buildInternalError("insertLynxView", "cannot find lynx schema").toString());
                }
            }
        } catch (JsonFieldConstraintException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.ann1.lyn32.bas84", "av", "com/bytedance/bdp/appbase/json/JsonFieldConstraintException", ProfileManager.VERSION);
            BdpLogger.e("BasicLynxView", e);
            if (container != 0) {
                container.invokeHandler(CallbackDataHelper.buildInternalError("insertLynxView", "lynxView model parse fail").toString());
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.ann1.lyn32.bas84", "av", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("BasicLynxView", th);
            if (container != 0) {
                container.invokeHandler(CallbackDataHelper.buildInternalError("insertLynxView", "unknown error").toString());
            }
        }
        this.a = c0jpq;
        return c0jpq;
    }
}
