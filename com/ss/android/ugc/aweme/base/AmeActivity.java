package com.ss.android.ugc.aweme.base;

import X.C0WXI;
import X.C0WXM;
import X.C0WXN;
import X.C0WXP;
import X.C1254810ieK;
import X.C1301920jsJ;
import X.C1301940jsL;
import X.C1303090juC;
import X.C1303140juH;
import X.C1303200juN;
import X.C1306510jzi;
import X.C817760Vvn;
import X.C831880WdT;
import X.InterfaceC1303100juD;
import X.InterfaceC1303110juE;
import X.InterfaceC1303120juF;
import X.LayoutInflaterFactory2C1303150juI;
import Y.AObjectS336S0200000_28;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.aweme.fluent.inflater.FluentCleanFactory;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.ies.uikit.base.ActivityTransUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.analysis.Analysis;
import com.ss.android.ugc.aweme.analysis.AnalysisProvider;
import com.ss.android.ugc.aweme.base.activity.ActivityResultListener;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.base.activity.IActivityResult;
import com.ss.android.ugc.aweme.base.api.IBindEventBus;
import com.ss.android.ugc.aweme.base.utils.SwipeBackHelperV2;
import com.ss.android.ugc.aweme.common.ability.AppMonitorAbility;
import com.ss.android.ugc.aweme.decoupling.service.PadBaseAbilityServiceImpl;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.ABFrescoColorModeOpt;
import com.ss.android.ugc.aweme.setting.DeepLinkBackUrlAllowListSetting;
import com.ss.android.ugc.aweme.setting.DouyinDayNightSwitch;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import com.ss.android.ugc.aweme.utils.NavigationBarUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public class AmeActivity extends AbsActivity implements AnalysisProvider, IBindEventBus, SwipeBackHelperV2.OnSwipeChangeListener, IActivityResult {
    public Map<String, AmeSSActivity.IOnActivityResultListener> mActivityResultListenerList;
    public ActivityResultListener mAnnieXActivityResultListener;
    public Intent mCurrentIntent;
    public C0WXI mDeeplinkBackView;
    public long mDestroyTime;
    public int mLocalCurrentSkin = -1;
    public ProgressDialog mProgressDialog;
    public Map<String, InterfaceC1303100juD> mRequestPermissionResultListenerList;
    public SwipeBackHelperV2 mSwipeBackHelperV2;

    /* renamed from: com_ss_android_ugc_aweme_base_AmeActivity_-615353494_com_bytedance_ies_uikit_base_AbsActivity_onRequestPermissionsResult_super, reason: not valid java name */
    public static void m811xdd28fcfc(AbsActivity absActivity, int i, String[] strArr, int[] iArr) {
        if (HeliosOptimize.shouldSkip(102611, absActivity)) {
            super.onRequestPermissionsResult(i, strArr, iArr);
            return;
        }
        Object[] objArr = {Integer.valueOf(i), strArr, iArr};
        if (HeliosOptimize.shouldSkip(102611, absActivity, objArr)) {
            super.onRequestPermissionsResult(i, strArr, iArr);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(I[Ljava/lang/String;[I)V");
        extraInfo.setHashTokenValue(-615353494);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(102611, "com/bytedance/ies/uikit/base/AbsActivity", "onRequestPermissionsResult", absActivity, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    public void com_ss_android_ugc_aweme_base_AmeActivity_fork_by_sceneContext_onActivityResult(int i, int i2, Intent intent) {
        com_ss_android_ugc_aweme_base_AmeActivity_com_ss_android_ugc_aweme_lancet_OnActivityResultLancet_onActivityResult(this, i, i2, intent);
    }

    public boolean enableUIRefreshMonitor() {
        return false;
    }

    public Analysis getAnalysis() {
        return null;
    }

    public boolean isRegisterEventBus() {
        return false;
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        com_ss_android_ugc_aweme_base_AmeActivity_fork_by_sceneContext_onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        com_ss_android_ugc_aweme_base_AmeActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(this, bundle);
    }

    public void onNightModeChanged() {
    }

    public boolean onPanelSlide(View view, View view2, float f) {
        return false;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        com_ss_android_ugc_aweme_base_AmeActivity_com_ss_android_ugc_aweme_lancet_LocationStateLancet_onRequestPermissionsResultForActivity(this, i, strArr, iArr);
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        com_ss_android_ugc_aweme_base_AmeActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    public boolean onSwipePreCancelConfirm() {
        return true;
    }

    public void onSwipeStateChange(int i, View view) {
    }

    public int subscriberPriority() {
        return 0;
    }

    public boolean useNewActivityInOutAnimation() {
        return false;
    }

    public boolean useNewActivitySlideStyle() {
        return false;
    }

    public void com_ss_android_ugc_aweme_base_AmeActivity__onStop$___twin___() {
        super.onStop();
    }

    public int getLocalCurrentSkin() {
        return this.mLocalCurrentSkin;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public void executeEnterAnimation() {
        overridePendingTransition(ActivityTransUtils.SLIDE_IN_RIGHT_NORMAL, ActivityTransUtils.SLIDE_OUT_LEFT_NORMAL);
    }

    public void executeExitAnimation() {
        overridePendingTransition(ActivityTransUtils.SLIDE_IN_LEFT_NORMAL, ActivityTransUtils.SLIDE_OUT_RIGHT_NORMAL);
    }

    public String[] getDeepLinkBackUrlAllowListSetting() {
        return DeepLinkBackUrlAllowListSetting.getDeepLinkBackUrlAllowListSetting();
    }

    public boolean checkIsMainThread() {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
            return true;
        }
        return false;
    }

    public void dismissProgressDialog() {
        ProgressDialog progressDialog = this.mProgressDialog;
        if (progressDialog != null && progressDialog.isShowing()) {
            this.mProgressDialog.dismiss();
        }
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        if (useNewActivityInOutAnimation()) {
            executeExitAnimation();
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        AppMonitorAbility.LIZJ().LIZIZ(null);
        tryRemoveDeeplinkBackView();
    }

    public ProgressDialog showProgressDialog() {
        return showProgressDialog(getString(R.string.__res_0x7f115414));
    }

    @Override // android.app.Activity
    public Intent getIntent() {
        Intent intent = super.getIntent();
        if (intent != null && !SmartRouter.isSmartIntent(intent)) {
            Intent intentSmartIntent = SmartRouter.smartIntent(intent);
            setIntent(intentSmartIntent);
            return intentSmartIntent;
        }
        return intent;
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        EventBus eventBus = EventBus.getDefault();
        if (isRegisterEventBus() && eventBus.isRegistered(this)) {
            eventBus.unregister(this);
        }
        this.mDestroyTime = System.currentTimeMillis();
        super.onDestroy();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        int iNeedUpdateSkin = TiktokSkinHelper.needUpdateSkin(this, this.mLocalCurrentSkin);
        if (iNeedUpdateSkin == 1) {
            recreate();
        }
        super.onStart();
        this.mLocalCurrentSkin = TiktokSkinHelper.currentLocalSkin();
        if (iNeedUpdateSkin == -1) {
            onNightModeChanged();
        }
    }

    private void setUpLayoutInflaterFactory() {
        C1301940jsL c1301940jsL = new C1301940jsL();
        addLayoutInflaterFactory(c1301940jsL);
        if (((ArrayList) c1301940jsL.LIZ).isEmpty()) {
            return;
        }
        c1301940jsL.LIZIZ(new C1303200juN(this));
        try {
            LayoutInflater.from(this).setFactory2(new LayoutInflaterFactory2C1303150juI(new C1301920jsJ(c1301940jsL)));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ba.ame3", "seuplayinf11fac2", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    private void windowLightNavigationBarApi26() {
        if (Build.VERSION.SDK_INT == 26) {
            Window window = getWindow();
            TypedValue typedValue = new TypedValue();
            boolean z = true;
            getTheme().resolveAttribute(R.attr.__res_0x7f040f3c, typedValue, true);
            if (typedValue.data == 0) {
                z = false;
            }
            NavigationBarUtil.setLightNavigationBarColor(window, z);
        }
    }

    @Override // android.app.Activity
    public void onUserInteraction() {
        super.onUserInteraction();
        ArrayList<InterfaceC1303120juF> arrayList = C1303090juC.LIZ;
        if (arrayList != null) {
            try {
                Iterator<InterfaceC1303120juF> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().onUserInteraction();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.use23", "ousint8", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    @Override // android.app.Activity
    public void onUserLeaveHint() {
        super.onUserLeaveHint();
        ArrayList<InterfaceC1303120juF> arrayList = C1303090juC.LIZ;
        if (arrayList != null) {
            try {
                Iterator<InterfaceC1303120juF> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().onUserLeaveHint();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.use23", "ouslea1hin", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public void tryRemoveDeeplinkBackView() {
        CrashlyticsWrapper.log(4, "AmeActivity", "tryRemoveDeeplinkBackView() called");
        if (this.mDeeplinkBackView != null && checkIsMainThread()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()), this.mDeeplinkBackView);
            this.mDeeplinkBackView = null;
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        String stringExtra;
        AppMonitorAbility.LIZJ().LIZIZ(this);
        super.onResume();
        Intent intent = this.mCurrentIntent;
        if (C0WXP.LIZLLL(intent, getDeepLinkBackUrlAllowListSetting())) {
            if (intent != null && (stringExtra = intent.getStringExtra("VENDOR_DEEPLINK_BACK_SCENE")) != null && stringExtra.length() > 0 && ((Boolean) DeeplinkBackSceneSettings.LIZ.getValue()).booleanValue()) {
                C0WXP.LIZIZ.put(stringExtra, intent);
            } else {
                addDeeplinkBackView(intent);
                this.mCurrentIntent = null;
            }
        }
    }

    public void initActivitySlide() {
        SwipeBackHelperV2 swipeBackHelperV2 = new SwipeBackHelperV2(this);
        this.mSwipeBackHelperV2 = swipeBackHelperV2;
        if (Build.VERSION.SDK_INT > 23) {
            swipeBackHelperV2.LIZ.getWindow().setBackgroundDrawable(new ColorDrawable(0));
            C1306510jzi c1306510jzi = new C1306510jzi(swipeBackHelperV2, swipeBackHelperV2.LIZ);
            swipeBackHelperV2.LIZJ = c1306510jzi;
            c1306510jzi.setPanelSlideListener(swipeBackHelperV2);
            C1306510jzi c1306510jzi2 = swipeBackHelperV2.LIZJ;
            if (c1306510jzi2 != null) {
                c1306510jzi2.setSliderFadeColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(C817760Vvn.LJ(), android.R.color.transparent));
            }
            Activity previousActivity = ActivityStack.getPreviousActivity(swipeBackHelperV2.LIZ);
            swipeBackHelperV2.LIZIZ = previousActivity;
            View viewLJFF = swipeBackHelperV2.LJFF(previousActivity);
            if (viewLJFF == null) {
                CrashlyticsWrapper.log(4, "ImSwipeBackHelper", "preView == null");
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(swipeBackHelperV2.LJ(), new ViewGroup.LayoutParams(-1, -1));
                swipeBackHelperV2.LJ().setPreContentView(viewLJFF);
                C1306510jzi c1306510jzi3 = swipeBackHelperV2.LIZJ;
                if (c1306510jzi3 != null) {
                    c1306510jzi3.addView(swipeBackHelperV2.LJ(), 0);
                }
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(swipeBackHelperV2.LIZ.getWindow());
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "getDecorView(...)");
                if (!(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup)) {
                    CrashlyticsWrapper.log(4, "ImSwipeBackHelper", "currentDecorView !is ViewGroup");
                } else {
                    ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt == null) {
                        CrashlyticsWrapper.log(4, "ImSwipeBackHelper", "currentView == null");
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(C817760Vvn.LJ(), R.color.BGPrimary));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                        viewGroup.addView(swipeBackHelperV2.LIZJ);
                        C1306510jzi c1306510jzi4 = swipeBackHelperV2.LIZJ;
                        if (c1306510jzi4 != null) {
                            c1306510jzi4.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, 1);
                        }
                    }
                }
            }
        }
        SwipeBackHelperV2 swipeBackHelperV22 = this.mSwipeBackHelperV2;
        swipeBackHelperV22.getClass();
        swipeBackHelperV22.LJ = this;
    }

    public void setActivityResultListener(ActivityResultListener activityResultListener) {
        this.mAnnieXActivityResultListener = activityResultListener;
    }

    private ProgressDialog getThemedProgressDialog(Context context) {
        return new ProgressDialog(context, 3);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        this.mCurrentIntent = intent;
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(int i) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_base_AmeActivity_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, i);
        windowLightNavigationBarApi26();
    }

    public void addLayoutInflaterFactory(C1301940jsL c1301940jsL) {
        if (enableUIRefreshMonitor()) {
            c1301940jsL.LIZIZ(new FluentCleanFactory());
        }
    }

    public InterfaceC1303100juD removeRequestPermissionResultListener(String str) {
        Map<String, InterfaceC1303100juD> map = this.mRequestPermissionResultListenerList;
        if (map == null) {
            return null;
        }
        return map.remove(str);
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_base_AmeActivity_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, view);
        windowLightNavigationBarApi26();
    }

    public static void com_ss_android_ugc_aweme_base_AmeActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(AmeActivity ameActivity) {
        ameActivity.com_ss_android_ugc_aweme_base_AmeActivity__onStop$___twin___();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(ameActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ba.ame3", "com_ss_android_ugc_aweme_base_AmeActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_base_AmeActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged(this, configuration);
        PadBaseAbilityServiceImpl.LIZJ().executeOperationInPadMode(new AObjectS336S0200000_28(this, configuration, 0));
    }

    public boolean removeAmeActivityResultListener(String str) {
        Map<String, AmeSSActivity.IOnActivityResultListener> map = this.mActivityResultListenerList;
        if (map == null || map.isEmpty() || this.mActivityResultListenerList.remove(str) == null) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Unit lambda$onConfigurationChanged$0(Configuration config) {
        CopyOnWriteArrayList<InterfaceC1303110juE> copyOnWriteArrayList = C1303140juH.LIZ;
        Intrinsics.checkNotNullParameter(config, "config");
        Iterator<InterfaceC1303110juE> it = C1303140juH.LIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().onConfigChange(config);
        }
        Intrinsics.checkNotNullParameter(this, "context");
        C831880WdT.LIZJ(this).setValue(config);
        return null;
    }

    public ProgressDialog showProgressDialog(String str) {
        if (this.mProgressDialog == null) {
            ProgressDialog themedProgressDialog = getThemedProgressDialog(this);
            this.mProgressDialog = themedProgressDialog;
            if (themedProgressDialog != null) {
                themedProgressDialog.setCanceledOnTouchOutside(false);
            }
        }
        ProgressDialog progressDialog = this.mProgressDialog;
        if (progressDialog != null && !progressDialog.isShowing()) {
            this.mProgressDialog.setMessage(str);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this.mProgressDialog);
        }
        return this.mProgressDialog;
    }

    private void addDeeplinkBackView(Intent intent) {
        if (intent != null && checkIsMainThread()) {
            ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow());
            C0WXI c0wxi = this.mDeeplinkBackView;
            if (c0wxi != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, c0wxi);
            }
            C0WXI c0wxiLIZ = C0WXP.LIZ(intent, this, getDeepLinkBackUrlAllowListSetting());
            this.mDeeplinkBackView = c0wxiLIZ;
            c0wxiLIZ.setDrawFinishListener(new C0WXM(getClass().getName()));
            C0WXP.LIZ = new C0WXN(getClass().getName());
            viewGroup.addView(this.mDeeplinkBackView);
        }
    }

    public void com_ss_android_ugc_aweme_base_AmeActivity__onCreate$___twin___(Bundle bundle) {
        Window window;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        if (useNewActivityInOutAnimation()) {
            executeEnterAnimation();
        }
        setUpLayoutInflaterFactory();
        super.onCreate(bundle);
        if (useNewActivitySlideStyle()) {
            initActivitySlide();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("current page：");
        sb.append(getClass().getSimpleName());
        CrashlyticsWrapper.log(StringBuilderCache.release(sb));
        EventBus eventBus = EventBus.getDefault();
        if (!eventBus.isRegistered(this) && isRegisterEventBus()) {
            eventBus.register(this);
        }
        this.mCurrentIntent = getIntent();
        this.mLocalCurrentSkin = !TiktokSkinHelper.isNightMode() ? 1 : 0;
        DouyinDayNightSwitch douyinDayNightSwitch = DouyinDayNightSwitch.INSTANCE;
        if (douyinDayNightSwitch.getDayNightMode() == douyinDayNightSwitch.getNIGHT_MODE() && (iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.BGPrimary)) != -15329245) {
            HashMap map = new HashMap();
            map.put("bg_primary", Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2));
            map.put("current_page", getClass().getSimpleName());
            map.put("uiMode", Integer.valueOf(getResources().getConfiguration().uiMode));
            TerminalMonitor.monitorStatusRate("douyin_show_error_day", 1, new JSONObject(map));
        }
        if (ABFrescoColorModeOpt.INSTANCE.getOpt() && Build.VERSION.SDK_INT >= 26 && (window = getWindow()) != null) {
            window.setColorMode(1);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_base_AmeActivity_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(AbsActivity absActivity, int i) {
        super.setContentView(i);
        C1254810ieK.LIZ(absActivity, absActivity.getWindow().getDecorView());
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_base_AmeActivity_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(AbsActivity absActivity, View view) {
        super.setContentView(view);
        C1254810ieK.LIZ(absActivity, absActivity.getWindow().getDecorView());
    }

    public void putAmeActivityResultListener(String str, AmeSSActivity.IOnActivityResultListener iOnActivityResultListener) {
        if (this.mActivityResultListenerList == null) {
            this.mActivityResultListenerList = new ConcurrentHashMap();
        }
        this.mActivityResultListenerList.put(str, iOnActivityResultListener);
    }

    public void putRequestPermissionResultListener(String str, InterfaceC1303100juD interfaceC1303100juD) {
        if (this.mRequestPermissionResultListenerList == null) {
            this.mRequestPermissionResultListenerList = new ConcurrentHashMap();
        }
        this.mRequestPermissionResultListenerList.put(str, interfaceC1303100juD);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_base_AmeActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged(AbsActivity absActivity, Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return;
        }
        try {
            PadCommonServiceImpl.LIZJ().setOrientationForBehind(absActivity, configuration);
        } catch (ClassCastException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ame3", "INVOKESPECIAL_com_ss_android_ugc_aweme_base_AmeActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged", "java/lang/ClassCastException", ProfileManager.VERSION);
            ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
        }
    }

    public static void com_ss_android_ugc_aweme_base_AmeActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(AmeActivity ameActivity, Bundle bundle) {
        String name = ameActivity.getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(ameActivity.getSupportFragmentManager());
        }
        ameActivity.com_ss_android_ugc_aweme_base_AmeActivity__onCreate$___twin___(bundle);
    }

    public boolean removeAmeActivityResultListener(String str, AmeSSActivity.IOnActivityResultListener iOnActivityResultListener) {
        Map<String, AmeSSActivity.IOnActivityResultListener> map = this.mActivityResultListenerList;
        if (map == null || map.isEmpty() || this.mActivityResultListenerList.get(str) != iOnActivityResultListener || this.mActivityResultListenerList.remove(str) == null) {
            return false;
        }
        return true;
    }

    public void com_ss_android_ugc_aweme_base_AmeActivity__onActivityResult$___twin___(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        ActivityResultListener activityResultListener = this.mAnnieXActivityResultListener;
        if (activityResultListener != null) {
            activityResultListener.onActivityResult(i, i2, intent);
        }
        Map<String, AmeSSActivity.IOnActivityResultListener> map = this.mActivityResultListenerList;
        if (map != null && !map.isEmpty()) {
            Iterator<AmeSSActivity.IOnActivityResultListener> it = this.mActivityResultListenerList.values().iterator();
            while (it.hasNext()) {
                it.next().onActivityResult(i, i2, intent);
            }
        }
    }

    public void com_ss_android_ugc_aweme_base_AmeActivity__onRequestPermissionsResult$___twin___(int i, String[] strArr, int[] iArr) {
        m811xdd28fcfc(this, i, strArr, iArr);
        if (this.mRequestPermissionResultListenerList == null) {
            return;
        }
        HashSet hashSet = new HashSet();
        for (Map.Entry<String, InterfaceC1303100juD> entry : this.mRequestPermissionResultListenerList.entrySet()) {
            String key = entry.getKey();
            InterfaceC1303100juD value = entry.getValue();
            value.onRequestPermissionsResult(i, strArr, iArr);
            value.LIZ();
            hashSet.add(key);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            this.mRequestPermissionResultListenerList.remove(it.next());
        }
    }

    public static void com_ss_android_ugc_aweme_base_AmeActivity_com_ss_android_ugc_aweme_lancet_LocationStateLancet_onRequestPermissionsResultForActivity(AmeActivity ameActivity, int i, String[] strArr, int[] iArr) {
        if (LocationStateOptAB.isCacheEnable()) {
            LocationStateHelper.dispatchStateChanged("permission-activity");
        }
        ameActivity.com_ss_android_ugc_aweme_base_AmeActivity__onRequestPermissionsResult$___twin___(i, strArr, iArr);
    }

    public static void com_ss_android_ugc_aweme_base_AmeActivity_com_ss_android_ugc_aweme_lancet_OnActivityResultLancet_onActivityResult(AmeActivity ameActivity, int i, int i2, Intent intent) {
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(ameActivity.getClass().getSimpleName());
        }
        ameActivity.com_ss_android_ugc_aweme_base_AmeActivity__onActivityResult$___twin___(i, i2, intent);
    }
}
