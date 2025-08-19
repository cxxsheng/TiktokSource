package com.tt.miniapp.map;

import X.C0XNL;
import X.C1261510ip8;
import X.C1261570ipE;
import android.app.Dialog;
import android.graphics.BitmapFactory;
import android.location.Location;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.service.plug.map.model.BdpLatLng;
import com.bytedance.bdp.service.plug.map.model.BdpMap;
import com.bytedance.bdp.service.plug.map.model.BdpMarkerOptions;
import com.bytedance.bdp.serviceapi.defaults.map.BdpMapService;
import com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionResult;
import com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionService;
import com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.activity.TriggerMiniAppOnStopBaseActivity;
import com.tt.miniapp.container.ImmersedStatusBarHelper;
import com.tt.miniapp.map.model.ThirdMapModel;
import com.tt.miniapp.map.utils.MapUtils;
import com.tt.miniapp.maplocate.IMapSwipeback;
import defpackage.v2;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;

/* loaded from: classes30.dex */
public class AppbrandMapActivity extends TriggerMiniAppOnStopBaseActivity implements BdpMap.GeocoderSearchedListener, BdpMap.RegeocodeSearchedListener, IMapSwipeback {
    public boolean isClickPosition;
    public TextView mAddress;
    public View mBack;
    public String mDestinationAddress;
    public Double mDestinationLat;
    public Double mDestinationLon;
    public String mDestinationName;
    public Dialog mDialog;
    public ThirdMapModel mEndModel;
    public BdpLatLng mEndPoint;
    public ImmersedStatusBarHelper mImmersedStatusBarHelper;
    public Location mLastLocatingLocation;
    public TextView mLocating;
    public ImageView mLocation;
    public int mLocationErrorCode;
    public TextView mLocationName;
    public BdpMap mMapInstance;
    public ImageView mNav;
    public BdpLatLng mOriginPoint;
    public TextView mShowLines;
    public ThirdMapModel mStartModel;
    public View mapView;
    public int mScale = 18;
    public final View.OnTouchListener mOnTouchListener = new View.OnTouchListener() { // from class: com.tt.miniapp.map.AppbrandMapActivity.7
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1 && action != 3) {
                    return false;
                }
                view.setAlpha(1.0f);
                return false;
            }
            view.setAlpha(0.5f);
            return false;
        }
    };

    public boolean com_tt_miniapp_map_AppbrandMapActivity__onKeyDown$___twin___(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void com_tt_miniapp_map_AppbrandMapActivity__onStart$___twin___() {
        super.onStart();
    }

    public void com_tt_miniapp_map_AppbrandMapActivity__onStop$___twin___() {
        super.onStop();
    }

    @Override // com.tt.miniapp.activity.TriggerMiniAppOnStopBaseActivity, com.tt.miniapp.view.swipeback.SwipeBackActivity, com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        com_tt_miniapp_map_AppbrandMapActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(this, bundle);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return com_tt_miniapp_map_AppbrandMapActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(this, i, keyEvent);
    }

    @Override // com.tt.miniapp.view.swipeback.SwipeBackActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        com_tt_miniapp_map_AppbrandMapActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(this);
    }

    @Override // com.tt.miniapp.activity.TriggerMiniAppOnStopBaseActivity, com.tt.miniapphost.view.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        com_tt_miniapp_map_AppbrandMapActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(this);
    }

    @Override // com.tt.miniapp.activity.TriggerMiniAppOnStopBaseActivity, com.tt.miniapp.view.swipeback.SwipeBackActivity, com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        com_tt_miniapp_map_AppbrandMapActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    public void moveCamera() {
        this.mMapInstance.setScale(this.mScale);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.mMapInstance.onPause();
        this.mMapInstance.stopLocation();
    }

    public void com_tt_miniapp_map_AppbrandMapActivity__onResume$___twin___() {
        super.onResume();
        this.mMapInstance.onResume();
        try {
            this.mMapInstance.startLocation();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.map.app64", "com_tt_miniapp_map_AppbrandMapActivity__onResume$___twin___", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public ImmersedStatusBarHelper.ImmersedStatusBarConfig getImmersedStatusBarConfig() {
        ImmersedStatusBarHelper.ImmersedStatusBarConfig immersedStatusBarConfig = new ImmersedStatusBarHelper.ImmersedStatusBarConfig();
        immersedStatusBarConfig.setFitsSystemWindows(true);
        immersedStatusBarConfig.setStatusBarColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#717171"));
        return immersedStatusBarConfig;
    }

    @Override // com.tt.miniapp.view.swipeback.SwipeBackActivity, com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.mMapInstance.onDestroy();
        this.mMapInstance.stopLocation();
        this.mMapInstance = null;
    }

    public void showLocateInfoReadyStatus() {
        UIUtils.setViewVisibility(this.mLocationName, 0);
        UIUtils.setViewVisibility(this.mAddress, 0);
        UIUtils.setViewVisibility(this.mLocating, 8);
    }

    private void requestPermission() {
        LinkedHashSet<String> linkedHashSet = new LinkedHashSet<>();
        linkedHashSet.add("android.permission.ACCESS_COARSE_LOCATION");
        linkedHashSet.add("android.permission.ACCESS_FINE_LOCATION");
        ((BdpPermissionService) BdpManager.getInst().getService(BdpPermissionService.class)).requestPermissions(this, linkedHashSet, new PermissionRequestAction() { // from class: com.tt.miniapp.map.AppbrandMapActivity.3
            @Override // com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction
            public void onGranted() {
                try {
                    AppbrandMapActivity.this.moveCamera();
                    AppbrandMapActivity.this.initEndPointUnified();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.map.AppbrandMapActivity$3", "onGranted", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.e("tma_AppbrandMapActivity", "", e);
                }
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction
            public void onDenied(List<BdpPermissionResult> list) {
                AppbrandMapActivity.this.moveCamera();
                AppbrandMapActivity.this.initEndPointUnified();
            }
        }, "bpea-miniapp_AppbrandMacActivity_permission");
    }

    private void bindView() {
        this.mBack = findViewById(R.id.nnw);
        this.mLocation = (ImageView) findViewById(R.id.nn5);
        this.mNav = (ImageView) findViewById(R.id.nn7);
        this.mLocationName = (TextView) findViewById(R.id.nn6);
        this.mAddress = (TextView) findViewById(R.id.nnu);
        this.mLocating = (TextView) findViewById(R.id.nn8);
        UIUtils.setViewVisibility(this.mLocationName, 8);
        UIUtils.setViewVisibility(this.mAddress, 8);
        UIUtils.setViewVisibility(this.mLocating, 0);
        this.mLocating.setText(getResources().getString(R.string.__res_0x7f110c9f));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mBack, new View.OnClickListener() { // from class: com.tt.miniapp.map.AppbrandMapActivity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_map_AppbrandMapActivity$4_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public void com_tt_miniapp_map_AppbrandMapActivity$4__onClick$___twin___(View view) {
                AppbrandMapActivity.this.finish();
            }

            public static void com_tt_miniapp_map_AppbrandMapActivity$4_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass4 anonymousClass4, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_map_AppbrandMapActivity$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass4, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass4.getClass().getName());
                    com_tt_miniapp_map_AppbrandMapActivity$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass4, view);
                }
            }

            public static void com_tt_miniapp_map_AppbrandMapActivity$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass4 anonymousClass4, View view) {
                String simpleName;
                anonymousClass4.com_tt_miniapp_map_AppbrandMapActivity$4__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass4.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.map.AppbrandMapActivity$4", "com_tt_miniapp_map_AppbrandMapActivity$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mLocation, new View.OnClickListener() { // from class: com.tt.miniapp.map.AppbrandMapActivity.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_map_AppbrandMapActivity$5_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public void com_tt_miniapp_map_AppbrandMapActivity$5__onClick$___twin___(View view) {
                AppbrandMapActivity appbrandMapActivity = AppbrandMapActivity.this;
                appbrandMapActivity.isClickPosition = true;
                if (appbrandMapActivity.mOriginPoint != null) {
                    Location location = appbrandMapActivity.mLastLocatingLocation;
                    if (location != null) {
                        appbrandMapActivity.mMapInstance.showLocateBluePoint(location);
                    }
                    AppbrandMapActivity appbrandMapActivity2 = AppbrandMapActivity.this;
                    appbrandMapActivity2.mMapInstance.moveCameraToLatLng(appbrandMapActivity2.mOriginPoint);
                    AppbrandMapActivity.this.mMapInstance.setScale(r0.mScale);
                    if (!Objects.equals(AppbrandMapActivity.this.mLocation.getDrawable().getCurrent().getConstantState(), ResUtils.getDrawable(R.drawable.__res_0x7f0846a5).getConstantState())) {
                        AppbrandMapActivity.this.mLocation.setImageResource(R.drawable.__res_0x7f0846a5);
                    }
                }
                try {
                    AppbrandMapActivity.this.mMapInstance.startLocation();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.map.AppbrandMapActivity$5", "com_tt_miniapp_map_AppbrandMapActivity$5__onClick$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }

            public static void com_tt_miniapp_map_AppbrandMapActivity$5_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass5 anonymousClass5, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_map_AppbrandMapActivity$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass5, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass5.getClass().getName());
                    com_tt_miniapp_map_AppbrandMapActivity$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass5, view);
                }
            }

            public static void com_tt_miniapp_map_AppbrandMapActivity$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass5 anonymousClass5, View view) {
                String simpleName;
                anonymousClass5.com_tt_miniapp_map_AppbrandMapActivity$5__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass5.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.map.AppbrandMapActivity$5", "com_tt_miniapp_map_AppbrandMapActivity$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.mLocation, this.mOnTouchListener);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mNav, new View.OnClickListener() { // from class: com.tt.miniapp.map.AppbrandMapActivity.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_map_AppbrandMapActivity$6_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public void com_tt_miniapp_map_AppbrandMapActivity$6__onClick$___twin___(View view) {
                AppbrandMapActivity.this.openBottomDialog();
            }

            public static void com_tt_miniapp_map_AppbrandMapActivity$6_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass6 anonymousClass6, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_map_AppbrandMapActivity$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass6, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass6.getClass().getName());
                    com_tt_miniapp_map_AppbrandMapActivity$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass6, view);
                }
            }

            public static void com_tt_miniapp_map_AppbrandMapActivity$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass6 anonymousClass6, View view) {
                String simpleName;
                anonymousClass6.com_tt_miniapp_map_AppbrandMapActivity$6__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass6.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.map.AppbrandMapActivity$6", "com_tt_miniapp_map_AppbrandMapActivity$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    public void initEndPoint() {
        if (this.mDestinationLon.doubleValue() == 0.0d && this.mDestinationLat.doubleValue() == 0.0d) {
            if (!TextUtils.isEmpty(this.mDestinationName)) {
                this.mMapInstance.queryLatLngByAddressName(this.mDestinationName, this);
            } else {
                showLoadingStatus(getString(R.string.__res_0x7f110ca0));
            }
        } else {
            BdpLatLng bdpLatLng = new BdpLatLng(this.mDestinationLat.doubleValue(), this.mDestinationLon.doubleValue());
            if (this.mEndPoint == null) {
                this.mEndPoint = new BdpLatLng(this.mDestinationLat.doubleValue(), this.mDestinationLon.doubleValue());
            } else {
                this.mEndPoint = new BdpLatLng(this.mDestinationLat.doubleValue(), this.mDestinationLon.doubleValue());
            }
            this.mMapInstance.moveCameraToLatLng(new BdpLatLng(this.mDestinationLat.doubleValue(), this.mDestinationLon.doubleValue()));
            addDestinationMaker(bdpLatLng);
        }
        if (!TextUtils.isEmpty(this.mDestinationName) && !TextUtils.isEmpty(this.mDestinationAddress)) {
            this.mLocationName.setText(this.mDestinationName);
            this.mAddress.setText(this.mDestinationAddress);
            showLocateInfoReadyStatus();
        } else if (this.mDestinationLon.doubleValue() != 0.0d && this.mDestinationLat.doubleValue() != 0.0d) {
            this.mMapInstance.queryAddressNameByLatLng(new BdpLatLng(this.mDestinationLat.doubleValue(), this.mDestinationLon.doubleValue()), this);
        } else {
            showLoadingStatus(getResources().getString(R.string.__res_0x7f110ca0));
        }
        this.mMapInstance.setScale(this.mScale);
    }

    public void initEndPointUnified() {
        this.mEndPoint = new BdpLatLng(this.mDestinationLat.doubleValue(), this.mDestinationLon.doubleValue());
        this.mMapInstance.moveCameraToLatLng(new BdpLatLng(this.mDestinationLat.doubleValue(), this.mDestinationLon.doubleValue()));
        addDestinationMaker(this.mEndPoint);
        if (TextUtils.isEmpty(this.mDestinationName) && TextUtils.isEmpty(this.mDestinationAddress)) {
            UIUtils.setViewVisibility(this.mLocationName, 8);
            UIUtils.setViewVisibility(this.mAddress, 8);
            UIUtils.setViewVisibility(this.mLocating, 8);
        } else {
            if (!TextUtils.isEmpty(this.mDestinationName)) {
                this.mLocationName.setText(this.mDestinationName);
                UIUtils.setViewVisibility(this.mLocationName, 0);
            }
            if (!TextUtils.isEmpty(this.mDestinationAddress)) {
                this.mAddress.setText(this.mDestinationAddress);
                UIUtils.setViewVisibility(this.mAddress, 0);
            }
            UIUtils.setViewVisibility(this.mLocating, 8);
        }
        this.mMapInstance.setScale(this.mScale);
    }

    public void openBottomDialog() {
        BdpLatLng bdpLatLng = this.mEndPoint;
        if (bdpLatLng != null) {
            this.mEndModel = new ThirdMapModel(this.mDestinationName, bdpLatLng);
        }
        if (this.mDialog == null) {
            List<String> localInstallMap = MapUtils.getLocalInstallMap(this);
            Dialog dialog = new Dialog(this, R.style.__res_0x7f120970);
            this.mDialog = dialog;
            dialog.setCancelable(true);
            this.mDialog.setCanceledOnTouchOutside(true);
            this.mDialog.requestWindowFeature(1);
            View viewInflate = LayoutInflater.from(this).inflate(R.layout.__res_0x7f0d24f8, (ViewGroup) null);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nst);
            this.mShowLines = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nn1);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nn2);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nn3);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nn4);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nnz);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nn0);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nnx);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nny);
            if (localInstallMap.contains(getResources().getString(R.string.__res_0x7f110ca6))) {
                UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, 0);
            } else {
                UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, 8);
                UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, 8);
            }
            if (localInstallMap.contains(getResources().getString(R.string.__res_0x7f110ca3))) {
                UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, 0);
            } else {
                UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, 8);
                UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, 8);
            }
            if (localInstallMap.contains(getResources().getString(R.string.__res_0x7f110ca1))) {
                UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, 0);
            } else {
                UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, 8);
            }
            if (localInstallMap.isEmpty()) {
                UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 8);
            }
            this.mDialog.setContentView(viewInflate);
            Window window = this.mDialog.getWindow();
            if (window == null) {
                return;
            }
            window.setGravity(80);
            window.setDimAmount(0.0f);
            window.setBackgroundDrawableResource(R.color.__res_0x7f06136a);
            if (!isFinishing()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(this.mDialog);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new View.OnClickListener() { // from class: com.tt.miniapp.map.AppbrandMapActivity.8
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    com_tt_miniapp_map_AppbrandMapActivity$8_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                }

                public void com_tt_miniapp_map_AppbrandMapActivity$8__onClick$___twin___(View view) {
                    if (AppbrandMapActivity.this.mDialog.isShowing()) {
                        AppbrandMapActivity.this.mDialog.dismiss();
                    }
                }

                public static void com_tt_miniapp_map_AppbrandMapActivity$8_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass8 anonymousClass8, View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_tt_miniapp_map_AppbrandMapActivity$8_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass8, view);
                    } else {
                        OperateMonitor.onClick(view, anonymousClass8.getClass().getName());
                        com_tt_miniapp_map_AppbrandMapActivity$8_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass8, view);
                    }
                }

                public static void com_tt_miniapp_map_AppbrandMapActivity$8_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass8 anonymousClass8, View view) {
                    String simpleName;
                    anonymousClass8.com_tt_miniapp_map_AppbrandMapActivity$8__onClick$___twin___(view);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass8.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.map.AppbrandMapActivity$8", "com_tt_miniapp_map_AppbrandMapActivity$8_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new View.OnClickListener() { // from class: com.tt.miniapp.map.AppbrandMapActivity.9
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    com_tt_miniapp_map_AppbrandMapActivity$9_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                }

                public void com_tt_miniapp_map_AppbrandMapActivity$9__onClick$___twin___(View view) {
                    AppbrandMapActivity appbrandMapActivity = AppbrandMapActivity.this;
                    MapUtils.jumpToTencentMap(appbrandMapActivity, appbrandMapActivity.mStartModel, appbrandMapActivity.mEndModel);
                    if (AppbrandMapActivity.this.mDialog.isShowing()) {
                        AppbrandMapActivity.this.mDialog.dismiss();
                    }
                }

                public static void com_tt_miniapp_map_AppbrandMapActivity$9_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass9 anonymousClass9, View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_tt_miniapp_map_AppbrandMapActivity$9_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass9, view);
                    } else {
                        OperateMonitor.onClick(view, anonymousClass9.getClass().getName());
                        com_tt_miniapp_map_AppbrandMapActivity$9_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass9, view);
                    }
                }

                public static void com_tt_miniapp_map_AppbrandMapActivity$9_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass9 anonymousClass9, View view) {
                    String simpleName;
                    anonymousClass9.com_tt_miniapp_map_AppbrandMapActivity$9__onClick$___twin___(view);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass9.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.map.AppbrandMapActivity$9", "com_tt_miniapp_map_AppbrandMapActivity$9_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, new View.OnClickListener() { // from class: com.tt.miniapp.map.AppbrandMapActivity.10
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    com_tt_miniapp_map_AppbrandMapActivity$10_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                }

                public void com_tt_miniapp_map_AppbrandMapActivity$10__onClick$___twin___(View view) {
                    AppbrandMapActivity appbrandMapActivity = AppbrandMapActivity.this;
                    MapUtils.jumpToGaodeMap(appbrandMapActivity, appbrandMapActivity.mStartModel, appbrandMapActivity.mEndModel);
                    if (AppbrandMapActivity.this.mDialog.isShowing()) {
                        AppbrandMapActivity.this.mDialog.dismiss();
                    }
                }

                public static void com_tt_miniapp_map_AppbrandMapActivity$10_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass10 anonymousClass10, View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_tt_miniapp_map_AppbrandMapActivity$10_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass10, view);
                    } else {
                        OperateMonitor.onClick(view, anonymousClass10.getClass().getName());
                        com_tt_miniapp_map_AppbrandMapActivity$10_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass10, view);
                    }
                }

                public static void com_tt_miniapp_map_AppbrandMapActivity$10_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass10 anonymousClass10, View view) {
                    String simpleName;
                    anonymousClass10.com_tt_miniapp_map_AppbrandMapActivity$10__onClick$___twin___(view);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass10.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.map.AppbrandMapActivity$10", "com_tt_miniapp_map_AppbrandMapActivity$10_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, new View.OnClickListener() { // from class: com.tt.miniapp.map.AppbrandMapActivity.11
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    com_tt_miniapp_map_AppbrandMapActivity$11_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                }

                public void com_tt_miniapp_map_AppbrandMapActivity$11__onClick$___twin___(View view) {
                    AppbrandMapActivity appbrandMapActivity = AppbrandMapActivity.this;
                    MapUtils.jumpToBaiduMap(appbrandMapActivity, appbrandMapActivity.mStartModel, appbrandMapActivity.mEndModel);
                    if (AppbrandMapActivity.this.mDialog.isShowing()) {
                        AppbrandMapActivity.this.mDialog.dismiss();
                    }
                }

                public static void com_tt_miniapp_map_AppbrandMapActivity$11_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass11 anonymousClass11, View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_tt_miniapp_map_AppbrandMapActivity$11_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass11, view);
                    } else {
                        OperateMonitor.onClick(view, anonymousClass11.getClass().getName());
                        com_tt_miniapp_map_AppbrandMapActivity$11_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass11, view);
                    }
                }

                public static void com_tt_miniapp_map_AppbrandMapActivity$11_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass11 anonymousClass11, View view) {
                    String simpleName;
                    anonymousClass11.com_tt_miniapp_map_AppbrandMapActivity$11__onClick$___twin___(view);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass11.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.map.AppbrandMapActivity$11", "com_tt_miniapp_map_AppbrandMapActivity$11_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, new View.OnClickListener() { // from class: com.tt.miniapp.map.AppbrandMapActivity.12
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    com_tt_miniapp_map_AppbrandMapActivity$12_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                }

                public void com_tt_miniapp_map_AppbrandMapActivity$12__onClick$___twin___(View view) {
                    if (AppbrandMapActivity.this.mDialog.isShowing()) {
                        AppbrandMapActivity.this.mDialog.dismiss();
                    }
                }

                public static void com_tt_miniapp_map_AppbrandMapActivity$12_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass12 anonymousClass12, View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_tt_miniapp_map_AppbrandMapActivity$12_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass12, view);
                    } else {
                        OperateMonitor.onClick(view, anonymousClass12.getClass().getName());
                        com_tt_miniapp_map_AppbrandMapActivity$12_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass12, view);
                    }
                }

                public static void com_tt_miniapp_map_AppbrandMapActivity$12_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass12 anonymousClass12, View view) {
                    String simpleName;
                    anonymousClass12.com_tt_miniapp_map_AppbrandMapActivity$12__onClick$___twin___(view);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass12.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.map.AppbrandMapActivity$12", "com_tt_miniapp_map_AppbrandMapActivity$12_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        } else if (!isFinishing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(this.mDialog);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mShowLines, new View.OnClickListener() { // from class: com.tt.miniapp.map.AppbrandMapActivity.13
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_map_AppbrandMapActivity$13_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public void com_tt_miniapp_map_AppbrandMapActivity$13__onClick$___twin___(View view) {
                BdpLatLng bdpLatLng2;
                if (TextUtils.equals(AppbrandMapActivity.this.mShowLines.getText(), AppbrandMapActivity.this.getResources().getString(R.string.__res_0x7f110ca4))) {
                    AppbrandMapActivity appbrandMapActivity = AppbrandMapActivity.this;
                    BdpLatLng bdpLatLng3 = appbrandMapActivity.mEndPoint;
                    if (bdpLatLng3 != null && (bdpLatLng2 = appbrandMapActivity.mOriginPoint) != null) {
                        appbrandMapActivity.mMapInstance.searchRouteAndShowOverlay(bdpLatLng2, bdpLatLng3, new BdpMap.SearchRouteCompleteListener() { // from class: com.tt.miniapp.map.AppbrandMapActivity.13.1
                            @Override // com.bytedance.bdp.service.plug.map.model.BdpMap.SearchRouteCompleteListener
                            public void onSearchRouteComplete() {
                                AppbrandMapActivity appbrandMapActivity2 = AppbrandMapActivity.this;
                                TextView textView = appbrandMapActivity2.mShowLines;
                                if (textView != null) {
                                    textView.setText(appbrandMapActivity2.getResources().getString(R.string.__res_0x7f110ca5));
                                }
                            }
                        });
                    }
                    if (!Objects.equals(AppbrandMapActivity.this.mLocation.getDrawable().getCurrent().getConstantState(), ResUtils.getDrawable(R.drawable.__res_0x7f0846a4).getConstantState())) {
                        AppbrandMapActivity.this.mLocation.setImageResource(R.drawable.__res_0x7f0846a4);
                    }
                } else {
                    if (AppbrandMapActivity.this.mMapInstance.isRouteOverlayShowing()) {
                        AppbrandMapActivity.this.mMapInstance.removeRouteOverlay();
                        AppbrandMapActivity appbrandMapActivity2 = AppbrandMapActivity.this;
                        appbrandMapActivity2.mShowLines.setText(appbrandMapActivity2.getResources().getString(R.string.__res_0x7f110ca4));
                    }
                    if (!Objects.equals(AppbrandMapActivity.this.mLocation.getDrawable().getCurrent().getConstantState(), ResUtils.getDrawable(R.drawable.__res_0x7f0846a5).getConstantState())) {
                        AppbrandMapActivity.this.mLocation.setImageResource(R.drawable.__res_0x7f0846a4);
                    }
                }
                if (AppbrandMapActivity.this.mDialog.isShowing()) {
                    AppbrandMapActivity.this.mDialog.dismiss();
                }
            }

            public static void com_tt_miniapp_map_AppbrandMapActivity$13_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass13 anonymousClass13, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_map_AppbrandMapActivity$13_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass13, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass13.getClass().getName());
                    com_tt_miniapp_map_AppbrandMapActivity$13_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass13, view);
                }
            }

            public static void com_tt_miniapp_map_AppbrandMapActivity$13_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass13 anonymousClass13, View view) {
                String simpleName;
                anonymousClass13.com_tt_miniapp_map_AppbrandMapActivity$13__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass13.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.map.AppbrandMapActivity$13", "com_tt_miniapp_map_AppbrandMapActivity$13_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    @Override // com.tt.miniapp.activity.TriggerMiniAppOnStopBaseActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.mMapInstance.onSaveInstanceState(bundle);
    }

    public static void com_tt_miniapp_map_AppbrandMapActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(AppbrandMapActivity appbrandMapActivity) {
        com_tt_miniapp_map_AppbrandMapActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(appbrandMapActivity);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(appbrandMapActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.map.app64", "com_tt_miniapp_map_AppbrandMapActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void com_tt_miniapp_map_AppbrandMapActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(AppbrandMapActivity appbrandMapActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(appbrandMapActivity);
        appbrandMapActivity.com_tt_miniapp_map_AppbrandMapActivity__onResume$___twin___();
    }

    public static void com_tt_miniapp_map_AppbrandMapActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(AppbrandMapActivity appbrandMapActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(appbrandMapActivity);
        appbrandMapActivity.com_tt_miniapp_map_AppbrandMapActivity__onStart$___twin___();
    }

    public void showLoadingStatus(String str) {
        UIUtils.setViewVisibility(this.mLocationName, 8);
        UIUtils.setViewVisibility(this.mAddress, 8);
        UIUtils.setViewVisibility(this.mLocating, 0);
        if (str != null) {
            this.mLocating.setText(str);
        }
    }

    private void addDestinationMaker(BdpLatLng bdpLatLng) {
        this.mMapInstance.moveCameraToLatLng(bdpLatLng);
        BdpMap bdpMap = this.mMapInstance;
        BdpMarkerOptions bdpMarkerOptions = new BdpMarkerOptions();
        bdpMarkerOptions.position(bdpLatLng);
        bdpMarkerOptions.icon(BitmapFactory.decodeResource(getResources(), R.drawable.__res_0x7f0846a1));
        bdpMap.addMarker(bdpMarkerOptions);
    }

    public static void com_tt_miniapp_map_AppbrandMapActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(AppbrandMapActivity appbrandMapActivity) {
        appbrandMapActivity.com_tt_miniapp_map_AppbrandMapActivity__onStop$___twin___();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(appbrandMapActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.tt.m.map.app64", "com_tt_miniapp_map_AppbrandMapActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public void onMapTouch(MotionEvent motionEvent) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("tma_AppbrandMapActivity", "onTouch ", Integer.valueOf(motionEvent.getAction()));
        }
        if (motionEvent.getAction() == 2 && !Objects.equals(this.mLocation.getDrawable().getCurrent().getConstantState(), ResUtils.getDrawable(R.drawable.__res_0x7f0846a4).getConstantState())) {
            this.mLocation.setImageResource(R.drawable.__res_0x7f0846a4);
        }
    }

    public void com_tt_miniapp_map_AppbrandMapActivity__onCreate$___twin___(Bundle bundle) {
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d24f7);
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.noz);
        BdpMap bdpMapCreateMapInstance = ((BdpMapService) BdpManager.getInst().getService(BdpMapService.class)).createMapInstance(null);
        this.mMapInstance = bdpMapCreateMapInstance;
        if (bdpMapCreateMapInstance == null) {
            finish();
            return;
        }
        BdpAppContext bdpAppContext = this.mAppContext;
        if (bdpAppContext == null) {
            finish();
            return;
        }
        this.mMapInstance.setHasGrantLocatingPermission(((AuthorizationService) bdpAppContext.getService(AuthorizationService.class)).getAuthorizeManager().isGranted(MiniAppPermissions.LOCATION));
        this.mMapInstance.setOnLocationChangedListener(new BdpMap.OnLocateChangeListener() { // from class: com.tt.miniapp.map.AppbrandMapActivity.1
            @Override // com.bytedance.bdp.service.plug.map.model.BdpMap.OnLocateChangeListener
            public void onLocationChanged(Location location, String str) {
                if (location != null && location.getLatitude() != 0.0d && location.getLongitude() != 0.0d) {
                    AppbrandMapActivity appbrandMapActivity = AppbrandMapActivity.this;
                    appbrandMapActivity.mLastLocatingLocation = location;
                    if (appbrandMapActivity.mOriginPoint == null) {
                        appbrandMapActivity.mOriginPoint = new BdpLatLng(location.getLatitude(), location.getLongitude());
                        AppbrandMapActivity appbrandMapActivity2 = AppbrandMapActivity.this;
                        if (appbrandMapActivity2.isClickPosition) {
                            appbrandMapActivity2.mMapInstance.showLocateBluePoint(location);
                            AppbrandMapActivity appbrandMapActivity3 = AppbrandMapActivity.this;
                            appbrandMapActivity3.mMapInstance.moveCameraToLatLng(appbrandMapActivity3.mOriginPoint);
                            AppbrandMapActivity.this.mMapInstance.setScale(r0.mScale);
                            if (!Objects.equals(AppbrandMapActivity.this.mLocation.getDrawable().getCurrent().getConstantState(), ResUtils.getDrawable(R.drawable.__res_0x7f0846a5).getConstantState())) {
                                AppbrandMapActivity.this.mLocation.setImageResource(R.drawable.__res_0x7f0846a5);
                            }
                        }
                    } else if (appbrandMapActivity.isClickPosition) {
                        appbrandMapActivity.mOriginPoint = new BdpLatLng(location.getLatitude(), location.getLongitude());
                        AppbrandMapActivity.this.mMapInstance.showLocateBluePoint(location);
                    }
                    AppbrandMapActivity appbrandMapActivity4 = AppbrandMapActivity.this;
                    if (appbrandMapActivity4.isClickPosition) {
                        appbrandMapActivity4.isClickPosition = false;
                    }
                    appbrandMapActivity4.mStartModel = new ThirdMapModel(str, appbrandMapActivity4.mOriginPoint);
                }
            }
        });
        View viewCreateMapView = this.mMapInstance.createMapView(this);
        this.mapView = viewCreateMapView;
        this.mMapInstance.onActivityCreated(bundle);
        viewGroup.addView(viewCreateMapView, 0, new RelativeLayout.LayoutParams(-1, -1));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewGroup, new View.OnTouchListener() { // from class: com.tt.miniapp.map.AppbrandMapActivity.2
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                AppbrandMapActivity.this.onMapTouch(motionEvent);
                return false;
            }
        });
        ImmersedStatusBarHelper immersedStatusBarHelper = new ImmersedStatusBarHelper(this, getImmersedStatusBarConfig());
        this.mImmersedStatusBarHelper = immersedStatusBarHelper;
        immersedStatusBarHelper.setup(false);
        if (getIntent() != null) {
            this.mDestinationName = getIntent().getStringExtra("name");
            this.mDestinationAddress = getIntent().getStringExtra("address");
            this.mDestinationLat = Double.valueOf(getIntent().getDoubleExtra("latitude", 0.0d));
            this.mDestinationLon = Double.valueOf(getIntent().getDoubleExtra("longitude", 0.0d));
            int intExtra = getIntent().getIntExtra("scale", 18);
            this.mScale = intExtra;
            if (intExtra >= 18) {
                this.mScale = 18;
            } else if (intExtra <= 5) {
                this.mScale = 5;
            }
        }
        bindView();
        requestPermission();
    }

    public static void com_tt_miniapp_map_AppbrandMapActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(AppbrandMapActivity appbrandMapActivity, Bundle bundle) {
        String name = appbrandMapActivity.getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(appbrandMapActivity.getSupportFragmentManager());
        }
        appbrandMapActivity.com_tt_miniapp_map_AppbrandMapActivity__onCreate$___twin___(bundle);
    }

    @Override // com.tt.miniapp.maplocate.IMapSwipeback
    public boolean isInBackArea(float f, float f2) {
        if (f > this.mBack.getLeft() && f < this.mBack.getRight() && f2 > this.mBack.getTop() && f2 < this.mBack.getBottom()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap.GeocoderSearchedListener
    public void onGeocoderSearchedListener(boolean z, BdpLatLng bdpLatLng) {
        if (!z) {
            return;
        }
        this.mDestinationLat = Double.valueOf(bdpLatLng.latitude);
        this.mDestinationLon = Double.valueOf(bdpLatLng.longitude);
        if (this.mEndPoint == null) {
            this.mEndPoint = new BdpLatLng(this.mDestinationLat.doubleValue(), this.mDestinationLon.doubleValue());
        } else {
            this.mEndPoint = new BdpLatLng(this.mDestinationLat.doubleValue(), this.mDestinationLon.doubleValue());
        }
        addDestinationMaker(this.mEndPoint);
    }

    @Override // com.bytedance.bdp.service.plug.map.model.BdpMap.RegeocodeSearchedListener
    public void onRegeocodeSearchedListener(boolean z, String str, String str2) {
        if (!z) {
            return;
        }
        this.mLocationName.setText(str);
        this.mAddress.setText(str2);
        UIUtils.setViewVisibility(this.mLocationName, 0);
        UIUtils.setViewVisibility(this.mAddress, 0);
        UIUtils.setViewVisibility(this.mLocating, 8);
    }

    public static boolean com_tt_miniapp_map_AppbrandMapActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(AppbrandMapActivity appbrandMapActivity, int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), appbrandMapActivity.getClass().getName(), null);
        }
        return appbrandMapActivity.com_tt_miniapp_map_AppbrandMapActivity__onKeyDown$___twin___(i, keyEvent);
    }
}
