package com.tt.miniapp.component.nativeview.map;

import X.C0XNL;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.math.MathUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.ThreadPools;
import com.bytedance.bdp.appbase.base.utils.NativeDimenUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.CallbackDataHelper;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.json.JsonFieldConstraintException;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.IllegalColorException;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.service.plug.map.model.BdpArrowOption;
import com.bytedance.bdp.service.plug.map.model.BdpCameraPosition;
import com.bytedance.bdp.service.plug.map.model.BdpCircleOptions;
import com.bytedance.bdp.service.plug.map.model.BdpCustomInfoWindowOptions;
import com.bytedance.bdp.service.plug.map.model.BdpInfoWindowOptions;
import com.bytedance.bdp.service.plug.map.model.BdpLatLng;
import com.bytedance.bdp.service.plug.map.model.BdpLocatePointStyle;
import com.bytedance.bdp.service.plug.map.model.BdpMap;
import com.bytedance.bdp.service.plug.map.model.BdpMarkerOptions;
import com.bytedance.bdp.service.plug.map.model.BdpPolygonOptions;
import com.bytedance.bdp.service.plug.map.model.BdpPolylineOptions;
import com.bytedance.bdp.service.plug.map.model.MapSettings;
import com.bytedance.bdp.serviceapi.defaults.map.BdpMapService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.frontendapiinterface.ApiCallResult;
import com.tt.miniapp.WebViewManager;
import com.tt.miniapp.component.nativeview.BaseNativeComponent;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import com.tt.miniapp.component.nativeview.api.ComponentPositionEntityBuilder;
import com.tt.miniapp.component.nativeview.api.CoverCommonParamBuilder;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapp.thread.sync.Function;
import com.tt.miniapp.thread.sync.Observable;
import com.tt.miniapp.thread.sync.Subscriber;
import com.tt.miniapp.view.webcore.AbsoluteLayout;
import com.tt.miniapphost.EventHelper;
import com.tt.option.ext.WebEventCallback;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class Map extends FrameLayout {
    public static final HashSet<String> sReportedApp = new HashSet<>();
    public double lastOuterLatitude;
    public double lastOuterLongitude;
    public final BaseNativeComponent mComponent;
    public int mCurrentRepeatTime;
    public String mData;
    public boolean mIsRegionChangeStart;
    public BdpMap mMapContext;
    public View mMapView;
    public final BdpLocatePointStyle mMyLocatePointStyleBuilder;
    public final AbsoluteLayout mParent;

    public boolean com_tt_miniapp_component_nativeview_map_Map__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public void initView(MapModel mapModel, Context context) {
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_component_nativeview_map_Map_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public void release() {
    }

    public void update(MapModel mapModel) {
    }

    public BdpMap getMapContext() {
        return this.mMapContext;
    }

    public BdpAppContext getMiniAppContext() {
        return this.mComponent.getBdpAppContext();
    }

    public void onPause() {
        this.mMapContext.onPause();
    }

    public void onResume() {
        this.mMapContext.onResume();
    }

    public boolean isRenderInBrowser() {
        WebViewManager.IRender iRender;
        if ((this.mComponent.getWebViewRuntime() instanceof WebViewManager.IRender) && (iRender = (WebViewManager.IRender) this.mComponent.getWebViewRuntime()) != null) {
            return iRender.getWebView().isRenderInBrowserEnabled();
        }
        return false;
    }

    public JSONObject wrapEventJson() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("data", this.mData);
        jSONObject.put("mapId", this.mComponent.getComponentId());
        return jSONObject;
    }

    public BdpMap createMap() {
        return ((BdpMapService) BdpManager.getInst().getService(BdpMapService.class)).createMapInstance(new MapSettings(!SettingsDAO.getBoolean(getContext(), false, Settings.BDP_COMPONENT_CONFIG, Settings.BdpComponentConfig.USE_SURFACE_VIEW_MAP), false));
    }

    public void onDestroy() {
        this.mCurrentRepeatTime = 6;
        if (SettingsHelper.INSTANCE.shouldClearMapOnDestroy()) {
            BdpLogger.d("tma_Map", "clear map on destroy");
            this.mMapContext.cleanCircles();
            this.mMapContext.cleanMarkers();
            this.mMapContext.cleanPolygons();
            this.mMapContext.cleanPolyLines();
        }
        release();
        this.mMapContext.onDestroy();
    }

    public void updateCustomCallout() throws JSONException {
        if (SettingsHelper.INSTANCE.isFrequencyControlled()) {
            return;
        }
        List<BdpMarkerOptions> mapScreenMarkers = this.mMapContext.getMapScreenMarkers();
        try {
            JSONObject jSONObject = new JSONObject();
            for (BdpMarkerOptions bdpMarkerOptions : mapScreenMarkers) {
                BdpCustomInfoWindowOptions bdpCustomInfoWindowOptions = bdpMarkerOptions.customInfoWindowOptions;
                if (bdpCustomInfoWindowOptions != null && (bdpCustomInfoWindowOptions.display != BdpInfoWindowOptions.Display.BYCLICK || bdpCustomInfoWindowOptions.isDisplaying)) {
                    Point pointMapToScreen = this.mMapContext.mapToScreen(bdpMarkerOptions.position);
                    jSONObject.put(bdpMarkerOptions.id, new JSONObject().put("x", NativeDimenUtil.convertPxToRx(pointMapToScreen.x) + bdpMarkerOptions.customInfoWindowOptions.anchorX).put("y", NativeDimenUtil.convertPxToRx(pointMapToScreen.y - bdpMarkerOptions.icon.getHeight()) + bdpMarkerOptions.customInfoWindowOptions.anchorY));
                }
            }
            JSONObject jSONObjectWrapEventJson = wrapEventJson();
            jSONObjectWrapEventJson.put("data", jSONObject);
            this.mComponent.publishEventToWebView("onShowingCustomCallout", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectWrapEventJson));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.map.map3", "updateCustomCallout", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    private void addMarkersDiff(final JSONArray jSONArray) {
        Observable observableCreate = Observable.create(new Function<List<BdpMarkerOptions>>() { // from class: com.tt.miniapp.component.nativeview.map.Map.12
            @Override // com.tt.miniapp.thread.sync.Function
            public List<BdpMarkerOptions> fun() throws NumberFormatException {
                BdpCustomInfoWindowOptions bdpCustomInfoWindowOptions;
                JSONObject jSONObjectOptJSONObject;
                BdpInfoWindowOptions bdpInfoWindowOptions;
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArray.optJSONObject(i);
                    String strOptString = jSONObjectOptJSONObject2.optString("id", "0");
                    try {
                        double d = Double.parseDouble(jSONObjectOptJSONObject2.optString("latitude"));
                        double d2 = Double.parseDouble(jSONObjectOptJSONObject2.optString("longitude"));
                        if (!MapUtil.isValidLatLng(d, d2)) {
                            return null;
                        }
                        String strOptString2 = jSONObjectOptJSONObject2.optString(MiPushMessage.KEY_TITLE, null);
                        Bitmap miniAppImagePath = MapUtil.parseMiniAppImagePath(Map.this.getMiniAppContext(), jSONObjectOptJSONObject2.optString("iconPath"), BitmapFactory.decodeResource(Map.this.getMiniAppContext().getApplicationContext().getResources(), R.drawable.__res_0x7f084670), NativeDimenUtil.convertRxToPx(jSONObjectOptJSONObject2.optInt("width", -1)), NativeDimenUtil.convertRxToPx(jSONObjectOptJSONObject2.optInt("height", -1)));
                        double dOptDouble = jSONObjectOptJSONObject2.optDouble("zIndex", 0.0d);
                        float fClamp = MathUtils.clamp((float) jSONObjectOptJSONObject2.optDouble("alpha", 1.0d), 0.0f, 1.0f);
                        float fClamp2 = MathUtils.clamp((float) jSONObjectOptJSONObject2.optDouble("anchorX", 0.5d), 0.0f, 1.0f);
                        float fClamp3 = MathUtils.clamp((float) jSONObjectOptJSONObject2.optDouble("anchorY", 1.0d), 0.0f, 1.0f);
                        float fOptDouble = (float) jSONObjectOptJSONObject2.optDouble("rotate", 0.0d);
                        JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("customCallout");
                        if (jSONObjectOptJSONObject3 == null) {
                            jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("callout");
                            bdpCustomInfoWindowOptions = null;
                        } else {
                            HashSet<String> hashSet = Map.sReportedApp;
                            if (!hashSet.contains(Map.this.getMiniAppContext().getAppInfo().getAppId())) {
                                hashSet.add(Map.this.getMiniAppContext().getAppInfo().getAppId());
                                EventHelper.reportComponentAttrMultLevel(Map.this.getMiniAppContext(), "map", "markers.customCallout");
                            }
                            bdpCustomInfoWindowOptions = new BdpCustomInfoWindowOptions(jSONObjectOptJSONObject3);
                            jSONObjectOptJSONObject = null;
                        }
                        BdpInfoWindowOptions bdpInfoWindowOptions2 = new BdpInfoWindowOptions(jSONObjectOptJSONObject);
                        JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject2.optJSONObject("label");
                        if (jSONObjectOptJSONObject4 != null) {
                            bdpInfoWindowOptions = new BdpInfoWindowOptions(jSONObjectOptJSONObject4);
                        } else {
                            bdpInfoWindowOptions = null;
                        }
                        BdpMarkerOptions bdpMarkerOptions = new BdpMarkerOptions();
                        bdpMarkerOptions.id(strOptString);
                        bdpMarkerOptions.title(strOptString2);
                        bdpMarkerOptions.icon(miniAppImagePath);
                        bdpMarkerOptions.alpha(fClamp);
                        bdpMarkerOptions.anchorX(fClamp2);
                        bdpMarkerOptions.anchorY(fClamp3);
                        bdpMarkerOptions.rotate(fOptDouble);
                        bdpMarkerOptions.position(new BdpLatLng(d, d2));
                        bdpMarkerOptions.zIndex(dOptDouble);
                        bdpMarkerOptions.bdpInfoWindowOptions(bdpInfoWindowOptions2);
                        bdpMarkerOptions.bdpCustomInfoWindowOptions(bdpCustomInfoWindowOptions);
                        bdpMarkerOptions.bdpLabelOptions(bdpInfoWindowOptions);
                        bdpMarkerOptions.rawJsonString(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject2));
                        arrayList.add(bdpMarkerOptions);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.map.Map$12", "fun", "java/lang/Exception", ProfileManager.VERSION);
                        BdpLogger.e("tma_Map", e);
                        return null;
                    }
                }
                return arrayList;
            }
        });
        observableCreate.schudleOn(ThreadPools.longIO());
        observableCreate.observeOn(ThreadPools.ui());
        observableCreate.subscribe(new Subscriber.ResultableSubscriber<List<BdpMarkerOptions>>() { // from class: com.tt.miniapp.component.nativeview.map.Map.11
            @Override // com.tt.miniapp.thread.sync.Subscriber
            public void onSuccess(List<BdpMarkerOptions> list) {
                Map.this.mMapContext.updateMarkersDiff(list);
            }

            @Override // com.tt.miniapp.thread.sync.Subscriber
            public void onError(Throwable th) {
                BdpLogger.e("tma_Map", th);
            }
        });
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if ((motionEvent.getAction() & 255) == 0) {
            requestDisallowInterceptTouchEvent(true);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    private void addMarkers(final JSONArray jSONArray) {
        for (final int i = 0; i < jSONArray.length(); i++) {
            Observable observableCreate = Observable.create(new Function<BdpMarkerOptions>() { // from class: com.tt.miniapp.component.nativeview.map.Map.10
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.tt.miniapp.thread.sync.Function
                public BdpMarkerOptions fun() throws NumberFormatException {
                    BdpCustomInfoWindowOptions bdpCustomInfoWindowOptions;
                    JSONObject jSONObjectOptJSONObject;
                    BdpInfoWindowOptions bdpInfoWindowOptions;
                    JSONObject jSONObjectOptJSONObject2 = jSONArray.optJSONObject(i);
                    String strOptString = jSONObjectOptJSONObject2.optString("id", "0");
                    try {
                        double d = Double.parseDouble(jSONObjectOptJSONObject2.optString("latitude"));
                        double d2 = Double.parseDouble(jSONObjectOptJSONObject2.optString("longitude"));
                        if (!MapUtil.isValidLatLng(d, d2)) {
                            return null;
                        }
                        String strOptString2 = jSONObjectOptJSONObject2.optString(MiPushMessage.KEY_TITLE, null);
                        Bitmap miniAppImagePath = MapUtil.parseMiniAppImagePath(Map.this.getMiniAppContext(), jSONObjectOptJSONObject2.optString("iconPath"), BitmapFactory.decodeResource(Map.this.getMiniAppContext().getApplicationContext().getResources(), R.drawable.__res_0x7f084670), NativeDimenUtil.convertRxToPx(jSONObjectOptJSONObject2.optInt("width", -1)), NativeDimenUtil.convertRxToPx(jSONObjectOptJSONObject2.optInt("height", -1)));
                        double dOptDouble = jSONObjectOptJSONObject2.optDouble("zIndex", 0.0d);
                        float fClamp = MathUtils.clamp((float) jSONObjectOptJSONObject2.optDouble("alpha", 1.0d), 0.0f, 1.0f);
                        float fClamp2 = MathUtils.clamp((float) jSONObjectOptJSONObject2.optDouble("anchorX", 0.5d), 0.0f, 1.0f);
                        float fClamp3 = MathUtils.clamp((float) jSONObjectOptJSONObject2.optDouble("anchorY", 1.0d), 0.0f, 1.0f);
                        float fOptDouble = (float) jSONObjectOptJSONObject2.optDouble("rotate", 0.0d);
                        JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("customCallout");
                        if (jSONObjectOptJSONObject3 == null) {
                            jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("callout");
                            bdpCustomInfoWindowOptions = null;
                        } else {
                            HashSet<String> hashSet = Map.sReportedApp;
                            if (!hashSet.contains(Map.this.getMiniAppContext().getAppInfo().getAppId())) {
                                hashSet.add(Map.this.getMiniAppContext().getAppInfo().getAppId());
                                EventHelper.reportComponentAttrMultLevel(Map.this.getMiniAppContext(), "map", "markers.customCallout");
                            }
                            bdpCustomInfoWindowOptions = new BdpCustomInfoWindowOptions(jSONObjectOptJSONObject3);
                            jSONObjectOptJSONObject = null;
                        }
                        BdpInfoWindowOptions bdpInfoWindowOptions2 = new BdpInfoWindowOptions(jSONObjectOptJSONObject);
                        JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject2.optJSONObject("label");
                        if (jSONObjectOptJSONObject4 != null) {
                            bdpInfoWindowOptions = new BdpInfoWindowOptions(jSONObjectOptJSONObject4);
                        } else {
                            bdpInfoWindowOptions = null;
                        }
                        BdpMarkerOptions bdpMarkerOptions = new BdpMarkerOptions();
                        bdpMarkerOptions.id(strOptString);
                        bdpMarkerOptions.title(strOptString2);
                        bdpMarkerOptions.icon(miniAppImagePath);
                        bdpMarkerOptions.alpha(fClamp);
                        bdpMarkerOptions.anchorX(fClamp2);
                        bdpMarkerOptions.anchorY(fClamp3);
                        bdpMarkerOptions.rotate(fOptDouble);
                        bdpMarkerOptions.position(new BdpLatLng(d, d2));
                        bdpMarkerOptions.zIndex(dOptDouble);
                        bdpMarkerOptions.bdpInfoWindowOptions(bdpInfoWindowOptions2);
                        bdpMarkerOptions.bdpCustomInfoWindowOptions(bdpCustomInfoWindowOptions);
                        bdpMarkerOptions.bdpLabelOptions(bdpInfoWindowOptions);
                        return bdpMarkerOptions;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.map.Map$10", "fun", "java/lang/Exception", ProfileManager.VERSION);
                        BdpLogger.e("tma_Map", e);
                        return null;
                    }
                }
            });
            observableCreate.schudleOn(ThreadPools.longIO());
            observableCreate.observeOn(ThreadPools.ui());
            observableCreate.subscribe(new Subscriber.ResultableSubscriber<BdpMarkerOptions>() { // from class: com.tt.miniapp.component.nativeview.map.Map.9
                @Override // com.tt.miniapp.thread.sync.Subscriber
                public void onError(Throwable th) {
                    BdpLogger.e("tma_Map", th);
                }

                @Override // com.tt.miniapp.thread.sync.Subscriber
                public void onSuccess(BdpMarkerOptions bdpMarkerOptions) throws JSONException {
                    if (bdpMarkerOptions != null) {
                        Map.this.mMapContext.addMarker(bdpMarkerOptions);
                        Map.this.updateCustomCallout();
                    }
                }
            });
        }
    }

    public void onCustomCalloutTap(int i) {
        try {
            this.mComponent.publishEventToJsc("onMapCallOutTap", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(wrapEventJson().put("markerId", String.valueOf(i))));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.map.map3", "onCustomCalloutTap", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    private void addCircles(JSONArray jSONArray) throws NumberFormatException {
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                try {
                    double d = Double.parseDouble(jSONObject.optString("latitude"));
                    double d2 = Double.parseDouble(jSONObject.optString("longitude"));
                    try {
                        if (MapUtil.isValidLatLng(d, d2)) {
                            try {
                                double dOptDouble = jSONObject.optDouble("radius", 100.0d);
                                int color = UIUtils.parseColor(UIUtils.rgbaToFullARGBStr(jSONObject.optString("fillColor"), "#3352AFFF"), "#3352AFFF");
                                try {
                                    double dOptDouble2 = jSONObject.optDouble("strokeWidth", 1.0d);
                                    int color2 = UIUtils.parseColor(UIUtils.rgbaToFullARGBStr(jSONObject.optString("color"), "#9952AFFF"), "#9952AFFF");
                                    try {
                                        BdpMap bdpMap = this.mMapContext;
                                        BdpCircleOptions bdpCircleOptions = new BdpCircleOptions();
                                        bdpCircleOptions.center(new BdpLatLng(d, d2));
                                        bdpCircleOptions.radius(dOptDouble);
                                        bdpCircleOptions.fillColor(color);
                                        bdpCircleOptions.strokeWidth(NativeDimenUtil.convertRxToPx(dOptDouble2));
                                        bdpCircleOptions.strokeColor(color2);
                                        bdpMap.addCircle(bdpCircleOptions);
                                    } catch (JSONException e) {
                                        e = e;
                                        CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.map.map3", "acir1", "org/json/JSONException", ProfileManager.VERSION);
                                        BdpLogger.e("tma_Map", e);
                                    }
                                } catch (JSONException e2) {
                                    e = e2;
                                    CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.map.map3", "acir1", "org/json/JSONException", ProfileManager.VERSION);
                                    BdpLogger.e("tma_Map", e);
                                }
                            } catch (JSONException e3) {
                                e = e3;
                            }
                        }
                    } catch (JSONException e4) {
                        e = e4;
                    }
                } catch (Exception e5) {
                    CatcherTrace.reportThrowable(e5, "c.tt.m.com3.na.map.map3", "acir1", "java/lang/Exception", ProfileManager.VERSION);
                    try {
                        BdpLogger.e("tma_Map", e5);
                    } catch (JSONException e6) {
                        e = e6;
                        CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.map.map3", "acir1", "org/json/JSONException", ProfileManager.VERSION);
                        BdpLogger.e("tma_Map", e);
                    }
                }
            } catch (JSONException e7) {
                e = e7;
            }
        }
    }

    private void addPolygons(JSONArray jSONArray) {
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                JSONArray jSONArray2 = JSONObjectProtectorUtils.getJSONArray(jSONObject, "points");
                final ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                    JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArray2, i2);
                    double d = JSONObjectProtectorUtils.getDouble(jSONObject2, "latitude");
                    double d2 = JSONObjectProtectorUtils.getDouble(jSONObject2, "longitude");
                    if (MapUtil.isValidLatLng(d, d2)) {
                        arrayList.add(new BdpLatLng(d, d2));
                    }
                }
                final float fConvertRxToPx = NativeDimenUtil.convertRxToPx(jSONObject.optDouble("strokeWidth", 1.0d));
                String strOptString = jSONObject.optString("strokeColor", "#000000");
                String strOptString2 = jSONObject.optString("fillColor", "#ffffff");
                final float fOptDouble = (float) jSONObject.optDouble("zIndex", 0.0d);
                final int rGBAColor = UIUtils.parseRGBAColor(strOptString, "#000000");
                final int rGBAColor2 = UIUtils.parseRGBAColor(strOptString2, "#ffffff");
                BdpPool.postMain(new Runnable() { // from class: com.tt.miniapp.component.nativeview.map.Map.14
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        BdpMap bdpMap = Map.this.mMapContext;
                        BdpPolygonOptions.Builder builder = new BdpPolygonOptions.Builder();
                        builder.points(arrayList);
                        builder.strokeColor(rGBAColor);
                        builder.strokeWidth(fConvertRxToPx);
                        builder.zIndex(fOptDouble);
                        builder.fillColor(rGBAColor2);
                        bdpMap.addPolygon(builder.build());
                    }
                });
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.map.map3", "addPolygons", "org/json/JSONException", ProfileManager.VERSION);
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("tma_Map", e);
                }
            }
        }
    }

    private String initMap(MapModel mapModel) {
        Context applicationContext = getContext().getApplicationContext();
        BdpMap bdpMapCreateMap = createMap();
        this.mMapContext = bdpMapCreateMap;
        if (applicationContext != null && bdpMapCreateMap != null) {
            Event.Builder builder = Event.builder("mp_map", getMiniAppContext(), null, null);
            builder.kv("map_type", this.mMapContext.getMapType().toString());
            builder.flush();
            View viewCreateMapView = this.mMapContext.createMapView(applicationContext);
            this.mMapView = viewCreateMapView;
            if (viewCreateMapView == null) {
                return CallbackDataHelper.buildInternalError("insertMap", "create map view fail").toString();
            }
            this.mMapContext.onActivityCreated(new Bundle());
            this.mMapContext.onResume();
            Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(applicationContext.getResources(), R.drawable.__res_0x7f0846a2);
            BdpMap bdpMap = this.mMapContext;
            BdpLocatePointStyle bdpLocatePointStyle = new BdpLocatePointStyle();
            bdpLocatePointStyle.locationIcon(bitmapDecodeResource);
            bdpMap.setMyLocatePointStyle(bdpLocatePointStyle);
            this.mMapContext.setOnMapClickListener(new BdpMap.OnMapClickListener() { // from class: com.tt.miniapp.component.nativeview.map.Map.1
                @Override // com.bytedance.bdp.service.plug.map.model.BdpMap.OnMapClickListener
                public void onMapClick(BdpLatLng bdpLatLng) throws JSONException {
                    try {
                        JSONObject jSONObjectWrapEventJson = Map.this.wrapEventJson();
                        jSONObjectWrapEventJson.putOpt("latitude", Double.valueOf(bdpLatLng.latitude));
                        jSONObjectWrapEventJson.putOpt("longitude", Double.valueOf(bdpLatLng.longitude));
                        Map.this.mComponent.publishEventToJsc("onMapTap", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectWrapEventJson));
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.map.Map$1", "onMapClick", "org/json/JSONException", ProfileManager.VERSION);
                        BdpLogger.e("tma_Map", e);
                    }
                    Map.this.updateCustomCallout();
                }
            });
            this.mMapContext.setOnCameraChangeListener(new BdpMap.OnCameraChangeListener() { // from class: com.tt.miniapp.component.nativeview.map.Map.2
                @Override // com.bytedance.bdp.service.plug.map.model.BdpMap.OnCameraChangeListener
                public void onCameraChange(BdpCameraPosition bdpCameraPosition) throws JSONException {
                    Map map = Map.this;
                    if (map.mIsRegionChangeStart) {
                        try {
                            JSONObject jSONObjectWrapEventJson = map.wrapEventJson();
                            jSONObjectWrapEventJson.putOpt("type", "begin");
                            jSONObjectWrapEventJson.putOpt("rotate", Float.valueOf(bdpCameraPosition.bearing));
                            jSONObjectWrapEventJson.putOpt("skew", Float.valueOf(bdpCameraPosition.tilt));
                            jSONObjectWrapEventJson.putOpt("scale", Float.valueOf(bdpCameraPosition.zoom));
                            jSONObjectWrapEventJson.putOpt("centerLocation", bdpCameraPosition.latLng.toJSON());
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.putOpt("southwest", bdpCameraPosition.region.leftBottom.toJSON());
                            jSONObject.putOpt("northeast", bdpCameraPosition.region.rightTop.toJSON());
                            jSONObjectWrapEventJson.putOpt("region", jSONObject);
                            Map.this.mComponent.publishEventToJsc("onMapRegionChange", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectWrapEventJson));
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.map.Map$2", "onCameraChange", "org/json/JSONException", ProfileManager.VERSION);
                            BdpLogger.e("tma_Map", e);
                        }
                    }
                    Map map2 = Map.this;
                    map2.mIsRegionChangeStart = false;
                    map2.updateCustomCallout();
                }

                @Override // com.bytedance.bdp.service.plug.map.model.BdpMap.OnCameraChangeListener
                public void onCameraChangeFinish(BdpCameraPosition bdpCameraPosition) throws JSONException {
                    Map map = Map.this;
                    if (!map.mIsRegionChangeStart) {
                        try {
                            JSONObject jSONObjectWrapEventJson = map.wrapEventJson();
                            jSONObjectWrapEventJson.putOpt("type", "end");
                            jSONObjectWrapEventJson.putOpt("rotate", Float.valueOf(bdpCameraPosition.bearing));
                            jSONObjectWrapEventJson.putOpt("skew", Float.valueOf(bdpCameraPosition.tilt));
                            jSONObjectWrapEventJson.putOpt("scale", Float.valueOf(bdpCameraPosition.zoom));
                            jSONObjectWrapEventJson.putOpt("centerLocation", bdpCameraPosition.latLng.toJSON());
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.putOpt("southwest", bdpCameraPosition.region.leftBottom.toJSON());
                            jSONObject.putOpt("northeast", bdpCameraPosition.region.rightTop.toJSON());
                            jSONObjectWrapEventJson.putOpt("region", jSONObject);
                            Map.this.mComponent.publishEventToJsc("onMapRegionChange", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectWrapEventJson));
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.map.Map$2", "onCameraChangeFinish", "org/json/JSONException", ProfileManager.VERSION);
                            BdpLogger.e("tma_Map", e);
                        }
                    }
                    Map.this.mIsRegionChangeStart = true;
                    BdpPool.postMain(200L, new Runnable() { // from class: com.tt.miniapp.component.nativeview.map.Map.2.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() throws JSONException {
                            Map.this.updateCustomCallout();
                            Map map2 = Map.this;
                            int i = map2.mCurrentRepeatTime + 1;
                            map2.mCurrentRepeatTime = i;
                            if (i < 6) {
                                BdpPool.postMain(200L, this);
                            }
                        }
                    });
                }
            });
            this.mMapContext.setOnMarkerClickListener(new BdpMap.OnMarkerClickListener() { // from class: com.tt.miniapp.component.nativeview.map.Map.3
                @Override // com.bytedance.bdp.service.plug.map.model.BdpMap.OnMarkerClickListener
                public void onMarkerClick(BdpMarkerOptions bdpMarkerOptions) throws JSONException {
                    try {
                        JSONObject jSONObjectWrapEventJson = Map.this.wrapEventJson();
                        jSONObjectWrapEventJson.putOpt("markerId", bdpMarkerOptions.id);
                        jSONObjectWrapEventJson.putOpt("longitude", Double.valueOf(bdpMarkerOptions.position.longitude));
                        jSONObjectWrapEventJson.putOpt("latitude", Double.valueOf(bdpMarkerOptions.position.latitude));
                        Map.this.mComponent.publishEventToJsc("onMapMarkerTap", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectWrapEventJson));
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.map.Map$3", "onMarkerClick", "org/json/JSONException", ProfileManager.VERSION);
                        BdpLogger.e("tma_Map", e);
                    }
                    Map.this.updateCustomCallout();
                }
            });
            this.mMapContext.setOnInfoWindowClickListener(new BdpMap.OnInfoWindowClickListener() { // from class: com.tt.miniapp.component.nativeview.map.Map.4
                @Override // com.bytedance.bdp.service.plug.map.model.BdpMap.OnInfoWindowClickListener
                public void onInfoWindowClick(BdpMarkerOptions bdpMarkerOptions) throws JSONException {
                    try {
                        JSONObject jSONObjectWrapEventJson = Map.this.wrapEventJson();
                        jSONObjectWrapEventJson.putOpt("markerId", bdpMarkerOptions.id);
                        Map.this.mComponent.publishEventToJsc("onMapCallOutTap", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectWrapEventJson));
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.map.Map$4", "onInfoWindowClick", "org/json/JSONException", ProfileManager.VERSION);
                        BdpLogger.e("tma_Map", e);
                    }
                }
            });
            this.mMapContext.setOnLabelClickListener(new BdpMap.OnLabelClickListener() { // from class: com.tt.miniapp.component.nativeview.map.Map.5
                @Override // com.bytedance.bdp.service.plug.map.model.BdpMap.OnLabelClickListener
                public void onLabelClick(BdpMarkerOptions bdpMarkerOptions) throws JSONException {
                    try {
                        JSONObject jSONObjectWrapEventJson = Map.this.wrapEventJson();
                        jSONObjectWrapEventJson.putOpt("markerId", bdpMarkerOptions.id);
                        Map.this.mComponent.publishEventToJsc("onMapLabelTap", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectWrapEventJson));
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.map.Map$5", "onLabelClick", "org/json/JSONException", ProfileManager.VERSION);
                        BdpLogger.e("tma_Map", e);
                    }
                }
            });
            this.mMapContext.setMapLoadedListener(new BdpMap.OnMapLoadedListener() { // from class: com.tt.miniapp.component.nativeview.map.Map.6
                @Override // com.bytedance.bdp.service.plug.map.model.BdpMap.OnMapLoadedListener
                public void onMapLoaded() {
                    try {
                        Map.this.mComponent.publishEventToJsc("onMapUpdated", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(Map.this.wrapEventJson()));
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.map.Map$6", "onMapLoaded", "org/json/JSONException", ProfileManager.VERSION);
                        BdpLogger.e("tma_Map", e);
                    }
                }
            });
            this.mMapContext.setAnchorPointTapListener(new BdpMap.OnAnchorPointTapListener() { // from class: com.tt.miniapp.component.nativeview.map.Map.7
                @Override // com.bytedance.bdp.service.plug.map.model.BdpMap.OnAnchorPointTapListener
                public void onAnchorPointTap(BdpLatLng bdpLatLng) throws JSONException {
                    try {
                        JSONObject jSONObjectWrapEventJson = Map.this.wrapEventJson();
                        jSONObjectWrapEventJson.putOpt("latitude", Double.valueOf(bdpLatLng.latitude));
                        jSONObjectWrapEventJson.putOpt("longitude", Double.valueOf(bdpLatLng.longitude));
                        Map.this.mComponent.publishEventToJsc("onMapAnchorPointTap", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectWrapEventJson));
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.map.Map$7", "onAnchorPointTap", "org/json/JSONException", ProfileManager.VERSION);
                        BdpLogger.e("tma_Map", e);
                    }
                }
            });
            this.mMapContext.setOnPOIClickListener(new BdpMap.OnPOIClickListener() { // from class: com.tt.miniapp.component.nativeview.map.Map.8
                @Override // com.bytedance.bdp.service.plug.map.model.BdpMap.OnPOIClickListener
                public void onPOIClick(String str, BdpLatLng bdpLatLng) throws JSONException {
                    try {
                        JSONObject jSONObjectWrapEventJson = Map.this.wrapEventJson();
                        jSONObjectWrapEventJson.putOpt("latitude", Double.valueOf(bdpLatLng.latitude));
                        jSONObjectWrapEventJson.putOpt("longitude", Double.valueOf(bdpLatLng.longitude));
                        jSONObjectWrapEventJson.putOpt("name", str);
                        Map.this.mComponent.publishEventToJsc("onMapPoiTap", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectWrapEventJson));
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.map.Map$8", "onPOIClick", "org/json/JSONException", ProfileManager.VERSION);
                        BdpLogger.e("tma_Map", e);
                    }
                }
            });
            initView(mapModel, applicationContext);
            return null;
        }
        return CallbackDataHelper.buildInternalError("insertMap", "create map view fail").toString();
    }

    private void addPolylines(JSONArray jSONArray) {
        if (jSONArray == null) {
            return;
        }
        boolean z = false;
        int i = 0;
        while (i < jSONArray.length()) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject.has("points")) {
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("points");
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i2);
                    if ((jSONObjectOptJSONObject2.opt("latitude") instanceof Number) && (jSONObjectOptJSONObject2.opt("longitude") instanceof Number)) {
                        double dOptDouble = jSONObjectOptJSONObject2.optDouble("latitude");
                        double dOptDouble2 = jSONObjectOptJSONObject2.optDouble("longitude");
                        if (MapUtil.isValidLatLng(dOptDouble, dOptDouble2)) {
                            arrayList.add(new BdpLatLng(dOptDouble, dOptDouble2));
                        }
                    }
                }
                int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(UIUtils.rgbaToFullARGBStr(jSONObjectOptJSONObject.optString("color"), "#000000"));
                double d = 4.0d;
                double dOptDouble3 = jSONObjectOptJSONObject.optDouble("width", 4.0d);
                if (dOptDouble3 < 1.0d) {
                    dOptDouble3 = 1.0d;
                }
                if (jSONObjectOptJSONObject.opt("width") instanceof Number) {
                    d = dOptDouble3;
                }
                double dConvertRxToPx = NativeDimenUtil.convertRxToPx(d);
                boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("dottedLine", z);
                JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("colorList");
                double dOptDouble4 = jSONObjectOptJSONObject.optDouble("borderWidth", 0.0d);
                int rGBAColor = UIUtils.parseRGBAColor(jSONObjectOptJSONObject.optString("borderColor", "#000000"), "#000000");
                boolean zOptBoolean2 = jSONObjectOptJSONObject.optBoolean("arrowLine", z);
                ArrayList arrayList2 = new ArrayList();
                if (jSONArrayOptJSONArray2 != null) {
                    for (int i3 = z; i3 < jSONArrayOptJSONArray2.length(); i3++) {
                        try {
                            String strOptString = jSONArrayOptJSONArray2.optString(i3);
                            if (!strOptString.isEmpty()) {
                                arrayList2.add(Integer.valueOf(UIUtils.parseColor(UIUtils.rgbaToFullARGBStr(strOptString, "#000000"))));
                            }
                        } catch (IllegalColorException e) {
                            CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.map.map3", "addPolylines", "com/bytedance/bdp/bdpbase/util/IllegalColorException", ProfileManager.VERSION);
                            arrayList2.clear();
                            if (DebugUtil.DEBUGLOG) {
                                BdpLogger.d("tma_Map", e.getMessage());
                            }
                        }
                    }
                }
                final BdpPolylineOptions.Builder builder = new BdpPolylineOptions.Builder();
                builder.points(arrayList);
                builder.color(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                builder.colorList(arrayList2);
                builder.width(dConvertRxToPx);
                builder.dottedLine(zOptBoolean);
                builder.arrowLine(zOptBoolean2);
                if (dOptDouble4 != 0.0d) {
                    builder.borderColor(rGBAColor);
                    builder.borderWidth(NativeDimenUtil.convertRxToPx(dOptDouble4));
                }
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("arrowOption");
                if (jSONObjectOptJSONObject3 != null) {
                    BdpArrowOption bdpArrowOption = new BdpArrowOption();
                    bdpArrowOption.setShow(jSONObjectOptJSONObject3.optBoolean("show", false));
                    bdpArrowOption.setColor(UIUtils.parseRGBAColor(jSONObjectOptJSONObject3.optString("color", "#ffffff"), "#ffffff"));
                    bdpArrowOption.setWidth(NativeDimenUtil.convertRxToPx(jSONObjectOptJSONObject3.optDouble("width", 2.0d)));
                    bdpArrowOption.setSpaceWidth(NativeDimenUtil.convertRxToPx(jSONObjectOptJSONObject3.optDouble("spaceWidth", 40.0d)));
                    builder.arrowOption(bdpArrowOption);
                }
                BdpPool.postMain(new Runnable() { // from class: com.tt.miniapp.component.nativeview.map.Map.13
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        Map.this.mMapContext.addPolyline(builder.build());
                    }
                });
            }
            i++;
            z = false;
        }
    }

    public void updateMapContext(MapModel mapModel) throws JSONException, NumberFormatException {
        double d;
        double d2;
        if (mapModel.hasData) {
            this.mData = mapModel.data;
        }
        update(mapModel);
        SettingsHelper settingsHelper = SettingsHelper.INSTANCE;
        if (settingsHelper.shouldReadOuterLatlng()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("move camera, lat=");
            sb.append(mapModel.outerLatitude);
            sb.append(",lng=");
            sb.append(mapModel.outerLongitude);
            sb.append("last lat=");
            sb.append(this.lastOuterLatitude);
            sb.append(",last lng=");
            sb.append(this.lastOuterLongitude);
            sb.append("");
            BdpLogger.i("tma_Map", StringBuilderCache.release(sb));
            if (!mapModel.hasOuterLatitude) {
                if (mapModel.hasOuterLongitude) {
                    d = this.lastOuterLatitude;
                }
            } else {
                d = mapModel.outerLatitude;
            }
            if (mapModel.hasOuterLongitude) {
                d2 = mapModel.outerLongitude;
            } else {
                d2 = this.lastOuterLongitude;
            }
            if (MapUtil.isValidLatLng(d, d2)) {
                this.lastOuterLatitude = d;
                this.lastOuterLongitude = d2;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("final lat=");
                sb2.append(d);
                sb2.append(",lng=");
                sb2.append(d2);
                sb2.append("");
                BdpLogger.i("tma_Map", StringBuilderCache.release(sb2));
                this.mMapContext.moveCameraToLatLng(new BdpLatLng(d, d2));
            }
        } else if (mapModel.hasLatitude || mapModel.hasLongitude) {
            double d3 = mapModel.latitude;
            double d4 = mapModel.longitude;
            if (MapUtil.isValidLatLng(d3, d4)) {
                this.mMapContext.moveCameraToLatLng(new BdpLatLng(d3, d4));
            }
        }
        if (mapModel.hasMarkers) {
            if (settingsHelper.shouldUseMarkerDiffStrategy(getMiniAppContext().getAppInfo().getAppId())) {
                addMarkersDiff(mapModel.markers);
            } else {
                this.mMapContext.cleanMarkers();
                addMarkers(mapModel.markers);
            }
            updateCustomCallout();
        }
        if (mapModel.hasCircles) {
            this.mMapContext.cleanCircles();
            addCircles(mapModel.circles);
        }
        if (mapModel.hasShowLocation) {
            BdpMap bdpMap = this.mMapContext;
            BdpLocatePointStyle bdpLocatePointStyle = new BdpLocatePointStyle();
            bdpLocatePointStyle.showMyLocation(mapModel.showLocation);
            bdpMap.setMyLocatePointStyle(bdpLocatePointStyle);
        }
        if (mapModel.hasPolyline) {
            this.mMapContext.cleanPolyLines();
            addPolylines(mapModel.polyline);
        }
        if (mapModel.hasPolygons) {
            this.mMapContext.cleanPolygons();
            addPolygons(mapModel.polygons);
        }
        if (mapModel.hasEnableRotate) {
            this.mMapContext.enableRotate(mapModel.enableRotate);
        }
        if (mapModel.hasEnableOverlooking) {
            this.mMapContext.enableOverLook(mapModel.enableOverlooking);
        }
        if (mapModel.hasScale) {
            this.mMapContext.setScale((float) mapModel.scale);
        }
        if (mapModel.hasIncludePoints) {
            includePoints(mapModel.includePoints, 0.0f, 0.0f, 0.0f, 0.0f);
        }
        if (mapModel.hasRotate) {
            this.mMapContext.setRotate((float) mapModel.rotate);
        }
        if (mapModel.hasSkew) {
            this.mMapContext.setSkew((float) mapModel.skew);
        }
        if (mapModel.hasShowCompass) {
            this.mMapContext.showCompass(mapModel.showCompass);
        }
        if (mapModel.hasMinScale) {
            this.mMapContext.setMinScale((float) mapModel.minScale);
        }
        if (mapModel.hasMaxScale) {
            this.mMapContext.setMaxScale((float) mapModel.maxScale);
        }
        if (mapModel.hasEnable3D) {
            this.mMapContext.enable3D(mapModel.enable3D);
        }
        if (mapModel.hasShowScale) {
            this.mMapContext.showScale(mapModel.showScale);
        }
        if (mapModel.hasEnableZoom) {
            this.mMapContext.enableZoom(mapModel.enableZoom);
        }
        if (mapModel.hasEnableScroll) {
            this.mMapContext.enableScroll(mapModel.enableScroll);
        }
        if (mapModel.hasEnableSatellite) {
            this.mMapContext.enableSatellite(mapModel.enableSatellite);
        }
        if (mapModel.hasEnableTraffic) {
            this.mMapContext.enableTraffic(mapModel.enableTraffic);
        }
        if (mapModel.hasEnablePoi) {
            this.mMapContext.enablePoi(mapModel.enablePoi);
        }
        if (mapModel.hasEnableBuilding) {
            this.mMapContext.enableBuilding(mapModel.enableBuilding);
        }
    }

    public Map(AbsoluteLayout absoluteLayout, BaseNativeComponent baseNativeComponent) {
        this(absoluteLayout.getContext(), absoluteLayout, baseNativeComponent);
    }

    public static boolean com_tt_miniapp_component_nativeview_map_Map_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(Map map, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(map.com_tt_miniapp_component_nativeview_map_Map__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, map);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.map.map3", "com_tt_miniapp_component_nativeview_map_Map_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void addView(ParamsProvider paramsProvider, WebEventCallback webEventCallback) throws JSONException, NumberFormatException {
        try {
            MapModel mapModelData = new MapModelBuilder(paramsProvider.asJsonObj().optJSONObject("model")).data();
            mapModelData.mapId = paramsProvider.optString("mapId", String.valueOf(this.mComponent.getComponentId()));
            mapModelData.logoLayerId = paramsProvider.optString("logoLayerId", "");
            if (paramsProvider.has("position")) {
                mapModelData.position = new ComponentPositionEntityBuilder(paramsProvider.asJsonObj().optJSONObject("position")).data();
            }
            mapModelData.coverParam = new CoverCommonParamBuilder(paramsProvider.asJsonObj()).data();
            if (SettingsHelper.INSTANCE.shouldReadOuterLatlng()) {
                Double dOptDouble = paramsProvider.optDouble("latitude");
                if (dOptDouble != null) {
                    mapModelData.outerLatitude = dOptDouble.doubleValue();
                    mapModelData.hasOuterLatitude = true;
                }
                Double dOptDouble2 = paramsProvider.optDouble("longitude");
                if (dOptDouble2 != null) {
                    mapModelData.outerLongitude = dOptDouble2.doubleValue();
                    mapModelData.hasOuterLongitude = true;
                }
            }
            if (mapModelData.hasData) {
                this.mData = mapModelData.data;
            }
            String strInitMap = initMap(mapModelData);
            if (strInitMap != null) {
                webEventCallback.invokeHandler(strInitMap);
                return;
            }
            updateMapContext(mapModelData);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("mapViewId", mapModelData.mapId);
                ApiCallResult.Builder builderCreateOk = ApiCallResult.Builder.createOk("insertMap");
                builderCreateOk.responseData(jSONObject);
                webEventCallback.invokeHandler(builderCreateOk.build().toString());
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.map.map3", "av", "org/json/JSONException", ProfileManager.VERSION);
                webEventCallback.invokeHandler(CallbackDataHelper.buildNativeException("insertMap", e).toString());
            }
        } catch (JsonFieldConstraintException e2) {
            CatcherTrace.reportThrowable(e2, "c.tt.m.com3.na.map.map3", "av", "com/bytedance/bdp/appbase/json/JsonFieldConstraintException", ProfileManager.VERSION);
            webEventCallback.invokeHandler(CallbackDataHelper.buildInternalError("insertMap", "map model parse fail").toString());
            BdpLogger.e("tma_Map", e2.getMessage());
        }
    }

    public void updateView(ParamsProvider paramsProvider, WebEventCallback webEventCallback) throws JSONException, NumberFormatException {
        try {
            MapModel mapModelData = new MapModelBuilder(paramsProvider.asJsonObj().optJSONObject("model")).data();
            if (paramsProvider.has("position")) {
                mapModelData.position = new ComponentPositionEntityBuilder(paramsProvider.asJsonObj().optJSONObject("position")).data();
            }
            mapModelData.coverParam = new CoverCommonParamBuilder(paramsProvider.asJsonObj()).data();
            if (SettingsHelper.INSTANCE.shouldReadOuterLatlng()) {
                Double dOptDouble = paramsProvider.optDouble("latitude");
                if (dOptDouble != null) {
                    mapModelData.outerLatitude = dOptDouble.doubleValue();
                    mapModelData.hasOuterLatitude = true;
                }
                Double dOptDouble2 = paramsProvider.optDouble("longitude");
                if (dOptDouble2 != null) {
                    mapModelData.outerLongitude = dOptDouble2.doubleValue();
                    mapModelData.hasOuterLongitude = true;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("read outer, lat: ");
                sb.append(dOptDouble);
                sb.append(" lng: ");
                sb.append(dOptDouble2);
                BdpLogger.i("tma_Map", StringBuilderCache.release(sb));
            }
            updateMapContext(mapModelData);
            webEventCallback.invokeHandler(ApiCallbackData.Builder.createOk("updateMap").build().toString());
        } catch (JsonFieldConstraintException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.map.map3", "uv", "com/bytedance/bdp/appbase/json/JsonFieldConstraintException", ProfileManager.VERSION);
            webEventCallback.invokeHandler(CallbackDataHelper.buildInternalError("updateMap", "map model parse fail").toString());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.com3.na.map.map3", "uv", "java/lang/Throwable", ProfileManager.VERSION);
            webEventCallback.invokeHandler(CallbackDataHelper.buildNativeException("updateMap", th).toString());
        }
    }

    public static Map createMap(AbsoluteLayout absoluteLayout, MapComponent mapComponent, boolean z) {
        if (z) {
            return new EmbedMap(absoluteLayout, mapComponent);
        }
        return new NativeMap(absoluteLayout, mapComponent);
    }

    public Map(Context context, AbsoluteLayout absoluteLayout, BaseNativeComponent baseNativeComponent) {
        super(context);
        this.mIsRegionChangeStart = true;
        this.mParent = absoluteLayout;
        this.mComponent = baseNativeComponent;
        this.mMyLocatePointStyleBuilder = new BdpLocatePointStyle();
    }

    public void includePoints(JSONArray jSONArray, float f, float f2, float f3, float f4) {
        if (jSONArray == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if ((jSONObjectOptJSONObject.opt("latitude") instanceof Number) && (jSONObjectOptJSONObject.opt("longitude") instanceof Number)) {
                double dOptDouble = jSONObjectOptJSONObject.optDouble("latitude");
                double dOptDouble2 = jSONObjectOptJSONObject.optDouble("longitude");
                if (MapUtil.isValidLatLng(dOptDouble, dOptDouble2)) {
                    arrayList.add(new BdpLatLng(dOptDouble, dOptDouble2));
                }
            }
        }
        if (arrayList.size() < 1) {
            return;
        }
        this.mMapContext.includePoints(arrayList, NativeDimenUtil.convertRxToPx(f), NativeDimenUtil.convertRxToPx(f2), NativeDimenUtil.convertRxToPx(f3), NativeDimenUtil.convertRxToPx(f4));
    }
}
