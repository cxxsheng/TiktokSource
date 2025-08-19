package com.bytedance.bdp.appbase.locate.map;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1803320wv1;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS72S0100000_35;
import Y.ATListenerS255S0000000_35;
import Y.ATListenerS641S0100000_35;
import android.app.Dialog;
import android.graphics.BitmapFactory;
import android.location.Location;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.permission.PermissionRequestCallback;
import com.bytedance.bdp.appbase.locate.map.BdpMapActivity;
import com.bytedance.bdp.appbase.view.ImmersedStatusBarHelper;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.service.plug.map.model.BdpLatLng;
import com.bytedance.bdp.service.plug.map.model.BdpMap;
import com.bytedance.bdp.service.plug.map.model.BdpMarkerOptions;
import com.bytedance.bdp.serviceapi.defaults.map.BdpMapService;
import com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionResult;
import com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;

/* loaded from: classes30.dex */
public class BdpMapActivity extends AppCompatActivity implements BdpMap.GeocoderSearchedListener, BdpMap.RegeocodeSearchedListener {
    public View a;
    public ImageView b;
    public ImageView c;
    public TextView d;
    public TextView e;
    public TextView f;
    public TextView g;
    public Dialog h;
    public String i;
    public String j;
    public Double k;
    public Double l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f7428m;
    public BdpLatLng n;
    public BdpLatLng o;
    public C1803320wv1 p;
    public C1803320wv1 q;
    public Location r;

    /* renamed from: t, reason: collision with root package name */
    public BdpMap f7429t;
    public int s = 18;
    public final ATListenerS255S0000000_35 u = new ATListenerS255S0000000_35(0);

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        this.f7429t.onPause();
        this.f7429t.stopLocation();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        this.f7429t.onDestroy();
        this.f7429t.stopLocation();
        this.f7429t = null;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        this.f7429t.onResume();
        try {
            this.f7429t.startLocation();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.loc7.map.BdpMapActivity", "com_bytedance_bdp_appbase_locate_map_BdpMapActivity__onResume$___twin___", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bd.app.loc7.map.BdpMapActivity", "com_bytedance_bdp_appbase_locate_map_BdpMapActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.bd.app.loc7.map.BdpMapActivity", "com_bytedance_bdp_appbase_locate_map_BdpMapActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void initEndPointUnified() {
        this.o = new BdpLatLng(this.l.doubleValue(), this.k.doubleValue());
        this.f7429t.moveCameraToLatLng(new BdpLatLng(this.l.doubleValue(), this.k.doubleValue()));
        addDestinationMaker(this.o);
        if (TextUtils.isEmpty(this.j) && TextUtils.isEmpty(this.i)) {
            UIUtils.setViewVisibility(this.d, 8);
            UIUtils.setViewVisibility(this.e, 8);
            UIUtils.setViewVisibility(this.f, 8);
        } else {
            if (!TextUtils.isEmpty(this.j)) {
                this.d.setText(this.j);
                UIUtils.setViewVisibility(this.d, 0);
            }
            if (!TextUtils.isEmpty(this.i)) {
                this.e.setText(this.i);
                UIUtils.setViewVisibility(this.e, 0);
            }
            UIUtils.setViewVisibility(this.f, 8);
        }
        this.f7429t.setScale(this.s);
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.f7429t.onSaveInstanceState(bundle);
    }

    public final void addDestinationMaker(BdpLatLng bdpLatLng) {
        this.f7429t.moveCameraToLatLng(bdpLatLng);
        BdpMap bdpMap = this.f7429t;
        BdpMarkerOptions bdpMarkerOptions = new BdpMarkerOptions();
        bdpMarkerOptions.position(bdpLatLng);
        bdpMarkerOptions.icon(BitmapFactory.decodeResource(getResources(), R.drawable.__res_0x7f0809db));
        bdpMap.addMarker(bdpMarkerOptions);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        BdpMapService bdpMapService = (BdpMapService) BdpManager.getInst().getService(BdpMapService.class);
        if (bdpMapService == null) {
            finish();
            return;
        }
        BdpMap bdpMapCreateMapInstance = bdpMapService.createMapInstance(null);
        this.f7429t = bdpMapCreateMapInstance;
        if (bdpMapCreateMapInstance == null) {
            finish();
            return;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d058c);
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.bu0);
        this.f7429t.setOnLocationChangedListener(new BdpMap.OnLocateChangeListener() { // from class: X.0wvF
            @Override // com.bytedance.bdp.service.plug.map.model.BdpMap.OnLocateChangeListener
            public final void onLocationChanged(Location location, String str) {
                if (location != null && location.getLatitude() != 0.0d && location.getLongitude() != 0.0d) {
                    BdpMapActivity bdpMapActivity = this.LIZ;
                    bdpMapActivity.r = location;
                    if (bdpMapActivity.n == null) {
                        bdpMapActivity.n = new BdpLatLng(location.getLatitude(), location.getLongitude());
                        BdpMapActivity bdpMapActivity2 = this.LIZ;
                        if (bdpMapActivity2.f7428m) {
                            bdpMapActivity2.f7429t.showLocateBluePoint(location);
                            BdpMapActivity bdpMapActivity3 = this.LIZ;
                            bdpMapActivity3.f7429t.moveCameraToLatLng(bdpMapActivity3.n);
                            this.LIZ.f7429t.setScale(r0.s);
                            if (!Objects.equals(this.LIZ.b.getDrawable().getCurrent().getConstantState(), ContextCompat.getDrawable(this.LIZ, R.drawable.__res_0x7f0809de).getConstantState())) {
                                this.LIZ.b.setImageResource(R.drawable.__res_0x7f0809de);
                            }
                        }
                    } else if (bdpMapActivity.f7428m) {
                        bdpMapActivity.n = new BdpLatLng(location.getLatitude(), location.getLongitude());
                        this.LIZ.f7429t.showLocateBluePoint(location);
                    }
                    BdpMapActivity bdpMapActivity4 = this.LIZ;
                    if (bdpMapActivity4.f7428m) {
                        bdpMapActivity4.f7428m = false;
                    }
                    bdpMapActivity4.p = new C1803320wv1(str, bdpMapActivity4.n);
                }
            }
        });
        View viewCreateMapView = this.f7429t.createMapView(this);
        this.f7429t.onActivityCreated(bundle);
        viewGroup.addView(viewCreateMapView, 0, new RelativeLayout.LayoutParams(-1, -1));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewGroup, new ATListenerS641S0100000_35(this, 4));
        ImmersedStatusBarHelper.ImmersedStatusBarConfig immersedStatusBarConfig = new ImmersedStatusBarHelper.ImmersedStatusBarConfig();
        immersedStatusBarConfig.setFitsSystemWindows(true);
        immersedStatusBarConfig.setStatusBarColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00717171"));
        new ImmersedStatusBarHelper(this, immersedStatusBarConfig).setup(false);
        if (getIntent() != null) {
            this.j = getIntent().getStringExtra("name");
            this.i = getIntent().getStringExtra("address");
            this.l = Double.valueOf(getIntent().getDoubleExtra("latitude", 0.0d));
            this.k = Double.valueOf(getIntent().getDoubleExtra("longitude", 0.0d));
            int intExtra = getIntent().getIntExtra("scale", 18);
            this.s = intExtra;
            if (intExtra >= 18) {
                this.s = 18;
            } else if (intExtra <= 5) {
                this.s = 5;
            }
        }
        this.a = findViewById(R.id.buj);
        this.b = (ImageView) findViewById(R.id.buu);
        this.c = (ImageView) findViewById(R.id.buw);
        this.d = (TextView) findViewById(R.id.buv);
        this.e = (TextView) findViewById(R.id.bug);
        this.f = (TextView) findViewById(R.id.bux);
        UIUtils.setViewVisibility(this.d, 8);
        UIUtils.setViewVisibility(this.e, 8);
        UIUtils.setViewVisibility(this.f, 0);
        this.f.setText(getResources().getString(R.string.__res_0x7f110c9f));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, new ACListenerS40S0100000_2(this, 8));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.b, new ACListenerS72S0100000_35(this, 3));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.b, this.u);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.c, new ACListenerS72S0100000_35(this, 4));
        LinkedHashSet<String> linkedHashSet = new LinkedHashSet<>();
        linkedHashSet.add("android.permission.ACCESS_COARSE_LOCATION");
        linkedHashSet.add("android.permission.ACCESS_FINE_LOCATION");
        ((BdpPermissionService) BdpManager.getInst().getService(BdpPermissionService.class)).requestPermissions(this, linkedHashSet, new PermissionRequestCallback() { // from class: X.0wum
            @Override // com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction
            public final void onGranted() {
                try {
                    this.LIZ.f7429t.setScale(r0.s);
                    this.LIZ.initEndPointUnified();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.app.loc7.map.BdpMapActivity$3", "onGranted", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.e("BdpMapActivity", "", e);
                }
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction
            public final void onDenied(List<BdpPermissionResult> list) {
                this.LIZ.f7429t.setScale(r0.s);
                this.LIZ.initEndPointUnified();
            }
        }, "bpea-miniapp_BdpMacActivity_permission");
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap.GeocoderSearchedListener
    public final void onGeocoderSearchedListener(boolean z, BdpLatLng bdpLatLng) {
        if (!z) {
            return;
        }
        this.l = Double.valueOf(bdpLatLng.latitude);
        this.k = Double.valueOf(bdpLatLng.longitude);
        BdpLatLng bdpLatLng2 = new BdpLatLng(this.l.doubleValue(), this.k.doubleValue());
        this.o = bdpLatLng2;
        addDestinationMaker(bdpLatLng2);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap.RegeocodeSearchedListener
    public final void onRegeocodeSearchedListener(boolean z, String str, String str2) {
        if (!z) {
            return;
        }
        this.d.setText(str);
        this.e.setText(str2);
        UIUtils.setViewVisibility(this.d, 0);
        UIUtils.setViewVisibility(this.e, 0);
        UIUtils.setViewVisibility(this.f, 8);
    }
}
