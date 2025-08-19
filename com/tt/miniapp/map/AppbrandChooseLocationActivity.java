package com.tt.miniapp.map;

import X.C0XNL;
import X.C1261510ip8;
import X.C1261570ipE;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Path;
import android.location.Location;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.util.InputMethodUtil;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.service.plug.map.model.BdpCameraPosition;
import com.bytedance.bdp.service.plug.map.model.BdpLatLng;
import com.bytedance.bdp.service.plug.map.model.BdpLocatePointStyle;
import com.bytedance.bdp.service.plug.map.model.BdpMap;
import com.bytedance.bdp.serviceapi.defaults.map.model.BdpLocator;
import com.bytedance.bdp.serviceapi.defaults.map.model.BdpPoiInfo;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.WindowAdapterUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.activity.TriggerMiniAppOnStopBaseActivity;
import com.tt.miniapp.container.ImmersedStatusBarHelper;
import com.tt.miniapp.map.adapter.PoiListAdapter;
import com.tt.miniapp.map.adapter.SearchResultAdapter;
import com.tt.miniapp.map.widget.DraggableRecyclerView;
import com.tt.miniapp.view.refresh.NewMiniappRefreshHeaderView;
import defpackage.v2;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.ALambdaS560S0200000_35;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.ALambdaS972S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes30.dex */
public final class AppbrandChooseLocationActivity extends TriggerMiniAppOnStopBaseActivity {
    public int cameraChangedCount;
    public ImmersedStatusBarHelper immersedStatusBarHelper;
    public boolean isFirstCameraChange;
    public boolean isLocationUpdated;
    public String lastKnownCity;
    public Location lastKnownLocation;
    public BdpLatLng mapCenterLatLng;
    public View mapView;
    public BdpLocator.ISearchTask poiKeywordSearchTask;
    public BdpLocator.ISearchTask poiLatLngSearchTask;
    public boolean poiOnly;
    public BdpLatLng preferLatLng;
    public Runnable primaryLocationMoveRunnable;
    public Pair<Integer, ? extends BdpPoiInfo> queryCurLocationResult;
    public Pair<Integer, ? extends List<? extends BdpPoiInfo>> queryPoiListResult;
    public int queryTaskId;
    public BdpPoiInfo selectPoi;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public final String TAG = "AppbrandChooseLocationActivity";
    public final int SCENE_NORMAL = 1;
    public final int SCENE_SEARCH = 2;
    public final long DEFAULT_TRANSITION_DURATION = 200;
    public final float DEFAULT_MAP_SCALE = 16.0f;
    public int currentScene = 1;
    public final Lazy mapImpl$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(264));
    public final Lazy locatorService$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 418));
    public AtomicBoolean needInitPosition = new AtomicBoolean(true);
    public final AnimatorSet transitionAnimators = new AnimatorSet();
    public final Runnable queryPoiListForMapCenterRunnable = new Runnable() { // from class: com.tt.miniapp.map.AppbrandChooseLocationActivity$queryPoiListForMapCenterRunnable$1
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            AppbrandChooseLocationActivity appbrandChooseLocationActivity = this.this$0;
            BdpLatLng bdpLatLng = appbrandChooseLocationActivity.mapCenterLatLng;
            if (bdpLatLng != null) {
                Intrinsics.checkNotNull(bdpLatLng);
                double d = bdpLatLng.latitude;
                BdpLatLng bdpLatLng2 = this.this$0.mapCenterLatLng;
                Intrinsics.checkNotNull(bdpLatLng2);
                appbrandChooseLocationActivity.queryPoiListAndCurAddress(d, bdpLatLng2.longitude);
            }
        }
    };
    public final Runnable keywordSearchRunnable = new Runnable() { // from class: com.tt.miniapp.map.AppbrandChooseLocationActivity$keywordSearchRunnable$1
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            AppbrandChooseLocationActivity appbrandChooseLocationActivity = this.this$0;
            appbrandChooseLocationActivity.querySearchResult(((EditText) appbrandChooseLocationActivity._$_findCachedViewById(R.id.nk__res_0x7f0a5b42)).getText().toString());
        }
    };
    public boolean shouldQueryPoiWhenCameraChange = true;
    public boolean shouldQueryCurLocationWhenQueryPoi = true;
    public PoiListAdapter poiListAdapter = new PoiListAdapter(new ALambdaS919S0100000_35(this, 229));
    public SearchResultAdapter searchResultAdapter = new SearchResultAdapter(new ALambdaS972S0100000_35(this, 50));
    public AtomicInteger currentStep = new AtomicInteger(0);

    public boolean com_tt_miniapp_map_AppbrandChooseLocationActivity__onKeyDown$___twin___(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void com_tt_miniapp_map_AppbrandChooseLocationActivity__onStart$___twin___() {
        super.onStart();
    }

    public void com_tt_miniapp_map_AppbrandChooseLocationActivity__onStop$___twin___() {
        super.onStop();
    }

    @Override // com.tt.miniapp.activity.TriggerMiniAppOnStopBaseActivity, com.tt.miniapp.view.swipeback.SwipeBackActivity, com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        com_tt_miniapp_map_AppbrandChooseLocationActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(this, bundle);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return com_tt_miniapp_map_AppbrandChooseLocationActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(this, i, keyEvent);
    }

    @Override // com.tt.miniapp.view.swipeback.SwipeBackActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        com_tt_miniapp_map_AppbrandChooseLocationActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(this);
    }

    @Override // com.tt.miniapp.activity.TriggerMiniAppOnStopBaseActivity, com.tt.miniapphost.view.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        com_tt_miniapp_map_AppbrandChooseLocationActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(this);
    }

    @Override // com.tt.miniapp.activity.TriggerMiniAppOnStopBaseActivity, com.tt.miniapp.view.swipeback.SwipeBackActivity, com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        com_tt_miniapp_map_AppbrandChooseLocationActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    public final float getDEFAULT_MAP_SCALE() {
        return this.DEFAULT_MAP_SCALE;
    }

    public final long getDEFAULT_TRANSITION_DURATION() {
        return this.DEFAULT_TRANSITION_DURATION;
    }

    public final int getSCENE_NORMAL() {
        return this.SCENE_NORMAL;
    }

    public final int getSCENE_SEARCH() {
        return this.SCENE_SEARCH;
    }

    public final String getTAG() {
        return this.TAG;
    }

    public final float getDistanceFromMapCenterToUser() {
        return getDistanceToUser(this.mapCenterLatLng);
    }

    @Override // com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity
    public boolean isAutoSizeChangeAdapter() {
        return WindowAdapterUtil.isLargeScreenAndABOpen();
    }

    private final BdpLocator getLocatorService() {
        return (BdpLocator) this.locatorService$delegate.getValue();
    }

    public final BdpMap getMapImpl() {
        return (BdpMap) this.mapImpl$delegate.getValue();
    }

    private final void updateDistance() {
        this.poiListAdapter.getHeaderLocationInfo().distanceInMeter = (long) getDistanceFromMapCenterToUser();
        PoiListAdapter poiListAdapter = this.poiListAdapter;
        poiListAdapter.setHeaderLocationInfo(poiListAdapter.getHeaderLocationInfo());
    }

    public void com_tt_miniapp_map_AppbrandChooseLocationActivity__onResume$___twin___() {
        super.onResume();
        BdpMap mapImpl = getMapImpl();
        if (mapImpl != null) {
            mapImpl.onResume();
        }
        BdpMap mapImpl2 = getMapImpl();
        if (mapImpl2 != null) {
            mapImpl2.startLocation();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        BdpMap mapImpl = getMapImpl();
        if (mapImpl != null) {
            mapImpl.onPause();
        }
        BdpMap mapImpl2 = getMapImpl();
        if (mapImpl2 != null) {
            mapImpl2.stopLocation();
        }
    }

    public final void updateResetLocationDrawable() {
        if (getDistanceFromMapCenterToUser() < 5.0f) {
            ((ImageView) _$_findCachedViewById(R.id.nk3)).setImageResource(R.drawable.__res_0x7f08464a);
        } else {
            ((ImageView) _$_findCachedViewById(R.id.nk3)).setImageResource(R.drawable.__res_0x7f08464b);
        }
    }

    @Override // com.tt.miniapp.view.swipeback.SwipeBackActivity, com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        BdpMap mapImpl = getMapImpl();
        if (mapImpl != null) {
            mapImpl.stopLocation();
        }
        View view = this.mapView;
        if (view != null) {
            TimonTransmit.android_view_View_removeCallbacks(view, this.primaryLocationMoveRunnable);
        }
        View view2 = this.mapView;
        if (view2 != null) {
            TimonTransmit.android_view_View_removeCallbacks(view2, this.queryPoiListForMapCenterRunnable);
        }
        TimonTransmit.android_view_View_removeCallbacks(_$_findCachedViewById(R.id.nk__res_0x7f0a5b42), this.keywordSearchRunnable);
        ((NewMiniappRefreshHeaderView) _$_findCachedViewById(R.id.nk4)).pauseAnimation();
        this.transitionAnimators.cancel();
        BdpMap mapImpl2 = getMapImpl();
        if (mapImpl2 != null) {
            mapImpl2.onDestroy();
        }
        this.currentStep.set(0);
    }

    private final void initListener() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.nk2), new View.OnClickListener() { // from class: com.tt.miniapp.map.AppbrandChooseLocationActivity.initListener.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_map_AppbrandChooseLocationActivity$initListener$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_map_AppbrandChooseLocationActivity$initListener$1__onClick$___twin___(View view) {
                AppbrandChooseLocationActivity.this.finish(true, null);
            }

            public static void com_tt_miniapp_map_AppbrandChooseLocationActivity$initListener$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(ViewOnClickListenerC2436031 viewOnClickListenerC2436031, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_map_AppbrandChooseLocationActivity$initListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2436031, view);
                } else {
                    OperateMonitor.onClick(view, viewOnClickListenerC2436031.getClass().getName());
                    com_tt_miniapp_map_AppbrandChooseLocationActivity$initListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2436031, view);
                }
            }

            public static void com_tt_miniapp_map_AppbrandChooseLocationActivity$initListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(ViewOnClickListenerC2436031 viewOnClickListenerC2436031, View view) {
                String simpleName;
                viewOnClickListenerC2436031.com_tt_miniapp_map_AppbrandChooseLocationActivity$initListener$1__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC2436031.toString());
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
                    CatcherTrace.reportThrowable(e, "c.tt.m.map.AppbrandChooseLocationActivity$initListener$1", "com_tt_miniapp_map_AppbrandChooseLocationActivity$initListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.nld), new View.OnClickListener() { // from class: com.tt.miniapp.map.AppbrandChooseLocationActivity.initListener.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_map_AppbrandChooseLocationActivity$initListener$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_map_AppbrandChooseLocationActivity$initListener$2__onClick$___twin___(View view) {
                if (Intrinsics.areEqual(((TextView) AppbrandChooseLocationActivity.this._$_findCachedViewById(R.id.nld)).getText(), AppbrandChooseLocationActivity.this.getString(R.string.__res_0x7f115982))) {
                    AppbrandChooseLocationActivity appbrandChooseLocationActivity = AppbrandChooseLocationActivity.this;
                    appbrandChooseLocationActivity.finish(false, appbrandChooseLocationActivity.selectPoi);
                    return;
                }
                TimonTransmit.android_view_View_removeCallbacks(AppbrandChooseLocationActivity.this._$_findCachedViewById(R.id.nk__res_0x7f0a5b42), AppbrandChooseLocationActivity.this.keywordSearchRunnable);
                BdpLocator.ISearchTask iSearchTask = AppbrandChooseLocationActivity.this.poiKeywordSearchTask;
                if (iSearchTask != null) {
                    iSearchTask.cancel();
                }
                AppbrandChooseLocationActivity appbrandChooseLocationActivity2 = AppbrandChooseLocationActivity.this;
                appbrandChooseLocationActivity2.transitionScene(appbrandChooseLocationActivity2.getSCENE_NORMAL());
            }

            public static void com_tt_miniapp_map_AppbrandChooseLocationActivity$initListener$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(ViewOnClickListenerC2436042 viewOnClickListenerC2436042, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_map_AppbrandChooseLocationActivity$initListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2436042, view);
                } else {
                    OperateMonitor.onClick(view, viewOnClickListenerC2436042.getClass().getName());
                    com_tt_miniapp_map_AppbrandChooseLocationActivity$initListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2436042, view);
                }
            }

            public static void com_tt_miniapp_map_AppbrandChooseLocationActivity$initListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(ViewOnClickListenerC2436042 viewOnClickListenerC2436042, View view) {
                String simpleName;
                viewOnClickListenerC2436042.com_tt_miniapp_map_AppbrandChooseLocationActivity$initListener$2__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC2436042.toString());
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
                    CatcherTrace.reportThrowable(e, "c.tt.m.map.AppbrandChooseLocationActivity$initListener$2", "com_tt_miniapp_map_AppbrandChooseLocationActivity$initListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.nk3), new View.OnClickListener() { // from class: com.tt.miniapp.map.AppbrandChooseLocationActivity.initListener.3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_map_AppbrandChooseLocationActivity$initListener$3_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_map_AppbrandChooseLocationActivity$initListener$3__onClick$___twin___(View view) {
                AppbrandChooseLocationActivity appbrandChooseLocationActivity = AppbrandChooseLocationActivity.this;
                Location location = appbrandChooseLocationActivity.lastKnownLocation;
                if (location != null) {
                    Intrinsics.checkNotNull(location);
                    double latitude = location.getLatitude();
                    Location location2 = AppbrandChooseLocationActivity.this.lastKnownLocation;
                    Intrinsics.checkNotNull(location2);
                    appbrandChooseLocationActivity.moveToPoint(new BdpLatLng(latitude, location2.getLongitude()), true, true);
                }
                BdpMap mapImpl = AppbrandChooseLocationActivity.this.getMapImpl();
                Intrinsics.checkNotNull(mapImpl);
                mapImpl.setScale(AppbrandChooseLocationActivity.this.getDEFAULT_MAP_SCALE());
            }

            public static void com_tt_miniapp_map_AppbrandChooseLocationActivity$initListener$3_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(ViewOnClickListenerC2436053 viewOnClickListenerC2436053, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_map_AppbrandChooseLocationActivity$initListener$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2436053, view);
                } else {
                    OperateMonitor.onClick(view, viewOnClickListenerC2436053.getClass().getName());
                    com_tt_miniapp_map_AppbrandChooseLocationActivity$initListener$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2436053, view);
                }
            }

            public static void com_tt_miniapp_map_AppbrandChooseLocationActivity$initListener$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(ViewOnClickListenerC2436053 viewOnClickListenerC2436053, View view) {
                String simpleName;
                viewOnClickListenerC2436053.com_tt_miniapp_map_AppbrandChooseLocationActivity$initListener$3__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC2436053.toString());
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
                    CatcherTrace.reportThrowable(e, "c.tt.m.map.AppbrandChooseLocationActivity$initListener$3", "com_tt_miniapp_map_AppbrandChooseLocationActivity$initListener$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        ((TextView) _$_findCachedViewById(R.id.nk__res_0x7f0a5b42)).addTextChangedListener(new TextWatcher() { // from class: com.tt.miniapp.map.AppbrandChooseLocationActivity.initListener.4
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                AppbrandChooseLocationActivity.this.searchResultAdapter.setKeyword(String.valueOf(editable));
                TimonTransmit.android_view_View_removeCallbacks(AppbrandChooseLocationActivity.this._$_findCachedViewById(R.id.nk__res_0x7f0a5b42), AppbrandChooseLocationActivity.this.keywordSearchRunnable);
                TimonTransmit.android_view_View_postDelayed(AppbrandChooseLocationActivity.this._$_findCachedViewById(R.id.nk__res_0x7f0a5b42), AppbrandChooseLocationActivity.this.keywordSearchRunnable, 500L);
            }
        });
        _$_findCachedViewById(R.id.nk__res_0x7f0a5b42).setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.tt.miniapp.map.AppbrandChooseLocationActivity.initListener.5
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                if (z) {
                    AppbrandChooseLocationActivity appbrandChooseLocationActivity = AppbrandChooseLocationActivity.this;
                    appbrandChooseLocationActivity.transitionScene(appbrandChooseLocationActivity.getSCENE_SEARCH());
                }
            }
        });
        ((TextView) _$_findCachedViewById(R.id.nk__res_0x7f0a5b42)).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.tt.miniapp.map.AppbrandChooseLocationActivity.initListener.6
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                if (i != 2 && i != 3 && i != 4 && i != 5 && i != 6) {
                    return false;
                }
                InputMethodUtil.hideSoftKeyboard((EditText) AppbrandChooseLocationActivity.this._$_findCachedViewById(R.id.nk__res_0x7f0a5b42), textView.getContext().getApplicationContext());
                return true;
            }
        });
        BdpMap mapImpl = getMapImpl();
        Intrinsics.checkNotNull(mapImpl);
        mapImpl.setOnCameraChangeListener(new BdpMap.OnCameraChangeListener() { // from class: com.tt.miniapp.map.AppbrandChooseLocationActivity.initListener.7
            @Override // com.bytedance.bdp.service.plug.map.model.BdpMap.OnCameraChangeListener
            public void onCameraChange(BdpCameraPosition bdpCameraPosition) {
            }

            @Override // com.bytedance.bdp.service.plug.map.model.BdpMap.OnCameraChangeListener
            public void onCameraChangeFinish(BdpCameraPosition bdpCameraPosition) {
                Double dValueOf;
                BdpLatLng bdpLatLng;
                BdpLatLng bdpLatLng2;
                AppbrandChooseLocationActivity appbrandChooseLocationActivity = AppbrandChooseLocationActivity.this;
                if (!appbrandChooseLocationActivity.isFirstCameraChange) {
                    BdpMap mapImpl2 = appbrandChooseLocationActivity.getMapImpl();
                    Intrinsics.checkNotNull(mapImpl2);
                    mapImpl2.setScale(AppbrandChooseLocationActivity.this.getDEFAULT_MAP_SCALE());
                    AppbrandChooseLocationActivity.this.isFirstCameraChange = true;
                }
                AppbrandChooseLocationActivity appbrandChooseLocationActivity2 = AppbrandChooseLocationActivity.this;
                appbrandChooseLocationActivity2.cameraChangedCount++;
                if (appbrandChooseLocationActivity2.primaryLocationMoveRunnable != null) {
                    View view = appbrandChooseLocationActivity2.mapView;
                    Intrinsics.checkNotNull(view);
                    TimonTransmit.android_view_View_postDelayed(view, AppbrandChooseLocationActivity.this.primaryLocationMoveRunnable, 1000L);
                    return;
                }
                String tag = appbrandChooseLocationActivity2.getTAG();
                Object[] objArr = new Object[1];
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onCameraChangeFinish, shouldQueryPoiWhenCameraChange:");
                sb.append(AppbrandChooseLocationActivity.this.shouldQueryPoiWhenCameraChange);
                sb.append(", cameraPosition:");
                Double dValueOf2 = null;
                if (bdpCameraPosition != null && (bdpLatLng2 = bdpCameraPosition.latLng) != null) {
                    dValueOf = Double.valueOf(bdpLatLng2.latitude);
                } else {
                    dValueOf = null;
                }
                sb.append(dValueOf);
                sb.append(',');
                if (bdpCameraPosition != null && (bdpLatLng = bdpCameraPosition.latLng) != null) {
                    dValueOf2 = Double.valueOf(bdpLatLng.longitude);
                }
                sb.append(dValueOf2);
                objArr[0] = StringBuilderCache.release(sb);
                BdpLogger.i(tag, objArr);
                if (bdpCameraPosition != null && bdpCameraPosition.latLng != null) {
                    AppbrandChooseLocationActivity appbrandChooseLocationActivity3 = AppbrandChooseLocationActivity.this;
                    appbrandChooseLocationActivity3.mapCenterLatLng = bdpCameraPosition.latLng;
                    appbrandChooseLocationActivity3.updateResetLocationDrawable();
                    AppbrandChooseLocationActivity appbrandChooseLocationActivity4 = AppbrandChooseLocationActivity.this;
                    if (appbrandChooseLocationActivity4.shouldQueryPoiWhenCameraChange && appbrandChooseLocationActivity4.isLocationUpdated) {
                        View view2 = appbrandChooseLocationActivity4.mapView;
                        Intrinsics.checkNotNull(view2);
                        TimonTransmit.android_view_View_removeCallbacks(view2, AppbrandChooseLocationActivity.this.queryPoiListForMapCenterRunnable);
                        View view3 = AppbrandChooseLocationActivity.this.mapView;
                        Intrinsics.checkNotNull(view3);
                        TimonTransmit.android_view_View_post(view3, AppbrandChooseLocationActivity.this.queryPoiListForMapCenterRunnable);
                    }
                }
                AppbrandChooseLocationActivity appbrandChooseLocationActivity5 = AppbrandChooseLocationActivity.this;
                appbrandChooseLocationActivity5.shouldQueryPoiWhenCameraChange = true;
                appbrandChooseLocationActivity5.shouldQueryCurLocationWhenQueryPoi = true;
            }
        });
        BdpMap mapImpl2 = getMapImpl();
        Intrinsics.checkNotNull(mapImpl2);
        mapImpl2.setOnLocationChangedListener(new BdpMap.OnLocateChangeListener() { // from class: com.tt.miniapp.map.AppbrandChooseLocationActivity.initListener.8
            @Override // com.bytedance.bdp.service.plug.map.model.BdpMap.OnLocateChangeListener
            public final void onLocationChanged(Location location, String str) {
                int i = AppbrandChooseLocationActivity.this.currentStep.get();
                AppbrandChooseLocationActivity appbrandChooseLocationActivity = AppbrandChooseLocationActivity.this;
                if (i < 1) {
                    appbrandChooseLocationActivity.currentStep.compareAndSet(i, 1);
                }
                if (AppbrandChooseLocationActivity.this.needInitPosition.getAndSet(false) && location != null) {
                    AppbrandChooseLocationActivity.this.moveToPoint(new BdpLatLng(location.getLatitude(), location.getLongitude()), true, true);
                    String tag = AppbrandChooseLocationActivity.this.getTAG();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("initPosition, ");
                    sb.append(location.getLatitude());
                    sb.append(',');
                    sb.append(location.getLongitude());
                    BdpLogger.i(tag, StringBuilderCache.release(sb));
                }
                String tag2 = AppbrandChooseLocationActivity.this.getTAG();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onLocationChanged, lastKnownLocation=");
                sb2.append(location.getLatitude());
                sb2.append(',');
                sb2.append(location.getLongitude());
                BdpLogger.i(tag2, StringBuilderCache.release(sb2));
                AppbrandChooseLocationActivity appbrandChooseLocationActivity2 = AppbrandChooseLocationActivity.this;
                appbrandChooseLocationActivity2.lastKnownLocation = location;
                BdpMap mapImpl3 = appbrandChooseLocationActivity2.getMapImpl();
                Intrinsics.checkNotNull(mapImpl3);
                mapImpl3.showLocateBluePoint(location);
                AppbrandChooseLocationActivity.this.updateResetLocationDrawable();
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.nla), new View.OnClickListener() { // from class: com.tt.miniapp.map.AppbrandChooseLocationActivity.initListener.9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_map_AppbrandChooseLocationActivity$initListener$9_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_map_AppbrandChooseLocationActivity$initListener$9__onClick$___twin___(View view) {
                AppbrandChooseLocationActivity appbrandChooseLocationActivity = AppbrandChooseLocationActivity.this;
                appbrandChooseLocationActivity.transitionScene(appbrandChooseLocationActivity.getSCENE_NORMAL());
            }

            public static void com_tt_miniapp_map_AppbrandChooseLocationActivity$initListener$9_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass9 anonymousClass9, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_map_AppbrandChooseLocationActivity$initListener$9_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass9, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass9.getClass().getName());
                    com_tt_miniapp_map_AppbrandChooseLocationActivity$initListener$9_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass9, view);
                }
            }

            public static void com_tt_miniapp_map_AppbrandChooseLocationActivity$initListener$9_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass9 anonymousClass9, View view) {
                String simpleName;
                anonymousClass9.com_tt_miniapp_map_AppbrandChooseLocationActivity$initListener$9__onClick$___twin___(view);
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
                    CatcherTrace.reportThrowable(e, "c.tt.m.map.AppbrandChooseLocationActivity$initListener$9", "com_tt_miniapp_map_AppbrandChooseLocationActivity$initListener$9_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        ((DraggableRecyclerView) _$_findCachedViewById(R.id.nk_)).setOffsetTopAndBottomListener(new DraggableRecyclerView.OffsetTopAndBottomListener() { // from class: com.tt.miniapp.map.AppbrandChooseLocationActivity.initListener.10
            @Override // com.tt.miniapp.map.widget.DraggableRecyclerView.OffsetTopAndBottomListener
            public void onChange() {
                int i;
                AppbrandChooseLocationActivity.this._$_findCachedViewById(R.id.nk5).setTranslationY((-(((DraggableRecyclerView) AppbrandChooseLocationActivity.this._$_findCachedViewById(R.id.nk_)).getDraggableVerticalDistance() - AppbrandChooseLocationActivity.this._$_findCachedViewById(R.id.nk_).getTranslationY())) / 2.0f);
                ViewGroup.LayoutParams layoutParams = AppbrandChooseLocationActivity.this._$_findCachedViewById(R.id.nk3).getLayoutParams();
                if (layoutParams == null) {
                    AppbrandChooseLocationActivity.this._$_findCachedViewById(R.id.nk3).requestLayout();
                }
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    i = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                } else {
                    i = 0;
                }
                AppbrandChooseLocationActivity.this._$_findCachedViewById(R.id.nk3).setTranslationY(((AppbrandChooseLocationActivity.this._$_findCachedViewById(R.id.nk_).getTop() + AppbrandChooseLocationActivity.this._$_findCachedViewById(R.id.nk_).getTranslationY()) - AppbrandChooseLocationActivity.this._$_findCachedViewById(R.id.nk3).getBottom()) - i);
                AppbrandChooseLocationActivity.this._$_findCachedViewById(R.id.nk4).setTranslationY(((-(AppbrandChooseLocationActivity.this._$_findCachedViewById(R.id.nk_).getHeight() - AppbrandChooseLocationActivity.this._$_findCachedViewById(R.id.nk_).getTranslationY())) / 2) + (AppbrandChooseLocationActivity.this._$_findCachedViewById(R.id.nk4).getHeight() / 2));
            }
        });
    }

    private final void checkAndSubmitPoiListData() {
        Pair<Integer, ? extends List<? extends BdpPoiInfo>> pair;
        List<? extends BdpPoiInfo> second;
        List<? extends BdpPoiInfo> second2;
        BdpPoiInfo bdpPoiInfo;
        List<? extends BdpPoiInfo> listEmptyList;
        Pair<Integer, ? extends List<? extends BdpPoiInfo>> pair2;
        List<? extends BdpPoiInfo> second3;
        int i = this.queryTaskId;
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d(this.TAG, "expectTaskId: ", Integer.valueOf(i), " queryCurAddress: ", this.queryCurLocationResult, " queryPoiList: ", this.queryPoiListResult);
        }
        if (this.poiOnly) {
            Pair<Integer, ? extends List<? extends BdpPoiInfo>> pair3 = this.queryPoiListResult;
            if (pair3 != null) {
                Intrinsics.checkNotNull(pair3);
                if (pair3.getFirst().intValue() == i && (pair2 = this.queryPoiListResult) != null && (second3 = pair2.getSecond()) != null && (!second3.isEmpty())) {
                    Pair<Integer, ? extends List<? extends BdpPoiInfo>> pair4 = this.queryPoiListResult;
                    Intrinsics.checkNotNull(pair4);
                    updatePoiList(pair4.getSecond());
                    setPoiListLoadingState(false, false);
                    int i2 = this.currentStep.get();
                    if (i2 < 3) {
                        this.currentStep.compareAndSet(i2, 3);
                        return;
                    }
                    return;
                }
            }
            BdpLogger.e(this.TAG, "checkAndSubmitPoiListData keep loading!(poiOnly)");
            return;
        }
        Pair<Integer, ? extends BdpPoiInfo> pair5 = this.queryCurLocationResult;
        if (pair5 != null && pair5.getFirst().intValue() == i && (pair = this.queryPoiListResult) != null && pair.getFirst().intValue() == i) {
            Pair<Integer, ? extends BdpPoiInfo> pair6 = this.queryCurLocationResult;
            if (pair6 != null && pair6.getSecond() != null) {
                Pair<Integer, ? extends BdpPoiInfo> pair7 = this.queryCurLocationResult;
                Intrinsics.checkNotNull(pair7);
                BdpPoiInfo second4 = pair7.getSecond();
                Intrinsics.checkNotNull(second4);
                updatePoiListHeader(second4);
                Pair<Integer, ? extends List<? extends BdpPoiInfo>> pair8 = this.queryPoiListResult;
                if (pair8 == null || (listEmptyList = pair8.getSecond()) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                updatePoiList(listEmptyList);
                setPoiListLoadingState(false, false);
                int i3 = this.currentStep.get();
                if (i3 >= 3) {
                    return;
                }
                this.currentStep.compareAndSet(i3, 3);
                return;
            }
            Pair<Integer, ? extends List<? extends BdpPoiInfo>> pair9 = this.queryPoiListResult;
            if (pair9 != null && (second = pair9.getSecond()) != null && (!second.isEmpty())) {
                Pair<Integer, ? extends List<? extends BdpPoiInfo>> pair10 = this.queryPoiListResult;
                Intrinsics.checkNotNull(pair10);
                updatePoiList(pair10.getSecond());
                Pair<Integer, ? extends List<? extends BdpPoiInfo>> pair11 = this.queryPoiListResult;
                if (pair11 != null && (second2 = pair11.getSecond()) != null && (bdpPoiInfo = (BdpPoiInfo) CollectionsKt___CollectionsKt.firstOrNull((List) second2)) != null) {
                    this.selectPoi = bdpPoiInfo;
                }
                this.poiListAdapter.selectFirst();
                setPoiListLoadingState(false, false);
                int i4 = this.currentStep.get();
                if (i4 >= 3) {
                    return;
                }
                this.currentStep.compareAndSet(i4, 3);
                return;
            }
            BdpLogger.e(this.TAG, "checkAndSubmitPoiListData keep loading!(curLocation & poi null)");
            return;
        }
        BdpLogger.e(this.TAG, "checkAndSubmitPoiListData keep loading! Id not match");
    }

    private final void updatePoiList(List<? extends BdpPoiInfo> list) {
        this.poiListAdapter.setPoiInfoList(list);
    }

    private final void updatePoiListHeader(BdpPoiInfo bdpPoiInfo) {
        this.poiListAdapter.setHeaderLocationInfo(bdpPoiInfo);
    }

    public final void setQueryCurLocationResult(Pair<Integer, ? extends BdpPoiInfo> pair) {
        this.queryCurLocationResult = pair;
        checkAndSubmitPoiListData();
    }

    public final void setQueryPoiListResult(Pair<Integer, ? extends List<? extends BdpPoiInfo>> pair) {
        this.queryPoiListResult = pair;
        checkAndSubmitPoiListData();
    }

    public final void updateSearchResultList(List<? extends BdpPoiInfo> list) {
        this.searchResultAdapter.setPoiInfoList(list);
    }

    public static void com_tt_miniapp_map_AppbrandChooseLocationActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(AppbrandChooseLocationActivity appbrandChooseLocationActivity) {
        com_tt_miniapp_map_AppbrandChooseLocationActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(appbrandChooseLocationActivity);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(appbrandChooseLocationActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.map.app74", "com_tt_miniapp_map_AppbrandChooseLocationActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void com_tt_miniapp_map_AppbrandChooseLocationActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(AppbrandChooseLocationActivity appbrandChooseLocationActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(appbrandChooseLocationActivity);
        appbrandChooseLocationActivity.com_tt_miniapp_map_AppbrandChooseLocationActivity__onResume$___twin___();
    }

    public static void com_tt_miniapp_map_AppbrandChooseLocationActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(AppbrandChooseLocationActivity appbrandChooseLocationActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(appbrandChooseLocationActivity);
        appbrandChooseLocationActivity.com_tt_miniapp_map_AppbrandChooseLocationActivity__onStart$___twin___();
    }

    public static void com_tt_miniapp_map_AppbrandChooseLocationActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(AppbrandChooseLocationActivity appbrandChooseLocationActivity) {
        appbrandChooseLocationActivity.com_tt_miniapp_map_AppbrandChooseLocationActivity__onStop$___twin___();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(appbrandChooseLocationActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.tt.m.map.app74", "com_tt_miniapp_map_AppbrandChooseLocationActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewFindViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    public final float getDistanceToUser(BdpLatLng bdpLatLng) {
        Location location = this.lastKnownLocation;
        if (location != null && bdpLatLng != null) {
            float[] fArr = new float[1];
            Intrinsics.checkNotNull(location);
            double latitude = location.getLatitude();
            Location location2 = this.lastKnownLocation;
            Intrinsics.checkNotNull(location2);
            Location.distanceBetween(latitude, location2.getLongitude(), bdpLatLng.latitude, bdpLatLng.longitude, fArr);
            return fArr[0];
        }
        return -1.0f;
    }

    public final void querySearchResult(final String str) {
        BdpLatLng bdpLatLng;
        BdpLocator.ISearchTask iSearchTask = this.poiKeywordSearchTask;
        if (iSearchTask != null) {
            iSearchTask.cancel();
        }
        BdpLocator locatorService = getLocatorService();
        Intrinsics.checkNotNull(locatorService);
        Location location = this.lastKnownLocation;
        if (location != null) {
            Intrinsics.checkNotNull(location);
            double latitude = location.getLatitude();
            Location location2 = this.lastKnownLocation;
            Intrinsics.checkNotNull(location2);
            bdpLatLng = new BdpLatLng(latitude, location2.getLongitude());
        } else {
            bdpLatLng = null;
        }
        this.poiKeywordSearchTask = locatorService.searchPoiListByKeyword(bdpLatLng, str, this.lastKnownCity, 50, 0, new BdpLocator.PoiResultCallback() { // from class: com.tt.miniapp.map.AppbrandChooseLocationActivity.querySearchResult.1
            @Override // com.bytedance.bdp.serviceapi.defaults.map.model.BdpLocator.PoiResultCallback
            public void onFailed() {
                String tag = AppbrandChooseLocationActivity.this.getTAG();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("queryPoiListByKeyword=");
                sb.append(str);
                sb.append(" failed");
                BdpLogger.e(tag, StringBuilderCache.release(sb));
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.map.model.BdpLocator.PoiResultCallback
            public void onSucceed(List<BdpPoiInfo> poiInfoList) {
                Intrinsics.checkNotNullParameter(poiInfoList, "poiInfoList");
                AppbrandChooseLocationActivity.this.updateSearchResultList(poiInfoList);
                AppbrandChooseLocationActivity.this._$_findCachedViewById(R.id.nlb).setVisibility(0);
            }
        });
    }

    public void com_tt_miniapp_map_AppbrandChooseLocationActivity__onCreate$___twin___(Bundle bundle) {
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d00d4);
        if (getMapImpl() == null) {
            finish();
            return;
        }
        BdpAppContext bdpAppContext = this.mAppContext;
        if (bdpAppContext == null) {
            finish();
            return;
        }
        Intrinsics.checkNotNull(bdpAppContext);
        AuthorizeManager authorizeManager = ((AuthorizationService) bdpAppContext.getService(AuthorizationService.class)).getAuthorizeManager();
        BdpMap mapImpl = getMapImpl();
        Intrinsics.checkNotNull(mapImpl);
        mapImpl.setHasGrantLocatingPermission(authorizeManager.isGranted(MiniAppPermissions.LOCATION));
        BdpMap mapImpl2 = getMapImpl();
        Intrinsics.checkNotNull(mapImpl2);
        View viewCreateMapView = mapImpl2.createMapView(this);
        if (viewCreateMapView == null) {
            finish();
            return;
        }
        this.mapView = viewCreateMapView;
        BdpMap mapImpl3 = getMapImpl();
        Intrinsics.checkNotNull(mapImpl3);
        mapImpl3.onActivityCreated(bundle);
        BdpMap mapImpl4 = getMapImpl();
        Intrinsics.checkNotNull(mapImpl4);
        mapImpl4.setScale(this.DEFAULT_MAP_SCALE);
        initViews(bundle);
        initListener();
    }

    public final void transitionScene(int i) {
        if (this.currentScene == i) {
            return;
        }
        this.transitionAnimators.cancel();
        if (i == this.SCENE_NORMAL) {
            this.transitionAnimators.playTogether(createTransitionAnimators(false));
            _$_findCachedViewById(R.id.nla).setVisibility(8);
            ((TextView) _$_findCachedViewById(R.id.nld)).setText(R.string.__res_0x7f115982);
            if (TextUtils.isEmpty(((EditText) _$_findCachedViewById(R.id.nk__res_0x7f0a5b42)).getText())) {
                _$_findCachedViewById(R.id.nlb).setVisibility(8);
            }
            _$_findCachedViewById(R.id.nk__res_0x7f0a5b42).clearFocus();
            InputMethodUtil.hideSoftKeyboard((EditText) _$_findCachedViewById(R.id.nk__res_0x7f0a5b42), this);
        } else if (i == this.SCENE_SEARCH) {
            this.transitionAnimators.playTogether(createTransitionAnimators(true));
            _$_findCachedViewById(R.id.nla).setVisibility(0);
            ((TextView) _$_findCachedViewById(R.id.nld)).setText(R.string.__res_0x7f115976);
        }
        Path path = new Path();
        path.moveTo(0.0f, 0.0f);
        path.cubicTo(0.25f, 0.1f, 0.25f, 1.0f, 1.0f, 1.0f);
        this.transitionAnimators.setInterpolator(PathInterpolatorCompat.create(0.48f, 0.04f, 0.52f, 0.96f));
        this.transitionAnimators.start();
        this.currentScene = i;
    }

    private final Collection<Animator> createTransitionAnimators(boolean z) {
        if (z) {
            ValueAnimator duration = ValueAnimator.ofFloat(_$_findCachedViewById(R.id.nla).getAlpha(), 1.0f).setDuration(this.DEFAULT_TRANSITION_DURATION);
            duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tt.miniapp.map.AppbrandChooseLocationActivity.createTransitionAnimators.1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    View view_$_findCachedViewById = AppbrandChooseLocationActivity.this._$_findCachedViewById(R.id.nla);
                    Object animatedValue = it.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                    view_$_findCachedViewById.setAlpha(((Float) animatedValue).floatValue());
                }
            });
            ValueAnimator duration2 = ValueAnimator.ofFloat(_$_findCachedViewById(R.id.nk__res_0x7f0a5b41).getTranslationY(), -getResources().getDimension(R.dimen.__res_0x7f0707c5)).setDuration(this.DEFAULT_TRANSITION_DURATION);
            duration2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tt.miniapp.map.AppbrandChooseLocationActivity.createTransitionAnimators.2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    View view_$_findCachedViewById = AppbrandChooseLocationActivity.this._$_findCachedViewById(R.id.nk__res_0x7f0a5b41);
                    Object animatedValue = it.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                    view_$_findCachedViewById.setTranslationY(((Float) animatedValue).floatValue());
                }
            });
            ValueAnimator duration3 = ValueAnimator.ofFloat(_$_findCachedViewById(R.id.nk__res_0x7f0a5b42).getWidth(), _$_findCachedViewById(R.id.nld).getLeft() - UIUtils.dip2Px(this, 32.0f)).setDuration(this.DEFAULT_TRANSITION_DURATION);
            duration3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tt.miniapp.map.AppbrandChooseLocationActivity.createTransitionAnimators.3
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    ViewGroup.LayoutParams layoutParams = AppbrandChooseLocationActivity.this._$_findCachedViewById(R.id.nk__res_0x7f0a5b42).getLayoutParams();
                    if (layoutParams != null && (it.getAnimatedValue() instanceof Float)) {
                        Object animatedValue = it.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                        layoutParams.width = (int) ((Float) animatedValue).floatValue();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(AppbrandChooseLocationActivity.this._$_findCachedViewById(R.id.nk__res_0x7f0a5b42), layoutParams);
                    }
                }
            });
            ValueAnimator duration4 = ValueAnimator.ofFloat(_$_findCachedViewById(R.id.nk__res_0x7f0a5b42).getTranslationY(), UIUtils.dip2Px(this, 4.0f)).setDuration(this.DEFAULT_TRANSITION_DURATION);
            duration4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tt.miniapp.map.AppbrandChooseLocationActivity.createTransitionAnimators.4
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    View view_$_findCachedViewById = AppbrandChooseLocationActivity.this._$_findCachedViewById(R.id.nk__res_0x7f0a5b42);
                    Object animatedValue = it.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                    view_$_findCachedViewById.setTranslationY(((Float) animatedValue).floatValue());
                }
            });
            return CollectionsKt__CollectionsKt.listOf((Object[]) new ValueAnimator[]{duration, duration2, duration3, duration4});
        }
        ValueAnimator duration5 = ValueAnimator.ofFloat(_$_findCachedViewById(R.id.nk__res_0x7f0a5b41).getTranslationY(), 0.0f).setDuration(this.DEFAULT_TRANSITION_DURATION);
        duration5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tt.miniapp.map.AppbrandChooseLocationActivity.createTransitionAnimators.5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                Intrinsics.checkNotNullParameter(it, "it");
                View view_$_findCachedViewById = AppbrandChooseLocationActivity.this._$_findCachedViewById(R.id.nk__res_0x7f0a5b41);
                Object animatedValue = it.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                view_$_findCachedViewById.setTranslationY(((Float) animatedValue).floatValue());
            }
        });
        ValueAnimator duration6 = ValueAnimator.ofFloat(_$_findCachedViewById(R.id.nk__res_0x7f0a5b42).getWidth(), _$_findCachedViewById(R.id.nlc).getRight() - UIUtils.dip2Px(this, 32.0f)).setDuration(this.DEFAULT_TRANSITION_DURATION);
        duration6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tt.miniapp.map.AppbrandChooseLocationActivity.createTransitionAnimators.6
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                Intrinsics.checkNotNullParameter(it, "it");
                ViewGroup.LayoutParams layoutParams = AppbrandChooseLocationActivity.this._$_findCachedViewById(R.id.nk__res_0x7f0a5b42).getLayoutParams();
                if (layoutParams != null && (it.getAnimatedValue() instanceof Float)) {
                    Object animatedValue = it.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                    layoutParams.width = (int) ((Float) animatedValue).floatValue();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(AppbrandChooseLocationActivity.this._$_findCachedViewById(R.id.nk__res_0x7f0a5b42), layoutParams);
                }
            }
        });
        ValueAnimator duration7 = ValueAnimator.ofFloat(_$_findCachedViewById(R.id.nk__res_0x7f0a5b42).getTranslationY(), 0.0f).setDuration(this.DEFAULT_TRANSITION_DURATION);
        duration7.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tt.miniapp.map.AppbrandChooseLocationActivity.createTransitionAnimators.7
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                Intrinsics.checkNotNullParameter(it, "it");
                View view_$_findCachedViewById = AppbrandChooseLocationActivity.this._$_findCachedViewById(R.id.nk__res_0x7f0a5b42);
                Object animatedValue = it.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                view_$_findCachedViewById.setTranslationY(((Float) animatedValue).floatValue());
            }
        });
        return CollectionsKt__CollectionsKt.listOf((Object[]) new ValueAnimator[]{duration5, duration6, duration7});
    }

    private final void initViews(Bundle bundle) {
        ((ViewGroup) _$_findCachedViewById(R.id.nk5)).addView(this.mapView, 0, new RelativeLayout.LayoutParams(-1, -1));
        ImmersedStatusBarHelper.ImmersedStatusBarConfig immersedStatusBarConfig = new ImmersedStatusBarHelper.ImmersedStatusBarConfig();
        immersedStatusBarConfig.setFitsSystemWindows(true);
        immersedStatusBarConfig.setStatusBarColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#717171"));
        ImmersedStatusBarHelper immersedStatusBarHelper = new ImmersedStatusBarHelper(this, immersedStatusBarConfig);
        this.immersedStatusBarHelper = immersedStatusBarHelper;
        immersedStatusBarHelper.setup(false);
        ((RecyclerView) _$_findCachedViewById(R.id.nk_)).setAdapter(this.poiListAdapter);
        ((RecyclerView) _$_findCachedViewById(R.id.nlb)).setAdapter(this.searchResultAdapter);
        int i = getResources().getDisplayMetrics().heightPixels;
        int iDip2Px = (int) (i - UIUtils.dip2Px(this, 248.0f));
        int i2 = (int) (i * 0.6777d);
        final int i3 = (i2 + iDip2Px) - i;
        ViewGroup.LayoutParams layoutParams = _$_findCachedViewById(R.id.nk5).getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = i2;
        }
        ViewGroup.LayoutParams layoutParams2 = _$_findCachedViewById(R.id.nk_).getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.height = iDip2Px;
        }
        TimonTransmit.android_view_View_post(_$_findCachedViewById(R.id.nk3), new Runnable() { // from class: com.tt.miniapp.map.AppbrandChooseLocationActivity.initViews.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ((DraggableRecyclerView) AppbrandChooseLocationActivity.this._$_findCachedViewById(R.id.nk_)).setDraggableVerticalDistance(i3);
            }
        });
        this.poiListAdapter.setPlaceHolderHeight(iDip2Px - i3);
        if (getIntent() != null) {
            double doubleExtra = getIntent().getDoubleExtra("latitude", Double.NaN);
            double doubleExtra2 = getIntent().getDoubleExtra("longitude", Double.NaN);
            boolean booleanExtra = getIntent().getBooleanExtra("poiOnly", false);
            this.poiOnly = booleanExtra;
            this.poiListAdapter.setPoiOnly(booleanExtra);
            if (!Double.isNaN(doubleExtra) && !Double.isNaN(doubleExtra2)) {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d(this.TAG, "has prefer lat long", Double.valueOf(doubleExtra), Double.valueOf(doubleExtra2));
                }
                this.preferLatLng = new BdpLatLng(doubleExtra, doubleExtra2);
                this.needInitPosition.set(false);
                this.primaryLocationMoveRunnable = new Runnable() { // from class: com.tt.miniapp.map.AppbrandChooseLocationActivity.initViews.2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        AppbrandChooseLocationActivity appbrandChooseLocationActivity = AppbrandChooseLocationActivity.this;
                        appbrandChooseLocationActivity.moveToPoint(appbrandChooseLocationActivity.preferLatLng, true, true);
                        AppbrandChooseLocationActivity.this.primaryLocationMoveRunnable = null;
                    }
                };
            }
        }
        ((TextView) _$_findCachedViewById(R.id.nk__res_0x7f0a5b42)).setImeOptions(3);
        ((ImageView) _$_findCachedViewById(R.id.nk2)).setColorFilter(-14540254);
        BdpLocatePointStyle bdpLocatePointStyle = new BdpLocatePointStyle(BitmapFactory.decodeResource(getResources(), R.drawable.__res_0x7f084649), Color.argb(0, 0, 0, 0), 1.0f, Color.argb(10, 42, 144, 215), true);
        BdpMap mapImpl = getMapImpl();
        Intrinsics.checkNotNull(mapImpl);
        mapImpl.setMyLocatePointStyle(bdpLocatePointStyle);
    }

    public static void com_tt_miniapp_map_AppbrandChooseLocationActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(AppbrandChooseLocationActivity appbrandChooseLocationActivity, Bundle bundle) {
        String name = appbrandChooseLocationActivity.getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(appbrandChooseLocationActivity.getSupportFragmentManager());
        }
        appbrandChooseLocationActivity.com_tt_miniapp_map_AppbrandChooseLocationActivity__onCreate$___twin___(bundle);
    }

    private final void setPoiListLoadingState(boolean z, boolean z2) {
        if (z2) {
            this.poiListAdapter.setPoiInfoList(CollectionsKt__CollectionsKt.emptyList());
            this.poiListAdapter.setShowCurrentLocationHeader(false);
        }
        if (z) {
            ((NewMiniappRefreshHeaderView) _$_findCachedViewById(R.id.nk4)).startAnimation(0);
            _$_findCachedViewById(R.id.nk4).setVisibility(0);
        } else {
            ((NewMiniappRefreshHeaderView) _$_findCachedViewById(R.id.nk4)).pauseAnimation();
            _$_findCachedViewById(R.id.nk4).setVisibility(4);
        }
    }

    public final void finish(boolean z, BdpPoiInfo bdpPoiInfo) {
        String str;
        String str2;
        List<? extends BdpPoiInfo> second;
        List<? extends BdpPoiInfo> second2;
        String str3 = this.TAG;
        Object[] objArr = new Object[1];
        StringBuilder sb = new StringBuilder("isCancel=");
        sb.append(z);
        sb.append(", result=");
        sb.append(bdpPoiInfo);
        sb.append(", currentStep: ");
        sb.append(this.currentStep.get());
        sb.append(", ");
        Pair<Integer, ? extends BdpPoiInfo> pair = this.queryCurLocationResult;
        String str4 = "curLocation";
        String str5 = null;
        if (pair != null && pair.getSecond() != null) {
            str = "curLocation";
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(", ");
        Pair<Integer, ? extends List<? extends BdpPoiInfo>> pair2 = this.queryPoiListResult;
        if (pair2 != null && (second2 = pair2.getSecond()) != null && (!second2.isEmpty())) {
            str2 = "poiList";
        } else {
            str2 = null;
        }
        sb.append(str2);
        objArr[0] = sb.toString();
        BdpLogger.i(str3, objArr);
        if (z) {
            setResult(0);
        } else {
            Intent intent = new Intent();
            if (bdpPoiInfo != null) {
                intent.putExtra("poi", bdpPoiInfo);
                setResult(-1, intent);
            } else {
                StringBuilder sb2 = new StringBuilder("result is empty, ");
                sb2.append(this.currentStep.get());
                sb2.append(", ");
                Pair<Integer, ? extends BdpPoiInfo> pair3 = this.queryCurLocationResult;
                if (pair3 == null || pair3.getSecond() == null) {
                    str4 = null;
                }
                sb2.append(str4);
                sb2.append(", ");
                Pair<Integer, ? extends List<? extends BdpPoiInfo>> pair4 = this.queryPoiListResult;
                if (pair4 != null && (second = pair4.getSecond()) != null && (true ^ second.isEmpty())) {
                    str5 = "poiList";
                }
                sb2.append(str5);
                intent.putExtra("emptyReason", sb2.toString());
                setResult(10, intent);
            }
        }
        finish();
    }

    public final void queryPoiListAndCurAddress(double d, double d2) {
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("queryPoiListAndCurAddress, shouldQueryCurLocationWhenQueryPoi:");
        sb.append(this.shouldQueryCurLocationWhenQueryPoi);
        BdpLogger.i(str, StringBuilderCache.release(sb));
        BdpLocator.ISearchTask iSearchTask = this.poiLatLngSearchTask;
        if (iSearchTask != null) {
            iSearchTask.cancel();
        }
        final BdpLatLng bdpLatLng = new BdpLatLng(d, d2);
        this.queryTaskId++;
        setPoiListLoadingState(true, true);
        if (this.shouldQueryCurLocationWhenQueryPoi && !this.poiOnly) {
            BdpLogger.i(this.TAG, "query current address, taskId: ", Integer.valueOf(this.queryTaskId), Double.valueOf(d), Double.valueOf(d2));
            BdpMap mapImpl = getMapImpl();
            Intrinsics.checkNotNull(mapImpl);
            mapImpl.queryAddressNameByLatLng(bdpLatLng, new BdpMap.RegeocodeSearchedListener() { // from class: com.tt.miniapp.map.AppbrandChooseLocationActivity.queryPoiListAndCurAddress.1
                public final int taskId;

                public final int getTaskId() {
                    return this.taskId;
                }

                {
                    this.taskId = AppbrandChooseLocationActivity.this.queryTaskId;
                }

                @Override // com.bytedance.bdp.service.plug.map.model.BdpMap.RegeocodeSearchedListener
                public void onRegeocodeSearchedListener(boolean z, String str2, String str3) {
                    BdpLogger.i(AppbrandChooseLocationActivity.this.getTAG(), "query current address result: ", Boolean.valueOf(z), Integer.valueOf(this.taskId));
                    if (z) {
                        int i = this.taskId;
                        AppbrandChooseLocationActivity appbrandChooseLocationActivity = AppbrandChooseLocationActivity.this;
                        if (i == appbrandChooseLocationActivity.queryTaskId) {
                            int i2 = appbrandChooseLocationActivity.currentStep.get();
                            AppbrandChooseLocationActivity appbrandChooseLocationActivity2 = AppbrandChooseLocationActivity.this;
                            if (i2 < 2) {
                                appbrandChooseLocationActivity2.currentStep.compareAndSet(i2, 2);
                            }
                            BdpPoiInfo bdpPoiInfo = new BdpPoiInfo();
                            bdpPoiInfo.distanceInMeter = (long) AppbrandChooseLocationActivity.this.getDistanceFromMapCenterToUser();
                            if (TextUtils.isEmpty(str2)) {
                                str2 = str3;
                            }
                            bdpPoiInfo.poiAddress = str2;
                            bdpPoiInfo.latLng = bdpLatLng;
                            AppbrandChooseLocationActivity.this.setQueryCurLocationResult(new Pair<>(Integer.valueOf(this.taskId), bdpPoiInfo));
                            AppbrandChooseLocationActivity.this.selectPoi = bdpPoiInfo;
                            return;
                        }
                    }
                    BdpLogger.e(AppbrandChooseLocationActivity.this.getTAG(), "query current address fail");
                    AppbrandChooseLocationActivity.this.setQueryCurLocationResult(new Pair<>(Integer.valueOf(this.taskId), null));
                }
            });
        }
        BdpLogger.i(this.TAG, "query poi list, taskId: ", Integer.valueOf(this.queryTaskId), Double.valueOf(d), Double.valueOf(d2));
        BdpLocator locatorService = getLocatorService();
        Intrinsics.checkNotNull(locatorService);
        this.poiLatLngSearchTask = locatorService.searchPoiListByLatLng(bdpLatLng, 50, 0, 5000, new BdpLocator.PoiResultCallback() { // from class: com.tt.miniapp.map.AppbrandChooseLocationActivity.queryPoiListAndCurAddress.2
            public final int taskId;

            public final int getTaskId() {
                return this.taskId;
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.map.model.BdpLocator.PoiResultCallback
            public void onFailed() {
                BdpLogger.e(AppbrandChooseLocationActivity.this.getTAG(), "queryPoiListByLatLng failed");
                AppbrandChooseLocationActivity.this.setQueryPoiListResult(new Pair<>(Integer.valueOf(this.taskId), CollectionsKt__CollectionsKt.emptyList()));
            }

            {
                this.taskId = AppbrandChooseLocationActivity.this.queryTaskId;
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.map.model.BdpLocator.PoiResultCallback
            public void onSucceed(List<BdpPoiInfo> poiInfoList) {
                BdpPoiInfo bdpPoiInfo;
                Intrinsics.checkNotNullParameter(poiInfoList, "poiInfoList");
                for (BdpPoiInfo bdpPoiInfo2 : poiInfoList) {
                    bdpPoiInfo2.distanceInMeter = (long) AppbrandChooseLocationActivity.this.getDistanceToUser(bdpPoiInfo2.latLng);
                }
                AppbrandChooseLocationActivity.this.setQueryPoiListResult(new Pair<>(Integer.valueOf(this.taskId), poiInfoList));
                int i = AppbrandChooseLocationActivity.this.currentStep.get();
                AppbrandChooseLocationActivity appbrandChooseLocationActivity = AppbrandChooseLocationActivity.this;
                if (i < 2) {
                    appbrandChooseLocationActivity.currentStep.compareAndSet(i, 2);
                }
                if (AppbrandChooseLocationActivity.this.poiOnly && (bdpPoiInfo = (BdpPoiInfo) CollectionsKt___CollectionsKt.firstOrNull((List) poiInfoList)) != null) {
                    AppbrandChooseLocationActivity.this.selectPoi = bdpPoiInfo;
                }
            }
        });
    }

    public final void moveToPoint(BdpLatLng bdpLatLng, boolean z, boolean z2) {
        if (bdpLatLng != null) {
            this.shouldQueryPoiWhenCameraChange = z;
            this.shouldQueryCurLocationWhenQueryPoi = z2;
            BdpPool.postMain(new ALambdaS560S0200000_35(this, bdpLatLng, 78));
        }
    }

    public static boolean com_tt_miniapp_map_AppbrandChooseLocationActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(AppbrandChooseLocationActivity appbrandChooseLocationActivity, int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), appbrandChooseLocationActivity.getClass().getName(), null);
        }
        return appbrandChooseLocationActivity.com_tt_miniapp_map_AppbrandChooseLocationActivity__onKeyDown$___twin___(i, keyEvent);
    }
}
