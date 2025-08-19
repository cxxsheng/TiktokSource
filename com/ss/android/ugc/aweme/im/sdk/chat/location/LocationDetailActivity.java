package com.ss.android.ugc.aweme.im.sdk.chat.location;

import X.AbstractActivityC207510161x;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1707880uR5;
import X.C1720800ulv;
import X.C1740710vI2;
import X.C207501161o;
import X.C2288508rA;
import X.InterfaceC1847080y3b;
import X.InterfaceC20784116Eq;
import Y.ACListenerS54S0100000_17;
import Y.AObjectS179S0100000_42;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.commerce.base.richtext.SpanUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aha.util.Coordinate;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedane.aweme.map.api.data.MyLocationChangeListener;
import com.bytedane.aweme.map.api.data.MyLocationConfig;
import com.bytedane.aweme.map.api.data.SimpleLatLng;
import com.bytedane.aweme.map.api.service.IMapStrategy;
import com.bytedane.aweme.map.api.service.MarkerClickListener;
import com.common.utils.UExKt;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemepaas_adapt.IIMLocationDefaultServiceImpl;
import com.ss.android.ugc.aweme.awemepaas_adapt.IIMLocationService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.sdk.chat.location.LocationDetailActivity;
import com.ss.android.ugc.aweme.im.sdk.chat.location.utils.LocationPermissionUtil;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.poi.PoiABTestServiceImpl;
import com.ss.android.ugc.aweme.poi.PoiRequestApiServiceImpl;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.model.PoiDetail;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class LocationDetailActivity extends AbstractActivityC207510161x {
    public static final /* synthetic */ int v = 0;
    public DmtStatusView f;
    public ImTextTitleBar g;
    public TextView h;
    public TextView i;
    public TextView j;
    public ImageView k;
    public double l;

    /* renamed from: m, reason: collision with root package name */
    public double f10649m;
    public String n;
    public String o;
    public String p;
    public String q;
    public double r;
    public double s;
    public Map<Integer, View> e = new LinkedHashMap();

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f10650t = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 330));
    public final Lazy u = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 333));

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity
    public final String pageTag() {
        return "LocationDetailActivity";
    }

    @Override // X.AbstractActivityC207510161x, com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
        LocationPermissionUtil.LIZ.getClass();
        try {
            if (ContextCompat.checkSelfPermission(C1740710vI2.LIZJ(), "android.permission.ACCESS_FINE_LOCATION") == 0) {
                Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(getResources(), R.drawable.im_ic_current_location_arrow);
                IMapStrategy iMapStrategy = this.d;
                if (iMapStrategy != null) {
                    iMapStrategy.setMyLocationConfig(new MyLocationConfig(5, true, true, bitmapDecodeResource, TuplesKt.to(Float.valueOf(0.5f), Float.valueOf(0.5f)), 0, Color.argb(38, 254, 44, 85), 0.0f, 2000L, new MyLocationChangeListener() { // from class: X.161q
                        @Override // com.bytedane.aweme.map.api.data.MyLocationChangeListener
                        public final void onMyLocationChange(SimpleLatLng newLocation) {
                            Intrinsics.checkNotNullParameter(newLocation, "newLocation");
                            LocationDetailActivity locationDetailActivity = this.LIZ;
                            locationDetailActivity.r = newLocation.lat;
                            locationDetailActivity.s = newLocation.lng;
                        }
                    }, false));
                    return;
                }
                return;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.cha.loc2.ut.loc29", "hape", "java/lang/Throwable", ProfileManager.VERSION);
        }
        TextView textView = this.h;
        if (textView != null) {
            C1707880uR5.LIZLLL(textView);
        }
    }

    @Override // X.AbstractActivityC207510161x, com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        IMapStrategy iMapStrategy = this.d;
        if (iMapStrategy != null) {
            iMapStrategy.setMyLocationConfig(new MyLocationConfig(0, false, true, null, TuplesKt.to(Float.valueOf(0.5f), Float.valueOf(0.5f)), 0, 0, 0.0f, 60000L, null, false));
        }
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.cha.loc2.LocationDetailActivity", "com_ss_android_ugc_aweme_im_sdk_chat_location_LocationDetailActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.sd.cha.loc2.LocationDetailActivity", "com_ss_android_ugc_aweme_im_sdk_chat_location_LocationDetailActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void Z3(PoiDetail poiDetail) {
        String backendType;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "location_card");
        eventMapBuilderNewBuilder.appendParam("poi_id", this.n);
        if (poiDetail != null) {
            backendType = poiDetail.getBackendType();
        } else {
            backendType = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_backend_type", backendType);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_location_card_navigation", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.sdk.chat.location.LocationDetailActivity", "com.ss.android.ugc.aweme.im.sdk.chat.location.LocationDetailActivity", "mobClickNaviEvent", "(Lcom/ss/android/ugc/aweme/poi/model/PoiDetail;)V", "0");
    }

    public final View _$_findCachedViewById(int i) {
        if (this.e == null) {
            this.e = new LinkedHashMap();
        }
        View viewFindViewById = this.e.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.e.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    public final void c4(LocationResult locationResult) {
        String str = "";
        if (locationResult != null) {
            double dLJLILLLLZI = PoiServiceImpl.LLJJJJLIIL().LJLILLLLZI(locationResult.getLatitude(), locationResult.getLongitude(), this.l, this.f10649m);
            if (dLJLILLLLZI <= 50.0d && dLJLILLLLZI > 0.0d) {
                String strLLJJ = PoiServiceImpl.LLJJJJLIIL().LLJJ(this, dLJLILLLLZI);
                SpanUtils spanUtilsWith = SpanUtils.with((TextView) _$_findCachedViewById(R.id.k_o));
                spanUtilsWith.append(strLLJJ);
                spanUtilsWith.LJIIIZ = (int) UIUtils.sp2px(this, 12.0f);
                spanUtilsWith.LJIIJ = false;
                spanUtilsWith.append("  |  ");
                spanUtilsWith.LJIIIZ = (int) UIUtils.sp2px(this, 10.0f);
                spanUtilsWith.LJIIJ = false;
                spanUtilsWith.LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0600f3);
                spanUtilsWith.LJIILIIL = 2;
                String str2 = this.p;
                if (str2 != null) {
                    str = str2;
                }
                spanUtilsWith.append(str);
                spanUtilsWith.LJIIIZ = (int) UIUtils.sp2px(this, 12.0f);
                spanUtilsWith.LJIIJ = false;
                spanUtilsWith.create();
                return;
            }
        }
        TextView textView = (TextView) _$_findCachedViewById(R.id.k_o);
        if (textView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(this.p);
            textView.setText(StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void X3(com.ss.android.ugc.aweme.poi.model.PoiDetail r9) {
        /*
            Method dump skipped, instructions count: 479
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.location.LocationDetailActivity.X3(com.ss.android.ugc.aweme.poi.model.PoiDetail):void");
    }

    @Override // X.AbstractActivityC207510161x, com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        TextView textView;
        TextView textView2;
        IIMLocationService iIMLocationServiceLIZIZ;
        ViewGroup rightView;
        String name = LocationDetailActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d1b83);
        this.l = getIntent().getDoubleExtra("latitude", 0.0d);
        this.f10649m = getIntent().getDoubleExtra("longitude", 0.0d);
        this.n = getIntent().getStringExtra("poi_id");
        this.o = getIntent().getStringExtra("poi_name");
        this.p = getIntent().getStringExtra("poi_address");
        this.q = getIntent().getStringExtra("enter_method");
        this.g = (ImTextTitleBar) findViewById(R.id.k_h_res_0x7f0a4c96);
        this.h = (TextView) findViewById(R.id.k_y);
        ImTextTitleBar imTextTitleBar = this.g;
        if (imTextTitleBar != null && (rightView = imTextTitleBar.getRightView()) != null) {
            rightView.setVisibility(8);
        }
        ImTextTitleBar imTextTitleBar2 = this.g;
        if (imTextTitleBar2 != null) {
            imTextTitleBar2.setOnTitleBarClickListener(new InterfaceC1847080y3b() { // from class: X.161r
                @Override // X.InterfaceC1847080y3b
                public final void LIZ() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void R3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void S3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void T3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void U3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void V3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void W3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void X3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void Y3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final void LIZIZ() {
                    this.LIZ.finish();
                }
            });
        }
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.k_5);
        Coordinate coordinate = Coordinate.INSTANCE;
        double[] dArrGcj02ToWGS84 = coordinate.gcj02ToWGS84(this.f10649m, this.l);
        IMapStrategy iMapStrategy = this.d;
        if (iMapStrategy != null) {
            IMapStrategy.DefaultImpls.init$default(iMapStrategy, new SimpleLatLng(dArrGcj02ToWGS84[1], dArrGcj02ToWGS84[0]), Float.valueOf(16.9f), null, "im", 4, null);
        }
        IMapStrategy iMapStrategy2 = this.d;
        if (iMapStrategy2 != null) {
            Intrinsics.checkNotNull(viewGroup);
            iMapStrategy2.attachToParentView(viewGroup);
        }
        IMapStrategy iMapStrategy3 = this.d;
        if (iMapStrategy3 != null) {
            iMapStrategy3.setZoomControlsEnabled(false);
        }
        TextView textView3 = this.h;
        if (textView3 != null) {
            C1720800ulv.LIZIZ(textView3);
        }
        TextView textView4 = this.h;
        if (textView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, new ACListenerS54S0100000_17(this, 14));
        }
        if (viewGroup != null) {
            TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.161n
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    IMapStrategy iMapStrategy4 = this.a.d;
                    if (iMapStrategy4 != null) {
                        iMapStrategy4.setZoomControlsEnabled(false);
                    }
                    IMapStrategy iMapStrategy5 = this.a.d;
                    if (iMapStrategy5 != null) {
                        iMapStrategy5.setGestureScaleByMapCenter(true);
                    }
                    IMapStrategy iMapStrategy6 = this.a.d;
                    if (iMapStrategy6 != null) {
                        iMapStrategy6.setLogoBottomMargin(UExKt.LIZIZ(20));
                    }
                }
            });
        }
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(BitmapFactory.decodeResource(getResources(), R.drawable.im_ic_location_marker), UExKt.LIZIZ(48), UExKt.LIZIZ(48), true);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, "createScaledBitmap(...)");
        double[] dArrGcj02ToWGS842 = coordinate.gcj02ToWGS84(this.f10649m, this.l);
        IMapStrategy iMapStrategy4 = this.d;
        if (iMapStrategy4 != null) {
            iMapStrategy4.addMarker(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, dArrGcj02ToWGS842[1], dArrGcj02ToWGS842[0], 1.0f, (MarkerClickListener) null);
        }
        if (PoiABTestServiceImpl.LJ().LIZLLL()) {
            this.f = (DmtStatusView) findViewById(R.id.k_4);
            ((ViewStub) findViewById(R.id.k_s)).inflate();
            if (StringUtilsKt.isNonNullOrEmpty(this.n)) {
                ((C207501161o) this.f10650t.getValue()).b.observe(this, new C2288508rA(new ALambdaS926S0100000_42(this, 265)));
                ((C207501161o) this.f10650t.getValue()).a.observe(this, new AObjectS179S0100000_42(this, 89));
                final C207501161o c207501161o = (C207501161o) this.f10650t.getValue();
                String poiId = this.n;
                Intrinsics.checkNotNull(poiId);
                c207501161o.getClass();
                Intrinsics.checkNotNullParameter(poiId, "poiId");
                c207501161o.a.setValue(1);
                PoiRequestApiServiceImpl.LJIIL().LJIIJ(poiId, new InterfaceC20784116Eq() { // from class: X.161m
                    @Override // X.InterfaceC20784116Eq
                    public final void LIZ(Throwable throwable) {
                        Intrinsics.checkNotNullParameter(throwable, "throwable");
                        c207501161o.b.setValue(new C207506161t(null, 1));
                        c207501161o.a.setValue(0);
                    }

                    @Override // X.InterfaceC20784116Eq
                    public final void LIZIZ(PoiDetail poiDetail) {
                        if (poiDetail != null) {
                            c207501161o.b.setValue(new C207506161t(poiDetail, 2));
                        }
                        c207501161o.a.setValue(0);
                    }
                });
            } else {
                X3(null);
            }
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(_$_findCachedViewById(R.id.k_t), new View.OnTouchListener() { // from class: X.161s
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return true;
                }
            });
        } else {
            ((ViewStub) findViewById(R.id.k_r)).inflate();
            this.i = (TextView) findViewById(R.id.k_0);
            this.j = (TextView) findViewById(R.id.k_x);
            this.k = (ImageView) findViewById(R.id.k_1);
            String str = this.o;
            if (str != null && str.length() != 0 && (textView2 = this.i) != null) {
                textView2.setText(this.o);
            }
            String str2 = this.p;
            if (str2 != null && str2.length() != 0 && (textView = this.j) != null) {
                textView.setText(this.p);
            }
            ImageView imageView = this.k;
            if (imageView != null) {
                C1720800ulv.LIZIZ(imageView);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS54S0100000_17(this, 15));
            }
            a4(null, this.q);
        }
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IIMLocationService.class, false);
        if (serviceFromMap != null) {
            iIMLocationServiceLIZIZ = (IIMLocationService) serviceFromMap;
        } else {
            iIMLocationServiceLIZIZ = IIMLocationDefaultServiceImpl.LIZIZ();
        }
        _$_findCachedViewById(R.id.k_w);
        iIMLocationServiceLIZIZ.LIZ();
    }

    public final void a4(PoiDetail poiDetail, String str) {
        String backendType;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "chat");
        eventMapBuilderNewBuilder.appendParam("poi_id", this.n);
        if (poiDetail != null) {
            backendType = poiDetail.getBackendType();
        } else {
            backendType = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_backend_type", backendType);
        eventMapBuilderNewBuilder.appendParam("enter_method", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_location_card_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.sdk.chat.location.LocationDetailActivity", "com.ss.android.ugc.aweme.im.sdk.chat.location.LocationDetailActivity", "mobEnterCardEvent", "(Lcom/ss/android/ugc/aweme/poi/model/PoiDetail;Ljava/lang/String;)V", "0");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), LocationDetailActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public final View Y3(String str, boolean z) {
        AppCompatTextView appCompatTextView;
        int i;
        int i2;
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.__res_0x7f0d1a61, (ViewGroup) null);
        viewInflate.setTag(Boolean.valueOf(z));
        if ((viewInflate instanceof DmtTextView) && (appCompatTextView = (AppCompatTextView) viewInflate) != null) {
            appCompatTextView.setText(str);
            Context context = appCompatTextView.getContext();
            if (z) {
                i = R.color.__res_0x7f060156;
            } else {
                i = R.color.TextReverse3;
            }
            appCompatTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i));
            if (z) {
                i2 = R.drawable.__res_0x7f080ba3;
            } else {
                i2 = R.drawable.__res_0x7f080ba2;
            }
            appCompatTextView.setBackgroundResource(i2);
        }
        Intrinsics.checkNotNull(viewInflate);
        return viewInflate;
    }
}
