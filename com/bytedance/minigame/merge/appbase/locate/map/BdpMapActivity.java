package com.bytedance.minigame.merge.appbase.locate.map;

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
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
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
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.minigame.merge.appbase.view.ImmersedStatusBarHelper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapphost.AppBrandLogger;
import defpackage.v2;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;

/* loaded from: classes30.dex */
public class BdpMapActivity extends AppCompatActivity implements BdpMap.GeocoderSearchedListener, BdpMap.RegeocodeSearchedListener {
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
    public TextView mLocationName;
    public BdpMap mMapInstance;
    public ImageView mNav;
    public BdpLatLng mOriginPoint;
    public TextView mShowLines;
    public ThirdMapModel mStartModel;
    public int mScale = 18;
    public View.OnTouchListener mOnTouchListener = new View.OnTouchListener() { // from class: com.bytedance.minigame.merge.appbase.locate.map.BdpMapActivity.7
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

    public boolean com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity__onKeyDown$___twin___(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity__onStart$___twin___() {
        super.onStart();
    }

    public void com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity__onStop$___twin___() {
        super.onStop();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(this, bundle);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(this, i, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    public void com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity__onResume$___twin___() {
        super.onResume();
        this.mMapInstance.onResume();
        this.mMapInstance.startLocation();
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

    public ImmersedStatusBarHelper.ImmersedStatusBarConfig getImmersedStatusBarConfig() {
        ImmersedStatusBarHelper.ImmersedStatusBarConfig immersedStatusBarConfig = new ImmersedStatusBarHelper.ImmersedStatusBarConfig();
        immersedStatusBarConfig.setFitsSystemWindows(true);
        immersedStatusBarConfig.setStatusBarColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00717171"));
        return immersedStatusBarConfig;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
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
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add("android.permission.ACCESS_COARSE_LOCATION");
        linkedHashSet.add("android.permission.ACCESS_FINE_LOCATION");
        ((IMglPrivacyService) BdpManager.getInst().getService(IMglPrivacyService.class)).getPermissionDelegate().requestPermissions(this, PrivacyTokenUtil.INSTANCE.getPermitToken("pe.loc.map"), linkedHashSet, new AbsPermitListener() { // from class: com.bytedance.minigame.merge.appbase.locate.map.BdpMapActivity.3
            @Override // com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener
            public void onGranted() {
                try {
                    BdpMapActivity.this.moveCamera();
                    BdpMapActivity.this.initEndPointUnified();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.mi.me.app.loc7.map.BdpMapActivity$3", "onGranted", "java/lang/Exception", ProfileManager.VERSION);
                    AppBrandLogger.e("BdpMapActivity", "", e);
                }
            }

            @Override // com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener
            public void onDenied(List<PermitResult> list) {
                BdpMapActivity.this.moveCamera();
                BdpMapActivity.this.initEndPointUnified();
            }
        });
    }

    private void bindView() {
        this.mBack = findViewById(R.id.rar);
        this.mLocation = (ImageView) findViewById(R.id.ra1);
        this.mNav = (ImageView) findViewById(R.id.ra3);
        this.mLocationName = (TextView) findViewById(R.id.ra2);
        this.mAddress = (TextView) findViewById(R.id.rap);
        this.mLocating = (TextView) findViewById(R.id.ra4);
        UIUtils.setViewVisibility(this.mLocationName, 8);
        UIUtils.setViewVisibility(this.mAddress, 8);
        UIUtils.setViewVisibility(this.mLocating, 0);
        this.mLocating.setText(getResources().getString(R.string.__res_0x7f115ca1));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mBack, new View.OnClickListener() { // from class: com.bytedance.minigame.merge.appbase.locate.map.BdpMapActivity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$4_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public void com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$4__onClick$___twin___(View view) {
                BdpMapActivity.this.finish();
            }

            public static void com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$4_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass4 anonymousClass4, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass4, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass4.getClass().getName());
                    com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass4, view);
                }
            }

            public static void com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass4 anonymousClass4, View view) {
                String simpleName;
                anonymousClass4.com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$4__onClick$___twin___(view);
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
                    CatcherTrace.reportThrowable(e, "c.b.mi.me.app.loc7.map.BdpMapActivity$4", "com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mLocation, new View.OnClickListener() { // from class: com.bytedance.minigame.merge.appbase.locate.map.BdpMapActivity.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$5_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public void com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$5__onClick$___twin___(View view) {
                BdpMapActivity bdpMapActivity = BdpMapActivity.this;
                bdpMapActivity.isClickPosition = true;
                if (bdpMapActivity.mOriginPoint != null) {
                    Location location = bdpMapActivity.mLastLocatingLocation;
                    if (location != null) {
                        bdpMapActivity.mMapInstance.showLocateBluePoint(location);
                    }
                    BdpMapActivity bdpMapActivity2 = BdpMapActivity.this;
                    bdpMapActivity2.mMapInstance.moveCameraToLatLng(bdpMapActivity2.mOriginPoint);
                    BdpMapActivity.this.mMapInstance.setScale(r0.mScale);
                    if (!Objects.equals(BdpMapActivity.this.mLocation.getDrawable().getCurrent().getConstantState(), ContextCompat.getDrawable(BdpMapActivity.this, R.drawable.__res_0x7f0847a0).getConstantState())) {
                        BdpMapActivity.this.mLocation.setImageResource(R.drawable.__res_0x7f0847a0);
                    }
                }
                BdpMapActivity.this.mMapInstance.startLocation();
            }

            public static void com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$5_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass5 anonymousClass5, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass5, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass5.getClass().getName());
                    com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass5, view);
                }
            }

            public static void com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass5 anonymousClass5, View view) {
                String simpleName;
                anonymousClass5.com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$5__onClick$___twin___(view);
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
                    CatcherTrace.reportThrowable(e, "c.b.mi.me.app.loc7.map.BdpMapActivity$5", "com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.mLocation, this.mOnTouchListener);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mNav, new View.OnClickListener() { // from class: com.bytedance.minigame.merge.appbase.locate.map.BdpMapActivity.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$6_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public void com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$6__onClick$___twin___(View view) {
                BdpMapActivity.this.openBottomDialog();
            }

            public static void com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$6_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass6 anonymousClass6, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass6, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass6.getClass().getName());
                    com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass6, view);
                }
            }

            public static void com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass6 anonymousClass6, View view) {
                String simpleName;
                anonymousClass6.com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$6__onClick$___twin___(view);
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
                    CatcherTrace.reportThrowable(e, "c.b.mi.me.app.loc7.map.BdpMapActivity$6", "com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    public void initEndPoint() {
        if (this.mDestinationLon.doubleValue() == 0.0d && this.mDestinationLat.doubleValue() == 0.0d) {
            if (!TextUtils.isEmpty(this.mDestinationName)) {
                this.mMapInstance.queryLatLngByAddressName(this.mDestinationName, this);
            } else {
                showLoadingStatus(getString(R.string.__res_0x7f115ca2));
            }
        } else {
            BdpLatLng bdpLatLng = new BdpLatLng(this.mDestinationLat.doubleValue(), this.mDestinationLon.doubleValue());
            this.mEndPoint = new BdpLatLng(this.mDestinationLat.doubleValue(), this.mDestinationLon.doubleValue());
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
            showLoadingStatus(getResources().getString(R.string.__res_0x7f115ca2));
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
            Dialog dialog = new Dialog(this, R.style.__res_0x7f120991);
            this.mDialog = dialog;
            dialog.setCancelable(true);
            this.mDialog.setCanceledOnTouchOutside(true);
            this.mDialog.requestWindowFeature(1);
            View viewInflate = LayoutInflater.from(this).inflate(R.layout.__res_0x7f0d2559, (ViewGroup) null);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.raw);
            this.mShowLines = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.rax);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ray);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.raz);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ra0);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.rau);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.rav);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ras);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.rat);
            if (localInstallMap.contains(getResources().getString(R.string.__res_0x7f115ca8))) {
                UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, 0);
            } else {
                UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, 8);
                UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, 8);
            }
            if (localInstallMap.contains(getResources().getString(R.string.__res_0x7f115ca5))) {
                UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, 0);
            } else {
                UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, 8);
                UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, 8);
            }
            if (localInstallMap.contains(getResources().getString(R.string.__res_0x7f115ca3))) {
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
            window.setBackgroundDrawableResource(R.color.__res_0x7f0613dc);
            if (!isFinishing()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(this.mDialog);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new View.OnClickListener() { // from class: com.bytedance.minigame.merge.appbase.locate.map.BdpMapActivity.8
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$8_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                }

                public void com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$8__onClick$___twin___(View view) {
                    if (BdpMapActivity.this.mDialog.isShowing()) {
                        BdpMapActivity.this.mDialog.dismiss();
                    }
                }

                public static void com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$8_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass8 anonymousClass8, View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$8_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass8, view);
                    } else {
                        OperateMonitor.onClick(view, anonymousClass8.getClass().getName());
                        com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$8_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass8, view);
                    }
                }

                public static void com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$8_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass8 anonymousClass8, View view) {
                    String simpleName;
                    anonymousClass8.com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$8__onClick$___twin___(view);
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
                        CatcherTrace.reportThrowable(e, "c.b.mi.me.app.loc7.map.BdpMapActivity$8", "com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$8_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new View.OnClickListener() { // from class: com.bytedance.minigame.merge.appbase.locate.map.BdpMapActivity.9
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$9_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                }

                public void com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$9__onClick$___twin___(View view) {
                    BdpMapActivity bdpMapActivity = BdpMapActivity.this;
                    MapUtils.jumpToTencentMap(bdpMapActivity, bdpMapActivity.mStartModel, bdpMapActivity.mEndModel);
                    if (BdpMapActivity.this.mDialog.isShowing()) {
                        BdpMapActivity.this.mDialog.dismiss();
                    }
                }

                public static void com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$9_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass9 anonymousClass9, View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$9_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass9, view);
                    } else {
                        OperateMonitor.onClick(view, anonymousClass9.getClass().getName());
                        com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$9_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass9, view);
                    }
                }

                public static void com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$9_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass9 anonymousClass9, View view) {
                    String simpleName;
                    anonymousClass9.com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$9__onClick$___twin___(view);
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
                        CatcherTrace.reportThrowable(e, "c.b.mi.me.app.loc7.map.BdpMapActivity$9", "com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$9_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, new View.OnClickListener() { // from class: com.bytedance.minigame.merge.appbase.locate.map.BdpMapActivity.10
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$10_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                }

                public void com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$10__onClick$___twin___(View view) {
                    BdpMapActivity bdpMapActivity = BdpMapActivity.this;
                    MapUtils.jumpToGaodeMap(bdpMapActivity, bdpMapActivity.mStartModel, bdpMapActivity.mEndModel);
                    if (BdpMapActivity.this.mDialog.isShowing()) {
                        BdpMapActivity.this.mDialog.dismiss();
                    }
                }

                public static void com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$10_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass10 anonymousClass10, View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$10_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass10, view);
                    } else {
                        OperateMonitor.onClick(view, anonymousClass10.getClass().getName());
                        com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$10_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass10, view);
                    }
                }

                public static void com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$10_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass10 anonymousClass10, View view) {
                    String simpleName;
                    anonymousClass10.com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$10__onClick$___twin___(view);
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
                        CatcherTrace.reportThrowable(e, "c.b.mi.me.app.loc7.map.BdpMapActivity$10", "com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$10_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, new View.OnClickListener() { // from class: com.bytedance.minigame.merge.appbase.locate.map.BdpMapActivity.11
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$11_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                }

                public void com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$11__onClick$___twin___(View view) {
                    BdpMapActivity bdpMapActivity = BdpMapActivity.this;
                    MapUtils.jumpToBaiduMap(bdpMapActivity, bdpMapActivity.mStartModel, bdpMapActivity.mEndModel);
                    if (BdpMapActivity.this.mDialog.isShowing()) {
                        BdpMapActivity.this.mDialog.dismiss();
                    }
                }

                public static void com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$11_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass11 anonymousClass11, View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$11_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass11, view);
                    } else {
                        OperateMonitor.onClick(view, anonymousClass11.getClass().getName());
                        com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$11_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass11, view);
                    }
                }

                public static void com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$11_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass11 anonymousClass11, View view) {
                    String simpleName;
                    anonymousClass11.com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$11__onClick$___twin___(view);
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
                        CatcherTrace.reportThrowable(e, "c.b.mi.me.app.loc7.map.BdpMapActivity$11", "com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$11_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, new View.OnClickListener() { // from class: com.bytedance.minigame.merge.appbase.locate.map.BdpMapActivity.12
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$12_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                }

                public void com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$12__onClick$___twin___(View view) {
                    if (BdpMapActivity.this.mDialog.isShowing()) {
                        BdpMapActivity.this.mDialog.dismiss();
                    }
                }

                public static void com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$12_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass12 anonymousClass12, View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$12_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass12, view);
                    } else {
                        OperateMonitor.onClick(view, anonymousClass12.getClass().getName());
                        com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$12_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass12, view);
                    }
                }

                public static void com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$12_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass12 anonymousClass12, View view) {
                    String simpleName;
                    anonymousClass12.com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$12__onClick$___twin___(view);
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
                        CatcherTrace.reportThrowable(e, "c.b.mi.me.app.loc7.map.BdpMapActivity$12", "com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$12_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        } else if (!isFinishing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(this.mDialog);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mShowLines, new View.OnClickListener() { // from class: com.bytedance.minigame.merge.appbase.locate.map.BdpMapActivity.13
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$13_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public void com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$13__onClick$___twin___(View view) {
                BdpLatLng bdpLatLng2;
                if (TextUtils.equals(BdpMapActivity.this.mShowLines.getText(), BdpMapActivity.this.getResources().getString(R.string.__res_0x7f115ca6))) {
                    BdpMapActivity bdpMapActivity = BdpMapActivity.this;
                    BdpLatLng bdpLatLng3 = bdpMapActivity.mEndPoint;
                    if (bdpLatLng3 != null && (bdpLatLng2 = bdpMapActivity.mOriginPoint) != null) {
                        bdpMapActivity.mMapInstance.searchRouteAndShowOverlay(bdpLatLng2, bdpLatLng3, new BdpMap.SearchRouteCompleteListener() { // from class: com.bytedance.minigame.merge.appbase.locate.map.BdpMapActivity.13.1
                            @Override // com.byted.mgl.merge.service.model.BdpMap.SearchRouteCompleteListener
                            public void onSearchRouteComplete() {
                                BdpMapActivity bdpMapActivity2 = BdpMapActivity.this;
                                TextView textView = bdpMapActivity2.mShowLines;
                                if (textView != null) {
                                    textView.setText(bdpMapActivity2.getResources().getString(R.string.__res_0x7f115ca7));
                                }
                            }
                        });
                    }
                    if (!Objects.equals(BdpMapActivity.this.mLocation.getDrawable().getCurrent().getConstantState(), ContextCompat.getDrawable(BdpMapActivity.this, R.drawable.__res_0x7f08479f).getConstantState())) {
                        BdpMapActivity.this.mLocation.setImageResource(R.drawable.__res_0x7f08479f);
                    }
                } else {
                    if (BdpMapActivity.this.mMapInstance.isRouteOverlayShowing()) {
                        BdpMapActivity.this.mMapInstance.removeRouteOverlay();
                        BdpMapActivity bdpMapActivity2 = BdpMapActivity.this;
                        bdpMapActivity2.mShowLines.setText(bdpMapActivity2.getResources().getString(R.string.__res_0x7f115ca6));
                    }
                    if (!Objects.equals(BdpMapActivity.this.mLocation.getDrawable().getCurrent().getConstantState(), ContextCompat.getDrawable(BdpMapActivity.this, R.drawable.__res_0x7f0847a0).getConstantState())) {
                        BdpMapActivity.this.mLocation.setImageResource(R.drawable.__res_0x7f08479f);
                    }
                }
                if (BdpMapActivity.this.mDialog.isShowing()) {
                    BdpMapActivity.this.mDialog.dismiss();
                }
            }

            public static void com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$13_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass13 anonymousClass13, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$13_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass13, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass13.getClass().getName());
                    com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$13_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass13, view);
                }
            }

            public static void com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$13_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass13 anonymousClass13, View view) {
                String simpleName;
                anonymousClass13.com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$13__onClick$___twin___(view);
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
                    CatcherTrace.reportThrowable(e, "c.b.mi.me.app.loc7.map.BdpMapActivity$13", "com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity$13_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.mMapInstance.onSaveInstanceState(bundle);
    }

    public static void com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(BdpMapActivity bdpMapActivity) {
        com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(bdpMapActivity);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(bdpMapActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mi.me.app.loc7.map.BdpMapActivity", "com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(BdpMapActivity bdpMapActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(bdpMapActivity);
        bdpMapActivity.com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity__onResume$___twin___();
    }

    public static void com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(BdpMapActivity bdpMapActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(bdpMapActivity);
        bdpMapActivity.com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity__onStart$___twin___();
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
        bdpMarkerOptions.icon(BitmapFactory.decodeResource(getResources(), R.drawable.__res_0x7f08479c));
        bdpMap.addMarker(bdpMarkerOptions);
    }

    public static void com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(BdpMapActivity bdpMapActivity) {
        bdpMapActivity.com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity__onStop$___twin___();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(bdpMapActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.mi.me.app.loc7.map.BdpMapActivity", "com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public void onMapTouch(MotionEvent motionEvent) {
        AppBrandLogger.d("BdpMapActivity", "onTouch ", Integer.valueOf(motionEvent.getAction()));
        if (motionEvent.getAction() == 2 && !Objects.equals(this.mLocation.getDrawable().getCurrent().getConstantState(), ContextCompat.getDrawable(this, R.drawable.__res_0x7f08479f).getConstantState())) {
            this.mLocation.setImageResource(R.drawable.__res_0x7f08479f);
        }
    }

    public void com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity__onCreate$___twin___(Bundle bundle) {
        super.onCreate(bundle);
        BdpMapService bdpMapService = (BdpMapService) BdpManager.getInst().getService(BdpMapService.class);
        if (bdpMapService == null) {
            finish();
            return;
        }
        BdpMap bdpMapCreateMapInstance = bdpMapService.createMapInstance();
        this.mMapInstance = bdpMapCreateMapInstance;
        if (bdpMapCreateMapInstance == null) {
            finish();
            return;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d2558);
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.ra5);
        this.mMapInstance.setOnLocationChangedListener(new BdpMap.OnLocateChangeListener() { // from class: com.bytedance.minigame.merge.appbase.locate.map.BdpMapActivity.1
            @Override // com.byted.mgl.merge.service.model.BdpMap.OnLocateChangeListener
            public void onLocationChanged(Location location, String str) {
                if (location != null && location.getLatitude() != 0.0d && location.getLongitude() != 0.0d) {
                    BdpMapActivity bdpMapActivity = BdpMapActivity.this;
                    bdpMapActivity.mLastLocatingLocation = location;
                    if (bdpMapActivity.mOriginPoint == null) {
                        bdpMapActivity.mOriginPoint = new BdpLatLng(location.getLatitude(), location.getLongitude());
                        BdpMapActivity bdpMapActivity2 = BdpMapActivity.this;
                        if (bdpMapActivity2.isClickPosition) {
                            bdpMapActivity2.mMapInstance.showLocateBluePoint(location);
                            BdpMapActivity bdpMapActivity3 = BdpMapActivity.this;
                            bdpMapActivity3.mMapInstance.moveCameraToLatLng(bdpMapActivity3.mOriginPoint);
                            BdpMapActivity.this.mMapInstance.setScale(r0.mScale);
                            if (!Objects.equals(BdpMapActivity.this.mLocation.getDrawable().getCurrent().getConstantState(), ContextCompat.getDrawable(BdpMapActivity.this, R.drawable.__res_0x7f0847a0).getConstantState())) {
                                BdpMapActivity.this.mLocation.setImageResource(R.drawable.__res_0x7f0847a0);
                            }
                        }
                    } else if (bdpMapActivity.isClickPosition) {
                        bdpMapActivity.mOriginPoint = new BdpLatLng(location.getLatitude(), location.getLongitude());
                        BdpMapActivity.this.mMapInstance.showLocateBluePoint(location);
                    }
                    BdpMapActivity bdpMapActivity4 = BdpMapActivity.this;
                    if (bdpMapActivity4.isClickPosition) {
                        bdpMapActivity4.isClickPosition = false;
                    }
                    bdpMapActivity4.mStartModel = new ThirdMapModel(str, bdpMapActivity4.mOriginPoint);
                }
            }
        });
        View viewCreateMapView = this.mMapInstance.createMapView(this);
        this.mMapInstance.onActivityCreated(bundle);
        viewGroup.addView(viewCreateMapView, 0, new RelativeLayout.LayoutParams(-1, -1));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewGroup, new View.OnTouchListener() { // from class: com.bytedance.minigame.merge.appbase.locate.map.BdpMapActivity.2
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                BdpMapActivity.this.onMapTouch(motionEvent);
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

    public static void com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(BdpMapActivity bdpMapActivity, Bundle bundle) {
        String name = bdpMapActivity.getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(bdpMapActivity.getSupportFragmentManager());
        }
        bdpMapActivity.com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity__onCreate$___twin___(bundle);
    }

    @Override // com.byted.mgl.merge.service.model.BdpMap.GeocoderSearchedListener
    public void onGeocoderSearchedListener(boolean z, BdpLatLng bdpLatLng) {
        if (!z) {
            return;
        }
        this.mDestinationLat = Double.valueOf(bdpLatLng.latitude);
        this.mDestinationLon = Double.valueOf(bdpLatLng.longitude);
        BdpLatLng bdpLatLng2 = new BdpLatLng(this.mDestinationLat.doubleValue(), this.mDestinationLon.doubleValue());
        this.mEndPoint = bdpLatLng2;
        addDestinationMaker(bdpLatLng2);
    }

    @Override // com.byted.mgl.merge.service.model.BdpMap.RegeocodeSearchedListener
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

    public static boolean com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(BdpMapActivity bdpMapActivity, int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), bdpMapActivity.getClass().getName(), null);
        }
        return bdpMapActivity.com_bytedance_minigame_merge_appbase_locate_map_BdpMapActivity__onKeyDown$___twin___(i, keyEvent);
    }
}
