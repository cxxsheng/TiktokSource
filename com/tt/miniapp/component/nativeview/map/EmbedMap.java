package com.tt.miniapp.component.nativeview.map;

import X.C0XNL;
import X.C1CCK;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebComponentPluginManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.service.plug.map.model.BdpMap;
import com.bytedance.bdp.service.plug.map.model.MapSettings;
import com.bytedance.bdp.serviceapi.defaults.map.BdpMapService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.WebViewManager;
import com.tt.miniapp.component.nativeview.BaseNativeComponent;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapp.view.webcore.AbsoluteLayout;
import com.tt.miniapp.view.webcore.BaseWebView;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class EmbedMap extends Map {
    public static final Companion Companion = new Companion();
    public String logoLayerId;
    public int mHeight;
    public String mMapId;
    public SurfaceTexture mSurfaceTexture;
    public int mWidth;

    public static final class Companion {
    }

    public boolean com_tt_miniapp_component_nativeview_map_EmbedMap__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchVisibilityChanged(View changedView, int i) {
        Intrinsics.checkNotNullParameter(changedView, "changedView");
    }

    @Override // com.tt.miniapp.component.nativeview.map.Map, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_component_nativeview_map_EmbedMap_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final int getMHeight() {
        return this.mHeight;
    }

    public final int getMWidth() {
        return this.mWidth;
    }

    private final WebViewManager.IRender getWebViewRuntime() {
        BaseNativeComponent baseNativeComponent = this.mComponent;
        Intrinsics.checkNotNull(baseNativeComponent, "null cannot be cast to non-null type com.tt.miniapp.component.nativeview.map.MapComponent");
        return (WebViewManager.IRender) baseNativeComponent.getWebViewRuntime();
    }

    public final String getLogoLayerId() {
        String str = this.logoLayerId;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("logoLayerId");
        return null;
    }

    public final String getMMapId() {
        String str = this.mMapId;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mMapId");
        return null;
    }

    public final SurfaceTexture getMSurfaceTexture() {
        SurfaceTexture surfaceTexture = this.mSurfaceTexture;
        if (surfaceTexture != null) {
            return surfaceTexture;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mSurfaceTexture");
        return null;
    }

    @Override // com.tt.miniapp.component.nativeview.map.Map
    public JSONObject wrapEventJson() throws JSONException {
        JSONObject jSONObjectWrapEventJson = super.wrapEventJson();
        jSONObjectWrapEventJson.put("mapId", getMMapId());
        return jSONObjectWrapEventJson;
    }

    @Override // com.tt.miniapp.component.nativeview.map.Map
    public BdpMap createMap() {
        BdpMap bdpMapCreateMapInstance = ((BdpMapService) BdpManager.getInst().getService(BdpMapService.class)).createMapInstance(new MapSettings(true, hideMapLogo()));
        Intrinsics.checkNotNullExpressionValue(bdpMapCreateMapInstance, "getInst().getService(Bdp…ngs(true, hideMapLogo()))");
        return bdpMapCreateMapInstance;
    }

    private final boolean hideMapLogo() {
        Context context = getContext();
        Settings settings = Settings.BDP_COMPONENT_CONFIG;
        if (SettingsDAO.getInt(context, 0, settings, Settings.BdpComponentConfig.ENABLE_MAP_LOGO) == 0) {
            return true;
        }
        return SettingsDAO.getListString(getContext(), settings, Settings.BdpComponentConfig.DISABLE_MAP_LOGO_APP_LIST).contains(getMiniAppContext().getAppInfo().getAppId());
    }

    @Override // com.tt.miniapp.component.nativeview.map.Map
    public void release() {
        IBdpTTWebComponentPluginManager pluginManager;
        BaseWebView webView;
        WebViewManager.IRender webViewRuntime = getWebViewRuntime();
        if (webViewRuntime != null && (webView = webViewRuntime.getWebView()) != null) {
            pluginManager = webView.getPluginManager();
        } else {
            pluginManager = null;
        }
        if (this.mMapContext.getMapType() == BdpMap.MapType.AMAP_2D) {
            if (pluginManager != null) {
                String mMapId = getMMapId();
                View mMapView = this.mMapView;
                Intrinsics.checkNotNullExpressionValue(mMapView, "mMapView");
                pluginManager.unbindComponent(mMapId, mMapView);
                return;
            }
            return;
        }
        if (pluginManager == null) {
            return;
        }
        pluginManager.unbindSurfaceView(getMMapId());
    }

    public final void setMHeight(int i) {
        this.mHeight = i;
    }

    public final void setMWidth(int i) {
        this.mWidth = i;
    }

    public final void setLogoLayerId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.logoLayerId = str;
    }

    public final void setMMapId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mMapId = str;
    }

    public final void setMSurfaceTexture(SurfaceTexture surfaceTexture) {
        Intrinsics.checkNotNullParameter(surfaceTexture, "<set-?>");
        this.mSurfaceTexture = surfaceTexture;
    }

    private final TextureView findTextureView(View view) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View child = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
                Intrinsics.checkNotNullExpressionValue(child, "child");
                TextureView textureViewFindTextureView = findTextureView(child);
                if (textureViewFindTextureView != null) {
                    return textureViewFindTextureView;
                }
            }
            return null;
        }
        if (!(view instanceof TextureView)) {
            return null;
        }
        return (TextureView) view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmbedMap(AbsoluteLayout context, MapComponent mapComponent) {
        super(context, mapComponent);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mapComponent, "mapComponent");
    }

    public static boolean com_tt_miniapp_component_nativeview_map_EmbedMap_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(EmbedMap embedMap, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(embedMap.com_tt_miniapp_component_nativeview_map_EmbedMap__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, embedMap);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.map.EmbedMap", "com_tt_miniapp_component_nativeview_map_EmbedMap_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [com.tt.miniapp.component.nativeview.map.EmbedMap$initView$2] */
    @Override // com.tt.miniapp.component.nativeview.map.Map
    public void initView(MapModel mapModel, Context context) {
        IBdpTTWebComponentPluginManager pluginManager;
        BaseWebView webView;
        Intrinsics.checkNotNullParameter(mapModel, "mapModel");
        Intrinsics.checkNotNullParameter(context, "context");
        BdpLogger.i("map_EmbedMap", "initEmbedMap");
        String str = mapModel.mapId;
        Intrinsics.checkNotNullExpressionValue(str, "mapModel.mapId");
        setMMapId(str);
        String str2 = mapModel.logoLayerId;
        Intrinsics.checkNotNullExpressionValue(str2, "mapModel.logoLayerId");
        setLogoLayerId(str2);
        WebViewManager.IRender webViewRuntime = getWebViewRuntime();
        if (webViewRuntime != null && (webView = webViewRuntime.getWebView()) != null) {
            pluginManager = webView.getPluginManager();
        } else {
            pluginManager = 0;
        }
        if (this.mMapContext.getMapType() == BdpMap.MapType.AMAP_2D) {
            if (!TextUtils.isEmpty(mapModel.logoLayerId)) {
                if (pluginManager != 0) {
                    String str3 = mapModel.logoLayerId;
                    Intrinsics.checkNotNullExpressionValue(str3, "mapModel.logoLayerId");
                    View mMapView = this.mMapView;
                    Intrinsics.checkNotNullExpressionValue(mMapView, "mMapView");
                    pluginManager.LJ(str3, mMapView, null);
                    return;
                }
                return;
            }
            if (pluginManager == 0) {
                return;
            }
            String mMapId = getMMapId();
            View mMapView2 = this.mMapView;
            Intrinsics.checkNotNullExpressionValue(mMapView2, "mMapView");
            pluginManager.LJ(mMapId, mMapView2, null);
            return;
        }
        View mMapView3 = this.mMapView;
        Intrinsics.checkNotNullExpressionValue(mMapView3, "mMapView");
        final TextureView textureViewFindTextureView = findTextureView(mMapView3);
        addView(this.mMapView);
        if (textureViewFindTextureView == null) {
            BdpLogger.e("map_EmbedMap", "map view is null!!!");
        }
        setLayerType(1, null);
        if (!TextUtils.isEmpty(mapModel.logoLayerId)) {
            BdpLogger.i("map_EmbedMap", "map logo layer is embed");
            if (pluginManager == 0) {
                return;
            }
            pluginManager.LJFF(getMMapId(), new C1CCK() { // from class: com.tt.miniapp.component.nativeview.map.EmbedMap.initView.1
                @Override // X.C1CCK
                public void onSurfaceDestroyed() {
                }

                @Override // X.C1CCK
                public boolean onTouchEvent(MotionEvent event) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    return false;
                }

                @Override // X.C1CCK
                public void onBindSurface(SurfaceTexture surfaceTexture, SurfaceHolder surfaceHolder) {
                    TextureView.SurfaceTextureListener surfaceTextureListener;
                    Intrinsics.checkNotNullParameter(surfaceTexture, "surfaceTexture");
                    Intrinsics.checkNotNullParameter(surfaceHolder, "surfaceHolder");
                    if (DebugUtil.DEBUGLOG) {
                        BdpLogger.d("map_EmbedMap", "onBindSurface");
                    }
                    EmbedMap.this.setMSurfaceTexture(surfaceTexture);
                    TextureView textureView = textureViewFindTextureView;
                    if (textureView != null) {
                        textureView.setSurfaceTexture(surfaceTexture);
                    }
                    TextureView textureView2 = textureViewFindTextureView;
                    if (textureView2 != null && (surfaceTextureListener = textureView2.getSurfaceTextureListener()) != null) {
                        surfaceTextureListener.onSurfaceTextureAvailable(surfaceTexture, 0, 0);
                    }
                }

                @Override // X.C1CCK
                public void onSurfaceSizeChanged(int i, int i2, int i3, int i4) {
                    TextureView.SurfaceTextureListener surfaceTextureListener;
                    if (EmbedMap.this.getMWidth() != i3 || EmbedMap.this.getMHeight() != i4) {
                        EmbedMap.this.setMWidth(i3);
                        EmbedMap.this.setMHeight(i4);
                        TextureView textureView = textureViewFindTextureView;
                        if (textureView != null && (surfaceTextureListener = textureView.getSurfaceTextureListener()) != null) {
                            surfaceTextureListener.onSurfaceTextureSizeChanged(EmbedMap.this.getMSurfaceTexture(), i3, i4);
                        }
                    }
                }
            }, null);
            pluginManager.LJ(getLogoLayerId(), this, null);
            return;
        }
        BdpLogger.i("map_EmbedMap", "map logo layer is cover");
        if (pluginManager == 0) {
            return;
        }
        pluginManager.LJII(getMMapId(), this, new C1CCK() { // from class: com.tt.miniapp.component.nativeview.map.EmbedMap.initView.2
            @Override // X.C1CCK
            public boolean onTouchEvent(MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                return false;
            }

            @Override // X.C1CCK
            public void onSurfaceDestroyed() {
                TextureView.SurfaceTextureListener surfaceTextureListener;
                TextureView textureView = textureViewFindTextureView;
                if (textureView != null && (surfaceTextureListener = textureView.getSurfaceTextureListener()) != null) {
                    surfaceTextureListener.onSurfaceTextureDestroyed(EmbedMap.this.getMSurfaceTexture());
                }
            }

            @Override // X.C1CCK
            public void onBindSurface(SurfaceTexture surfaceTexture, SurfaceHolder surfaceHolder) {
                TextureView.SurfaceTextureListener surfaceTextureListener;
                Intrinsics.checkNotNullParameter(surfaceTexture, "surfaceTexture");
                Intrinsics.checkNotNullParameter(surfaceHolder, "surfaceHolder");
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("map_EmbedMap", "onBindSurface");
                }
                EmbedMap.this.setMSurfaceTexture(surfaceTexture);
                TextureView textureView = textureViewFindTextureView;
                if (textureView != null) {
                    textureView.setSurfaceTexture(surfaceTexture);
                }
                TextureView textureView2 = textureViewFindTextureView;
                if (textureView2 != null && (surfaceTextureListener = textureView2.getSurfaceTextureListener()) != null) {
                    surfaceTextureListener.onSurfaceTextureAvailable(surfaceTexture, 0, 0);
                }
            }

            @Override // X.C1CCK
            public void onSurfaceSizeChanged(int i, int i2, int i3, int i4) {
                TextureView.SurfaceTextureListener surfaceTextureListener;
                if (EmbedMap.this.getMWidth() != i3 || EmbedMap.this.getMHeight() != i4) {
                    EmbedMap.this.setMWidth(i3);
                    EmbedMap.this.setMHeight(i4);
                    TextureView textureView = textureViewFindTextureView;
                    if (textureView != null && (surfaceTextureListener = textureView.getSurfaceTextureListener()) != null) {
                        surfaceTextureListener.onSurfaceTextureSizeChanged(EmbedMap.this.getMSurfaceTexture(), i3, i4);
                    }
                }
            }
        });
    }
}
