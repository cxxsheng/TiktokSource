package com.bytedance.lynx.map.ng;

import X.C1774860wB7;
import X.C1A1P;
import X.C1AQ4;
import X.C1I7V;
import X.C1I7W;
import X.C1I7X;
import X.C1IRD;
import X.C1IRR;
import X.C20311014Sr;
import X.C2331751G9a;
import X.C2331801G9f;
import X.C2370391Hju;
import X.C556301zS;
import X.InterfaceC20311114Ss;
import X.InterfaceC2220211BoG;
import X.InterfaceC2294751ElC;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.map.ng.LynxMapView;
import com.bytedance.map.api.IMapService;
import com.bytedance.map.api.MapInitConfig;
import com.bytedance.map.api.animation.AnimationStyle;
import com.bytedance.map.api.exception.BDMapException;
import com.bytedance.map.api.listener.MapActionListener;
import com.bytedance.map.api.listener.MarkerActionListener;
import com.bytedance.map.api.model.BDCircleOptions;
import com.bytedance.map.api.model.BDLatLng;
import com.bytedance.map.api.model.BDMarkerOptions;
import com.bytedance.map.api.model.BDPolygonOptions;
import com.bytedance.map.api.model.BDPolylineOptions;
import com.bytedance.map.api.model.ICircle;
import com.bytedance.map.api.model.IMarker;
import com.bytedance.map.api.model.IPolygon;
import com.bytedance.map.api.model.IPolyline;
import com.bytedance.map.api.view.StrokeTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.view.UISimpleView;
import com.lynx.tasm.event.EventsListener;
import com.lynx.tasm.event.LynxCustomEvent;
import com.lynx.tasm.event.LynxDetailEvent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;

/* loaded from: classes49.dex */
public class LynxMapView extends UISimpleView<LinearLayout> implements MapActionListener, MarkerActionListener, C1I7X, InterfaceC2294751ElC {
    public Map<String, ICircle> mCircleMap;
    public Map<String, C1IRD> mCollisionMarkerMap;
    public float mCollisionPercent;
    public List<C1IRD> mCollisionTextModels;
    public boolean mEnableCollision;
    public boolean mEnableMapLoadEvent;
    public boolean mEnableMarkerSelectEvent;
    public boolean mEnableMarkerUnselectEvent;
    public boolean mEnableMoveByUserEvent;
    public boolean mEnableOnEdit;
    public boolean mEnableOnEditEnd;
    public boolean mEnableOnEditStart;
    public boolean mEnableRegionChangeEvent;
    public boolean mEnableSingleTapAtMap;
    public boolean mEnableViewDrawEvent;
    public boolean mEnableZoomByUserEvent;
    public boolean mEnableZoomChangeEvent;
    public boolean mFirstRender;
    public boolean mIsBindSelectAnnotation;
    public boolean mIsBindViewDraw;
    public boolean mIsBindZoomChange;
    public boolean mIsCameraLoad;
    public boolean mIsChangeByZoom;
    public boolean mIsTouchByUser;
    public String mLastClickedMarkerId;
    public double mLastLatitude;
    public double mLastLongitude;
    public float mLastZoom;
    public Map<String, BDLatLng> mLatLngMap;
    public C1IRR mLifecycleNotification;
    public C1I7W mMapClient;
    public Map<String, IMarker> mMarkerMap;
    public int mModuleStatus;
    public boolean mNeedUserLocationHeading;
    public Map<String, IPolygon> mPolygonMap;
    public Map<String, IPolyline> mPolylineMap;
    public C1774860wB7 mSensorHelper;
    public Map<String, IMarker> mTextMarkerMap;
    public IMarker mUserLocationMarker;

    private int argb2rgba(int i) {
        return (i >>> 24) | (i << 8);
    }

    private int rgba2argb(int i) {
        return (i << 24) | (i >>> 8);
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup
    public void insertView(LynxUI lynxUI) {
    }

    public void doEnterBackgroundTask() {
        removeSensorListener();
    }

    private void addSensorListener() {
        C1774860wB7 c1774860wB7 = this.mSensorHelper;
        if (c1774860wB7 != null) {
            c1774860wB7.LIZ();
        }
    }

    public void doOuterBackgroundTask() {
        if (this.mNeedUserLocationHeading) {
            addSensorListener();
        }
    }

    private void removeSensorListener() {
        C1774860wB7 c1774860wB7 = this.mSensorHelper;
        if (c1774860wB7 != null) {
            c1774860wB7.a.unregisterListener(c1774860wB7, c1774860wB7.b);
        }
    }

    private synchronized void buildTextModels() {
        ArrayList arrayList = new ArrayList(this.mCollisionMarkerMap.values());
        this.mCollisionTextModels = arrayList;
        Collections.sort(arrayList, new Comparator() { // from class: X.1IRO
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return LynxMapView.lambda$buildTextModels$3((C1IRD) obj, (C1IRD) obj2);
            }
        });
    }

    private void destroySensorHelper() {
        C1774860wB7 c1774860wB7 = this.mSensorHelper;
        if (c1774860wB7 != null) {
            c1774860wB7.a.unregisterListener(c1774860wB7, c1774860wB7.b);
            this.mSensorHelper.f = null;
            this.mSensorHelper = null;
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onNodeReady() {
        super.onNodeReady();
        if (this.mFirstRender) {
            if (this.mMapClient.a != null) {
                updateModuleStatus();
            }
            sendModuleLoadEvent();
        }
        this.mFirstRender = false;
    }

    private void cameraChangeViewDraw() {
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        for (Map.Entry<String, BDLatLng> entry : this.mLatLngMap.entrySet()) {
            addChangeResult(javaOnlyArray, entry.getKey(), entry.getValue());
        }
        if (this.mIsBindViewDraw && javaOnlyArray.size() > 0) {
            onViewDraw(javaOnlyArray);
        }
    }

    private void clearAllMarkersAndMaps() {
        clearMarkerMap(this.mMarkerMap);
        clearMarkerMap(this.mTextMarkerMap);
        Map<String, C1IRD> map = this.mCollisionMarkerMap;
        if (map != null && !map.isEmpty()) {
            this.mCollisionMarkerMap.clear();
        }
        List<C1IRD> list = this.mCollisionTextModels;
        if (list != null && !list.isEmpty()) {
            this.mCollisionTextModels.clear();
        }
        Map<String, BDLatLng> map2 = this.mLatLngMap;
        if (map2 != null && !map2.isEmpty()) {
            this.mLatLngMap.clear();
        }
    }

    private void clearAllPolylines() {
        Map<String, IPolyline> map = this.mPolylineMap;
        if (map != null && map.size() > 0) {
            for (IPolyline iPolyline : this.mPolylineMap.values()) {
                if (iPolyline != null) {
                    iPolyline.remove();
                }
            }
            this.mPolylineMap.clear();
        }
    }

    private void onLynxMapLoad() {
        if (this.mEnableMapLoadEvent && getLynxContext() != null) {
            getLynxContext().getEventEmitter().sendCustomEvent(new LynxDetailEvent(getSign(), "mapload"));
        }
    }

    private void onMoveByUser() {
        if (this.mEnableMoveByUserEvent && getLynxContext() != null) {
            getLynxContext().getEventEmitter().sendCustomEvent(new LynxDetailEvent(getSign(), "didmovebyuser"));
        }
    }

    private void onRegionChange() {
        if (this.mEnableRegionChangeEvent && getLynxContext() != null) {
            getLynxContext().getEventEmitter().sendCustomEvent(new LynxDetailEvent(getSign(), "regiondidchange"));
        }
    }

    private void onZoomByUser() {
        if (this.mEnableZoomByUserEvent && getLynxContext() != null) {
            getLynxContext().getEventEmitter().sendCustomEvent(new LynxDetailEvent(getSign(), "didzoombyuser"));
        }
    }

    private void sendModuleLoadEvent() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendModuleLoadEvent:");
        sb.append(this.mModuleStatus);
        LLog.i("LynxMapView", StringBuilderCache.release(sb));
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        javaOnlyArray.pushInt(this.mModuleStatus);
        this.mContext.sendGlobalEvent("moduleload", javaOnlyArray);
    }

    private void updateModuleStatus() {
        C1I7W c1i7w = this.mMapClient;
        if (c1i7w == null) {
            return;
        }
        if (c1i7w.LIZJ() == 0) {
            this.mModuleStatus = 1;
            return;
        }
        if (this.mMapClient.LIZJ() == 1) {
            this.mModuleStatus = 2;
        } else if (this.mMapClient.LIZJ() == 2) {
            this.mModuleStatus = 3;
        } else {
            if (this.mMapClient.LIZJ() != 3) {
                return;
            }
            this.mModuleStatus = 4;
        }
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void destroy() throws JSONException {
        super.destroy();
        C1I7W c1i7w = this.mMapClient;
        if (c1i7w != null) {
            c1i7w.LJ();
        }
        destroySensorHelper();
        C1IRR c1irr = this.mLifecycleNotification;
        boolean z = C20311014Sr.a;
        synchronized (C20311014Sr.class) {
            if (c1irr == null) {
                return;
            }
            ((ArrayList) C20311014Sr.d).remove(c1irr);
        }
    }

    @Override // com.bytedance.map.api.listener.MapActionListener
    public void onMapLoad() {
        LLog.i("LynxMapView", "onMapLoaded");
        if (!this.mIsCameraLoad) {
            this.mIsCameraLoad = true;
        }
        onLynxMapLoad();
        cameraChangeViewDraw();
        if (this.mIsBindZoomChange) {
            onZoomChange(this.mMapClient.LIZLLL());
        }
        this.mLastZoom = this.mMapClient.LIZLLL();
        BDLatLng bDLatLngLIZIZ = this.mMapClient.LIZIZ();
        if (bDLatLngLIZIZ != null) {
            this.mLastLatitude = bDLatLngLIZIZ.getLatitude();
            this.mLastLongitude = bDLatLngLIZIZ.getLongitude();
        }
    }

    private synchronized void detectCollision() {
        Point pointConvertLatLngToPoint;
        SystemClock.elapsedRealtime();
        Point point = new Point();
        C2370391Hju c2370391Hju = new C2370391Hju();
        ArrayList arrayList = new ArrayList();
        for (C1IRD c1ird : this.mCollisionTextModels) {
            BDLatLng bDLatLng = c1ird.LJ;
            if (bDLatLng != null) {
                pointConvertLatLngToPoint = convertLatLngToPoint(bDLatLng.getLatitude(), bDLatLng.getLongitude());
            } else {
                pointConvertLatLngToPoint = null;
            }
            if (pointConvertLatLngToPoint != null) {
                int i = c1ird.LJI;
                if (i == 0) {
                    point.set(pointConvertLatLngToPoint.x, pointConvertLatLngToPoint.y + (c1ird.LIZJ / 2) + c1ird.LIZLLL);
                } else if (i == 1) {
                    point.set(pointConvertLatLngToPoint.x, pointConvertLatLngToPoint.y);
                }
            }
            int i2 = c1ird.LIZIZ;
            int i3 = c1ird.LIZJ;
            String str = c1ird.LJII;
            int i4 = point.x;
            int i5 = i2 / 2;
            c2370391Hju.LIZ = i4 - i5;
            int i6 = point.y;
            int i7 = i3 / 2;
            c2370391Hju.LIZIZ = i6 - i7;
            c2370391Hju.LIZJ = i4 + i5;
            c2370391Hju.LIZLLL = i6 + i7;
            c2370391Hju.LJ = str;
            Iterator it = arrayList.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((C2370391Hju) it.next()).LIZ(c2370391Hju, this.mCollisionPercent)) {
                        IMarker iMarker = c1ird.LIZ;
                        if (iMarker != null) {
                            iMarker.setVisible(false);
                        }
                    }
                } else {
                    IMarker iMarker2 = c1ird.LIZ;
                    if (iMarker2 != null) {
                        iMarker2.setVisible(true);
                    }
                    C2370391Hju c2370391Hju2 = new C2370391Hju();
                    c2370391Hju2.LIZLLL = c2370391Hju.LIZLLL;
                    c2370391Hju2.LIZJ = c2370391Hju.LIZJ;
                    c2370391Hju2.LIZIZ = c2370391Hju.LIZIZ;
                    c2370391Hju2.LIZ = c2370391Hju.LIZ;
                    c2370391Hju2.LJ = c2370391Hju.LJ;
                    arrayList.add(c2370391Hju2);
                }
            }
        }
    }

    @LynxProp(name = "collision_percent")
    public void collisionPercent(double d) {
        this.mCollisionPercent = (float) d;
    }

    @LynxProp(name = "enable_collision")
    public void enableCollision(boolean z) {
        this.mEnableCollision = z;
    }

    @Override // com.bytedance.map.api.listener.MapActionListener
    public void onMapMove(BDLatLng bDLatLng) {
        cameraChangeViewDraw();
    }

    @LynxProp(name = "centerAndZoom")
    public void setCenterAndZoom(ReadableMap readableMap) {
        setCenterAndZoom(readableMap, null);
    }

    private BDLatLng convertPointToLatLng(Point point) {
        IMapService iMapService;
        C1I7W c1i7w = this.mMapClient;
        if (c1i7w == null || (iMapService = c1i7w.a) == null) {
            return null;
        }
        return iMapService.transPointToLatLng(point);
    }

    @LynxProp(name = "enable_all_gestures")
    public void enableInitAllGestures(boolean z) {
        IMapService iMapService;
        C1I7W c1i7w = this.mMapClient;
        if (c1i7w != null && (iMapService = c1i7w.a) != null) {
            iMapService.setAllGesturesEnabled(z);
        }
    }

    @LynxProp(name = "enable_rotate_gestures")
    public void enableInitRotateGestures(boolean z) {
        IMapService iMapService;
        C1I7W c1i7w = this.mMapClient;
        if (c1i7w != null && (iMapService = c1i7w.a) != null) {
            iMapService.setRotateGesturesEnabled(z);
        }
    }

    @LynxProp(name = "enable_scroll_gestures")
    public void enableInitScrollGestures(boolean z) {
        IMapService iMapService;
        C1I7W c1i7w = this.mMapClient;
        if (c1i7w != null && (iMapService = c1i7w.a) != null) {
            iMapService.setScrollGesturesEnabled(z);
        }
    }

    @LynxProp(name = "enable_tilt_gestures")
    public void enableInitTiltGestures(boolean z) {
        IMapService iMapService;
        C1I7W c1i7w = this.mMapClient;
        if (c1i7w != null && (iMapService = c1i7w.a) != null) {
            iMapService.setTiltGesturesEnabled(z);
        }
    }

    @LynxProp(name = "enable_zoom_gestures")
    public void enableInitZoomGestures(boolean z) {
        IMapService iMapService;
        C1I7W c1i7w = this.mMapClient;
        if (c1i7w != null && (iMapService = c1i7w.a) != null) {
            iMapService.setZoomGesturesEnabled(z);
        }
    }

    @Override // com.bytedance.map.api.listener.MapActionListener
    public void onMapTouch(MotionEvent motionEvent) {
        if (motionEvent != null && motionEvent.getAction() == 1) {
            this.mIsTouchByUser = true;
        }
    }

    @LynxProp(name = "enable_handle_gesture")
    public void setHandleGesture(boolean z) {
        IMapService iMapService;
        C1I7W c1i7w = this.mMapClient;
        if (c1i7w != null && (iMapService = c1i7w.a) != null) {
            iMapService.setHandleGesture(z);
        }
    }

    @LynxProp(name = "zoom")
    public void setInitZoom(float f) {
        IMapService iMapService;
        C1I7W c1i7w = this.mMapClient;
        if (c1i7w != null && (iMapService = c1i7w.a) != null) {
            iMapService.setZoom(f, false);
        }
    }

    @LynxProp(name = "max-zoom-level")
    public void setMaxZoomLevel(float f) {
        IMapService iMapService;
        C1I7W c1i7w = this.mMapClient;
        if (c1i7w != null && (iMapService = c1i7w.a) != null) {
            iMapService.setMaxZoomLevel(f);
        }
    }

    @LynxProp(name = "min-zoom-level")
    public void setMinZoomLevel(float f) {
        IMapService iMapService;
        C1I7W c1i7w = this.mMapClient;
        if (c1i7w != null && (iMapService = c1i7w.a) != null) {
            iMapService.setMinZoomLevel(f);
        }
    }

    @LynxProp(name = "need_user_location_heading")
    public void setNeedUserLocationHeading(boolean z) {
        this.mNeedUserLocationHeading = z;
        if (z) {
            addSensorListener();
        } else {
            removeSensorListener();
        }
    }

    private void deleteCircle(String str) {
        ICircle iCircle = this.mCircleMap.get(str);
        if (iCircle != null) {
            iCircle.remove();
        }
        this.mCircleMap.remove(str);
    }

    private void deleteLine(String str) {
        IPolyline iPolyline = this.mPolylineMap.get(str);
        if (iPolyline != null) {
            iPolyline.remove();
        }
        this.mPolylineMap.remove(str);
    }

    private void deleteMarker(String str) {
        clearMarkerById(this.mMarkerMap, str);
        clearMarkerById(this.mTextMarkerMap, str);
        this.mCollisionMarkerMap.remove(str);
        this.mLatLngMap.remove(str);
    }

    private void deletePolygon(String str) {
        IPolygon iPolygon = this.mPolygonMap.get(str);
        if (iPolygon != null) {
            iPolygon.remove();
        }
        C1I7V c1i7v = this.mMapClient.b;
        if (c1i7v != null) {
            c1i7v.LJIIIIZZ(iPolygon);
        }
        this.mPolygonMap.remove(str);
    }

    private int dp2px(float f) {
        return (int) ((f * this.mContext.getResources().getDisplayMetrics().density) + 0.5f);
    }

    private int px2dp(float f) {
        return (int) ((f / this.mContext.getResources().getDisplayMetrics().density) + 0.5f);
    }

    @LynxProp(name = "is_bind_selectannotation")
    public void isBindSelectAnnotation(String str) {
        if (TextUtils.isEmpty(str)) {
            this.mIsBindSelectAnnotation = true;
            return;
        }
        if (str.equals("true")) {
            this.mIsBindSelectAnnotation = true;
        }
        if (str.equals("false")) {
            this.mIsBindSelectAnnotation = false;
        }
    }

    @Override // X.C1I7X
    public void onEdit(IPolygon iPolygon) {
        if (iPolygon == null) {
            return;
        }
        onLynxEdit(iPolygon.getId(), getPointsData(iPolygon.getPoints()));
    }

    @Override // X.C1I7X
    public void onEditEnd(IPolygon iPolygon) {
        if (iPolygon == null) {
            return;
        }
        onLynxEditEnd(iPolygon.getId(), getPointsData(iPolygon.getPoints()));
    }

    @Override // X.C1I7X
    public void onEditStart(IPolygon iPolygon) {
        if (iPolygon == null) {
            return;
        }
        onLynxEditStart(iPolygon.getId(), getPointsData(iPolygon.getPoints()));
    }

    @Override // com.bytedance.map.api.listener.MapActionListener
    public void onMapClick(BDLatLng bDLatLng) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onMapClick: ");
        sb.append(bDLatLng);
        LLog.i("LynxMapView", StringBuilderCache.release(sb));
        onLynxMapClickByUser(bDLatLng);
    }

    @LynxProp(name = "is_bind_viewdraw")
    public void setBindViewDraw(String str) {
        if (str == null) {
            this.mIsBindViewDraw = true;
            return;
        }
        if (str.equals("true")) {
            this.mIsBindViewDraw = true;
        }
        if (str.equals("false")) {
            this.mIsBindViewDraw = false;
        }
    }

    @LynxProp(name = "is_bind_zoomchange")
    public void setBindZoomChange(String str) {
        if (str == null) {
            this.mIsBindZoomChange = true;
            return;
        }
        if (str.equals("true")) {
            this.mIsBindZoomChange = true;
        }
        if (str.equals("false")) {
            this.mIsBindZoomChange = false;
        }
    }

    @LynxProp(name = "mapstyle")
    public void setMapStyle(String str) {
        IMapService iMapService;
        if (this.mMapClient != null && !TextUtils.isEmpty(str) && (iMapService = this.mMapClient.a) != null) {
            iMapService.setCustomMapStyle(true, str);
        }
    }

    private void clearMarkerMap(Map<String, IMarker> map) {
        if (map != null && !map.isEmpty()) {
            Iterator<Map.Entry<String, IMarker>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                IMarker value = it.next().getValue();
                if (value != null) {
                    value.destroy();
                }
            }
            map.clear();
        }
    }

    private List<BDLatLng> getLatLngList(ReadableArray readableArray) {
        if (readableArray != null && readableArray.size() != 0) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < readableArray.size(); i++) {
                ReadableArray array = readableArray.getArray(i);
                if (array != null) {
                    arrayList.add(new BDLatLng(array.getDouble(1), array.getDouble(0)));
                }
            }
            return arrayList;
        }
        return new ArrayList();
    }

    private JavaOnlyArray getPointsData(List<BDLatLng> list) {
        if (list != null && list.size() != 0) {
            JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
            for (BDLatLng bDLatLng : list) {
                JavaOnlyArray javaOnlyArray2 = new JavaOnlyArray();
                javaOnlyArray2.pushDouble(bDLatLng.getLongitude());
                javaOnlyArray2.pushDouble(bDLatLng.getLatitude());
                javaOnlyArray.pushArray(javaOnlyArray2);
            }
            return javaOnlyArray;
        }
        return null;
    }

    private void onMarkerSelect(String str) {
        if (this.mEnableMarkerSelectEvent && getLynxContext() != null) {
            LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(getSign(), "didselectannotation");
            lynxDetailEvent.addDetail("id", str);
            getLynxContext().getEventEmitter().sendCustomEvent(lynxDetailEvent);
        }
    }

    private void onMarkerUnselect(String str) {
        if (this.mEnableMarkerUnselectEvent && getLynxContext() != null) {
            LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(getSign(), "diddeselectannotation");
            lynxDetailEvent.addDetail("id", str);
            getLynxContext().getEventEmitter().sendCustomEvent(lynxDetailEvent);
        }
    }

    private void onViewDraw(JavaOnlyArray javaOnlyArray) {
        if (this.mEnableViewDrawEvent && getLynxContext() != null) {
            LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(getSign(), "viewdraw");
            lynxDetailEvent.addDetail("changes", javaOnlyArray);
            getLynxContext().getEventEmitter().sendCustomEvent(lynxDetailEvent);
        }
    }

    private void onZoomChange(float f) {
        if (this.mEnableZoomChangeEvent && getLynxContext() != null) {
            LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(getSign(), "zoomchange");
            lynxDetailEvent.addDetail("zoom", Float.valueOf(f));
            getLynxContext().getEventEmitter().sendCustomEvent(lynxDetailEvent);
        }
    }

    @LynxUIMethod
    public void getZoom(Callback callback) {
        C1I7W c1i7w = this.mMapClient;
        if (c1i7w == null) {
            if (callback != null) {
                callback.invoke(7, "map is not loaded!");
            }
        } else {
            if (callback == null) {
                return;
            }
            callback.invoke(0, Float.valueOf(c1i7w.LIZLLL()));
        }
    }

    @Override // com.bytedance.map.api.listener.MapActionListener
    public void onMapZoom(float f) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("zoom: ");
        sb.append(f);
        sb.append(this);
        LLog.i("LynxMapView", StringBuilderCache.release(sb));
        if (this.mIsBindZoomChange) {
            onZoomChange(f);
        }
        cameraChangeViewDraw();
    }

    @Override // X.InterfaceC2294751ElC
    public List<AnimationStyle> parseAnimationStyle(ReadableMap readableMap) {
        ArrayList arrayList = new ArrayList();
        ReadableMap map = readableMap.getMap("scale");
        ReadableMap map2 = readableMap.getMap("alpha");
        if (map != null) {
            arrayList.add(getAnimationStyle(0, map));
        }
        if (map2 != null) {
            arrayList.add(getAnimationStyle(1, map2));
        }
        return arrayList;
    }

    @LynxProp(name = "center")
    public void setInitCenter(ReadableArray readableArray) {
        if (this.mMapClient != null && readableArray != null && readableArray.size() >= 2) {
            C1I7W c1i7w = this.mMapClient;
            BDLatLng bDLatLng = new BDLatLng(readableArray.getDouble(1), readableArray.getDouble(0));
            IMapService iMapService = c1i7w.a;
            if (iMapService != null) {
                iMapService.setCenter(bDLatLng, false);
            }
        }
    }

    @LynxProp(name = "user_location_annotation")
    public void setUserLocationAnnotation(final ReadableMap readableMap) {
        if (this.mMapClient != null && readableMap != null && readableMap.size() != 0 && readableMap.getArray("points") != null && readableMap.getArray("points").getArray(0) != null) {
            C556301zS.LIZ().LIZ.execute(new Runnable() { // from class: X.1IRP
                @Override // java.lang.Runnable
                public final void run() throws InterruptedException {
                    this.a.lambda$setUserLocationAnnotation$1(readableMap);
                }
            });
        }
    }

    @LynxProp(name = "annotation")
    public void showAnnotation(final ReadableArray readableArray) {
        if (this.mMapClient != null && readableArray != null && readableArray.size() != 0) {
            LLog.i("LynxMapView", "showAnnotation");
            C556301zS.LIZ().LIZ.execute(new Runnable() { // from class: X.1IRN
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$showAnnotation$0(readableArray);
                }
            });
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.1IRR, java.lang.Object] */
    public LynxMapView(LynxContext lynxContext) {
        super(lynxContext);
        this.mLatLngMap = new ConcurrentHashMap();
        this.mMarkerMap = new ConcurrentHashMap();
        this.mTextMarkerMap = new ConcurrentHashMap();
        this.mPolylineMap = new ConcurrentHashMap();
        this.mCircleMap = new ConcurrentHashMap();
        this.mPolygonMap = new ConcurrentHashMap();
        this.mCollisionTextModels = new CopyOnWriteArrayList();
        this.mCollisionMarkerMap = new ConcurrentHashMap();
        this.mFirstRender = true;
        this.mSensorHelper = new C1774860wB7(lynxContext);
        ?? r2 = new InterfaceC20311114Ss() { // from class: X.1IRR
            @Override // X.InterfaceC20311114Ss
            public final void onAppBackgroundNotify(boolean z) {
                if (z) {
                    this.LIZ.doEnterBackgroundTask();
                } else {
                    this.LIZ.doOuterBackgroundTask();
                }
            }
        };
        this.mLifecycleNotification = r2;
        boolean z = C20311014Sr.a;
        synchronized (C20311014Sr.class) {
            ((ArrayList) C20311014Sr.d).add(r2);
        }
        C20311014Sr.register();
    }

    private List<C2331801G9f> getImageOptionsList(ReadableArray readableArray) {
        if (readableArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < readableArray.size(); i++) {
            C2331801G9f c2331801G9f = new C2331801G9f();
            ReadableMap map = readableArray.getMap(i);
            c2331801G9f.LIZ = map.getString("url");
            c2331801G9f.LIZIZ = dp2px((float) map.getDouble("width"));
            c2331801G9f.LIZJ = dp2px((float) map.getDouble("height"));
            c2331801G9f.LIZLLL = map.getInt("index");
            arrayList.add(c2331801G9f);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setUserLocationAnnotation$1(ReadableMap readableMap) throws InterruptedException {
        final String string = readableMap.getString("id");
        final BDLatLng bDLatLng = new BDLatLng(readableMap.getArray("points").getArray(0).getDouble(1), readableMap.getArray("points").getArray(0).getDouble(0));
        final float f = (float) readableMap.getDouble("zIndex", 0.0d);
        InterfaceC2220211BoG interfaceC2220211BoG = new InterfaceC2220211BoG() { // from class: X.1IRA
            @Override // X.InterfaceC2220211BoG
            public final void LIZ(BDMapException bDMapException) {
                LLog.i("LynxMapView", "onLoadFail");
            }

            @Override // X.InterfaceC2220211BoG
            public final void onSuccess(Bitmap bitmap) {
                LLog.i("LynxMapView", "onLoadSuccess");
                LynxMapView lynxMapView = this.LIZLLL;
                lynxMapView.mUserLocationMarker = lynxMapView.mMapClient.LIZ(new BDMarkerOptions(bDLatLng, bitmap, null, 0.0f, 1.0f, 0.5f, 0.5f, f, true, string));
                LynxMapView lynxMapView2 = this.LIZLLL;
                lynxMapView2.mMarkerMap.put(string, lynxMapView2.mUserLocationMarker);
                LynxMapView lynxMapView3 = this.LIZLLL;
                C1774860wB7 c1774860wB7 = lynxMapView3.mSensorHelper;
                if (c1774860wB7 != null) {
                    c1774860wB7.f = lynxMapView3.mUserLocationMarker;
                }
            }
        };
        ReadableMap map = readableMap.getMap("imageGroup");
        if (map != null) {
            C2331751G9a.LIZ(getImageOptionsList(map.getArray("loadParams")), interfaceC2220211BoG);
        } else {
            C2331751G9a.LIZIZ(getImageOptions(readableMap.getString("imageUrl"), readableMap.getMap("imageSize")), interfaceC2220211BoG);
        }
    }

    private void onLynxMapClickByUser(BDLatLng bDLatLng) {
        if (this.mEnableSingleTapAtMap && getLynxContext() != null) {
            LynxCustomEvent lynxDetailEvent = new LynxDetailEvent(getSign(), "didsingletapatmap");
            Point pointConvertLatLngToPoint = convertLatLngToPoint(bDLatLng.getLatitude(), bDLatLng.getLongitude());
            if (pointConvertLatLngToPoint != null) {
                JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
                javaOnlyArray.pushDouble(bDLatLng.getLongitude());
                javaOnlyArray.pushDouble(bDLatLng.getLatitude());
                JavaOnlyArray javaOnlyArray2 = new JavaOnlyArray();
                javaOnlyArray2.pushInt(pointConvertLatLngToPoint.x);
                javaOnlyArray2.pushInt(pointConvertLatLngToPoint.y);
                lynxDetailEvent.addDetail("coordinate", javaOnlyArray);
                lynxDetailEvent.addDetail("point", javaOnlyArray2);
                getLynxContext().getEventEmitter().sendCustomEvent(lynxDetailEvent);
            }
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public LinearLayout createView(Context context) {
        int mapContainerType;
        LLog.i("LynxMapView", "createView");
        LinearLayout linearLayout = new LinearLayout(context);
        if (context instanceof LynxContext) {
            mapContainerType = ((LynxContext) context).getMapContainerType();
        } else {
            mapContainerType = 0;
        }
        C1A1P c1a1p = new C1A1P(context);
        c1a1p.LIZIZ = mapContainerType;
        if (context != null) {
            C1I7W c1i7w = new C1I7W(new MapInitConfig(c1a1p));
            this.mMapClient = c1i7w;
            IMapService iMapService = c1i7w.a;
            if (iMapService != null) {
                iMapService.onStart();
            }
            IMapService iMapService2 = this.mMapClient.a;
            if (iMapService2 != null) {
                iMapService2.attachToParentView(linearLayout);
            }
            IMapService iMapService3 = this.mMapClient.a;
            if (iMapService3 != null) {
                iMapService3.setMyLocationButtonEnabled(false);
            }
            IMapService iMapService4 = this.mMapClient.a;
            if (iMapService4 != null) {
                iMapService4.addMapActionListener(this);
            }
            IMapService iMapService5 = this.mMapClient.a;
            if (iMapService5 != null) {
                iMapService5.addMarkerActionListener(this);
            }
            C1I7V c1i7v = this.mMapClient.b;
            if (c1i7v != null) {
                c1i7v.LIZJ = this;
            }
            return linearLayout;
        }
        throw new IllegalArgumentException("Context is empty!");
    }

    @LynxUIMethod
    public void getCenter(Callback callback) {
        C1I7W c1i7w = this.mMapClient;
        if (c1i7w == null) {
            if (callback != null) {
                callback.invoke(7, "map is not loaded!");
            }
        } else {
            if (callback == null) {
                return;
            }
            BDLatLng bDLatLngLIZIZ = c1i7w.LIZIZ();
            JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
            if (bDLatLngLIZIZ != null) {
                javaOnlyArray.pushDouble(bDLatLngLIZIZ.getLongitude());
                javaOnlyArray.pushDouble(bDLatLngLIZIZ.getLatitude());
            }
            callback.invoke(0, javaOnlyArray);
        }
    }

    @Override // com.bytedance.map.api.listener.MapActionListener
    public void onMapMoveEnd(BDLatLng bDLatLng) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCameraChangeFinish");
        sb.append(this);
        LLog.i("LynxMapView", StringBuilderCache.release(sb));
        cameraChangeViewDraw();
        BDLatLng bDLatLngLIZIZ = this.mMapClient.LIZIZ();
        if (bDLatLngLIZIZ != null && bDLatLngLIZIZ.getLatitude() != this.mLastLatitude && bDLatLngLIZIZ.getLongitude() != this.mLastLongitude) {
            if (!this.mIsChangeByZoom) {
                LLog.i("LynxMapView", "regionChange: move");
                onRegionChange();
            }
            if (this.mIsTouchByUser) {
                LLog.i("LynxMapView", "onTouch: moveByUser");
                onMoveByUser();
                this.mIsTouchByUser = false;
            }
            this.mLastLatitude = bDLatLngLIZIZ.getLatitude();
            this.mLastLongitude = bDLatLngLIZIZ.getLongitude();
        }
        this.mIsChangeByZoom = false;
    }

    @Override // com.bytedance.map.api.listener.MapActionListener
    public void onMapZoomEnd(float f) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCameraChangeFinish");
        sb.append(this);
        LLog.i("LynxMapView", StringBuilderCache.release(sb));
        if (this.mIsBindZoomChange) {
            onZoomChange(f);
        }
        cameraChangeViewDraw();
        if (f != this.mLastZoom) {
            this.mIsChangeByZoom = true;
            LLog.i("LynxMapView", "regionChange: zoom");
            onRegionChange();
            if (this.mIsTouchByUser) {
                LLog.i("LynxMapView", "onTouch: zoomByUser");
                onZoomByUser();
                this.mIsTouchByUser = false;
            }
            this.mLastZoom = f;
        }
        BDLatLng bDLatLngLIZIZ = this.mMapClient.LIZIZ();
        if (bDLatLngLIZIZ != null && bDLatLngLIZIZ.getLatitude() == this.mLastLatitude && bDLatLngLIZIZ.getLongitude() == this.mLastLongitude) {
            this.mIsChangeByZoom = false;
        }
        if (this.mEnableCollision) {
            detectCollision();
        }
    }

    @Override // com.bytedance.map.api.listener.MarkerActionListener
    public void onMarkerClick(IMarker iMarker) throws JSONException {
        IMarker iMarker2;
        LLog.i("LynxMapView", "onMarkerClick");
        if (this.mIsBindSelectAnnotation) {
            String id = iMarker.getId();
            if (iMarker.isSelected()) {
                setMarkerSelect(id, false);
            } else {
                setMarkerSelect(id, true);
                String str = this.mLastClickedMarkerId;
                if (str != null && !str.equals(id)) {
                    setMarkerSelect(this.mLastClickedMarkerId, false);
                }
            }
            this.mLastClickedMarkerId = id;
        }
        Iterator<LynxBaseUI> it = getChildren().iterator();
        while (it.hasNext()) {
            LynxMapMarker lynxMapMarker = (LynxMapMarker) it.next();
            if ((lynxMapMarker instanceof LynxMapMarker) && (iMarker2 = lynxMapMarker.mMarker) != null && iMarker != null && iMarker2.getId() == iMarker.getId() && lynxMapMarker.mMotionEventAtLastTouchUp != null) {
                getLynxContext().getTouchEventDispatcher().fireTap(lynxMapMarker.mMotionEventAtLastTouchUp);
                return;
            }
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setEvents(Map<String, EventsListener> map) {
        super.setEvents(map);
        if (map != null) {
            this.mEnableMapLoadEvent = map.containsKey("mapload");
            this.mEnableViewDrawEvent = map.containsKey("viewdraw");
            this.mEnableZoomChangeEvent = map.containsKey("zoomchange");
            this.mEnableMarkerSelectEvent = map.containsKey("didselectannotation");
            this.mEnableMarkerUnselectEvent = map.containsKey("diddeselectannotation");
            this.mEnableRegionChangeEvent = map.containsKey("regiondidchange");
            this.mEnableMoveByUserEvent = map.containsKey("didmovebyuser");
            this.mEnableZoomByUserEvent = map.containsKey("didzoombyuser");
            this.mEnableSingleTapAtMap = map.containsKey("didsingletapatmap");
            this.mEnableOnEditStart = map.containsKey("oneditstart");
            this.mEnableOnEdit = map.containsKey("onedit");
            this.mEnableOnEditEnd = map.containsKey("oneditend");
        }
    }

    @LynxProp(name = "bound")
    public void setInitBound(ReadableMap readableMap) {
        if (this.mMapClient != null && readableMap != null && readableMap.size() != 0) {
            ReadableArray array = readableMap.getArray("points");
            List<BDLatLng> latLngList = getLatLngList(array);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onViewDraw initBound = ");
            sb.append(array);
            LLog.i("LynxMapView", StringBuilderCache.release(sb));
            ReadableArray array2 = readableMap.getArray("padding");
            if (array2 != null && array2.size() > 3) {
                this.mMapClient.LJFF(latLngList, dp2px((float) array2.getDouble(1)), dp2px((float) array2.getDouble(3)), dp2px((float) array2.getDouble(0)), dp2px((float) array2.getDouble(2)), false);
            } else {
                this.mMapClient.LJFF(latLngList, 100, 100, 100, 100, false);
            }
        }
    }

    @LynxProp(name = "restricted-region")
    public void setRestrictedRegion(ReadableArray readableArray) {
        if (this.mMapClient == null) {
            return;
        }
        if (readableArray != null && readableArray.size() >= 4) {
            BDLatLng bDLatLng = new BDLatLng(readableArray.getDouble(0), readableArray.getDouble(1));
            BDLatLng bDLatLng2 = new BDLatLng(readableArray.getDouble(2), readableArray.getDouble(3));
            IMapService iMapService = this.mMapClient.a;
            if (iMapService != null) {
                iMapService.setLimitRegion(bDLatLng, bDLatLng2);
                return;
            }
            return;
        }
        LynxError lynxError = new LynxError(229800, "An illegal data format is set for the attribute of 'restricted-region' on <x-map-ng>", "Please set NorthEastLat, NorthEastLng, SouthWestLat, and SouthWestLng in sequence.", "error");
        lynxError.setLogBoxOnly(true);
        getLynxContext().handleLynxError(lynxError);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showAnnotation$0(ReadableArray readableArray) {
        synchronized (LynxMapView.class) {
            clearAllMarkersAndMaps();
            JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
            final CountDownLatch countDownLatch = new CountDownLatch(readableArray.size());
            int i = 0;
            int i2 = 0;
            while (i2 < readableArray.size()) {
                final ReadableMap map = readableArray.getMap(i2);
                if (map != null && map.getArray("points") != null && map.getArray("points").getArray(i) != null) {
                    final BDLatLng bDLatLng = new BDLatLng(map.getArray("points").getArray(i).getDouble(1), map.getArray("points").getArray(i).getDouble(i));
                    final float f = (float) (360.0d - map.getDouble("rotateAngle", 0.0d));
                    final float f2 = (float) map.getDouble("alpha", 1.0d);
                    final String string = map.getString("id");
                    InterfaceC2220211BoG interfaceC2220211BoG = new InterfaceC2220211BoG() { // from class: X.1IRF
                        @Override // X.InterfaceC2220211BoG
                        public final void LIZ(BDMapException bDMapException) {
                            LLog.i("LynxMapView", "onLoadFail");
                            countDownLatch.countDown();
                        }

                        @Override // X.InterfaceC2220211BoG
                        public final void onSuccess(Bitmap bitmap) {
                            LLog.i("LynxMapView", "onLoadSuccess");
                            this.LJI.addMarker(string, bDLatLng, bitmap, f, f2, map);
                            countDownLatch.countDown();
                        }
                    };
                    ReadableMap map2 = map.getMap("imageGroup");
                    if (map2 != null) {
                        C2331751G9a.LIZ(getImageOptionsList(map2.getArray("loadParams")), interfaceC2220211BoG);
                    } else {
                        C2331751G9a.LIZIZ(getImageOptions(map.getString("imageUrl"), map.getMap("imageSize")), interfaceC2220211BoG);
                    }
                    if (map.getBoolean("customWigetView", false)) {
                        addChangeResult(javaOnlyArray, string, bDLatLng);
                        this.mLatLngMap.put(string, bDLatLng);
                    }
                } else {
                    countDownLatch.countDown();
                }
                i2++;
                i = 0;
            }
            if (this.mIsCameraLoad && javaOnlyArray.size() > 0) {
                onViewDraw(javaOnlyArray);
            }
            try {
                countDownLatch.await(PageSessionHandleDelay.DEFAULT, TimeUnit.MILLISECONDS);
            } catch (InterruptedException e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.map.ng.lyn36", "lam9ann8", "java/lang/InterruptedException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            if (this.mEnableCollision) {
                buildTextModels();
                detectCollision();
            }
        }
    }

    @LynxProp(name = "line")
    public synchronized void showLine(ReadableArray readableArray) {
        boolean z;
        int iDp2px;
        float f;
        IPolyline iPolylineAddPolyline;
        if (this.mMapClient == null) {
            return;
        }
        if (readableArray != null && readableArray.size() != 0) {
            clearAllPolylines();
            for (int i = 0; i < readableArray.size(); i++) {
                ReadableMap map = readableArray.getMap(i);
                String string = map.getString("id", String.valueOf(i));
                List<BDLatLng> latLngList = getLatLngList(map.getArray("points"));
                ReadableMap map2 = map.getMap(MiPushMessage.KEY_EXTRA);
                int iArgb = Color.argb(255, 255, 0, 0);
                if (map2 != null) {
                    iDp2px = dp2px((float) map2.getDouble("line_width", px2dp(10.0f)));
                    iArgb = rgba2argb((int) map2.getLong("stroke_color", argb2rgba(Color.argb(255, 255, 0, 0))));
                    z = map2.getBoolean("isDottedLine", false);
                    f = (float) map2.getDouble("alpha", 1.0d);
                } else {
                    z = false;
                    iDp2px = 10;
                    f = 1.0f;
                }
                C1I7W c1i7w = this.mMapClient;
                BDPolylineOptions bDPolylineOptions = new BDPolylineOptions(string, latLngList, iDp2px, iArgb, f, z, 0.0f, null);
                IMapService iMapService = c1i7w.a;
                if (iMapService != null) {
                    iPolylineAddPolyline = iMapService.addPolyline(bDPolylineOptions);
                } else {
                    iPolylineAddPolyline = null;
                }
                if (string != null && iPolylineAddPolyline != null) {
                    this.mPolylineMap.put(string, iPolylineAddPolyline);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateAnnotations$2(ReadableMap readableMap) {
        synchronized (LynxMapView.class) {
            final int i = readableMap.getInt("type");
            ReadableArray array = readableMap.getArray("annotations");
            JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
            final CountDownLatch countDownLatch = new CountDownLatch(array.size());
            int i2 = 0;
            int i3 = 0;
            while (i3 < array.size()) {
                final ReadableMap map = array.getMap(i3);
                if (map == null) {
                    countDownLatch.countDown();
                } else {
                    final String string = map.getString("id");
                    if (i == 1) {
                        deleteMarker(string);
                        countDownLatch.countDown();
                    } else if (map.getArray("points") != null && map.getArray("points").getArray(i2) != null) {
                        final BDLatLng bDLatLng = new BDLatLng(map.getArray("points").getArray(i2).getDouble(1), map.getArray("points").getArray(i2).getDouble(i2));
                        final float f = (float) (360.0d - map.getDouble("rotateAngle", 0.0d));
                        final float f2 = (float) map.getDouble("alpha", 1.0d);
                        InterfaceC2220211BoG interfaceC2220211BoG = new InterfaceC2220211BoG() { // from class: X.1IRC
                            @Override // X.InterfaceC2220211BoG
                            public final void LIZ(BDMapException bDMapException) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("onLoadFailure");
                                sb.append(this.LJII);
                                LLog.i("LynxMapView", StringBuilderCache.release(sb));
                                countDownLatch.countDown();
                            }

                            @Override // X.InterfaceC2220211BoG
                            public final void onSuccess(Bitmap bitmap) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("onLoadSuccess");
                                sb.append(this.LJII);
                                LLog.i("LynxMapView", StringBuilderCache.release(sb));
                                int i4 = i;
                                if (i4 == 0) {
                                    this.LJII.addMarker(string, bDLatLng, bitmap, f, f2, map);
                                } else if (i4 == 2) {
                                    this.LJII.updateMarker(string, bDLatLng, bitmap, f, f2, map);
                                }
                                countDownLatch.countDown();
                            }
                        };
                        ReadableMap map2 = map.getMap("imageGroup");
                        if (map2 != null) {
                            C2331751G9a.LIZ(getImageOptionsList(map2.getArray("loadParams")), interfaceC2220211BoG);
                        } else {
                            C2331751G9a.LIZIZ(getImageOptions(map.getString("imageUrl"), map.getMap("imageSize")), interfaceC2220211BoG);
                        }
                        if (map.getBoolean("customWigetView", false)) {
                            addChangeResult(javaOnlyArray, string, bDLatLng);
                            this.mLatLngMap.put(string, bDLatLng);
                        }
                    } else {
                        countDownLatch.countDown();
                    }
                }
                i3++;
                i2 = 0;
            }
            if (this.mIsCameraLoad && this.mIsBindViewDraw && !javaOnlyArray.isEmpty()) {
                onViewDraw(javaOnlyArray);
            }
            try {
                countDownLatch.await(PageSessionHandleDelay.DEFAULT, TimeUnit.MILLISECONDS);
            } catch (InterruptedException e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.map.ng.lyn36", "lam14ann7", "java/lang/InterruptedException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            if (this.mEnableCollision) {
                buildTextModels();
                detectCollision();
            }
        }
    }

    @LynxUIMethod
    public void getBound(Callback callback) {
        IMapService iMapService;
        Map<String, Double> visibleRegion;
        C1I7W c1i7w = this.mMapClient;
        if (c1i7w == null) {
            if (callback != null) {
                callback.invoke(7, "map is not loaded!");
                return;
            }
            return;
        }
        if (callback != null && (iMapService = c1i7w.a) != null && (visibleRegion = iMapService.getVisibleRegion()) != null) {
            JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
            JavaOnlyArray javaOnlyArray2 = new JavaOnlyArray();
            JavaOnlyArray javaOnlyArray3 = new JavaOnlyArray();
            JavaOnlyArray javaOnlyArray4 = new JavaOnlyArray();
            JavaOnlyArray javaOnlyArray5 = new JavaOnlyArray();
            if (visibleRegion.get("far_left_lng") != null) {
                javaOnlyArray2.pushDouble(visibleRegion.get("far_left_lng").doubleValue());
            }
            if (visibleRegion.get("far_left_lat") != null) {
                javaOnlyArray2.pushDouble(visibleRegion.get("far_left_lat").doubleValue());
            }
            if (visibleRegion.get("far_right_lng") != null) {
                javaOnlyArray3.pushDouble(visibleRegion.get("far_right_lng").doubleValue());
            }
            if (visibleRegion.get("far_right_lat") != null) {
                javaOnlyArray3.pushDouble(visibleRegion.get("far_right_lat").doubleValue());
            }
            if (visibleRegion.get("near_left_lng") != null) {
                javaOnlyArray4.pushDouble(visibleRegion.get("near_left_lng").doubleValue());
            }
            if (visibleRegion.get("near_left_lat") != null) {
                javaOnlyArray4.pushDouble(visibleRegion.get("near_left_lat").doubleValue());
            }
            if (visibleRegion.get("near_right_lng") != null) {
                javaOnlyArray5.pushDouble(visibleRegion.get("near_right_lng").doubleValue());
            }
            if (visibleRegion.get("near_right_lat") != null) {
                javaOnlyArray5.pushDouble(visibleRegion.get("near_right_lat").doubleValue());
            }
            javaOnlyArray.pushArray(javaOnlyArray2);
            javaOnlyArray.pushArray(javaOnlyArray3);
            javaOnlyArray.pushArray(javaOnlyArray4);
            javaOnlyArray.pushArray(javaOnlyArray5);
            callback.invoke(0, javaOnlyArray);
        }
    }

    public static int lambda$buildTextModels$3(C1IRD c1ird, C1IRD c1ird2) {
        return c1ird2.LJFF - c1ird.LJFF;
    }

    private void clearMarkerById(Map<String, IMarker> map, String str) {
        IMarker iMarker = map.get(str);
        if (iMarker != null) {
            iMarker.destroy();
        }
        map.remove(str);
    }

    private Point convertLatLngToPoint(double d, double d2) {
        C1I7W c1i7w = this.mMapClient;
        if (c1i7w == null) {
            return null;
        }
        return c1i7w.LJII(new BDLatLng(d, d2));
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup
    public void onInsertChild(LynxBaseUI lynxBaseUI, int i) {
        super.onInsertChild(lynxBaseUI, i);
        if (lynxBaseUI instanceof LynxMapMarker) {
            ((LynxMapMarker) lynxBaseUI).mLynxMapView = this;
        }
    }

    @Override // X.InterfaceC2294751ElC
    public void startMarkerAnimation(IMarker iMarker, List<AnimationStyle> list) {
        IMapService iMapService = this.mMapClient.a;
        if (iMapService != null) {
            iMapService.startMarkerAnimation(iMarker, list);
        }
    }

    private View getMarkerTextView(String str, ReadableMap readableMap) {
        View viewInflate = LayoutInflater.from(this.mContext).inflate(R.layout.__res_0x7f0d23b5, (ViewGroup) null);
        renderTextView((StrokeTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.qih), str, readableMap);
        return viewInflate;
    }

    @Override // X.InterfaceC2294751ElC
    public IMarker addMarker(BDMarkerOptions bDMarkerOptions, boolean z) {
        C1774860wB7 c1774860wB7;
        IMarker iMarkerLIZ = this.mMapClient.LIZ(bDMarkerOptions);
        this.mMarkerMap.put(iMarkerLIZ.getId(), iMarkerLIZ);
        if (z && (c1774860wB7 = this.mSensorHelper) != null) {
            c1774860wB7.f = iMarkerLIZ;
        }
        return iMarkerLIZ;
    }

    @LynxUIMethod
    public void deselectAnnotation(ReadableMap readableMap, Callback callback) {
        String string = readableMap.getString("identifier");
        setMarkerSelect(string, false);
        this.mLastClickedMarkerId = string;
        if (callback != null) {
            callback.invoke(0);
        }
    }

    @Override // X.InterfaceC2294751ElC
    public void removeMarker(IMarker iMarker, boolean z) {
        C1774860wB7 c1774860wB7;
        IMapService iMapService = this.mMapClient.a;
        if (iMapService != null) {
            iMapService.removeMarker(iMarker);
        }
        this.mMarkerMap.remove(iMarker.getId());
        if (z && (c1774860wB7 = this.mSensorHelper) != null) {
            c1774860wB7.f = null;
        }
    }

    private C2331801G9f getImageOptions(String str, ReadableMap readableMap) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        C2331801G9f c2331801G9f = new C2331801G9f();
        c2331801G9f.LIZ = str;
        if (readableMap != null) {
            c2331801G9f.LIZIZ = dp2px((float) readableMap.getDouble("width"));
            c2331801G9f.LIZJ = dp2px((float) readableMap.getDouble("height"));
        }
        return c2331801G9f;
    }

    private Interpolator getInterpolator(int i, ReadableMap readableMap) {
        LinearInterpolator linearInterpolator = new LinearInterpolator();
        if (i == 1 && readableMap != null) {
            return new C1AQ4((float) readableMap.getDouble("x1"), (float) readableMap.getDouble("y1"), (float) readableMap.getDouble("x2"), (float) readableMap.getDouble("y2"));
        }
        return linearInterpolator;
    }

    private void onLynxEdit(String str, JavaOnlyArray javaOnlyArray) {
        if (this.mEnableOnEdit && getLynxContext() != null) {
            LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(getSign(), "onedit");
            lynxDetailEvent.addDetail("id", str);
            lynxDetailEvent.addDetail("points", javaOnlyArray);
            getLynxContext().getEventEmitter().sendCustomEvent(lynxDetailEvent);
        }
    }

    private void onLynxEditEnd(String str, JavaOnlyArray javaOnlyArray) {
        if (this.mEnableOnEditEnd && getLynxContext() != null) {
            LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(getSign(), "oneditend");
            lynxDetailEvent.addDetail("id", str);
            lynxDetailEvent.addDetail("points", javaOnlyArray);
            getLynxContext().getEventEmitter().sendCustomEvent(lynxDetailEvent);
        }
    }

    private void onLynxEditStart(String str, JavaOnlyArray javaOnlyArray) {
        if (this.mEnableOnEditStart && getLynxContext() != null) {
            LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(getSign(), "oneditstart");
            lynxDetailEvent.addDetail("id", str);
            lynxDetailEvent.addDetail("points", javaOnlyArray);
            getLynxContext().getEventEmitter().sendCustomEvent(lynxDetailEvent);
        }
    }

    private void setMarkerSelect(String str, boolean z) {
        if (z) {
            onMarkerSelect(str);
        } else {
            onMarkerUnselect(str);
        }
        IMarker iMarker = this.mMarkerMap.get(str);
        if (iMarker != null) {
            iMarker.setSelected(z);
        }
        IMarker iMarker2 = this.mTextMarkerMap.get(str);
        if (iMarker2 != null) {
            iMarker2.setSelected(z);
        }
    }

    private void startMarkerAnimationInternal(IMarker iMarker, ReadableMap readableMap) {
        if (iMarker == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ReadableMap map = readableMap.getMap("scale");
        ReadableMap map2 = readableMap.getMap("alpha");
        if (map != null) {
            arrayList.add(getAnimationStyle(0, map));
        }
        if (map2 != null) {
            arrayList.add(getAnimationStyle(1, map2));
        }
        IMapService iMapService = this.mMapClient.a;
        if (iMapService != null) {
            iMapService.startMarkerAnimation(iMarker, arrayList);
        }
    }

    @LynxUIMethod
    public void selectAnnotation(ReadableMap readableMap, Callback callback) {
        String string = readableMap.getString("identifier");
        setMarkerSelect(string, true);
        String str = this.mLastClickedMarkerId;
        if (str != null && !str.equals(string)) {
            setMarkerSelect(this.mLastClickedMarkerId, false);
        }
        this.mLastClickedMarkerId = string;
        if (callback != null) {
            callback.invoke(0);
        }
    }

    private AnimationStyle getAnimationStyle(int i, ReadableMap readableMap) {
        float f = (float) readableMap.getDouble("from");
        float f2 = (float) readableMap.getDouble("to");
        long j = readableMap.getLong("duration", 250L);
        Interpolator interpolator = getInterpolator(readableMap.getInt("interpolator"), readableMap.getMap("bezierParams"));
        int i2 = readableMap.getInt("fillMode", 0);
        int i3 = readableMap.getInt("repeatCount", 0);
        int i4 = readableMap.getInt("repeatMode", 1);
        AnimationStyle animationStyle = new AnimationStyle();
        animationStyle.LIZ = i;
        animationStyle.LIZIZ = f;
        animationStyle.LIZJ = f2;
        animationStyle.LIZLLL = j;
        animationStyle.LJ = interpolator;
        animationStyle.LIZ(i2);
        animationStyle.LIZIZ(i3);
        animationStyle.LIZJ(i4);
        return animationStyle;
    }

    @LynxUIMethod
    public void endPolygonEdit(ReadableMap readableMap, Callback callback) {
        if (this.mMapClient == null) {
            if (callback != null) {
                callback.invoke(7, "map is not loaded!");
                return;
            }
            return;
        }
        if (readableMap != null && readableMap.size() != 0) {
            String string = readableMap.getString("id");
            if (TextUtils.isEmpty(string)) {
                if (callback != null) {
                    callback.invoke(4);
                    return;
                }
                return;
            }
            IPolygon iPolygon = this.mPolygonMap.get(string);
            C1I7V c1i7v = this.mMapClient.b;
            if (c1i7v != null) {
                c1i7v.LJIIIIZZ(iPolygon);
            }
            if (callback != null) {
                callback.invoke(0);
                return;
            }
            return;
        }
        if (callback != null) {
            callback.invoke(4);
        }
    }

    @LynxUIMethod
    public void getPolygonPoints(ReadableMap readableMap, Callback callback) {
        if (readableMap != null && readableMap.size() != 0) {
            String string = readableMap.getString("id");
            if (TextUtils.isEmpty(string)) {
                if (callback != null) {
                    callback.invoke(4);
                    return;
                }
                return;
            }
            IPolygon iPolygon = this.mPolygonMap.get(string);
            if (iPolygon == null) {
                if (callback != null) {
                    callback.invoke(4);
                    return;
                }
                return;
            }
            callback.invoke(0, getPointsData(iPolygon.getPoints()));
            return;
        }
        if (callback != null) {
            callback.invoke(4);
        }
    }

    @LynxUIMethod
    public void latLngToPx(ReadableMap readableMap, Callback callback) {
        if (this.mMapClient == null) {
            if (callback != null) {
                callback.invoke(7, "map is not loaded!");
            }
        } else {
            Point pointConvertLatLngToPoint = convertLatLngToPoint(readableMap.getDouble("lat"), readableMap.getDouble("lng"));
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            javaOnlyMap.put("x", Integer.valueOf(pointConvertLatLngToPoint.x));
            javaOnlyMap.put("y", Integer.valueOf(pointConvertLatLngToPoint.y));
            callback.invoke(0, javaOnlyMap);
        }
    }

    @LynxUIMethod
    public void lnglatToPoint(ReadableMap readableMap, Callback callback) {
        if (this.mMapClient == null) {
            if (callback != null) {
                callback.invoke(7, "map is not loaded!");
                return;
            }
            return;
        }
        if (readableMap != null && readableMap.size() != 0) {
            ReadableArray array = readableMap.getArray("lnglat");
            if (array != null && array.size() >= 2) {
                Point pointConvertLatLngToPoint = convertLatLngToPoint(array.getDouble(1), array.getDouble(0));
                JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
                if (pointConvertLatLngToPoint != null) {
                    javaOnlyArray.pushDouble(pointConvertLatLngToPoint.x);
                    javaOnlyArray.pushDouble(pointConvertLatLngToPoint.y);
                }
                callback.invoke(0, javaOnlyArray);
                return;
            }
            if (callback != null) {
                callback.invoke(4);
                return;
            }
            return;
        }
        if (callback != null) {
            callback.invoke(4);
        }
    }

    @LynxUIMethod
    public void setAllGesturesEnable(ReadableMap readableMap, Callback callback) {
        if (this.mMapClient == null) {
            if (callback != null) {
                callback.invoke(7, "map is not loaded!");
            }
        } else {
            if (readableMap != null && readableMap.size() != 0) {
                boolean z = readableMap.getBoolean("enable", true);
                IMapService iMapService = this.mMapClient.a;
                if (iMapService != null) {
                    iMapService.setAllGesturesEnabled(z);
                }
                if (callback != null) {
                    callback.invoke(0);
                    return;
                }
                return;
            }
            if (callback != null) {
                callback.invoke(4);
            }
        }
    }

    @LynxUIMethod
    public void setCenter(ReadableMap readableMap, Callback callback) {
        if (this.mMapClient == null) {
            if (callback != null) {
                callback.invoke(7, "map is not loaded!");
                return;
            }
            return;
        }
        if (readableMap != null && readableMap.size() != 0) {
            ReadableArray array = readableMap.getArray("center");
            if (array != null && array.size() != 0) {
                boolean z = readableMap.getBoolean("isanimate", true);
                double d = readableMap.getDouble("duration", 0.0d);
                C1I7W c1i7w = this.mMapClient;
                BDLatLng bDLatLng = new BDLatLng(array.getDouble(1), array.getDouble(0));
                int i = (int) d;
                IMapService iMapService = c1i7w.a;
                if (iMapService != null) {
                    iMapService.setCenter(bDLatLng, z, i);
                }
                if (callback != null) {
                    callback.invoke(0);
                    return;
                }
                return;
            }
            if (callback != null) {
                callback.invoke(4);
                return;
            }
            return;
        }
        if (callback != null) {
            callback.invoke(4);
        }
    }

    @LynxUIMethod
    public void setRotateGesturesEnable(ReadableMap readableMap, Callback callback) {
        if (this.mMapClient == null) {
            if (callback != null) {
                callback.invoke(7, "map is not loaded!");
            }
        } else {
            if (readableMap != null && readableMap.size() != 0) {
                boolean z = readableMap.getBoolean("enable", true);
                IMapService iMapService = this.mMapClient.a;
                if (iMapService != null) {
                    iMapService.setRotateGesturesEnabled(z);
                }
                if (callback != null) {
                    callback.invoke(0);
                    return;
                }
                return;
            }
            if (callback != null) {
                callback.invoke(4);
            }
        }
    }

    @LynxUIMethod
    public void setScrollGesturesEnable(ReadableMap readableMap, Callback callback) {
        if (this.mMapClient == null) {
            if (callback != null) {
                callback.invoke(7, "map is not loaded!");
            }
        } else {
            if (readableMap != null && readableMap.size() != 0) {
                boolean z = readableMap.getBoolean("enable", true);
                IMapService iMapService = this.mMapClient.a;
                if (iMapService != null) {
                    iMapService.setScrollGesturesEnabled(z);
                }
                if (callback != null) {
                    callback.invoke(0);
                    return;
                }
                return;
            }
            if (callback != null) {
                callback.invoke(4);
            }
        }
    }

    @LynxUIMethod
    public void setTiltGesturesEnable(ReadableMap readableMap, Callback callback) {
        if (this.mMapClient == null) {
            if (callback != null) {
                callback.invoke(7, "map is not loaded!");
            }
        } else {
            if (readableMap != null && readableMap.size() != 0) {
                boolean z = readableMap.getBoolean("enable", true);
                IMapService iMapService = this.mMapClient.a;
                if (iMapService != null) {
                    iMapService.setTiltGesturesEnabled(z);
                }
                if (callback != null) {
                    callback.invoke(0);
                    return;
                }
                return;
            }
            if (callback != null) {
                callback.invoke(4);
            }
        }
    }

    @LynxUIMethod
    public void setZoom(ReadableMap readableMap, Callback callback) {
        if (this.mMapClient == null) {
            if (callback != null) {
                callback.invoke(7, "map is not loaded!");
                return;
            }
            return;
        }
        if (readableMap != null && readableMap.size() != 0) {
            float f = (float) readableMap.getDouble("zoom");
            boolean z = readableMap.getBoolean("isanimate", true);
            int i = (int) readableMap.getDouble("duration", 0.0d);
            IMapService iMapService = this.mMapClient.a;
            if (iMapService != null) {
                iMapService.setZoom(f, z, i);
            }
            if (callback != null) {
                callback.invoke(0);
                return;
            }
            return;
        }
        if (callback != null) {
            callback.invoke(4);
        }
    }

    @LynxUIMethod
    public void setZoomGesturesEnable(ReadableMap readableMap, Callback callback) {
        if (this.mMapClient == null) {
            if (callback != null) {
                callback.invoke(7, "map is not loaded!");
            }
        } else {
            if (readableMap != null && readableMap.size() != 0) {
                boolean z = readableMap.getBoolean("enable", true);
                IMapService iMapService = this.mMapClient.a;
                if (iMapService != null) {
                    iMapService.setZoomGesturesEnabled(z);
                }
                if (callback != null) {
                    callback.invoke(0);
                    return;
                }
                return;
            }
            if (callback != null) {
                callback.invoke(4);
            }
        }
    }

    @LynxUIMethod
    public void startMarkerAnimation(ReadableMap readableMap, Callback callback) {
        if (this.mMapClient == null) {
            if (callback != null) {
                callback.invoke(7, "map is not loaded!");
                return;
            }
            return;
        }
        if (readableMap != null && readableMap.size() != 0) {
            String string = readableMap.getString("id");
            if (TextUtils.isEmpty(string)) {
                if (callback != null) {
                    callback.invoke(4);
                    return;
                }
                return;
            }
            IMarker iMarker = this.mMarkerMap.get(string);
            IMarker iMarker2 = this.mTextMarkerMap.get(string);
            startMarkerAnimationInternal(iMarker, readableMap);
            startMarkerAnimationInternal(iMarker2, readableMap);
            if (callback != null) {
                callback.invoke(0);
                return;
            }
            return;
        }
        if (callback != null) {
            callback.invoke(4);
        }
    }

    @LynxUIMethod
    public void startPolygonEdit(ReadableMap readableMap, Callback callback) {
        if (this.mMapClient == null) {
            if (callback != null) {
                callback.invoke(7, "map is not loaded!");
                return;
            }
            return;
        }
        if (readableMap != null && readableMap.size() != 0) {
            String string = readableMap.getString("id");
            if (TextUtils.isEmpty(string)) {
                if (callback != null) {
                    callback.invoke(4);
                    return;
                }
                return;
            } else {
                this.mMapClient.LJI(this.mPolygonMap.get(string));
                if (callback != null) {
                    callback.invoke(0);
                    return;
                }
                return;
            }
        }
        if (callback != null) {
            callback.invoke(4);
        }
    }

    @LynxUIMethod
    public void updateAnnotations(final ReadableMap readableMap, Callback callback) {
        if (this.mMapClient == null) {
            if (callback != null) {
                callback.invoke(7, "map is not loaded!");
            }
        } else {
            if (readableMap != null && readableMap.size() != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateAnnotation");
                sb.append(this);
                LLog.i("LynxMapView", StringBuilderCache.release(sb));
                C556301zS.LIZ().LIZ.execute(new Runnable() { // from class: X.1IRM
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$updateAnnotations$2(readableMap);
                    }
                });
                if (callback != null) {
                    callback.invoke(0);
                    return;
                }
                return;
            }
            if (callback != null) {
                callback.invoke(4);
            }
        }
    }

    @LynxUIMethod
    public void setBound(ReadableMap readableMap, Callback callback) {
        if (this.mMapClient == null) {
            if (callback != null) {
                callback.invoke(7, "map is not loaded!");
                return;
            }
            return;
        }
        if (readableMap != null && readableMap.size() != 0) {
            ReadableMap map = readableMap.getMap("bound");
            List<BDLatLng> latLngList = getLatLngList(map.getArray("points"));
            boolean z = readableMap.getBoolean("isanimate", true);
            double d = readableMap.getDouble("duration", 0.0d);
            ReadableArray array = map.getArray("padding");
            if (array != null && array.size() > 3) {
                C1I7W c1i7w = this.mMapClient;
                int iDp2px = dp2px((float) array.getDouble(1));
                int iDp2px2 = dp2px((float) array.getDouble(3));
                int iDp2px3 = dp2px((float) array.getDouble(0));
                int iDp2px4 = dp2px((float) array.getDouble(2));
                int i = (int) d;
                IMapService iMapService = c1i7w.a;
                if (iMapService != null) {
                    iMapService.setBound(latLngList, iDp2px, iDp2px2, iDp2px3, iDp2px4, z, i);
                }
            } else {
                int i2 = (int) d;
                IMapService iMapService2 = this.mMapClient.a;
                if (iMapService2 != null) {
                    iMapService2.setBound(latLngList, 100, 100, 100, 100, z, i2);
                }
            }
            if (callback != null) {
                callback.invoke(0);
                return;
            }
            return;
        }
        if (callback != null) {
            callback.invoke(4);
        }
    }

    @LynxUIMethod
    public void setCenterAndZoom(ReadableMap readableMap, Callback callback) {
        if (this.mMapClient == null) {
            if (callback != null) {
                callback.invoke(7, "map is not loaded!");
                return;
            }
            return;
        }
        if (readableMap != null && readableMap.size() != 0) {
            ReadableArray array = readableMap.getArray("center");
            if (array != null && array.size() != 0) {
                BDLatLng bDLatLng = new BDLatLng(array.getDouble(1), array.getDouble(0));
                float f = (float) readableMap.getDouble("zoom", this.mMapClient.LIZLLL());
                boolean z = readableMap.getBoolean("isanimate", true);
                double d = readableMap.getDouble("duration", 0.0d);
                ReadableArray array2 = readableMap.getArray("padding");
                if (array2 != null && array2.size() > 3) {
                    float f2 = (float) array2.getDouble(0);
                    float f3 = (float) array2.getDouble(1);
                    float f4 = (float) array2.getDouble(2);
                    float f5 = (float) array2.getDouble(3);
                    C1I7W c1i7w = this.mMapClient;
                    BDLatLng targetCenter = getTargetCenter(bDLatLng, f, f2, f3, f4, f5);
                    int i = (int) d;
                    IMapService iMapService = c1i7w.a;
                    if (iMapService != null && targetCenter != null) {
                        iMapService.setCenterAndZoom(targetCenter, f, z, i);
                    }
                } else {
                    int i2 = (int) d;
                    IMapService iMapService2 = this.mMapClient.a;
                    if (iMapService2 != null) {
                        iMapService2.setCenterAndZoom(bDLatLng, f, z, i2);
                    }
                }
                if (callback != null) {
                    callback.invoke(0);
                    return;
                }
                return;
            }
            if (callback != null) {
                callback.invoke(4);
                return;
            }
            return;
        }
        if (callback != null) {
            callback.invoke(4);
        }
    }

    @LynxUIMethod
    public void updatePolygons(ReadableMap readableMap, Callback callback) {
        float f;
        int i;
        int i2 = 1;
        int i3 = 0;
        if (this.mMapClient != null && readableMap != null && readableMap.size() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updatePolygons");
            sb.append(this);
            LLog.i("LynxMapView", StringBuilderCache.release(sb));
            int i4 = readableMap.getInt("type");
            ReadableArray array = readableMap.getArray("polygons");
            int i5 = 0;
            while (i5 < array.size()) {
                ReadableMap map = array.getMap(i5);
                if (map != null) {
                    String string = map.getString("id");
                    if (i4 == i2) {
                        deletePolygon(string);
                    } else {
                        List<BDLatLng> latLngList = getLatLngList(map.getArray("points"));
                        ReadableMap map2 = map.getMap(MiPushMessage.KEY_EXTRA);
                        int iArgb = Color.argb(i3, 255, 255, 255);
                        int iArgb2 = Color.argb(255, i3, i3, i3);
                        if (map2 != null) {
                            iArgb = rgba2argb((int) map2.getLong("fill_color", argb2rgba(Color.argb(i3, 255, 255, 255))));
                            iArgb2 = rgba2argb((int) map2.getLong("stroke_color", argb2rgba(Color.argb(255, i3, i3, i3))));
                            i = (int) map2.getLong("line_width", 10L);
                            f = (float) map2.getDouble("alpha", 1.0d);
                        } else {
                            f = 1.0f;
                            i = 10;
                        }
                        if (i4 == 0) {
                            addPolygon(string, latLngList, iArgb, iArgb2, i, f);
                        } else if (i4 == 2) {
                            updatePolygon(string, latLngList, iArgb, iArgb2, i, f);
                        }
                    }
                }
                i5++;
                i2 = 1;
                i3 = 0;
            }
            if (callback != null) {
                Object[] objArr = new Object[i2];
                objArr[i3] = Integer.valueOf(i3);
                callback.invoke(objArr);
                return;
            }
            return;
        }
        if (callback != null) {
            callback.invoke(7, "map is not loaded!");
        }
    }

    @LynxUIMethod
    public void getBoundWithPadding(ReadableMap readableMap, Callback callback) {
        Map<String, Double> visibleRegion;
        float f;
        float f2;
        float f3;
        float f4;
        if (this.mMapClient == null) {
            if (callback != null) {
                callback.invoke(7, "map is not loaded!");
                return;
            }
            return;
        }
        if (readableMap != null && readableMap.size() != 0) {
            IMapService iMapService = this.mMapClient.a;
            if (iMapService != null && (visibleRegion = iMapService.getVisibleRegion()) != null) {
                ReadableArray array = readableMap.getArray("padding");
                if (array != null && array.size() > 3) {
                    f4 = (float) array.getDouble(0);
                    f3 = (float) array.getDouble(1);
                    f2 = (float) array.getDouble(2);
                    f = (float) array.getDouble(3);
                } else {
                    f = 0.0f;
                    f2 = 0.0f;
                    f3 = 0.0f;
                    f4 = 0.0f;
                }
                JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
                JavaOnlyArray javaOnlyArray2 = new JavaOnlyArray();
                JavaOnlyArray javaOnlyArray3 = new JavaOnlyArray();
                JavaOnlyArray javaOnlyArray4 = new JavaOnlyArray();
                JavaOnlyArray javaOnlyArray5 = new JavaOnlyArray();
                if (visibleRegion.get("far_left_lng") != null && visibleRegion.get("far_left_lat") != null) {
                    BDLatLng latLngWithPadding = getLatLngWithPadding(visibleRegion.get("far_left_lat").doubleValue(), visibleRegion.get("far_left_lng").doubleValue(), f3, f4);
                    javaOnlyArray2.pushDouble(latLngWithPadding.getLongitude());
                    javaOnlyArray2.pushDouble(latLngWithPadding.getLatitude());
                }
                if (visibleRegion.get("far_right_lng") != null && visibleRegion.get("far_right_lat") != null) {
                    BDLatLng latLngWithPadding2 = getLatLngWithPadding(visibleRegion.get("far_right_lat").doubleValue(), visibleRegion.get("far_right_lng").doubleValue(), -f, f4);
                    javaOnlyArray3.pushDouble(latLngWithPadding2.getLongitude());
                    javaOnlyArray3.pushDouble(latLngWithPadding2.getLatitude());
                }
                if (visibleRegion.get("near_left_lng") != null && visibleRegion.get("near_left_lat") != null) {
                    BDLatLng latLngWithPadding3 = getLatLngWithPadding(visibleRegion.get("near_left_lat").doubleValue(), visibleRegion.get("near_left_lng").doubleValue(), f3, -f2);
                    javaOnlyArray4.pushDouble(latLngWithPadding3.getLongitude());
                    javaOnlyArray4.pushDouble(latLngWithPadding3.getLatitude());
                }
                if (visibleRegion.get("near_right_lng") != null && visibleRegion.get("near_right_lat") != null) {
                    BDLatLng latLngWithPadding4 = getLatLngWithPadding(visibleRegion.get("near_right_lat").doubleValue(), visibleRegion.get("near_right_lng").doubleValue(), -f, -f2);
                    javaOnlyArray5.pushDouble(latLngWithPadding4.getLongitude());
                    javaOnlyArray5.pushDouble(latLngWithPadding4.getLatitude());
                }
                javaOnlyArray.pushArray(javaOnlyArray2);
                javaOnlyArray.pushArray(javaOnlyArray3);
                javaOnlyArray.pushArray(javaOnlyArray4);
                javaOnlyArray.pushArray(javaOnlyArray5);
                callback.invoke(0, javaOnlyArray);
                return;
            }
            if (callback != null) {
                callback.invoke(4);
                return;
            }
            return;
        }
        if (callback != null) {
            callback.invoke(4);
        }
    }

    @LynxUIMethod
    public void updateCircles(ReadableMap readableMap, Callback callback) {
        int i;
        float f;
        int i2 = 1;
        int i3 = 0;
        if (this.mMapClient != null && readableMap != null && readableMap.size() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateCircles");
            sb.append(this);
            LLog.i("LynxMapView", StringBuilderCache.release(sb));
            int i4 = readableMap.getInt("type");
            ReadableArray array = readableMap.getArray("circles");
            int i5 = 0;
            while (i5 < array.size()) {
                ReadableMap map = array.getMap(i5);
                if (map != null) {
                    String string = map.getString("id");
                    if (i4 == i2) {
                        deleteCircle(string);
                    } else {
                        ReadableArray array2 = map.getArray("points");
                        if (array2 != null && array2.getArray(i3) != null) {
                            BDLatLng bDLatLng = new BDLatLng(array2.getArray(i3).getDouble(i2), array2.getArray(i3).getDouble(i3));
                            double d = map.getDouble("radius");
                            ReadableMap map2 = map.getMap(MiPushMessage.KEY_EXTRA);
                            int iArgb = Color.argb(i3, 255, 255, 255);
                            int iArgb2 = Color.argb(255, i3, i3, i3);
                            if (map2 != null) {
                                iArgb = rgba2argb((int) map2.getLong("fill_color", argb2rgba(Color.argb(i3, 255, 255, 255))));
                                iArgb2 = rgba2argb((int) map2.getLong("stroke_color", argb2rgba(Color.argb(255, i3, i3, i3))));
                                i = (int) map2.getLong("line_width", 10L);
                                f = (float) map2.getDouble("alpha", 1.0d);
                            } else {
                                i = 10;
                                f = 1.0f;
                            }
                            if (i4 == 0) {
                                addCircle(string, bDLatLng, d, iArgb, iArgb2, i, f);
                                i4 = 0;
                            } else if (i4 == 2) {
                                i4 = 2;
                                updateCircle(string, bDLatLng, d, iArgb, iArgb2, i, f);
                            }
                        }
                    }
                }
                i5++;
                i2 = 1;
                i3 = 0;
            }
            if (callback != null) {
                Object[] objArr = new Object[i2];
                objArr[i3] = Integer.valueOf(i3);
                callback.invoke(objArr);
                return;
            }
            return;
        }
        if (callback != null) {
            callback.invoke(7, "map is not loaded!");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v2 */
    @LynxUIMethod
    public void updateLines(ReadableMap readableMap, Callback callback) {
        final int iArgb;
        final int iDp2px;
        float f;
        final boolean z;
        int i = 1;
        ?? r5 = 0;
        if (this.mMapClient == null) {
            if (callback != null) {
                callback.invoke(7, "map is not loaded!");
            }
            LLog.i("LynxMapView", "updateLines and mMapClient is null");
            return;
        }
        if (readableMap != null && readableMap.size() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateLines");
            sb.append(this);
            LLog.i("LynxMapView", StringBuilderCache.release(sb));
            final int i2 = readableMap.getInt("type");
            ReadableArray array = readableMap.getArray("lines");
            int i3 = 0;
            while (i3 < array.size()) {
                final ReadableMap map = array.getMap(i3);
                if (map != null) {
                    final String string = map.getString("id");
                    if (i2 == i) {
                        deleteLine(string);
                    } else {
                        ReadableArray array2 = map.getArray("points");
                        if (array2 != null && array2.size() != 0) {
                            final ArrayList arrayList = new ArrayList();
                            for (int i4 = 0; i4 < array2.size(); i4++) {
                                arrayList.add(new BDLatLng(array2.getArray(i4).getDouble(i), array2.getArray(i4).getDouble(r5)));
                            }
                            final float f2 = (float) map.getDouble("zIndex");
                            final ReadableMap map2 = map.getMap(MiPushMessage.KEY_EXTRA);
                            if (map2 != 0) {
                                iArgb = rgba2argb((int) map2.getLong("stroke_color", argb2rgba(Color.argb(255, 255, (int) r5, (int) r5))));
                                iDp2px = dp2px((float) map2.getDouble("line_width", px2dp(10.0f)));
                                f = (float) map2.getDouble("alpha", 1.0d);
                                z = map2.getBoolean("isDottedLine", r5);
                            } else {
                                iArgb = Color.argb(255, 255, (int) r5, (int) r5);
                                iDp2px = 10;
                                f = 1.0f;
                                z = false;
                            }
                            ReadableMap map3 = map.getMap("texture");
                            if (map3 != null) {
                                i2 = i2;
                                final float f3 = f;
                                C2331751G9a.LIZIZ(getImageOptions(map3.getString("imageUrl"), map3.getMap("imageSize")), new InterfaceC2220211BoG() { // from class: X.1IRH
                                    @Override // X.InterfaceC2220211BoG
                                    public final void LIZ(BDMapException bDMapException) {
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("updateLines load texture fail");
                                        sb2.append(this.LJIIJ);
                                        LLog.i("LynxMapView", StringBuilderCache.release(sb2));
                                    }

                                    @Override // X.InterfaceC2220211BoG
                                    public final void onSuccess(Bitmap bitmap) {
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("updateLines load texture success");
                                        sb2.append(this.LJIIJ);
                                        LLog.i("LynxMapView", StringBuilderCache.release(sb2));
                                        this.LJIIJ.updatePolyline(i2, string, arrayList, f2, iArgb, iDp2px, f3, z, bitmap, map, map2);
                                    }
                                });
                            } else {
                                i2 = i2;
                                updatePolyline(i2, string, arrayList, f2, iArgb, iDp2px, f, z, null, map, map2);
                            }
                        }
                    }
                }
                i3++;
                i = 1;
                r5 = 0;
            }
            if (callback != null) {
                Object[] objArr = new Object[i];
                objArr[r5] = Integer.valueOf((int) r5);
                callback.invoke(objArr);
                return;
            }
            return;
        }
        if (callback != null) {
            callback.invoke(4);
        }
        LLog.i("LynxMapView", "updateLines and mapDataItem is null");
    }

    private void addChangeResult(JavaOnlyArray javaOnlyArray, String str, BDLatLng bDLatLng) {
        Point pointConvertLatLngToPoint = convertLatLngToPoint(bDLatLng.getLatitude(), bDLatLng.getLongitude());
        if (pointConvertLatLngToPoint == null) {
            return;
        }
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        javaOnlyMap.putInt("x", pointConvertLatLngToPoint.x);
        javaOnlyMap.putInt("y", pointConvertLatLngToPoint.y);
        javaOnlyMap.putString("id", str);
        javaOnlyArray.pushMap(javaOnlyMap);
    }

    private View getMarkerMtextView(int i, ReadableMap readableMap, Bitmap bitmap) {
        View viewInflate = LayoutInflater.from(this.mContext).inflate(R.layout.__res_0x7f0d23b4, (ViewGroup) null);
        LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.qig);
        linearLayout.setOrientation(1);
        ReadableArray array = readableMap.getArray("textItems");
        if (array != null && array.size() > 0) {
            for (int i2 = 0; i2 < array.size(); i2++) {
                ReadableMap map = array.getMap(i2);
                String string = map.getString(MiPushMessage.KEY_CONTENT);
                ReadableMap map2 = map.getMap("style");
                StrokeTextView strokeTextView = new StrokeTextView(this.mContext, null);
                strokeTextView.setLines(1);
                strokeTextView.setEllipsize(TextUtils.TruncateAt.valueOf("END"));
                renderTextView(strokeTextView, string, map2);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                layoutParams.gravity = 17;
                linearLayout.addView(strokeTextView, layoutParams);
            }
        }
        if (i == 1 && bitmap != null) {
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            linearLayout.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            int measuredWidth = linearLayout.getMeasuredWidth();
            int measuredHeight = linearLayout.getMeasuredHeight();
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.width = Math.max(measuredWidth, width);
                layoutParams2.height = Math.max(measuredHeight, height);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams2);
            }
        }
        return viewInflate;
    }

    private void renderTextView(StrokeTextView strokeTextView, String str, ReadableMap readableMap) {
        strokeTextView.setText(str);
        if (readableMap != null) {
            strokeTextView.setTextSize(1, (float) readableMap.getDouble("font_size", 14.0d));
            if (readableMap.getBoolean("is_bold", false)) {
                strokeTextView.setTypeface(Typeface.DEFAULT_BOLD);
            }
            strokeTextView.setTextColor(rgba2argb((int) readableMap.getLong("font_color", argb2rgba(Color.argb(255, 0, 0, 0)))));
            ReadableMap map = readableMap.getMap("max_size");
            if (map != null) {
                strokeTextView.setMaxWidth(dp2px((float) map.getDouble("width", 120.0d)));
            }
            long j = readableMap.getLong("shadow_color", 0L);
            if (j == 0) {
                strokeTextView.setStrokeColor(0);
            } else {
                int i = (int) j;
                strokeTextView.setStrokeColor(rgba2argb(i));
                strokeTextView.setShadowLayer(10.0f, 0.0f, 0.0f, rgba2argb(i));
            }
            strokeTextView.setBackgroundColor(rgba2argb((int) readableMap.getLong("background_color", argb2rgba(Color.argb(0, 255, 255, 255)))));
        }
    }

    private BDLatLng getLatLngWithPadding(double d, double d2, float f, float f2) {
        Point pointConvertLatLngToPoint = convertLatLngToPoint(d, d2);
        if (pointConvertLatLngToPoint != null) {
            pointConvertLatLngToPoint.x += dp2px(f);
            pointConvertLatLngToPoint.y += dp2px(f2);
        }
        return convertPointToLatLng(pointConvertLatLngToPoint);
    }

    private BDLatLng getCenterWithPadding(float f, float f2, float f3, float f4) {
        C1I7W c1i7w = this.mMapClient;
        if (c1i7w == null) {
            return null;
        }
        BDLatLng bDLatLngLIZIZ = c1i7w.LIZIZ();
        Point point = new Point();
        if (bDLatLngLIZIZ == null || (point = convertLatLngToPoint(bDLatLngLIZIZ.getLatitude(), bDLatLngLIZIZ.getLongitude())) != null) {
            point.x += (dp2px(f2) - dp2px(f4)) / 2;
            point.y += (dp2px(f) - dp2px(f3)) / 2;
        }
        return convertPointToLatLng(point);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x008b  */
    @Override // X.InterfaceC2294751ElC
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.map.api.model.BDMarkerOptions genMarkerOptions(com.lynx.react.bridge.ReadableMap r18, float r19, float r20, boolean r21) {
        /*
            r17 = this;
            com.bytedance.map.api.model.BDLatLng r8 = new com.bytedance.map.api.model.BDLatLng
            java.lang.String r6 = "points"
            r4 = r18
            com.lynx.react.bridge.ReadableArray r0 = r4.getArray(r6)
            r1 = 0
            com.lynx.react.bridge.ReadableArray r0 = r0.getArray(r1)
            r5 = 1
            double r2 = r0.getDouble(r5)
            com.lynx.react.bridge.ReadableArray r0 = r4.getArray(r6)
            com.lynx.react.bridge.ReadableArray r0 = r0.getArray(r1)
            double r0 = r0.getDouble(r1)
            r8.<init>(r2, r0)
            java.lang.String r2 = "rotateAngle"
            r0 = 0
            double r6 = r4.getDouble(r2, r0)
            r2 = 4645040803167600640(0x4076800000000000, double:360.0)
            double r2 = r2 - r6
            float r9 = (float) r2
            java.lang.String r6 = "alpha"
            r2 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r2 = r4.getDouble(r6, r2)
            float r10 = (float) r2
            java.lang.String r2 = "id"
            java.lang.String r15 = r4.getString(r2)
            java.lang.String r2 = "zIndex"
            double r2 = r4.getDouble(r2, r0)
            float r13 = (float) r2
            java.lang.String r2 = "clickable"
            boolean r14 = r4.getBoolean(r2, r5)
            java.lang.String r2 = "offset"
            com.lynx.react.bridge.ReadableMap r5 = r4.getMap(r2)
            r12 = 1056964608(0x3f000000, float:0.5)
            if (r5 == 0) goto L8b
            java.lang.String r2 = "offsetX"
            double r2 = r5.getDouble(r2, r0)
            float r4 = (float) r2
            java.lang.String r2 = "offsetY"
            double r0 = r5.getDouble(r2, r0)
            float r2 = (float) r0
            r1 = 0
            int r0 = (r19 > r1 ? 1 : (r19 == r1 ? 0 : -1))
            if (r0 == 0) goto L8b
            int r0 = (r20 > r1 ? 1 : (r20 == r1 ? 0 : -1))
            if (r0 == 0) goto L8b
            r1 = r17
            int r0 = r1.dp2px(r4)
            float r0 = (float) r0
            float r0 = r0 / r19
            float r11 = r12 - r0
            int r0 = r1.dp2px(r2)
            float r0 = (float) r0
            float r0 = r0 / r20
            float r12 = r12 - r0
        L83:
            com.bytedance.map.api.model.BDMarkerOptions r7 = new com.bytedance.map.api.model.BDMarkerOptions
            r16 = r21
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16)
            return r7
        L8b:
            r11 = 1056964608(0x3f000000, float:0.5)
            goto L83
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.lynx.map.ng.LynxMapView.genMarkerOptions(com.lynx.react.bridge.ReadableMap, float, float, boolean):com.bytedance.map.api.model.BDMarkerOptions");
    }

    private void updatePolygon(String str, List<BDLatLng> list, int i, int i2, int i3, float f) {
        IPolygon iPolygon = this.mPolygonMap.get(str);
        if (iPolygon != null) {
            iPolygon.updatePoints(list);
            iPolygon.setFillColor(i);
            iPolygon.setStrokeColor(i2);
            iPolygon.setLineWidth(i3);
        }
    }

    private void addPolygon(String str, List<BDLatLng> list, int i, int i2, int i3, float f) {
        IPolygon iPolygonAddPolygon;
        BDPolygonOptions bDPolygonOptions = new BDPolygonOptions();
        bDPolygonOptions.LIZ = str;
        bDPolygonOptions.LIZIZ = list;
        bDPolygonOptions.LIZJ = i;
        bDPolygonOptions.LIZLLL = i2;
        bDPolygonOptions.LJ = i3;
        IMapService iMapService = this.mMapClient.a;
        if (iMapService == null) {
            iPolygonAddPolygon = null;
        } else {
            iPolygonAddPolygon = iMapService.addPolygon(bDPolygonOptions);
        }
        this.mPolygonMap.put(str, iPolygonAddPolygon);
    }

    private BDLatLng getTargetCenter(BDLatLng bDLatLng, float f, float f2, float f3, float f4, float f5) {
        C1I7W c1i7w = this.mMapClient;
        if (c1i7w == null) {
            return new BDLatLng(0.0d, 0.0d);
        }
        BDLatLng bDLatLngLIZIZ = c1i7w.LIZIZ();
        float fLIZLLL = this.mMapClient.LIZLLL();
        BDLatLng centerWithPadding = getCenterWithPadding(f2, f3, f4, f5);
        if (bDLatLngLIZIZ != null && centerWithPadding != null) {
            BDLatLng bDLatLng2 = new BDLatLng(0.0d, 0.0d);
            double d = f / fLIZLLL;
            bDLatLng2.LIZ = bDLatLng.getLatitude() + ((bDLatLngLIZIZ.getLatitude() - centerWithPadding.getLatitude()) / d);
            bDLatLng2.LIZIZ = bDLatLng.getLongitude() + ((bDLatLngLIZIZ.getLongitude() - centerWithPadding.getLongitude()) / d);
            return bDLatLng2;
        }
        return new BDLatLng(0.0d, 0.0d);
    }

    public void updateMarker(String str, BDLatLng bDLatLng, Bitmap bitmap, float f, float f2, ReadableMap readableMap) {
        IMarker iMarker = this.mMarkerMap.get(str);
        boolean z = readableMap.getBoolean("clickable", true);
        if (iMarker != null) {
            iMarker.updatePosition(bDLatLng);
            iMarker.updateMarkerIcon(bitmap);
            iMarker.setRotateAngle(f);
            iMarker.setAlpha(f2);
            iMarker.setClickable(z);
        }
        ReadableMap map = readableMap.getMap("mtext");
        String string = readableMap.getString(MiPushMessage.KEY_CONTENT);
        ReadableMap map2 = readableMap.getMap("contentStyle");
        IMarker iMarker2 = this.mTextMarkerMap.get(str);
        if (iMarker2 != null) {
            iMarker2.updatePosition(bDLatLng);
            iMarker2.setAlpha(f2);
            if (map != null) {
                iMarker2.updateMarkerIcon(getMarkerMtextView(map.getInt("alignment", 0), map, bitmap));
            } else {
                if (string == null) {
                    return;
                }
                iMarker2.updateMarkerIcon(getMarkerTextView(string, map2));
            }
        }
    }

    public void addMarker(String str, BDLatLng bDLatLng, Bitmap bitmap, float f, float f2, ReadableMap readableMap) {
        View markerTextView;
        float f3;
        int i;
        float fDp2px;
        float fDp2px2;
        float f4;
        float f5;
        ReadableMap map = readableMap.getMap("mtext");
        String string = readableMap.getString(MiPushMessage.KEY_CONTENT);
        ReadableMap map2 = readableMap.getMap("contentStyle");
        float f6 = (float) readableMap.getDouble("zIndex", 0.0d);
        boolean z = readableMap.getBoolean("clickable", true);
        if (map != null) {
            i = map.getInt("alignment", 0);
            f3 = (float) map.getDouble("content_padding", 0.0d);
            markerTextView = getMarkerMtextView(i, map, bitmap);
        } else if (!TextUtils.isEmpty(string)) {
            if (map2 != null) {
                i = map2.getInt("alignment", 0);
                f3 = (float) map2.getDouble("content_padding", 0.0d);
            } else {
                f3 = 0.0f;
                i = 0;
            }
            markerTextView = getMarkerTextView(string, map2);
        } else {
            markerTextView = null;
            f3 = 0.0f;
            i = 1;
        }
        if (i == 0) {
            fDp2px = 1.0f;
        } else {
            fDp2px = 0.5f;
        }
        ReadableMap map3 = readableMap.getMap("offset");
        if (map3 != null) {
            f4 = (float) map3.getDouble("offsetX", 0.0d);
            f5 = (float) map3.getDouble("offsetY", 0.0d);
            fDp2px2 = 0.5f - (dp2px(f4) / bitmap.getWidth());
            fDp2px -= dp2px(f5) / bitmap.getHeight();
        } else {
            fDp2px2 = 0.5f;
            f4 = 0.0f;
            f5 = 0.0f;
        }
        IMarker iMarkerLIZ = this.mMapClient.LIZ(new BDMarkerOptions(bDLatLng, bitmap, null, f, f2, fDp2px2, fDp2px, f6, z, str));
        this.mMarkerMap.put(str, iMarkerLIZ);
        ReadableMap map4 = readableMap.getMap("animate");
        if (map4 != null) {
            startMarkerAnimationInternal(iMarkerLIZ, map4);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addMarker: ");
        sb.append(iMarkerLIZ);
        sb.append("latLng : ");
        sb.append(bDLatLng);
        LLog.i("LynxMapView", StringBuilderCache.release(sb));
        if (markerTextView != null) {
            IMarker iMarkerAddTextMarker = addTextMarker(str, bDLatLng, markerTextView, f6, f4, f5, i, f3, z);
            this.mTextMarkerMap.put(str, iMarkerAddTextMarker);
            if (i == 1 && map != null && iMarkerLIZ != null) {
                iMarkerLIZ.setClickable(false);
            }
            if (map4 != null) {
                startMarkerAnimationInternal(iMarkerAddTextMarker, map4);
            }
        }
    }

    private void updateCircle(String str, BDLatLng bDLatLng, double d, int i, int i2, int i3, float f) {
        ICircle iCircle = this.mCircleMap.get(str);
        if (iCircle != null) {
            iCircle.updateCenter(bDLatLng);
            iCircle.updateRadius(d);
            iCircle.setFillColor(i);
            iCircle.setStrokeColor(i2);
            iCircle.setLineWidth(i3);
        }
    }

    private void addCircle(String str, BDLatLng bDLatLng, double d, int i, int i2, int i3, float f) {
        ICircle iCircleAddCircle;
        BDCircleOptions bDCircleOptions = new BDCircleOptions();
        bDCircleOptions.LIZ = str;
        bDCircleOptions.LIZIZ = bDLatLng;
        bDCircleOptions.LIZJ = d;
        bDCircleOptions.LIZLLL = i;
        bDCircleOptions.LJ = i2;
        bDCircleOptions.LJFF = i3;
        IMapService iMapService = this.mMapClient.a;
        if (iMapService == null) {
            iCircleAddCircle = null;
        } else {
            iCircleAddCircle = iMapService.addCircle(bDCircleOptions);
        }
        this.mCircleMap.put(str, iCircleAddCircle);
    }

    private IMarker addTextMarker(String str, BDLatLng bDLatLng, View view, float f, float f2, float f3, int i, float f4, boolean z) {
        float f5;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        view.measure(iMakeMeasureSpec, iMakeMeasureSpec);
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        if (i == 1) {
            f5 = 0.5f;
        } else {
            f5 = 0.0f;
        }
        float f6 = f3 + f4;
        IMarker iMarkerLIZ = this.mMapClient.LIZ(new BDMarkerOptions(bDLatLng, null, view, 0.0f, 1.0f, 0.5f - (dp2px(f2) / measuredWidth), f5 - (dp2px(f6) / measuredHeight), f, z, str));
        if (this.mEnableCollision) {
            C1IRD c1ird = new C1IRD(iMarkerLIZ);
            c1ird.LJ = bDLatLng;
            c1ird.LIZIZ = view.getMeasuredWidth();
            c1ird.LIZJ = view.getMeasuredHeight();
            c1ird.LJI = i;
            c1ird.LIZLLL = dp2px(f6);
            c1ird.LJFF = (int) f;
            c1ird.LJII = str;
            this.mCollisionMarkerMap.put(str, c1ird);
        }
        return iMarkerLIZ;
    }

    public void updatePolyline(int i, String str, List<BDLatLng> list, float f, int i2, int i3, float f2, boolean z, Bitmap bitmap, ReadableMap readableMap, ReadableMap readableMap2) {
        IPolyline iPolyline;
        IPolyline iPolylineAddPolyline;
        if (i == 0) {
            C1I7W c1i7w = this.mMapClient;
            BDPolylineOptions bDPolylineOptions = new BDPolylineOptions(str, list, i3, i2, f2, z, f, bitmap);
            IMapService iMapService = c1i7w.a;
            if (iMapService == null) {
                iPolylineAddPolyline = null;
            } else {
                iPolylineAddPolyline = iMapService.addPolyline(bDPolylineOptions);
            }
            this.mPolylineMap.put(str, iPolylineAddPolyline);
            return;
        }
        if (i != 2 || (iPolyline = this.mPolylineMap.get(str)) == null) {
            return;
        }
        if (readableMap.hasKey("points")) {
            iPolyline.setPoints(list);
        }
        if (readableMap.hasKey("zIndex")) {
            iPolyline.setZIndex(f);
        }
        if (readableMap.hasKey("texture")) {
            iPolyline.setCustomTexture(bitmap);
        }
        if (readableMap2 == null) {
            return;
        }
        if (readableMap2.hasKey("stroke_color")) {
            iPolyline.setColor(i2);
        }
        if (readableMap2.hasKey("line_width")) {
            iPolyline.setWidth(i3);
        }
        if (readableMap2.hasKey("alpha")) {
            iPolyline.setAlpha(f2);
        }
        if (!readableMap2.hasKey("isDottedLine")) {
            return;
        }
        iPolyline.setDottedLine(z);
    }
}
