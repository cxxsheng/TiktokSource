package com.minigame.merge.miniapp.map;

import X.C0JHA;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1803330wv2;
import X.C492520JDb;
import X.C492540JDd;
import X.C496360JRv;
import X.InterfaceC1803280wux;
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
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.location.BdpMapService;
import com.byted.mgl.merge.service.api.privacy.IMglPrivacyService;
import com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener;
import com.byted.mgl.merge.service.api.privacy.permission.PermitResult;
import com.byted.mgl.merge.service.model.BdpLatLng;
import com.byted.mgl.merge.service.model.BdpMap;
import com.byted.mgl.merge.service.model.BdpMarkerOptions;
import com.byted.mgl.merge.service.util.privacy.PrivacyTokenUtil;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.minigame.merge.miniapp.map.AppbrandMapActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.tt.miniapphost.AppBrandLogger;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;

/* loaded from: classes30.dex */
public class AppbrandMapActivity extends C0JHA implements BdpMap.GeocoderSearchedListener, BdpMap.RegeocodeSearchedListener, InterfaceC1803280wux {
    public View f;
    public ImageView g;
    public ImageView h;
    public TextView i;
    public TextView j;
    public TextView k;
    public TextView l;

    /* renamed from: m, reason: collision with root package name */
    public Dialog f8308m;
    public View n;
    public String o;
    public String p;
    public Double q;
    public Double r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public BdpLatLng f8309t;
    public BdpLatLng u;
    public C1803330wv2 v;
    public C1803330wv2 w;
    public Location x;
    public BdpMap z;
    public int y = 18;
    public final ATListenerS255S0000000_35 A = new ATListenerS255S0000000_35(1);

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        this.z.onPause();
        this.z.stopLocation();
    }

    @Override // X.C0JHA, X.AbstractActivityC494880JMd, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        this.z.onDestroy();
        this.z.stopLocation();
        this.z = null;
    }

    @Override // X.C0JHA, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        this.z.onResume();
        this.z.startLocation();
    }

    @Override // X.AbstractActivityC494880JMd, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // X.C0JHA, X.AbstractActivityC494880JMd, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.mi.me.m.map.app64", "com_minigame_merge_miniapp_map_AppbrandMapActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.mi.me.m.map.app64", "com_minigame_merge_miniapp_map_AppbrandMapActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void initEndPointUnified() {
        this.u = new BdpLatLng(this.r.doubleValue(), this.q.doubleValue());
        this.z.moveCameraToLatLng(new BdpLatLng(this.r.doubleValue(), this.q.doubleValue()));
        addDestinationMaker(this.u);
        if (TextUtils.isEmpty(this.p) && TextUtils.isEmpty(this.o)) {
            C496360JRv.LJIJJ(this.i, 8);
            C496360JRv.LJIJJ(this.j, 8);
            C496360JRv.LJIJJ(this.k, 8);
        } else {
            if (!TextUtils.isEmpty(this.p)) {
                this.i.setText(this.p);
                C496360JRv.LJIJJ(this.i, 0);
            }
            if (!TextUtils.isEmpty(this.o)) {
                this.j.setText(this.o);
                C496360JRv.LJIJJ(this.j, 0);
            }
            C496360JRv.LJIJJ(this.k, 8);
        }
        this.z.setScale(this.y);
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.z.onSaveInstanceState(bundle);
    }

    public final void addDestinationMaker(BdpLatLng bdpLatLng) {
        this.z.moveCameraToLatLng(bdpLatLng);
        BdpMap bdpMap = this.z;
        BdpMarkerOptions bdpMarkerOptions = new BdpMarkerOptions();
        bdpMarkerOptions.position(bdpLatLng);
        bdpMarkerOptions.icon(BitmapFactory.decodeResource(getResources(), R.drawable.__res_0x7f08483f));
        bdpMap.addMarker(bdpMarkerOptions);
    }

    @Override // X.C0JHA, X.AbstractActivityC494880JMd, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d2597);
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.noz);
        BdpMap bdpMapCreateMapInstance = ((BdpMapService) BdpManager.getInst().getService(BdpMapService.class)).createMapInstance();
        this.z = bdpMapCreateMapInstance;
        if (bdpMapCreateMapInstance == null) {
            finish();
            return;
        }
        try {
            String stringExtra = getIntent().getStringExtra("uniqueId");
            if (stringExtra != null) {
                BdpAppContext appContextByUniqueId = AppContextManager.getAppContextByUniqueId(stringExtra);
                if (appContextByUniqueId == null) {
                    finish();
                    return;
                }
                this.z.setHasGrantLocatingPermission(((AuthorizationService) appContextByUniqueId.getService(AuthorizationService.class)).getAuthorizeManager().isGranted(MiniGamePermissions.LOCATION));
                this.z.setOnLocationChangedListener(new BdpMap.OnLocateChangeListener() { // from class: X.0wuv
                    @Override // com.byted.mgl.merge.service.model.BdpMap.OnLocateChangeListener
                    public final void onLocationChanged(Location location, String str) {
                        if (location != null && location.getLatitude() != 0.0d && location.getLongitude() != 0.0d) {
                            AppbrandMapActivity appbrandMapActivity = this.LIZ;
                            appbrandMapActivity.x = location;
                            if (appbrandMapActivity.f8309t == null) {
                                appbrandMapActivity.f8309t = new BdpLatLng(location.getLatitude(), location.getLongitude());
                                AppbrandMapActivity appbrandMapActivity2 = this.LIZ;
                                if (appbrandMapActivity2.s) {
                                    appbrandMapActivity2.z.showLocateBluePoint(location);
                                    AppbrandMapActivity appbrandMapActivity3 = this.LIZ;
                                    appbrandMapActivity3.z.moveCameraToLatLng(appbrandMapActivity3.f8309t);
                                    this.LIZ.z.setScale(r0.y);
                                    if (!Objects.equals(this.LIZ.g.getDrawable().getCurrent().getConstantState(), ResUtils.getDrawable(this.LIZ, R.drawable.__res_0x7f084844).getConstantState())) {
                                        this.LIZ.g.setImageResource(R.drawable.__res_0x7f084844);
                                    }
                                }
                            } else if (appbrandMapActivity.s) {
                                appbrandMapActivity.f8309t = new BdpLatLng(location.getLatitude(), location.getLongitude());
                                this.LIZ.z.showLocateBluePoint(location);
                            }
                            AppbrandMapActivity appbrandMapActivity4 = this.LIZ;
                            if (appbrandMapActivity4.s) {
                                appbrandMapActivity4.s = false;
                            }
                            appbrandMapActivity4.v = new C1803330wv2(str, appbrandMapActivity4.f8309t);
                        }
                    }
                });
                View viewCreateMapView = this.z.createMapView(this);
                this.n = viewCreateMapView;
                this.z.onActivityCreated(bundle);
                viewGroup.addView(viewCreateMapView, 0, new RelativeLayout.LayoutParams(-1, -1));
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewGroup, new ATListenerS641S0100000_35(this, 7));
                C492520JDb c492520JDb = new C492520JDb();
                c492520JDb.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#717171");
                new C492540JDd(this, c492520JDb).LIZIZ(false);
                if (getIntent() != null) {
                    this.p = getIntent().getStringExtra("name");
                    this.o = getIntent().getStringExtra("address");
                    this.r = Double.valueOf(getIntent().getDoubleExtra("latitude", 0.0d));
                    this.q = Double.valueOf(getIntent().getDoubleExtra("longitude", 0.0d));
                    int intExtra = getIntent().getIntExtra("scale", 18);
                    this.y = intExtra;
                    if (intExtra >= 18) {
                        this.y = 18;
                    } else if (intExtra <= 5) {
                        this.y = 5;
                    }
                }
                this.f = findViewById(R.id.nnw);
                this.g = (ImageView) findViewById(R.id.nn5);
                this.h = (ImageView) findViewById(R.id.nn7);
                this.i = (TextView) findViewById(R.id.nn6);
                this.j = (TextView) findViewById(R.id.nnu);
                this.k = (TextView) findViewById(R.id.nn8);
                C496360JRv.LJIJJ(this.i, 8);
                C496360JRv.LJIJJ(this.j, 8);
                C496360JRv.LJIJJ(this.k, 0);
                this.k.setText(getResources().getString(R.string.__res_0x7f115b84));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f, new ACListenerS40S0100000_2(this, 1235));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.g, new ACListenerS72S0100000_35(this, 25));
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.g, this.A);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.h, new ACListenerS72S0100000_35(this, 26));
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                linkedHashSet.add("android.permission.ACCESS_COARSE_LOCATION");
                linkedHashSet.add("android.permission.ACCESS_FINE_LOCATION");
                ((IMglPrivacyService) BdpManager.getInst().getService(IMglPrivacyService.class)).getPermissionDelegate().requestPermissions(this, PrivacyTokenUtil.INSTANCE.getPermitToken("pe.loc.map"), linkedHashSet, new AbsPermitListener() { // from class: X.0wuw
                    @Override // com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener
                    public final void onGranted() {
                        try {
                            this.LIZ.z.setScale(r0.y);
                            this.LIZ.initEndPointUnified();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.mi.me.m.map.AppbrandMapActivity$4", "onGranted", "java/lang/Exception", ProfileManager.VERSION);
                            AppBrandLogger.e("tmg_AppbrandMapActivity", "", e);
                        }
                    }

                    @Override // com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener
                    public final void onDenied(List<PermitResult> list) {
                        this.LIZ.z.setScale(r0.y);
                        this.LIZ.initEndPointUnified();
                    }
                });
                return;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.map.app64", "com_minigame_merge_miniapp_map_AppbrandMapActivity__onCreate$___twin___", "java/lang/Exception", ProfileManager.VERSION);
        }
        finish();
    }

    @Override // X.InterfaceC1803280wux
    public final boolean isInBackArea(float f, float f2) {
        if (f > this.f.getLeft() && f < this.f.getRight() && f2 > this.f.getTop() && f2 < this.f.getBottom()) {
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.byted.mgl.merge.service.model.BdpMap.GeocoderSearchedListener
    public final void onGeocoderSearchedListener(boolean z, BdpLatLng bdpLatLng) {
        if (!z) {
            return;
        }
        this.r = Double.valueOf(bdpLatLng.latitude);
        this.q = Double.valueOf(bdpLatLng.longitude);
        if (this.u == null) {
            this.u = new BdpLatLng(this.r.doubleValue(), this.q.doubleValue());
        } else {
            this.u = new BdpLatLng(this.r.doubleValue(), this.q.doubleValue());
        }
        addDestinationMaker(this.u);
    }

    @Override // com.byted.mgl.merge.service.model.BdpMap.RegeocodeSearchedListener
    public final void onRegeocodeSearchedListener(boolean z, String str, String str2) {
        if (!z) {
            return;
        }
        this.i.setText(str);
        this.j.setText(str2);
        C496360JRv.LJIJJ(this.i, 0);
        C496360JRv.LJIJJ(this.j, 0);
        C496360JRv.LJIJJ(this.k, 8);
    }
}
