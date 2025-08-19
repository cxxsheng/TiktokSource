package com.ss.android.ugc.aweme.live;

import X.AbstractC945640abf;
import X.C049W;
import X.C0KS8;
import X.C0WHO;
import X.C19X2;
import X.C1EWF;
import X.C207500kI;
import X.C21634119eq;
import X.C490510J5i;
import X.C781000Udb;
import X.InterfaceC1302640jtT;
import X.InterfaceC1416290mqm;
import X.InterfaceC1524230pes;
import X.InterfaceC1524260pev;
import X.InterfaceC307850BvI;
import X.InterfaceC925600a5L;
import Y.ADListenerS724S0100000_44;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.container.HybridFragment;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.HybridContainerClass;
import com.bytedance.android.ec.adapter.api.browser.IECActivityResultListener;
import com.bytedance.android.livesdkapi.model.LinkMediaModel;
import com.bytedance.android.livesdkapi.view.IVideoFloatManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.util.DeeplinkVendorHelper;
import com.ss.android.ugc.aweme.base.AmeActivity;
import com.ss.android.ugc.aweme.base.activity.ActivityResultListener;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.deeplink.ab.DeeplinkHandlerActivityLaunchOptimizeExp;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.marketing.api.IECWidgetService;
import com.ss.android.ugc.aweme.marketing.impl.ECWidgetServiceImpl;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.national_task_api.ICommerceNationalTaskService;
import com.ss.android.ugc.aweme.national_task_impl.NationalTaskServiceImpl;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.pad_impl.fold.common.FoldCommonServiceImpl;
import com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import dalvik.system.PathClassLoader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;

/* loaded from: classes40.dex */
public class LiveDummyActivity extends AmeActivity implements InterfaceC307850BvI, IVideoFloatManager.AutoFloatEnable, C0KS8, InterfaceC1524230pes {
    public static boolean addAnchorRegistered;
    public static AbstractC945640abf mFactory;
    public IECActivityResultListener ecActivityResultListener;
    public LifecycleObserver lightMissionObserver;
    public InterfaceC1416290mqm liveBrowserFragment;
    public ICommerceNationalTaskService mCommerceNationalTaskService;
    public DmtStatusView mDmtStatusView;
    public ActivityResultListener onActivityResultListener;
    public InterfaceC1302640jtT onLiveActivityResultListener;
    public InterfaceC1524260pev secureMonitorEventListener;
    public final boolean tryFixWindowOrientation;
    public final Map<Fragment, InterfaceC1416290mqm> browserFragmentMap = new HashMap();
    public Boolean isEnableSliding = Boolean.FALSE;
    public LinkedList<Bundle> enterBundles = new LinkedList<>();

    public void com_ss_android_ugc_aweme_live_LiveDummyActivity__onStop$___twin___() {
        super.onStop();
    }

    public void com_ss_android_ugc_aweme_live_LiveDummyActivity_fork_by_sceneContext_onActivityResult(int i, int i2, Intent intent) {
        com_ss_android_ugc_aweme_live_LiveDummyActivity_com_ss_android_ugc_aweme_lancet_OnActivityResultLancet_onActivityResult(this, i, i2, intent);
    }

    @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.AutoFloatEnable
    public String getRequestPage() {
        return "h5";
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        com_ss_android_ugc_aweme_live_LiveDummyActivity_fork_by_sceneContext_onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        com_ss_android_ugc_aweme_live_LiveDummyActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(this, bundle);
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        com_ss_android_ugc_aweme_live_LiveDummyActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    public InterfaceC1416290mqm getBrowserFragment() {
        return getTopILiveBrowserFragment();
    }

    static {
        Lazy lazy = ServiceCache.LIZ;
        ServiceCache.LIZJ(ILiveSDKService.class, true);
        mFactory = null;
        addAnchorRegistered = false;
    }

    private int containerFragSize() {
        return getSupportFragmentManager().getFragments().size();
    }

    private InterfaceC1416290mqm getTopILiveBrowserFragment() {
        Fragment fragmentFindFragmentById = getSupportFragmentManager().findFragmentById(R.id.hkp);
        if (fragmentFindFragmentById != null) {
            return this.browserFragmentMap.get(fragmentFindFragmentById);
        }
        return null;
    }

    private void jumpPlayletCenter() {
        IPlayletHelperService playletHelper = PlayletServiceProvider.INSTANCE.getPlayletHelper();
        if (playletHelper != null) {
            playletHelper.LJJJ(this, getIntent().getStringExtra("original_scheme"));
        }
    }

    private void jumpToMallIfFromWidget() {
        IECWidgetService iECWidgetServiceLJFF = ECWidgetServiceImpl.LJFF();
        if (iECWidgetServiceLJFF != null) {
            iECWidgetServiceLJFF.LJ(this, getIntent().getStringExtra("url"));
        }
    }

    private void modifyOrientation() {
        if (!PadCommonServiceImpl.LIZJ().isPad()) {
            getResources().getConfiguration();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, 1);
        }
    }

    private void removePopFragmentEnterSavedBundle() {
        if (C207500kI.LIZ() && this.enterBundles.size() > 0) {
            this.enterBundles.removeLast();
        }
    }

    private void removeTopILiveBrowserFragment() {
        Fragment fragmentFindFragmentById = getSupportFragmentManager().findFragmentById(R.id.hkp);
        if (fragmentFindFragmentById != null) {
            this.browserFragmentMap.remove(fragmentFindFragmentById);
        }
    }

    @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.AutoFloatEnable
    public boolean isAutoFloatEnable() {
        Intent intent = getIntent();
        if (intent == null || intent.getIntExtra("intent_type", 0) != 1) {
            return false;
        }
        return true;
    }

    public boolean needDisableOpenAnimate() {
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            return extras.getBoolean("disable_open_animate");
        }
        return false;
    }

    public boolean needEnableTransparentBackground() {
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            return extras.getBoolean("enable_transparent_background");
        }
        return false;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        InterfaceC1416290mqm topILiveBrowserFragment = getTopILiveBrowserFragment();
        if (topILiveBrowserFragment != null) {
            topILiveBrowserFragment.onBackPressed();
            return;
        }
        removePopFragmentEnterSavedBundle();
        removeTopILiveBrowserFragment();
        super.onBackPressed();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.lightMissionObserver != null) {
            getLifecycle().removeObserver(this.lightMissionObserver);
            this.lightMissionObserver = null;
        }
        EventBusWrapper.unregister(this);
    }

    public LiveDummyActivity() {
        boolean zBooleanValue;
        Lazy lazy = ServiceCache.LIZ;
        if (ServiceCache.LIZIZ(InterfaceC925600a5L.class) != null) {
            zBooleanValue = ((Boolean) ((InterfaceC925600a5L) ServiceCache.LIZIZ(InterfaceC925600a5L.class)).getLiveSettingValue("live_try_fix_window_orientation", Boolean.TRUE)).booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.tryFixWindowOrientation = zBooleanValue;
        this.secureMonitorEventListener = null;
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public void finish() {
        jumpToMallIfFromWidget();
        jumpPlayletCenter();
        if (C207500kI.LIZ() && getSupportFragmentManager().getBackStackEntryCount() > 0) {
            removeTopILiveBrowserFragment();
            removePopFragmentEnterSavedBundle();
            getSupportFragmentManager().popBackStackImmediate();
        } else {
            super.finish();
            if (this.isEnableSliding.booleanValue()) {
                overridePendingTransition(0, R.anim.slide_out_right);
            }
        }
    }

    public static void registerAddAnchorMethod() {
        Lazy lazy = ServiceCache.LIZ;
        if (!((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).isLiveValid() || addAnchorRegistered) {
            return;
        }
        if (mFactory == null) {
            AbstractC945640abf abstractC945640abf = new AbstractC945640abf() { // from class: X.19X7
                @Override // X.AbstractC945640abf
                public final Map<String, BaseStatefulMethod.Provider> LIZ() {
                    HashMap map = new HashMap();
                    map.put("addAnchor", new C19X8().a);
                    return map;
                }
            };
            mFactory = abstractC945640abf;
            abstractC945640abf.LIZ = true;
        }
        if (((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getLiveService() != null) {
            ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getLiveService().addExternalJsBridgeFactory("", mFactory);
        }
        addAnchorRegistered = true;
    }

    public boolean initEnableSliding() {
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            Boolean boolValueOf = Boolean.valueOf(extras.getBoolean("is_slide_center", false));
            this.isEnableSliding = boolValueOf;
            if (boolValueOf.booleanValue()) {
                C049W c049w = new C049W(this);
                c049w.a = this;
                ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow());
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                c049w.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                viewGroup.addView(c049w);
                C490510J5i.LIZIZ(c049w.a, null);
            }
        }
        return this.isEnableSliding.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleLiveSchema$0(DialogInterface dialogInterface) {
        finish();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.ss.android.ugc.aweme.base.activity.IActivityResult
    public void setActivityResultListener(ActivityResultListener activityResultListener) {
        this.onActivityResultListener = activityResultListener;
    }

    @Override // X.C0KS8
    public void setECAnnieXActivityResultListener(IECActivityResultListener iECActivityResultListener) {
        this.ecActivityResultListener = iECActivityResultListener;
    }

    @Override // X.InterfaceC307850BvI
    public void setOnLiveActivityResultListener(InterfaceC1302640jtT interfaceC1302640jtT) {
        this.onLiveActivityResultListener = interfaceC1302640jtT;
    }

    @Override // X.InterfaceC1524230pes
    public void setSecureMonitorEventListener(InterfaceC1524260pev interfaceC1524260pev) {
        this.secureMonitorEventListener = interfaceC1524260pev;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        dispatchTouchEventToLightMission(motionEvent);
        InterfaceC1524260pev interfaceC1524260pev = this.secureMonitorEventListener;
        if (interfaceC1524260pev != null) {
            interfaceC1524260pev.onTouchEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public static void com_ss_android_ugc_aweme_live_LiveDummyActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(LiveDummyActivity liveDummyActivity) {
        liveDummyActivity.com_ss_android_ugc_aweme_live_LiveDummyActivity__onStop$___twin___();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(liveDummyActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.liv185", "com_ss_android_ugc_aweme_live_LiveDummyActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    private void dispatchTouchEventToLightMission(MotionEvent motionEvent) {
        if (this.mCommerceNationalTaskService == null) {
            this.mCommerceNationalTaskService = NationalTaskServiceImpl.LJJIIJZLJL();
        }
        LifecycleObserver lifecycleObserver = this.lightMissionObserver;
        if (lifecycleObserver instanceof C19X2) {
            this.mCommerceNationalTaskService.onDispatchTouchEvent((C19X2) lifecycleObserver, motionEvent);
        }
    }

    private void initLightMissionObserver(Bundle bundle) {
        ICommerceNationalTaskService iCommerceNationalTaskServiceLJJIIJZLJL = NationalTaskServiceImpl.LJJIIJZLJL();
        this.mCommerceNationalTaskService = iCommerceNationalTaskServiceLJJIIJZLJL;
        if (iCommerceNationalTaskServiceLJJIIJZLJL != null) {
            this.lightMissionObserver = iCommerceNationalTaskServiceLJJIIJZLJL.LJIJJ(bundle, getLifecycle());
        }
    }

    private void handleCommonVerify(Bundle bundle) {
        Lazy lazy = ServiceCache.LIZ;
        ILiveSDKService iLiveSDKService = (ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false);
        if (iLiveSDKService.getLiveService() != null) {
            Fragment fragmentCreateCommonVerifyFragment = iLiveSDKService.getLiveService().createCommonVerifyFragment(this, bundle);
            FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.add(R.id.hkp, fragmentCreateCommonVerifyFragment);
            fragmentTransactionBeginTransaction.commit();
        }
    }

    private boolean handleLiveSchema(Bundle bundle) {
        if (bundle == null) {
            return false;
        }
        Lazy lazy = ServiceCache.LIZ;
        ILiveSDKService iLiveSDKService = (ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false);
        String string = bundle.getString("url", null);
        if (iLiveSDKService.getLiveService() == null || string == null) {
            return false;
        }
        return iLiveSDKService.getLiveService().handleSchemaWithCallback(this, Uri.parse(string), new ADListenerS724S0100000_44(this, 3));
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_live_LiveDummyActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged(this, configuration);
        if (this.tryFixWindowOrientation) {
            boolean zIsPad = PadCommonServiceImpl.LIZJ().isPad();
            boolean zIsFoldDevice = FoldCommonServiceImpl.LJFF().isFoldDevice();
            if (!zIsPad && !zIsFoldDevice && configuration.orientation == 1) {
                handleOpenNewPage(getIntent());
            }
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        if (C207500kI.LIZ() && this.enterBundles.size() > 0) {
            String[] strArr = new String[this.enterBundles.size()];
            for (int i = 0; i < this.enterBundles.size(); i++) {
                String string = UUID.randomUUID().toString();
                strArr[i] = string;
                bundle.putBundle(string, this.enterBundles.get(i));
            }
            bundle.putStringArray("resume_fragment_tag", strArr);
        }
        super.onSaveInstanceState(bundle);
    }

    private Boolean addActivityAnimation(Intent intent) throws NumberFormatException {
        int i;
        int i2;
        try {
            Uri uri = Uri.parse(intent.getExtras().getString("origin_scheme", ""));
            String queryParameter = uri.getQueryParameter("enter_anim");
            if (queryParameter != null) {
                i = Integer.parseInt(queryParameter);
            } else {
                i = -1;
            }
            String queryParameter2 = uri.getQueryParameter("exit_anim");
            if (queryParameter2 != null) {
                i2 = Integer.parseInt(queryParameter2);
            } else {
                i2 = -1;
            }
            if (i != -1 && i2 != -1) {
                overridePendingTransition(i, i2);
                return Boolean.TRUE;
            }
            return Boolean.FALSE;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv185", "aacani", "java/lang/Exception", ProfileManager.VERSION);
            return Boolean.FALSE;
        }
    }

    private void handleLiveBrowser(Bundle bundle) {
        Lazy lazy = ServiceCache.LIZ;
        ILiveSDKService iLiveSDKService = (ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false);
        if (iLiveSDKService.getLiveService() != null) {
            InterfaceC1416290mqm interfaceC1416290mqmCreateLiveBrowserFragment = iLiveSDKService.getLiveService().createLiveBrowserFragment(bundle);
            this.liveBrowserFragment = interfaceC1416290mqmCreateLiveBrowserFragment;
            HybridFragment fragment = interfaceC1416290mqmCreateLiveBrowserFragment.getFragment();
            LiveHostOuterService.LJ().LJJJJIZL(fragment);
            registerAddAnchorMethod();
            if (fragment != null) {
                this.browserFragmentMap.put(fragment, this.liveBrowserFragment);
                handleEnterBundle(bundle, "live_browser", fragment);
                fragment.setArguments(bundle);
                addNewFragment(fragment, bundle.containsKey("commit_now"));
            }
        }
    }

    private void handleLiveLynx(Bundle bundle) {
        Fragment fragmentCreateLiveLynxFragment;
        Lazy lazy = ServiceCache.LIZ;
        ILiveSDKService iLiveSDKService = (ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false);
        initLightMissionObserver(bundle);
        if (iLiveSDKService.getLiveService() != null) {
            String string = bundle.getString("origin_scheme", null);
            if (string != null && string.contains("ec_register_lynx_lifecycle")) {
                fragmentCreateLiveLynxFragment = iLiveSDKService.getLiveService().createLiveLynxFragmentWithLifecycle(this, bundle, C781000Udb.LIZ(string));
            } else {
                fragmentCreateLiveLynxFragment = iLiveSDKService.getLiveService().createLiveLynxFragment(this, bundle);
            }
            LiveHostOuterService.LJ().LJJJJIZL(fragmentCreateLiveLynxFragment);
            registerAddAnchorMethod();
            if (fragmentCreateLiveLynxFragment != null) {
                handleEnterBundle(bundle, "live_lynx", fragmentCreateLiveLynxFragment);
                fragmentCreateLiveLynxFragment.setArguments(bundle);
                addNewFragment(fragmentCreateLiveLynxFragment, bundle.containsKey("commit_now"));
            }
        }
    }

    private void transformMediaModel(Intent intent) {
        ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("key_choose_media_data");
        ArrayList arrayList = new ArrayList();
        Iterator it = parcelableArrayListExtra.iterator();
        while (it.hasNext()) {
            MediaModel mediaModel = (MediaModel) it.next();
            LinkMediaModel linkMediaModel = new LinkMediaModel();
            linkMediaModel.a = FileAdapterUtils.LJIIJ(mediaModel);
            linkMediaModel.b = mediaModel.getRelativePath();
            linkMediaModel.c = mediaModel.getFileName();
            linkMediaModel.d = mediaModel.getFileSize();
            linkMediaModel.e = mediaModel.getThumbnail();
            arrayList.add(linkMediaModel);
        }
        intent.putExtra("key_choose_media_live_link_data", arrayList);
    }

    public void handleOpenNewPage(Intent intent) {
        Bundle extras = intent.getExtras();
        if (extras != null) {
            if (extras.containsKey("origin_scheme")) {
                Uri uri = Uri.parse(extras.getString("origin_scheme", ""));
                DeeplinkVendorHelper.LIZ(DeeplinkHandlerActivityLaunchOptimizeExp.LIZ(), this, getIntent(), uri);
            }
            if (!extras.containsKey("container_activity_on_create")) {
                extras.putLong("container_activity_on_create", System.currentTimeMillis());
            }
        }
        if (extras != null && !extras.containsKey("container_has_recreated")) {
            extras.putBoolean("container_has_recreated", false);
        }
        int intExtra = intent.getIntExtra("intent_type", 0);
        if (intExtra == 1) {
            handleLiveBrowser(extras);
            return;
        }
        if (intExtra == 3) {
            handleCommonVerify(extras);
            return;
        }
        if (intExtra == 4) {
            handleLiveLynx(extras);
        } else if (intExtra == 5) {
            handleLiveSchema(extras);
        } else {
            finish();
        }
    }

    private void handleResumeFragment(Bundle bundle) {
        for (String str : bundle.getStringArray("resume_fragment_tag")) {
            Bundle bundle2 = bundle.getBundle(str);
            if (bundle2 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("args class loader pre change is ");
                sb.append(bundle2.getClassLoader());
                C1EWF.LIZIZ(6, "liveDummyActivity", StringBuilderCache.release(sb));
                if (!OldPluginService.createIPluginServicebyMonsterPlugin(false).isDyMiraClassLoader(bundle2.getClassLoader()) && !(bundle2.getClassLoader() instanceof PathClassLoader)) {
                    ClassLoader classLoader = IPluginService.class.getClassLoader();
                    if (classLoader != null) {
                        bundle2.setClassLoader(classLoader);
                    } else if (getClass().getClassLoader() instanceof PathClassLoader) {
                        bundle2.setClassLoader(getClass().getClassLoader());
                    }
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("args class loader after change is ");
                sb2.append(bundle2.getClassLoader());
                C1EWF.LIZIZ(6, "liveDummyActivity", StringBuilderCache.release(sb2));
                String string = bundle2.getString("fragment_type");
                bundle2.remove("fragment_type");
                bundle2.putBoolean("commit_now", true);
                bundle2.putLong("container_activity_on_create", System.currentTimeMillis());
                bundle2.putBoolean("container_has_recreated", true);
                if (string != null) {
                    if (!string.equals("live_browser")) {
                        if (string.equals("live_lynx")) {
                            handleLiveLynx(bundle2);
                        }
                    } else {
                        handleLiveBrowser(bundle2);
                    }
                }
            }
        }
    }

    public void com_ss_android_ugc_aweme_live_LiveDummyActivity__onCreate$___twin___(Bundle bundle) throws Resources.NotFoundException {
        BtmSDK.INSTANCE.getDepend().registerHybridContainer(new HybridContainerClass(getClass(), ""));
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        initEnableSliding();
        modifyOrientation();
        if (bundle != null && bundle.getStringArray("resume_fragment_tag") != null) {
            C21634119eq.LIZ(bundle);
        }
        super.onCreate(bundle);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f06007d);
        int i = 0;
        if (needDisableOpenAnimate()) {
            C0WHO.LIZIZ(this, 1);
        } else if (!addActivityAnimation(getIntent()).booleanValue()) {
            C0WHO.LIZIZ(this, 0);
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d2298);
        if (this.isEnableSliding.booleanValue()) {
            findViewById(R.id.hkp).setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = 0;
        }
        if (!needEnableTransparentBackground()) {
            i = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).setBackgroundColor(i);
        Intent intent = getIntent();
        handleMonitorParams(intent, lValueOf.longValue(), bundle);
        if (bundle != null && bundle.getStringArray("resume_fragment_tag") != null) {
            handleResumeFragment(bundle);
            return;
        }
        if (this.tryFixWindowOrientation) {
            boolean zIsPad = PadCommonServiceImpl.LIZJ().isPad();
            boolean zIsFoldDevice = FoldCommonServiceImpl.LJFF().isFoldDevice();
            if (zIsPad || zIsFoldDevice || getResources().getConfiguration().orientation == 1) {
                handleOpenNewPage(intent);
            }
        } else {
            handleOpenNewPage(intent);
        }
        EventBusWrapper.register(this);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_live_LiveDummyActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged(AmeActivity ameActivity, Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return;
        }
        try {
            PadCommonServiceImpl.LIZJ().setOrientationForBehind(ameActivity, configuration);
        } catch (ClassCastException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv185", "INVOKESPECIAL_com_ss_android_ugc_aweme_live_LiveDummyActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged", "java/lang/ClassCastException", ProfileManager.VERSION);
            ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
        }
    }

    public static void com_ss_android_ugc_aweme_live_LiveDummyActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(LiveDummyActivity liveDummyActivity, Bundle bundle) throws Resources.NotFoundException {
        String name = liveDummyActivity.getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(liveDummyActivity.getSupportFragmentManager());
        }
        liveDummyActivity.com_ss_android_ugc_aweme_live_LiveDummyActivity__onCreate$___twin___(bundle);
    }

    public void addNewFragment(Fragment fragment, boolean z) {
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        if (C207500kI.LIZ()) {
            Fragment fragmentFindFragmentById = getSupportFragmentManager().findFragmentById(R.id.hkp);
            if (getSupportFragmentManager().getFragments().size() > 0 && fragmentFindFragmentById != null) {
                Bundle arguments = fragmentFindFragmentById.getArguments();
                if (arguments == null) {
                    arguments = new Bundle();
                }
                arguments.putBoolean("update_status_in_resume", true);
                fragmentFindFragmentById.setArguments(arguments);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fragment_");
                sb.append(containerFragSize());
                fragmentTransactionBeginTransaction.addToBackStack(StringBuilderCache.release(sb));
                fragmentTransactionBeginTransaction.setMaxLifecycle(fragmentFindFragmentById, Lifecycle.State.STARTED);
                fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.slide_in_right, R.anim.slide_out_left, 0, R.anim.slide_out_right);
                fragmentTransactionBeginTransaction.hide(fragmentFindFragmentById);
                fragmentTransactionBeginTransaction.add(R.id.hkp, fragment);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                return;
            }
        }
        Boolean bool = Boolean.FALSE;
        Lazy lazy = ServiceCache.LIZ;
        InterfaceC925600a5L interfaceC925600a5L = (InterfaceC925600a5L) ServiceCache.LIZIZ(InterfaceC925600a5L.class);
        if (interfaceC925600a5L != null) {
            bool = (Boolean) interfaceC925600a5L.getLiveSettingValue("live_dummy_activity_replace_container", Boolean.TRUE);
        }
        if (bool.booleanValue()) {
            if (z) {
                fragmentTransactionBeginTransaction.replace(R.id.hkp, fragment);
                fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                return;
            } else {
                fragmentTransactionBeginTransaction.replace(R.id.hkp, fragment);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                return;
            }
        }
        if (z) {
            fragmentTransactionBeginTransaction.add(R.id.hkp, fragment);
            fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
        } else {
            fragmentTransactionBeginTransaction.add(R.id.hkp, fragment);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    private void handleEnterBundle(Bundle bundle, String str, Fragment fragment) {
        if (C207500kI.LIZ()) {
            bundle.putString("fragment_type", str);
            this.enterBundles.add(bundle);
        }
    }

    private void handleMonitorParams(Intent intent, long j, Bundle bundle) {
        boolean z;
        Bundle extras = intent.getExtras();
        if (extras != null) {
            try {
                extras.putLong("container_activity_on_create", j);
                if (bundle != null) {
                    z = true;
                } else {
                    z = false;
                }
                extras.putBoolean("container_has_recreated", z);
                intent.putExtras(extras);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv185", "hmop", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public void com_ss_android_ugc_aweme_live_LiveDummyActivity__onActivityResult$___twin___(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (this.onLiveActivityResultListener != null) {
            if (i == 100200 && i2 == -1) {
                transformMediaModel(intent);
            }
            this.onLiveActivityResultListener.onActivityResult(i, i2, intent);
        }
        ActivityResultListener activityResultListener = this.onActivityResultListener;
        if (activityResultListener != null) {
            activityResultListener.onActivityResult(i, i2, intent);
        }
        IECActivityResultListener iECActivityResultListener = this.ecActivityResultListener;
        if (iECActivityResultListener != null) {
            iECActivityResultListener.onActivityResult(i, i2, intent);
        }
    }

    public static void com_ss_android_ugc_aweme_live_LiveDummyActivity_com_ss_android_ugc_aweme_lancet_OnActivityResultLancet_onActivityResult(LiveDummyActivity liveDummyActivity, int i, int i2, Intent intent) {
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(liveDummyActivity.getClass().getSimpleName());
        }
        liveDummyActivity.com_ss_android_ugc_aweme_live_LiveDummyActivity__onActivityResult$___twin___(i, i2, intent);
    }
}
