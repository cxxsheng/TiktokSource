package com.ss.android.ugc.aweme.poi.ui.map;

import X.AbstractC207476160p;
import X.C0XNL;
import X.C0XUD;
import X.C1002310c54;
import X.C12ZW;
import X.C1489510oks;
import X.C160F;
import X.C160G;
import X.C160J;
import X.C160M;
import X.C207483160w;
import X.C2227308hI;
import X.C2293861Ejl;
import X.InterfaceC453820Hk9;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.amap.api.location.CoordinateConverter;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.BitmapUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedane.aweme.map.api.IMarker;
import com.bytedane.aweme.map.api.OnRoutePlannedListener;
import com.bytedane.aweme.map.api.data.MapBound;
import com.bytedane.aweme.map.api.data.RoutePlan;
import com.bytedane.aweme.map.api.service.IMapStrategy;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.poi.coordinate.PoiCoordinate;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiDetail;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.ui.map.PoiMapLayoutOptimize;
import com.ss.android.ugc.aweme.poi.viewmodel.PoiMapParams;
import defpackage.v2;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiMapLayoutOptimize extends AbstractC207476160p {
    public final C160F i;
    public int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f11765m;
    public PoiCoordinate n;
    public IMarker o;
    public IMarker p;
    public boolean q;
    public MapBound r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public MapBound f11766t;
    public float u;
    public float v;
    public final C207483160w w;
    public final C160G x;

    @Override // X.AbstractC207476160p, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public final IMapStrategy getMapStrategy() {
        return getAMap();
    }

    public final void LJ() {
        final Double dValueOf;
        LocationResult locationResult;
        LocationResult locationResult2;
        C160F c160f = this.i;
        final Double dValueOf2 = null;
        if (c160f != null && (locationResult2 = c160f.d) != null) {
            dValueOf = Double.valueOf(locationResult2.getLatitude());
        } else {
            dValueOf = null;
        }
        C160F c160f2 = this.i;
        if (c160f2 != null && (locationResult = c160f2.d) != null) {
            dValueOf2 = Double.valueOf(locationResult.getLongitude());
        }
        if (dValueOf != null && dValueOf2 != null) {
            this.o = LIZ(BitmapUtils.decodeBitmap(getContext(), R.drawable.__res_0x7f084d8f, DimensUtilKt.getDp(42), DimensUtilKt.getDp(42)), dValueOf.doubleValue(), dValueOf2.doubleValue(), 19.0f);
            UrlModel avatarMedium = AccountProxyService.userService().getCurUser().getAvatarMedium();
            if (avatarMedium != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(avatarMedium));
                lightenImageRequestBuilderLoad.with(getContext());
                lightenImageRequestBuilderLoad.resize(DimensUtilKt.getDp(22), DimensUtilKt.getDp(22));
                lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                lightenImageRequestBuilderLoad.callerId("PoiMapLayoutOptimize");
                lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.160q
                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onFailed(Throwable th) {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onCompleted(Bitmap bitmap) {
                        if (bitmap != null) {
                            Bitmap bitmapResizeBitmap = BitmapUtils.resizeBitmap(bitmap, DimensUtilKt.getDp(22), DimensUtilKt.getDp(22));
                            Intrinsics.checkNotNull(bitmapResizeBitmap);
                            Bitmap bitmapLIZLLL = C2293861Ejl.LIZLLL(bitmapResizeBitmap);
                            if (bitmapLIZLLL != null) {
                                PoiMapLayoutOptimize poiMapLayoutOptimize = this.a;
                                poiMapLayoutOptimize.p = poiMapLayoutOptimize.LIZ(bitmapLIZLLL, dValueOf.doubleValue(), dValueOf2.doubleValue(), 20.0f);
                            }
                        }
                    }
                });
                return;
            }
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Drawable drawableLIZJ = C12ZW.LIZJ(context, R.drawable.__res_0x7f082897);
            if (drawableLIZJ == null) {
                return;
            }
            this.p = LIZ(BitmapUtils.resizeBitmap(C2293861Ejl.LJ(drawableLIZJ), DimensUtilKt.getDp(22), DimensUtilKt.getDp(22)), dValueOf.doubleValue(), dValueOf2.doubleValue(), 20.0f);
        }
    }

    public final void LJI() {
        PoiStruct poiStruct;
        String poiId;
        String backendType;
        String value;
        String previousPage;
        String str;
        String str2;
        PoiBundle poiBundle;
        PoiBundle poiBundle2;
        PoiMapParams poiMapParams;
        PoiMapConstants$DistanceType poiMapConstants$DistanceType;
        PoiBundle poiBundle3;
        String str3;
        MutableLiveData<PoiDetail> mutableLiveData;
        PoiDetail value2;
        MutableLiveData<PoiDetail> mutableLiveData2;
        PoiDetail value3;
        MutableLiveData<PoiDetail> mutableLiveData3;
        PoiDetail value4;
        C160F c160f = this.i;
        Double dValueOf = null;
        if (c160f != null && (mutableLiveData3 = c160f.f) != null && (value4 = mutableLiveData3.getValue()) != null) {
            poiStruct = value4.poiStruct;
        } else {
            poiStruct = null;
        }
        boolean zLIZIZ = C160M.LIZIZ(poiStruct);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "poi_map");
        C160F c160f2 = this.i;
        String str4 = "";
        if (c160f2 == null || (mutableLiveData2 = c160f2.f) == null || (value3 = mutableLiveData2.getValue()) == null || (poiId = value3.getPoiId()) == null) {
            poiId = "";
        }
        eventMapBuilderNewBuilder.appendParam("poi_id", poiId);
        C160F c160f3 = this.i;
        if (c160f3 != null && (mutableLiveData = c160f3.f) != null && (value2 = mutableLiveData.getValue()) != null) {
            backendType = value2.getBackendType();
        } else {
            backendType = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_backend_type", backendType);
        eventMapBuilderNewBuilder.appendParam("poi_device_samecity", zLIZIZ ? 1 : 0);
        C160F c160f4 = this.i;
        if (c160f4 != null && (poiBundle3 = c160f4.g) != null && (str3 = poiBundle3.sessionId) != null) {
            str4 = str3;
        }
        eventMapBuilderNewBuilder.appendParam("poi_enter_id", str4);
        C160F c160f5 = this.i;
        if (c160f5 != null && (poiMapConstants$DistanceType = c160f5.f4221m) != null) {
            value = poiMapConstants$DistanceType.getValue();
        } else {
            value = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_device_distance_type", value);
        C160F c160f6 = this.i;
        if (c160f6 != null && (poiMapParams = c160f6.c) != null) {
            previousPage = poiMapParams.getPreviousPage();
        } else {
            previousPage = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_enter_page", previousPage);
        C160F c160f7 = this.i;
        if (c160f7 != null && (poiBundle2 = c160f7.g) != null) {
            str = poiBundle2.authorId;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", str);
        C160F c160f8 = this.i;
        if (c160f8 != null && (poiBundle = c160f8.g) != null) {
            str2 = poiBundle.awemeid;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str2);
        C160F c160f9 = this.i;
        if (c160f9 != null) {
            dValueOf = Double.valueOf(c160f9.l);
        }
        eventMapBuilderNewBuilder.appendParam("poi_device_distance_m", C160J.LIZJ(dValueOf));
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("click_map_poi_icon", mapBuilder);
    }

    public final void LJII() {
        LocationResult locationResult;
        MutableLiveData<Boolean> mutableLiveData;
        int i = this.s;
        if (i != 1) {
            if (i != 2) {
                MapBound mapBound = this.r;
                C160F c160f = this.i;
                if (c160f != null && (locationResult = c160f.d) != null && (mutableLiveData = c160f.o) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE) && this.q && mapBound != null) {
                    if (this.b) {
                        LIZJ(mapBound.getMaxLat(), mapBound.getMaxLng(), mapBound.getMinLat(), mapBound.getMinLng(), this.j, this.k, this.l, this.f11765m, DimensUtilKt.getDp(60));
                        return;
                    } else {
                        PoiCoordinate poiCoordinate = this.n;
                        LIZJ(poiCoordinate.LIZ, poiCoordinate.LIZIZ, locationResult.getLatitude(), locationResult.getLongitude(), this.j, this.k, this.l, this.f11765m, DimensUtilKt.getDp(60));
                        return;
                    }
                }
                return;
            }
            MapBound mapBound2 = this.f11766t;
            if (!this.q || mapBound2 == null) {
                return;
            }
            LIZJ(mapBound2.getMaxLat(), mapBound2.getMaxLng(), mapBound2.getMinLat(), mapBound2.getMinLng(), this.j, this.k, this.l, this.f11765m, DimensUtilKt.getDp(60));
            return;
        }
        MapBound mapBound3 = this.f11766t;
        if (!this.q || mapBound3 == null) {
            return;
        }
        int width = (getWidth() - this.l) - this.f11765m;
        int height = (getHeight() - this.j) - this.k;
        if (height > 0 && width / height > this.u / this.v) {
            int i2 = height / 8;
            LIZJ(mapBound3.getMaxLat(), mapBound3.getMaxLng(), mapBound3.getMinLat(), mapBound3.getMinLng(), this.j + i2, this.k + i2, this.l, this.f11765m, DimensUtilKt.getDp(60));
        } else {
            int i3 = width / 8;
            LIZJ(mapBound3.getMaxLat(), mapBound3.getMaxLng(), mapBound3.getMinLat(), mapBound3.getMinLng(), this.j, this.k, this.l + i3, this.f11765m + i3, DimensUtilKt.getDp(60));
        }
    }

    @Override // X.AbstractC207476160p, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ui.map.poi152", "com_ss_android_ugc_aweme_poi_ui_map_PoiMapLayoutOptimize_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final float LJFF(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        Paint paint = new Paint();
        paint.setTextSize(UIUtils.dip2Px(getContext(), 12.0f));
        Rect rect = new Rect();
        paint.getTextBounds(str, 0, str.length(), rect);
        int i = rect.bottom - rect.top;
        if (rect.right - rect.left > UIUtils.dip2Px(getContext(), 94.0f)) {
            i *= 2;
        }
        float fDip2Px = UIUtils.dip2Px(getContext(), 26.0f);
        return (fDip2Px / (i + fDip2Px)) / 2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.160w] */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.160G] */
    public PoiMapLayoutOptimize(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = (C160F) C0XUD.LIZ(context, C160F.class);
        this.j = DimensUtilKt.getDp(60);
        this.k = DimensUtilKt.getDp(60);
        this.l = DimensUtilKt.getDp(60);
        this.f11765m = DimensUtilKt.getDp(60);
        CoordinateConverter coordinateConverter = PoiCoordinate.LIZLLL;
        this.n = new C1489510oks().LIZ();
        this.w = new InterfaceC453820Hk9() { // from class: X.160w
            @Override // X.InterfaceC453820Hk9
            public final void LIZ(float f) {
                IMarker iMarker = this.LIZ.o;
                if (iMarker != null) {
                    iMarker.setRotateAngle(f);
                }
            }
        };
        this.x = new OnRoutePlannedListener.Base() { // from class: X.160G
            @Override // com.bytedane.aweme.map.api.OnRoutePlannedListener.Base, com.bytedane.aweme.map.api.OnRoutePlannedListener
            public final void onAllRoutePlanned(Map<RoutePlan, Integer> routePlans) {
                MutableLiveData<C160D> mutableLiveData;
                Intrinsics.checkNotNullParameter(routePlans, "routePlans");
                super.onAllRoutePlanned(routePlans);
                C160D c160d = new C160D(0);
                for (Map.Entry<RoutePlan, Integer> entry : routePlans.entrySet()) {
                    int i = C160H.LIZ[entry.getKey().ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i == 4) {
                                    c160d.LIZIZ = entry.getValue().intValue();
                                }
                            } else {
                                c160d.LIZJ = entry.getValue().intValue();
                            }
                        } else {
                            c160d.LIZ = entry.getValue().intValue();
                        }
                    } else {
                        c160d.LIZLLL = entry.getValue().intValue();
                    }
                }
                C160F c160f = this.LIZ.i;
                if (c160f != null && (mutableLiveData = c160f.q) != null) {
                    mutableLiveData.setValue(c160d);
                }
            }
        };
    }
}
