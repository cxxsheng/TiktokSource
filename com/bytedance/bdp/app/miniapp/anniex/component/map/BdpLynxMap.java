package com.bytedance.bdp.app.miniapp.anniex.component.map;

import X.AbstractC1782660wNh;
import X.C1516520pSR;
import X.C1803550wvO;
import X.InterfaceC1782670wNi;
import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.bdp.app.miniapp.anniex.component.map.BdpLynxMap;
import com.bytedance.bdp.app.miniapp.anniex.component.map.LynxMap;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.utils.NativeDimenUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.CallbackDataHelper;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.location.contextservice.LocationService;
import com.bytedance.bdp.appbase.location.contextservice.entity.LocationEntity;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.service.plug.map.listener.BdpMapCallback;
import com.bytedance.bdp.service.plug.map.model.BdpLatLng;
import com.bytedance.bdp.service.plug.map.model.BdpMarkerAction;
import com.bytedance.bdp.service.plug.map.model.BdpVisibleRegion;
import com.bytedance.bdp.serviceapi.defaults.map.BdpMapService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.ui.view.UISimpleView;
import com.lynx.tasm.event.EventsListener;
import com.lynx.tasm.event.LynxDetailEvent;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import com.tt.miniapp.component.nativeview.map.MapModel;
import com.tt.miniapp.component.nativeview.map.MapModelBuilder;
import com.tt.miniapp.component.nativeview.map.MapUtil;
import com.tt.miniapp.webbridge.ComponentIDCreator;
import com.tt.miniapp.webbridge.sync.map.MapHandlerExtKt;
import com.tt.miniapphost.AppbrandHostConstants;
import com.tt.option.ext.WebEventCallback;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS0S2410020_35;
import kotlin.jvm.internal.ALambdaS309S0300000_35;
import kotlin.jvm.internal.ALambdaS956S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class BdpLynxMap extends UISimpleView<LynxMap> implements InterfaceC1782670wNi {
    public static final C1803550wvO Companion = new Object() { // from class: X.0wvO
    };
    public MiniAppContext bdpAppContext;
    public boolean enableAnchorPointTapEvent;
    public boolean enableCalloutTapEvent;
    public boolean enableLabelTapEvent;
    public boolean enableMarkerTapEvent;
    public boolean enableRegionChangeEvent;
    public boolean enableTapEvent;
    public boolean enableUpdatedEvent;
    public LynxMap lynxMap;
    public MapModel mapModel;

    @LynxUIMethod
    public final void getCenterLocation(Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        LynxMap lynxMap = this.lynxMap;
        if (lynxMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxMap");
            lynxMap = null;
        }
        BdpLatLng centerLocation = lynxMap.getMapContext().getCenterLocation();
        Intrinsics.checkNotNullExpressionValue(centerLocation, "lynxMap.mapContext.centerLocation");
        javaOnlyMap.putDouble("longitude", centerLocation.longitude);
        javaOnlyMap.putDouble("latitude", centerLocation.latitude);
        callback.invoke(0, javaOnlyMap);
    }

    @LynxUIMethod
    public final void getRotate(Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        LynxMap lynxMap = this.lynxMap;
        if (lynxMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxMap");
            lynxMap = null;
        }
        javaOnlyMap.put("rotate", Float.valueOf(lynxMap.getMapContext().getRotate()));
        callback.invoke(0, javaOnlyMap);
    }

    @LynxUIMethod
    public final void getScale(Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        LynxMap lynxMap = this.lynxMap;
        if (lynxMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxMap");
            lynxMap = null;
        }
        javaOnlyMap.put("scale", Float.valueOf(lynxMap.getMapContext().getScale()));
        callback.invoke(0, javaOnlyMap);
    }

    @LynxUIMethod
    public final void getSkew(Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        LynxMap lynxMap = this.lynxMap;
        if (lynxMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxMap");
            lynxMap = null;
        }
        javaOnlyMap.put("skew", Float.valueOf(lynxMap.getMapContext().getSkew()));
        callback.invoke(0, javaOnlyMap);
    }

    @LynxUIMethod
    public final void getRegion(Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        LynxMap lynxMap = this.lynxMap;
        if (lynxMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxMap");
            lynxMap = null;
        }
        BdpVisibleRegion region = lynxMap.getMapContext().getRegion();
        Intrinsics.checkNotNullExpressionValue(region, "lynxMap.mapContext.region");
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        JavaOnlyMap javaOnlyMap2 = new JavaOnlyMap();
        javaOnlyMap2.put("latitude", Double.valueOf(region.leftBottom.latitude));
        javaOnlyMap2.put("longitude", Double.valueOf(region.leftBottom.longitude));
        javaOnlyMap.putMap("southwest", javaOnlyMap2);
        JavaOnlyMap javaOnlyMap3 = new JavaOnlyMap();
        javaOnlyMap3.put("latitude", Double.valueOf(region.rightTop.latitude));
        javaOnlyMap3.put("longitude", Double.valueOf(region.rightTop.longitude));
        javaOnlyMap.putMap("northeast", javaOnlyMap3);
        callback.invoke(0, javaOnlyMap);
    }

    @LynxProp(name = "circles")
    public final void setCircles(ReadableArray circles) throws JSONException, NumberFormatException {
        Intrinsics.checkNotNullParameter(circles, "circles");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setCircles markers=");
        sb.append(circles);
        BdpLogger.d("BdpLynxMap", StringBuilderCache.release(sb));
        if (circles.size() <= 0) {
            return;
        }
        MapModel mapModel = this.mapModel;
        MapModel mapModel2 = null;
        if (mapModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
            mapModel = null;
        }
        mapModel.hasCircles = true;
        JSONArray jSONArrayLIZJ = C1516520pSR.LIZJ(circles);
        MapModel mapModel3 = this.mapModel;
        if (mapModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
            mapModel3 = null;
        }
        mapModel3.circles = jSONArrayLIZJ;
        LynxMap lynxMap = this.lynxMap;
        if (lynxMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxMap");
            lynxMap = null;
        }
        MapModel mapModel4 = this.mapModel;
        if (mapModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
        } else {
            mapModel2 = mapModel4;
        }
        lynxMap.updateMapContext(mapModel2);
    }

    @LynxProp(name = "enable-3d")
    public final void setEnable3D(boolean z) throws JSONException, NumberFormatException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setEnable3D enable3D=");
        sb.append(z);
        BdpLogger.d("BdpLynxMap", StringBuilderCache.release(sb));
        MapModel mapModel = this.mapModel;
        MapModel mapModel2 = null;
        if (mapModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
            mapModel = null;
        }
        mapModel.hasEnable3D = true;
        MapModel mapModel3 = this.mapModel;
        if (mapModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
            mapModel3 = null;
        }
        mapModel3.enable3D = z;
        LynxMap lynxMap = this.lynxMap;
        if (lynxMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxMap");
            lynxMap = null;
        }
        MapModel mapModel4 = this.mapModel;
        if (mapModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
        } else {
            mapModel2 = mapModel4;
        }
        lynxMap.updateMapContext(mapModel2);
    }

    @LynxProp(name = "enable-building")
    public final void setEnableBuilding(boolean z) throws JSONException, NumberFormatException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setEnablePoi enableBuilding=");
        sb.append(z);
        BdpLogger.d("BdpLynxMap", StringBuilderCache.release(sb));
        MapModel mapModel = this.mapModel;
        MapModel mapModel2 = null;
        if (mapModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
            mapModel = null;
        }
        mapModel.hasEnableBuilding = true;
        MapModel mapModel3 = this.mapModel;
        if (mapModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
            mapModel3 = null;
        }
        mapModel3.enableBuilding = z;
        LynxMap lynxMap = this.lynxMap;
        if (lynxMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxMap");
            lynxMap = null;
        }
        MapModel mapModel4 = this.mapModel;
        if (mapModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
        } else {
            mapModel2 = mapModel4;
        }
        lynxMap.updateMapContext(mapModel2);
    }

    @LynxProp(name = "enable-overlooking")
    public final void setEnableOverlooking(boolean z) throws JSONException, NumberFormatException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setEnableOverlooking enableOverlooking=");
        sb.append(z);
        BdpLogger.d("BdpLynxMap", StringBuilderCache.release(sb));
        MapModel mapModel = this.mapModel;
        MapModel mapModel2 = null;
        if (mapModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
            mapModel = null;
        }
        mapModel.hasEnableOverlooking = true;
        MapModel mapModel3 = this.mapModel;
        if (mapModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
            mapModel3 = null;
        }
        mapModel3.enableOverlooking = z;
        LynxMap lynxMap = this.lynxMap;
        if (lynxMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxMap");
            lynxMap = null;
        }
        MapModel mapModel4 = this.mapModel;
        if (mapModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
        } else {
            mapModel2 = mapModel4;
        }
        lynxMap.updateMapContext(mapModel2);
    }

    @LynxProp(name = "enable-poi")
    public final void setEnablePoi(boolean z) throws JSONException, NumberFormatException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setEnablePoi enablePoi=");
        sb.append(z);
        BdpLogger.d("BdpLynxMap", StringBuilderCache.release(sb));
        MapModel mapModel = this.mapModel;
        MapModel mapModel2 = null;
        if (mapModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
            mapModel = null;
        }
        mapModel.hasEnablePoi = true;
        MapModel mapModel3 = this.mapModel;
        if (mapModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
            mapModel3 = null;
        }
        mapModel3.enablePoi = z;
        LynxMap lynxMap = this.lynxMap;
        if (lynxMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxMap");
            lynxMap = null;
        }
        MapModel mapModel4 = this.mapModel;
        if (mapModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
        } else {
            mapModel2 = mapModel4;
        }
        lynxMap.updateMapContext(mapModel2);
    }

    @LynxProp(name = "enable-rotate")
    public final void setEnableRotate(boolean z) throws JSONException, NumberFormatException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setEnableRotate enableRotate=");
        sb.append(z);
        BdpLogger.d("BdpLynxMap", StringBuilderCache.release(sb));
        MapModel mapModel = this.mapModel;
        MapModel mapModel2 = null;
        if (mapModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
            mapModel = null;
        }
        mapModel.hasEnableRotate = true;
        MapModel mapModel3 = this.mapModel;
        if (mapModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
            mapModel3 = null;
        }
        mapModel3.enableRotate = z;
        LynxMap lynxMap = this.lynxMap;
        if (lynxMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxMap");
            lynxMap = null;
        }
        MapModel mapModel4 = this.mapModel;
        if (mapModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
        } else {
            mapModel2 = mapModel4;
        }
        lynxMap.updateMapContext(mapModel2);
    }

    @LynxProp(name = "enable-satellite")
    public final void setEnableSatellite(boolean z) throws JSONException, NumberFormatException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setEnableSatellite enableSatellite=");
        sb.append(z);
        BdpLogger.d("BdpLynxMap", StringBuilderCache.release(sb));
        MapModel mapModel = this.mapModel;
        MapModel mapModel2 = null;
        if (mapModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
            mapModel = null;
        }
        mapModel.hasEnableSatellite = true;
        MapModel mapModel3 = this.mapModel;
        if (mapModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
            mapModel3 = null;
        }
        mapModel3.enableSatellite = z;
        LynxMap lynxMap = this.lynxMap;
        if (lynxMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxMap");
            lynxMap = null;
        }
        MapModel mapModel4 = this.mapModel;
        if (mapModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
        } else {
            mapModel2 = mapModel4;
        }
        lynxMap.updateMapContext(mapModel2);
    }

    @LynxProp(name = "enable-scroll")
    public final void setEnableScroll(boolean z) throws JSONException, NumberFormatException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setEnableScroll enableScroll=");
        sb.append(z);
        BdpLogger.d("BdpLynxMap", StringBuilderCache.release(sb));
        MapModel mapModel = this.mapModel;
        MapModel mapModel2 = null;
        if (mapModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
            mapModel = null;
        }
        mapModel.hasEnableScroll = true;
        MapModel mapModel3 = this.mapModel;
        if (mapModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
            mapModel3 = null;
        }
        mapModel3.enableScroll = z;
        LynxMap lynxMap = this.lynxMap;
        if (lynxMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxMap");
            lynxMap = null;
        }
        MapModel mapModel4 = this.mapModel;
        if (mapModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
        } else {
            mapModel2 = mapModel4;
        }
        lynxMap.updateMapContext(mapModel2);
    }

    @LynxProp(name = "enable-traffic")
    public final void setEnableTraffic(boolean z) throws JSONException, NumberFormatException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setEnableSatellite enableTraffic=");
        sb.append(z);
        BdpLogger.d("BdpLynxMap", StringBuilderCache.release(sb));
        MapModel mapModel = this.mapModel;
        MapModel mapModel2 = null;
        if (mapModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
            mapModel = null;
        }
        mapModel.hasEnableTraffic = true;
        MapModel mapModel3 = this.mapModel;
        if (mapModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
            mapModel3 = null;
        }
        mapModel3.enableTraffic = z;
        LynxMap lynxMap = this.lynxMap;
        if (lynxMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxMap");
            lynxMap = null;
        }
        MapModel mapModel4 = this.mapModel;
        if (mapModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
        } else {
            mapModel2 = mapModel4;
        }
        lynxMap.updateMapContext(mapModel2);
    }

    @LynxProp(name = "enable-zoom")
    public final void setEnableZoom(boolean z) throws JSONException, NumberFormatException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setEnableZoom enableZoom=");
        sb.append(z);
        BdpLogger.d("BdpLynxMap", StringBuilderCache.release(sb));
        MapModel mapModel = this.mapModel;
        MapModel mapModel2 = null;
        if (mapModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
            mapModel = null;
        }
        mapModel.hasEnableZoom = true;
        MapModel mapModel3 = this.mapModel;
        if (mapModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
            mapModel3 = null;
        }
        mapModel3.enableZoom = z;
        LynxMap lynxMap = this.lynxMap;
        if (lynxMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxMap");
            lynxMap = null;
        }
        MapModel mapModel4 = this.mapModel;
        if (mapModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
        } else {
            mapModel2 = mapModel4;
        }
        lynxMap.updateMapContext(mapModel2);
    }

    @LynxProp(name = "include-points")
    public final void setIncludePoints(ReadableArray includePoints) throws JSONException, NumberFormatException {
        Intrinsics.checkNotNullParameter(includePoints, "includePoints");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setIncludePoints includePoints=");
        sb.append(includePoints);
        BdpLogger.d("BdpLynxMap", StringBuilderCache.release(sb));
        if (includePoints.size() <= 0) {
            return;
        }
        MapModel mapModel = this.mapModel;
        MapModel mapModel2 = null;
        if (mapModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
            mapModel = null;
        }
        mapModel.hasIncludePoints = true;
        JSONArray jSONArrayLIZJ = C1516520pSR.LIZJ(includePoints);
        MapModel mapModel3 = this.mapModel;
        if (mapModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
            mapModel3 = null;
        }
        mapModel3.includePoints = jSONArrayLIZJ;
        LynxMap lynxMap = this.lynxMap;
        if (lynxMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxMap");
            lynxMap = null;
        }
        MapModel mapModel4 = this.mapModel;
        if (mapModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
        } else {
            mapModel2 = mapModel4;
        }
        lynxMap.updateMapContext(mapModel2);
    }

    @LynxProp(name = "latitude")
    public final void setLatitude(double d) throws JSONException, NumberFormatException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setLatitude latitude=");
        sb.append(d);
        BdpLogger.d("BdpLynxMap", StringBuilderCache.release(sb));
        MapModel mapModel = this.mapModel;
        MapModel mapModel2 = null;
        if (mapModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
            mapModel = null;
        }
        mapModel.hasLongitude = true;
        MapModel mapModel3 = this.mapModel;
        if (mapModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
            mapModel3 = null;
        }
        mapModel3.latitude = d;
        LynxMap lynxMap = this.lynxMap;
        if (lynxMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxMap");
            lynxMap = null;
        }
        MapModel mapModel4 = this.mapModel;
        if (mapModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
        } else {
            mapModel2 = mapModel4;
        }
        lynxMap.updateMapContext(mapModel2);
    }

    @LynxProp(name = "longitude")
    public final void setLongitude(double d) throws JSONException, NumberFormatException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setLongitude longitude=");
        sb.append(d);
        BdpLogger.d("BdpLynxMap", StringBuilderCache.release(sb));
        MapModel mapModel = this.mapModel;
        MapModel mapModel2 = null;
        if (mapModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
            mapModel = null;
        }
        mapModel.hasLongitude = true;
        MapModel mapModel3 = this.mapModel;
        if (mapModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
            mapModel3 = null;
        }
        mapModel3.longitude = d;
        LynxMap lynxMap = this.lynxMap;
        if (lynxMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxMap");
            lynxMap = null;
        }
        MapModel mapModel4 = this.mapModel;
        if (mapModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
        } else {
            mapModel2 = mapModel4;
        }
        lynxMap.updateMapContext(mapModel2);
    }

    @LynxProp(name = "markers")
    public final void setMarkers(ReadableArray markers) throws JSONException, NumberFormatException {
        Intrinsics.checkNotNullParameter(markers, "markers");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setMarkers markers=");
        sb.append(markers);
        BdpLogger.d("BdpLynxMap", StringBuilderCache.release(sb));
        if (markers.size() <= 0) {
            return;
        }
        MapModel mapModel = this.mapModel;
        MapModel mapModel2 = null;
        if (mapModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
            mapModel = null;
        }
        mapModel.hasMarkers = true;
        JSONArray jSONArrayLIZJ = C1516520pSR.LIZJ(markers);
        MapModel mapModel3 = this.mapModel;
        if (mapModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
            mapModel3 = null;
        }
        mapModel3.markers = jSONArrayLIZJ;
        LynxMap lynxMap = this.lynxMap;
        if (lynxMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxMap");
            lynxMap = null;
        }
        MapModel mapModel4 = this.mapModel;
        if (mapModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
        } else {
            mapModel2 = mapModel4;
        }
        lynxMap.updateMapContext(mapModel2);
    }

    @LynxProp(name = "max-scale")
    public final void setMaxScale(double d) throws JSONException, NumberFormatException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setMaxScale maxScale=");
        sb.append(d);
        BdpLogger.d("BdpLynxMap", StringBuilderCache.release(sb));
        MapModel mapModel = this.mapModel;
        MapModel mapModel2 = null;
        if (mapModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
            mapModel = null;
        }
        mapModel.hasMaxScale = true;
        MapModel mapModel3 = this.mapModel;
        if (mapModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
            mapModel3 = null;
        }
        mapModel3.maxScale = d;
        LynxMap lynxMap = this.lynxMap;
        if (lynxMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxMap");
            lynxMap = null;
        }
        MapModel mapModel4 = this.mapModel;
        if (mapModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
        } else {
            mapModel2 = mapModel4;
        }
        lynxMap.updateMapContext(mapModel2);
    }

    @LynxProp(name = "min-scale")
    public final void setMinScale(double d) throws JSONException, NumberFormatException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setMinScale minScale=");
        sb.append(d);
        BdpLogger.d("BdpLynxMap", StringBuilderCache.release(sb));
        MapModel mapModel = this.mapModel;
        MapModel mapModel2 = null;
        if (mapModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
            mapModel = null;
        }
        mapModel.hasMinScale = true;
        MapModel mapModel3 = this.mapModel;
        if (mapModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
            mapModel3 = null;
        }
        mapModel3.minScale = d;
        LynxMap lynxMap = this.lynxMap;
        if (lynxMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxMap");
            lynxMap = null;
        }
        MapModel mapModel4 = this.mapModel;
        if (mapModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
        } else {
            mapModel2 = mapModel4;
        }
        lynxMap.updateMapContext(mapModel2);
    }

    @LynxProp(name = "polygons")
    public final void setPolygons(ReadableArray polygons) throws JSONException, NumberFormatException {
        Intrinsics.checkNotNullParameter(polygons, "polygons");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setPolygons polygons=");
        sb.append(polygons);
        BdpLogger.d("BdpLynxMap", StringBuilderCache.release(sb));
        MapModel mapModel = this.mapModel;
        MapModel mapModel2 = null;
        if (mapModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
            mapModel = null;
        }
        mapModel.hasPolygons = true;
        JSONArray jSONArrayLIZJ = C1516520pSR.LIZJ(polygons);
        MapModel mapModel3 = this.mapModel;
        if (mapModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
            mapModel3 = null;
        }
        mapModel3.polygons = jSONArrayLIZJ;
        LynxMap lynxMap = this.lynxMap;
        if (lynxMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxMap");
            lynxMap = null;
        }
        MapModel mapModel4 = this.mapModel;
        if (mapModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
        } else {
            mapModel2 = mapModel4;
        }
        lynxMap.updateMapContext(mapModel2);
    }

    @LynxProp(name = "polyline")
    public final void setPolyline(ReadableArray polyline) throws JSONException, NumberFormatException {
        Intrinsics.checkNotNullParameter(polyline, "polyline");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setPolyline polyline=");
        sb.append(polyline);
        BdpLogger.d("BdpLynxMap", StringBuilderCache.release(sb));
        if (polyline.size() <= 0) {
            return;
        }
        MapModel mapModel = this.mapModel;
        MapModel mapModel2 = null;
        if (mapModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
            mapModel = null;
        }
        mapModel.hasPolyline = true;
        JSONArray jSONArrayLIZJ = C1516520pSR.LIZJ(polyline);
        MapModel mapModel3 = this.mapModel;
        if (mapModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
            mapModel3 = null;
        }
        mapModel3.polyline = jSONArrayLIZJ;
        LynxMap lynxMap = this.lynxMap;
        if (lynxMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxMap");
            lynxMap = null;
        }
        MapModel mapModel4 = this.mapModel;
        if (mapModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
        } else {
            mapModel2 = mapModel4;
        }
        lynxMap.updateMapContext(mapModel2);
    }

    @LynxProp(name = "rotate")
    public final void setRotate(double d) throws JSONException, NumberFormatException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setRotate rotate=");
        sb.append(d);
        BdpLogger.d("BdpLynxMap", StringBuilderCache.release(sb));
        MapModel mapModel = this.mapModel;
        MapModel mapModel2 = null;
        if (mapModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
            mapModel = null;
        }
        mapModel.hasRotate = true;
        MapModel mapModel3 = this.mapModel;
        if (mapModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
            mapModel3 = null;
        }
        mapModel3.rotate = d;
        LynxMap lynxMap = this.lynxMap;
        if (lynxMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxMap");
            lynxMap = null;
        }
        MapModel mapModel4 = this.mapModel;
        if (mapModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
        } else {
            mapModel2 = mapModel4;
        }
        lynxMap.updateMapContext(mapModel2);
    }

    @LynxProp(name = "scale")
    public final void setScale(double d) throws JSONException, NumberFormatException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setScale scale=");
        sb.append(d);
        BdpLogger.d("BdpLynxMap", StringBuilderCache.release(sb));
        MapModel mapModel = this.mapModel;
        MapModel mapModel2 = null;
        if (mapModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
            mapModel = null;
        }
        mapModel.hasScale = true;
        MapModel mapModel3 = this.mapModel;
        if (mapModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
            mapModel3 = null;
        }
        mapModel3.scale = d;
        LynxMap lynxMap = this.lynxMap;
        if (lynxMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxMap");
            lynxMap = null;
        }
        MapModel mapModel4 = this.mapModel;
        if (mapModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
        } else {
            mapModel2 = mapModel4;
        }
        lynxMap.updateMapContext(mapModel2);
    }

    @LynxProp(name = "show-compass")
    public final void setShowCompass(boolean z) throws JSONException, NumberFormatException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setShowCompass showCompass=");
        sb.append(z);
        BdpLogger.d("BdpLynxMap", StringBuilderCache.release(sb));
        MapModel mapModel = this.mapModel;
        MapModel mapModel2 = null;
        if (mapModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
            mapModel = null;
        }
        mapModel.hasShowCompass = true;
        MapModel mapModel3 = this.mapModel;
        if (mapModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
            mapModel3 = null;
        }
        mapModel3.showCompass = z;
        LynxMap lynxMap = this.lynxMap;
        if (lynxMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxMap");
            lynxMap = null;
        }
        MapModel mapModel4 = this.mapModel;
        if (mapModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
        } else {
            mapModel2 = mapModel4;
        }
        lynxMap.updateMapContext(mapModel2);
    }

    @LynxProp(name = "show-scale")
    public final void setShowScale(boolean z) throws JSONException, NumberFormatException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showScale showScale=");
        sb.append(z);
        BdpLogger.d("BdpLynxMap", StringBuilderCache.release(sb));
        MapModel mapModel = this.mapModel;
        MapModel mapModel2 = null;
        if (mapModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
            mapModel = null;
        }
        mapModel.hasShowScale = true;
        MapModel mapModel3 = this.mapModel;
        if (mapModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
            mapModel3 = null;
        }
        mapModel3.showScale = z;
        LynxMap lynxMap = this.lynxMap;
        if (lynxMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxMap");
            lynxMap = null;
        }
        MapModel mapModel4 = this.mapModel;
        if (mapModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
        } else {
            mapModel2 = mapModel4;
        }
        lynxMap.updateMapContext(mapModel2);
    }

    @LynxProp(name = "skew")
    public final void setSkew(double d) throws JSONException, NumberFormatException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setSkew skew=");
        sb.append(d);
        BdpLogger.d("BdpLynxMap", StringBuilderCache.release(sb));
        MapModel mapModel = this.mapModel;
        MapModel mapModel2 = null;
        if (mapModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
            mapModel = null;
        }
        mapModel.hasEnableRotate = true;
        MapModel mapModel3 = this.mapModel;
        if (mapModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
            mapModel3 = null;
        }
        mapModel3.skew = d;
        LynxMap lynxMap = this.lynxMap;
        if (lynxMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxMap");
            lynxMap = null;
        }
        MapModel mapModel4 = this.mapModel;
        if (mapModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
        } else {
            mapModel2 = mapModel4;
        }
        lynxMap.updateMapContext(mapModel2);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setEvents(Map<String, EventsListener> map) {
        super.setEvents(map);
        if (map != null) {
            this.enableTapEvent = map.containsKey("maptap");
            this.enableMarkerTapEvent = map.containsKey("markertap");
            this.enableCalloutTapEvent = map.containsKey("callouttap");
            this.enableRegionChangeEvent = map.containsKey("regionchange");
            this.enableLabelTapEvent = map.containsKey("labeltap");
            this.enableUpdatedEvent = map.containsKey("updated");
            this.enableAnchorPointTapEvent = map.containsKey("anchorpointtap");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("events=");
        sb.append(map);
        BdpLogger.d("BdpLynxMap", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("enableTapEvent=");
        sb2.append(this.enableTapEvent);
        sb2.append(" enableMarkerTapEvent=");
        sb2.append(this.enableMarkerTapEvent);
        sb2.append(" enableCalloutTapEvent=");
        sb2.append(this.enableCalloutTapEvent);
        sb2.append(" enableRegionChangeEvent=");
        sb2.append(this.enableRegionChangeEvent);
        sb2.append(" enableLabelTapEvent=");
        sb2.append(this.enableLabelTapEvent);
        sb2.append(" enableUpdatedEvent=");
        sb2.append(this.enableUpdatedEvent);
        sb2.append(" enableAnchorPointTapEvent=");
        sb2.append(this.enableAnchorPointTapEvent);
        BdpLogger.d("BdpLynxMap", StringBuilderCache.release(sb2));
    }

    @LynxProp(name = "show-location")
    public final void setShowLocation(final boolean z) throws JSONException, NumberFormatException {
        AuthorizationService authorizationService;
        AuthorizeManager authorizeManager;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setShowLocation show=");
        sb.append(z);
        BdpLogger.d("BdpLynxMap", StringBuilderCache.release(sb));
        if (z) {
            MiniAppContext miniAppContext = this.bdpAppContext;
            if (miniAppContext != null && (authorizationService = (AuthorizationService) miniAppContext.getService(AuthorizationService.class)) != null && (authorizeManager = authorizationService.getAuthorizeManager()) != null) {
                List listAsList = Arrays.asList(MiniAppPermissions.LOCATION);
                Intrinsics.checkNotNullExpressionValue(listAsList, "asList<BdpPermission>(MiniAppPermissions.LOCATION)");
                AppPermissionRequest.RequestExtra.Builder builder = new AppPermissionRequest.RequestExtra.Builder();
                builder.setNeedAuthPrivacyScopes(CollectionsKt__CollectionsJVMKt.listOf(5));
                authorizeManager.requestBdpAppPermission(new AppPermissionRequest(listAsList, builder.build()), new AppAuthorizeCallback() { // from class: X.0wvI
                    @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
                    public final void onDenied(AppPermissionResult result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        BdpLogger.d("AppAuthorizeCallback", "setShowLocation onDenied");
                    }

                    @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
                    public final void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        if (DebugUtil.DEBUGLOG) {
                            BdpLogger.d("AppAuthorizeCallback", result.getFailureDescription());
                        }
                    }

                    @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
                    public final void onGranted(AppPermissionResult result) throws JSONException, NumberFormatException {
                        Intrinsics.checkNotNullParameter(result, "result");
                        BdpLogger.d("AppAuthorizeCallback", "setShowLocation onGranted");
                        MapModel mapModel = this.LIZ.mapModel;
                        MapModel mapModel2 = null;
                        if (mapModel == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
                            mapModel = null;
                        }
                        mapModel.hasShowLocation = true;
                        MapModel mapModel3 = this.LIZ.mapModel;
                        if (mapModel3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
                            mapModel3 = null;
                        }
                        mapModel3.showLocation = z;
                        LynxMap lynxMap = this.LIZ.lynxMap;
                        if (lynxMap == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("lynxMap");
                            lynxMap = null;
                        }
                        MapModel mapModel4 = this.LIZ.mapModel;
                        if (mapModel4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
                        } else {
                            mapModel2 = mapModel4;
                        }
                        lynxMap.updateMapContext(mapModel2);
                    }
                }, "bpea-miniapp_MoveToLocationHandler_permission");
                return;
            }
            return;
        }
        MapModel mapModel = this.mapModel;
        MapModel mapModel2 = null;
        if (mapModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
            mapModel = null;
        }
        mapModel.hasShowLocation = true;
        MapModel mapModel3 = this.mapModel;
        if (mapModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
            mapModel3 = null;
        }
        mapModel3.showLocation = z;
        LynxMap lynxMap = this.lynxMap;
        if (lynxMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxMap");
            lynxMap = null;
        }
        MapModel mapModel4 = this.mapModel;
        if (mapModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapModel");
        } else {
            mapModel2 = mapModel4;
        }
        lynxMap.updateMapContext(mapModel2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BdpLynxMap(LynxContext context, BdpAppContext bdpAppContext) {
        super(context, bdpAppContext);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
    }

    @Override // X.InterfaceC1782670wNi
    public void publishEventToJsc(String event, String args) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(args, "args");
        publishEvent(1, event, args);
    }

    @Override // X.InterfaceC1782670wNi
    public void publishEventToWebView(String event, String args) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(args, "args");
        publishEvent(2, event, args);
    }

    @LynxUIMethod
    public final void setLocMarkerIcon(ReadableMap param, Callback callback) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!param.hasKey("iconPath")) {
            callback.invoke(1, "iconPath is invalid");
        } else {
            BdpPool.postLogicQuickly(new ALambdaS309S0300000_35(param, this, callback, 2));
        }
    }

    private final void sendCustomEvent(String str, String str2) {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject(str2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.ann1.com3.map.bdp72", "sencuse", "java/lang/Exception", ProfileManager.VERSION);
            jSONObject = null;
        }
        if (jSONObject == null) {
            BdpLogger.e("BdpLynxMap", "data is null , " + str2);
            return;
        }
        jSONObject.remove("mapId");
        jSONObject.remove("data");
        JavaOnlyMap javaOnlyMapLIZIZ = C1516520pSR.LIZIZ(jSONObject);
        int sign = getSign();
        javaOnlyMapLIZIZ.asHashMap();
        LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(sign, str, javaOnlyMapLIZIZ);
        LynxContext lynxContext = getLynxContext();
        if (lynxContext != null) {
            lynxContext.getEventEmitter().sendCustomEvent(lynxDetailEvent);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendCustomEvent event_name=");
            sb.append(lynxDetailEvent.getName());
            sb.append(" event_param=");
            sb.append(lynxDetailEvent.eventParams());
            BdpLogger.d("BdpLynxMap", StringBuilderCache.release(sb));
        }
    }

    @LynxUIMethod
    public final void includePoints(ReadableMap param, Callback callback) throws JSONException {
        int iOptInt;
        int iOptInt2;
        int iOptInt3;
        int iOptInt4;
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ReadableArray array = param.getArray("points");
        Intrinsics.checkNotNullExpressionValue(array, "param.getArray(\"points\")");
        JSONArray jSONArrayLIZJ = C1516520pSR.LIZJ(array);
        ReadableArray array2 = param.getArray("padding");
        if (array2 != null) {
            if (array2.size() < 4) {
                callback.invoke(1, "padding is invalid");
                return;
            }
            JSONArray jSONArrayLIZJ2 = C1516520pSR.LIZJ(array2);
            iOptInt3 = jSONArrayLIZJ2.optInt(0, 0);
            iOptInt4 = jSONArrayLIZJ2.optInt(1, 0);
            iOptInt2 = jSONArrayLIZJ2.optInt(2, 0);
            iOptInt = jSONArrayLIZJ2.optInt(3, 0);
        } else {
            iOptInt = 0;
            iOptInt2 = 0;
            iOptInt3 = 0;
            iOptInt4 = 0;
        }
        LynxMap lynxMap = this.lynxMap;
        if (lynxMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxMap");
            lynxMap = null;
        }
        lynxMap.includePoints(jSONArrayLIZJ, iOptInt, iOptInt4, iOptInt3, iOptInt2);
        callback.invoke(0);
    }

    @LynxUIMethod
    public final void openMapApp(ReadableMap param, Callback callback) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!param.hasKey("latitude")) {
            callback.invoke(1, "latitude is invalid");
            return;
        }
        if (!param.hasKey("longitude")) {
            callback.invoke(1, "longitude is invalid");
            return;
        }
        if (!param.hasKey("destination")) {
            callback.invoke(1, "destination is invalid");
            return;
        }
        double d = param.getDouble("latitude");
        double d2 = param.getDouble("longitude");
        String destination = param.getString("destination");
        MiniAppContext miniAppContext = this.bdpAppContext;
        if (miniAppContext == null) {
            callback.invoke(1, "bdpAppContext is null");
            return;
        }
        Intrinsics.checkNotNull(miniAppContext);
        Intrinsics.checkNotNullExpressionValue(destination, "destination");
        MapHandlerExtKt.openMapAppExt(miniAppContext, d, d2, destination, new ALambdaS956S0100000_19(callback, 4));
    }

    @LynxUIMethod
    public final void removeGroundOverlay(ReadableMap mapDataItem, Callback callback) {
        Intrinsics.checkNotNullParameter(mapDataItem, "mapDataItem");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!((BdpMapService) BdpManager.getInst().getService(BdpMapService.class)).use3DMap()) {
            callback.invoke(1, "feature is not supported in app");
            return;
        }
        String string = mapDataItem.getString("id");
        LynxMap lynxMap = this.lynxMap;
        if (lynxMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxMap");
            lynxMap = null;
        }
        lynxMap.getMapContext().removeGroundOverlay(string);
        callback.invoke(0);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public LynxMap createView(Context context, Object obj) throws Exception {
        MiniAppContext miniAppContext;
        BdpLogger.i("BdpLynxMap", "createView");
        if (obj instanceof MiniAppContext) {
            miniAppContext = (MiniAppContext) obj;
        } else {
            miniAppContext = null;
        }
        this.bdpAppContext = miniAppContext;
        if (miniAppContext != null && context != null) {
            MapModel mapModel = new MapModel();
            this.mapModel = mapModel;
            ParamsProvider.Companion companion = ParamsProvider.Companion;
            JSONObject jsonObject = new MapModelBuilder(mapModel).jsonObject();
            Intrinsics.checkNotNullExpressionValue(jsonObject, "MapModelBuilder(mapModel).jsonObject()");
            ParamsProvider.JsonParamsProvider jsonParamsProviderFrom = companion.from(jsonObject);
            final MiniAppContext miniAppContext2 = this.bdpAppContext;
            Intrinsics.checkNotNull(miniAppContext2);
            AbstractC1782660wNh abstractC1782660wNh = new AbstractC1782660wNh(miniAppContext2) { // from class: X.0wdL
                @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
                public final void onUpdateView(ParamsProvider updateProperties, WebEventCallback webEventCallback) {
                    Intrinsics.checkNotNullParameter(updateProperties, "updateProperties");
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(miniAppContext2);
                    Intrinsics.checkNotNullParameter(miniAppContext2, "miniAppContext");
                }

                @Override // X.AbstractC1782660wNh
                public final View LIZ(Context context2, ParamsProvider properties, WebEventCallback webEventCallback) throws JSONException, NumberFormatException {
                    Intrinsics.checkNotNullParameter(context2, "context");
                    Intrinsics.checkNotNullParameter(properties, "properties");
                    LynxMap lynxMap = new LynxMap(context2, this);
                    lynxMap.addView(properties, webEventCallback);
                    return lynxMap;
                }
            };
            abstractC1782660wNh.b = this;
            abstractC1782660wNh.setComponentId(ComponentIDCreator.create());
            abstractC1782660wNh.setComponentName("lynx-map");
            View viewCreateView = abstractC1782660wNh.createView(context, new FrameLayout(context), jsonParamsProviderFrom, new WebEventCallback() { // from class: X.0wvN
                @Override // com.tt.option.ext.WebEventCallback
                public final void invokeHandler(String str) {
                }

                @Override // com.tt.option.ext.WebEventCallback
                public final JSONObject buildErrorMsg(String str) {
                    return new JSONObject();
                }
            });
            if (viewCreateView instanceof LynxMap) {
                this.lynxMap = (LynxMap) viewCreateView;
                BdpLogger.d("BdpLynxMap", "createView success");
                LynxMap lynxMap = this.lynxMap;
                if (lynxMap == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("lynxMap");
                    return null;
                }
                return lynxMap;
            }
            throw new Exception("view is not  LynxMap");
        }
        throw new Exception("bdpAppContext == null");
    }

    @LynxUIMethod
    public final void mapToScreen(ReadableMap param, Callback callback) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!param.hasKey("longitude")) {
            callback.invoke(1, "longitude is invalid");
            return;
        }
        if (!param.hasKey("latitude")) {
            callback.invoke(1, "latitude is invalid");
            return;
        }
        BdpLatLng bdpLatLng = new BdpLatLng(param.getDouble("latitude"), param.getDouble("longitude"));
        LynxMap lynxMap = this.lynxMap;
        if (lynxMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxMap");
            lynxMap = null;
        }
        Point pointMapToScreen = lynxMap.getMapContext().mapToScreen(bdpLatLng);
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        javaOnlyMap.put("x", Integer.valueOf(NativeDimenUtil.convertPxToRx(pointMapToScreen.x)));
        javaOnlyMap.put("y", Integer.valueOf(NativeDimenUtil.convertPxToRx(pointMapToScreen.y)));
        callback.invoke(0, javaOnlyMap);
    }

    @LynxUIMethod
    public final void moveAlong(ReadableMap param, final Callback callback) throws JSONException {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!param.hasKey("markerId")) {
            callback.invoke(1, "markerId is invalid");
            return;
        }
        if (!param.hasKey(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)) {
            callback.invoke(1, "path is invalid");
            return;
        }
        int i = param.getInt("markerId");
        ReadableArray array = param.getArray(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
        Intrinsics.checkNotNullExpressionValue(array, "param.getArray(\"path\")");
        JSONArray jSONArrayLIZJ = C1516520pSR.LIZJ(array);
        ArrayList arrayList = new ArrayList();
        int length = jSONArrayLIZJ.length();
        for (int i2 = 0; i2 < length; i2++) {
            JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArrayLIZJ, i2);
            double dOptDouble = jSONObject.optDouble("latitude");
            double d = JSONObjectProtectorUtils.getDouble(jSONObject, "longitude");
            if (MapUtil.isValidLatLng(dOptDouble, d)) {
                arrayList.add(new BdpLatLng(dOptDouble, d));
            }
        }
        if (arrayList.isEmpty()) {
            callback.invoke(1, "path is invalid");
            return;
        }
        BdpMarkerAction bdpMarkerAction = new BdpMarkerAction();
        bdpMarkerAction.id(String.valueOf(i));
        bdpMarkerAction.path(arrayList);
        if (param.hasKey("autoRotate")) {
            bdpMarkerAction.autoRotate(param.getBoolean("autoRotate"));
        }
        bdpMarkerAction.moveWithRotate(true);
        if (param.hasKey("duration")) {
            bdpMarkerAction.duration(param.getInt("duration"));
        }
        LynxMap lynxMap = this.lynxMap;
        if (lynxMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxMap");
            lynxMap = null;
        }
        if (!lynxMap.getMapContext().moveMarker(bdpMarkerAction, new BdpMapCallback() { // from class: X.0wvJ
            @Override // com.bytedance.bdp.service.plug.map.listener.BdpMapCallback
            public final void animationEnd() {
            }

            @Override // com.bytedance.bdp.service.plug.map.listener.BdpMapCallback
            public final void onSuccess() {
                callback.invoke(0);
            }

            @Override // com.bytedance.bdp.service.plug.map.listener.BdpMapCallback
            public final void onFail(BdpMapCallback.Fail scene) {
                Intrinsics.checkNotNullParameter(scene, "scene");
                if (C1803520wvL.LIZ[scene.ordinal()] == 1) {
                    callback.invoke(1, "markerId is invalid");
                }
            }
        })) {
            callback.invoke(1, "feature is not supported in app");
        }
    }

    @LynxUIMethod
    public final void screenToMap(ReadableMap param, Callback callback) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!param.hasKey("x")) {
            callback.invoke(1, "x is invalid");
            return;
        }
        if (!param.hasKey("y")) {
            callback.invoke(1, "y is invalid");
            return;
        }
        Point point = new Point(NativeDimenUtil.convertRxToPx(param.getDouble("x")), NativeDimenUtil.convertRxToPx(param.getDouble("y")));
        LynxMap lynxMap = this.lynxMap;
        if (lynxMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxMap");
            lynxMap = null;
        }
        BdpLatLng bdpLatLngScreenToMap = lynxMap.getMapContext().screenToMap(point);
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        javaOnlyMap.put("latitude", Double.valueOf(bdpLatLngScreenToMap.latitude));
        javaOnlyMap.put("longitude", Double.valueOf(bdpLatLngScreenToMap.longitude));
        callback.invoke(0, javaOnlyMap);
    }

    @LynxUIMethod
    public final void setCenterOffset(ReadableMap mapDataItem, Callback callback) throws JSONException {
        Intrinsics.checkNotNullParameter(mapDataItem, "mapDataItem");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!mapDataItem.hasKey("offset")) {
            callback.invoke(1, "offset is invalid");
            return;
        }
        try {
            ReadableArray array = mapDataItem.getArray("offset");
            if (array.size() >= 2) {
                double d = array.getDouble(0);
                double d2 = array.getDouble(1);
                LynxMap lynxMap = this.lynxMap;
                if (lynxMap == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("lynxMap");
                    lynxMap = null;
                }
                if (lynxMap.getMapContext().setCenterOffset(d, d2)) {
                    callback.invoke(0);
                    return;
                } else {
                    callback.invoke(1, "feature is not supported in app");
                    return;
                }
            }
            throw new JSONException("length invalid");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.ann1.com3.map.bdp72", "seceoff1", "org/json/JSONException", ProfileManager.VERSION);
            callback.invoke(1, "offset is invalid");
        }
    }

    @LynxUIMethod
    public final void translateMarker(ReadableMap param, final Callback callback) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!param.hasKey("markerId")) {
            callback.invoke(1, "markerId is invalid");
            return;
        }
        if (!param.hasKey("destination")) {
            callback.invoke(1, "destination is invalid");
            return;
        }
        int i = param.getInt("markerId");
        BdpLatLng bdpLatLng = new BdpLatLng(param.getMap("destination").getDouble("latitude"), param.getMap("destination").getDouble("longitude"));
        BdpMarkerAction bdpMarkerAction = new BdpMarkerAction();
        bdpMarkerAction.id(String.valueOf(i));
        bdpMarkerAction.path(CollectionsKt__CollectionsJVMKt.listOf(bdpLatLng));
        if (param.hasKey("autoRotate")) {
            bdpMarkerAction.autoRotate(param.getBoolean("autoRotate"));
        }
        if (param.hasKey("rotate")) {
            bdpMarkerAction.rotate((float) param.getDouble("rotate"));
        }
        if (param.hasKey("moveWithRotate")) {
            bdpMarkerAction.moveWithRotate(param.getBoolean("moveWithRotate"));
        }
        if (param.hasKey("duration")) {
            bdpMarkerAction.duration(param.getInt("duration"));
        }
        LynxMap lynxMap = this.lynxMap;
        if (lynxMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxMap");
            lynxMap = null;
        }
        if (!lynxMap.getMapContext().translateMarker(bdpMarkerAction, new BdpMapCallback() { // from class: X.0wvK
            @Override // com.bytedance.bdp.service.plug.map.listener.BdpMapCallback
            public final void animationEnd() {
            }

            @Override // com.bytedance.bdp.service.plug.map.listener.BdpMapCallback
            public final void onSuccess() {
                callback.invoke(0);
            }

            @Override // com.bytedance.bdp.service.plug.map.listener.BdpMapCallback
            public final void onFail(BdpMapCallback.Fail scene) {
                Intrinsics.checkNotNullParameter(scene, "scene");
                if (C1803530wvM.LIZ[scene.ordinal()] == 1) {
                    callback.invoke(1, "markerId is invalid");
                }
            }
        })) {
            callback.invoke(1, "feature is not supported in app");
        }
    }

    @LynxUIMethod
    public final void addGroundOverlay(ReadableMap mapDataItem, Callback callback) throws JSONException {
        double dCoerceIn;
        double dCoerceIn2;
        double dCoerceIn3;
        double dCoerceIn4;
        Intrinsics.checkNotNullParameter(mapDataItem, "mapDataItem");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!((BdpMapService) BdpManager.getInst().getService(BdpMapService.class)).use3DMap()) {
            callback.invoke(1, "feature is not supported in app");
            return;
        }
        String string = mapDataItem.getString("id");
        String string2 = mapDataItem.getString("src");
        JSONObject jSONObjectLIZLLL = C1516520pSR.LIZLLL(mapDataItem.getMap("bounds"));
        if (jSONObjectLIZLLL == null) {
            callback.invoke(1, "bounds is invalid");
            return;
        }
        boolean z = mapDataItem.getBoolean("visible", true);
        double dCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(mapDataItem.getDouble("zindex", 1.0d), 0.0d);
        double dCoerceIn5 = RangesKt___RangesKt.coerceIn(mapDataItem.getDouble("opacity", 1.0d), 0.0d, 1.0d);
        JSONObject jSONObjectOptJSONObject = jSONObjectLIZLLL.optJSONObject("southwest");
        JSONObject jSONObjectOptJSONObject2 = jSONObjectLIZLLL.optJSONObject("northeast");
        if (jSONObjectOptJSONObject != null) {
            dCoerceIn = RangesKt___RangesKt.coerceIn(jSONObjectOptJSONObject.optDouble("latitude"), -90.0d, 90.0d);
        } else {
            dCoerceIn = 0.0d;
        }
        if (jSONObjectOptJSONObject != null) {
            dCoerceIn2 = RangesKt___RangesKt.coerceIn(jSONObjectOptJSONObject.optDouble("longitude"), -180.0d, 180.0d);
        } else {
            dCoerceIn2 = 0.0d;
        }
        BdpLatLng bdpLatLng = new BdpLatLng(dCoerceIn, dCoerceIn2);
        if (jSONObjectOptJSONObject2 != null) {
            dCoerceIn3 = RangesKt___RangesKt.coerceIn(jSONObjectOptJSONObject2.optDouble("latitude"), -90.0d, 90.0d);
            dCoerceIn4 = RangesKt___RangesKt.coerceIn(jSONObjectOptJSONObject2.optDouble("longitude"), -180.0d, 180.0d);
        } else {
            dCoerceIn3 = 0.0d;
            dCoerceIn4 = 0.0d;
        }
        BdpLatLng bdpLatLng2 = new BdpLatLng(dCoerceIn3, dCoerceIn4);
        if (bdpLatLng.latitude <= bdpLatLng2.latitude && bdpLatLng.longitude <= bdpLatLng2.longitude) {
            BdpPool.postLogicQuickly(new ALambdaS0S2410020_35(this, string2, callback, string, bdpLatLng, bdpLatLng2, z, dCoerceAtLeast, dCoerceIn5, 0));
        } else {
            callback.invoke(1, "bounds is invalid");
        }
    }

    @LynxUIMethod
    public final void moveToLocation(ReadableMap mapDataItem, final Callback callback) {
        Double dValueOf;
        Double dValueOf2;
        Intrinsics.checkNotNullParameter(mapDataItem, "mapDataItem");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LynxMap lynxMap = null;
        if (mapDataItem.hasKey("longitude")) {
            dValueOf = Double.valueOf(mapDataItem.getDouble("longitude"));
        } else {
            dValueOf = null;
        }
        if (mapDataItem.hasKey("latitude")) {
            dValueOf2 = Double.valueOf(mapDataItem.getDouble("latitude"));
        } else {
            dValueOf2 = null;
        }
        LynxMap lynxMap2 = this.lynxMap;
        if (lynxMap2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxMap");
            lynxMap2 = null;
        }
        if (!lynxMap2.getMapContext().isMyLocationShowing()) {
            callback.invoke(1, "map is not show location");
            return;
        }
        MiniAppContext miniAppContext = this.bdpAppContext;
        if (miniAppContext == null) {
            callback.invoke(1, "bdpAppContext is null");
            return;
        }
        if (dValueOf == null && dValueOf2 == null) {
            Intrinsics.checkNotNull(miniAppContext);
            final AuthorizeManager authorizeManager = ((AuthorizationService) miniAppContext.getService(AuthorizationService.class)).getAuthorizeManager();
            List listAsList = Arrays.asList(MiniAppPermissions.LOCATION);
            Intrinsics.checkNotNullExpressionValue(listAsList, "asList<BdpPermission>(MiniAppPermissions.LOCATION)");
            AppPermissionRequest.RequestExtra.Builder builder = new AppPermissionRequest.RequestExtra.Builder();
            builder.setNeedAuthPrivacyScopes(CollectionsKt__CollectionsJVMKt.listOf(5));
            authorizeManager.requestBdpAppPermission(new AppPermissionRequest(listAsList, builder.build()), new AppAuthorizeCallback() { // from class: X.0JWq
                @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
                public final void onDenied(AppPermissionResult result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    if (!authorizeManager.isGranted(MiniAppPermissions.LOCATION)) {
                        callback.invoke(1, "auth deny");
                    } else {
                        callback.invoke(1, "system auth deny");
                    }
                }

                @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
                public final void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    if (DebugUtil.DEBUGLOG) {
                        BdpLogger.d("AppAuthorizeCallback", result.getFailureDescription());
                    }
                    callback.invoke(1, result.getFailureDescription());
                }

                @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
                public final void onGranted(AppPermissionResult result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    MiniAppContext miniAppContext2 = this.LIZ.bdpAppContext;
                    Intrinsics.checkNotNull(miniAppContext2);
                    LocationService locationService = (LocationService) miniAppContext2.getService(LocationService.class);
                    final BdpLynxMap bdpLynxMap = this.LIZ;
                    final Callback callback2 = callback;
                    locationService.getLocation("gcj02", true, new ExtendDataFetchListener<LocationEntity, LocationEntity.FailType>() { // from class: X.0JWp
                        @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
                        public final void onCommonError(ExtendDataFetchResult<LocationEntity, LocationEntity.FailType> operateResult) {
                            Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                            callback2.invoke(1, CallbackDataHelper.buildCommonErrorResult("moveToLocation", operateResult).toString());
                        }

                        @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
                        public final void onSuccess(LocationEntity locationEntity) {
                            LocationEntity data = locationEntity;
                            Intrinsics.checkNotNullParameter(data, "data");
                            LynxMap lynxMap3 = bdpLynxMap.lynxMap;
                            if (lynxMap3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("lynxMap");
                                lynxMap3 = null;
                            }
                            lynxMap3.getMapContext().moveCameraToLatLng(new BdpLatLng(data.latitude, data.longitude));
                            callback2.invoke(0);
                        }

                        @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
                        public final void onBusinessError(Enum failType, ExtendDataFetchResult operateResult) {
                            Intrinsics.checkNotNullParameter(failType, "failType");
                            Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                            callback2.invoke(1, "obtain location fail");
                        }
                    });
                }
            }, "bpea-miniapp_MoveToLocationHandler_permission");
            return;
        }
        BdpLatLng bdpLatLng = new BdpLatLng();
        if (dValueOf2 == null) {
            bdpLatLng.latitude = 0.0d;
        } else {
            if (!MapUtil.isValidLat(dValueOf2.doubleValue())) {
                callback.invoke(1, "latitude is invalid");
                return;
            }
            bdpLatLng.latitude = dValueOf2.doubleValue();
        }
        if (dValueOf == null) {
            bdpLatLng.longitude = 0.0d;
        } else {
            if (!MapUtil.isValidLat(dValueOf.doubleValue())) {
                callback.invoke(1, "longitude is invalid");
                return;
            }
            bdpLatLng.longitude = dValueOf.doubleValue();
        }
        LynxMap lynxMap3 = this.lynxMap;
        if (lynxMap3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxMap");
        } else {
            lynxMap = lynxMap3;
        }
        lynxMap.getMapContext().moveCameraToLatLng(bdpLatLng);
        callback.invoke(0);
    }

    @LynxUIMethod
    public final void updateGroundOverlay(ReadableMap mapDataItem, Callback callback) throws JSONException {
        double dCoerceIn;
        double dCoerceIn2;
        double dCoerceIn3;
        double dCoerceIn4;
        Intrinsics.checkNotNullParameter(mapDataItem, "mapDataItem");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!((BdpMapService) BdpManager.getInst().getService(BdpMapService.class)).use3DMap()) {
            callback.invoke(1, "feature is not supported in app");
            return;
        }
        String string = mapDataItem.getString("id");
        String string2 = mapDataItem.getString("src");
        JSONObject jSONObjectLIZLLL = C1516520pSR.LIZLLL(mapDataItem.getMap("bounds"));
        if (jSONObjectLIZLLL == null) {
            callback.invoke(1, "bounds is invalid");
            return;
        }
        boolean z = mapDataItem.getBoolean("visible", true);
        double dCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(mapDataItem.getDouble("zindex", 1.0d), 0.0d);
        double dCoerceIn5 = RangesKt___RangesKt.coerceIn(mapDataItem.getDouble("opacity", 1.0d), 0.0d, 1.0d);
        JSONObject jSONObjectOptJSONObject = jSONObjectLIZLLL.optJSONObject("southwest");
        JSONObject jSONObjectOptJSONObject2 = jSONObjectLIZLLL.optJSONObject("northeast");
        if (jSONObjectOptJSONObject != null) {
            dCoerceIn = RangesKt___RangesKt.coerceIn(jSONObjectOptJSONObject.optDouble("latitude"), -90.0d, 90.0d);
        } else {
            dCoerceIn = 0.0d;
        }
        if (jSONObjectOptJSONObject != null) {
            dCoerceIn2 = RangesKt___RangesKt.coerceIn(jSONObjectOptJSONObject.optDouble("longitude"), -180.0d, 180.0d);
        } else {
            dCoerceIn2 = 0.0d;
        }
        BdpLatLng bdpLatLng = new BdpLatLng(dCoerceIn, dCoerceIn2);
        if (jSONObjectOptJSONObject2 != null) {
            dCoerceIn3 = RangesKt___RangesKt.coerceIn(jSONObjectOptJSONObject2.optDouble("latitude"), -90.0d, 90.0d);
            dCoerceIn4 = RangesKt___RangesKt.coerceIn(jSONObjectOptJSONObject2.optDouble("longitude"), -180.0d, 180.0d);
        } else {
            dCoerceIn3 = 0.0d;
            dCoerceIn4 = 0.0d;
        }
        BdpLatLng bdpLatLng2 = new BdpLatLng(dCoerceIn3, dCoerceIn4);
        if (bdpLatLng.latitude <= bdpLatLng2.latitude && bdpLatLng.longitude <= bdpLatLng2.longitude) {
            BdpPool.postLogicQuickly(new ALambdaS0S2410020_35(this, string2, callback, string, bdpLatLng, bdpLatLng2, z, dCoerceAtLeast, dCoerceIn5, 1));
        } else {
            callback.invoke(1, "bounds is invalid");
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final void publishEvent(int i, String str, String str2) {
        switch (str.hashCode()) {
            case -1645037488:
                if (str.equals("onMapCallOutTap") && this.enableCalloutTapEvent) {
                    sendCustomEvent("callouttap", str2);
                    break;
                }
                break;
            case -1072450818:
                if (str.equals("onMapUpdated") && this.enableUpdatedEvent) {
                    sendCustomEvent("updated", str2);
                    break;
                }
                break;
            case 219649573:
                if (str.equals("onMapAnchorPointTap") && this.enableAnchorPointTapEvent) {
                    sendCustomEvent("anchorpointtap", str2);
                    break;
                }
                break;
            case 1182260876:
                if (str.equals("onMapMarkerTap") && this.enableMarkerTapEvent) {
                    sendCustomEvent("markertap", str2);
                    break;
                }
                break;
            case 1317022566:
                if (str.equals("onMapTap") && this.enableTapEvent) {
                    sendCustomEvent("maptap", str2);
                    break;
                }
                break;
            case 1748713313:
                if (str.equals("onMapRegionChange") && this.enableRegionChangeEvent) {
                    sendCustomEvent("regionchange", str2);
                    break;
                }
                break;
            case 2126866988:
                if (str.equals("onMapLabelTap") && this.enableLabelTapEvent) {
                    sendCustomEvent("labeltap", str2);
                    break;
                }
                break;
        }
    }
}
