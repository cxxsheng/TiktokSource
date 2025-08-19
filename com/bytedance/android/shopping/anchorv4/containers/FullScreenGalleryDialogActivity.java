package com.bytedance.android.shopping.anchorv4.containers;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C2399541Ipp;
import X.C322310CdW;
import X.C334190Cwg;
import X.C334690CxU;
import X.C334710CxW;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.host.api.split.IECPadSplitService;
import com.bytedance.android.ec.sdk.helper.ECBaseHostService;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.GalleryFragment;
import com.bytedance.android.shopping.api.IShoppingAnchorActivity;
import com.bytedance.android.shopping.api.host.feed.IECFeedHostService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class FullScreenGalleryDialogActivity extends AbsActivity implements IShoppingAnchorActivity {
    public static final C334190Cwg c = new C334190Cwg();
    public Fragment a;
    public GalleryViewerParams b = new GalleryViewerParams(0);

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        StatusBarUtils.setTransparent(this);
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        GalleryFragment galleryFragment;
        Fragment fragment = this.a;
        if ((fragment instanceof GalleryFragment) && (galleryFragment = (GalleryFragment) fragment) != null && galleryFragment.onBackPressed()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.con19.ful18", "com_bytedance_android_shopping_anchorv4_containers_FullScreenGalleryDialogActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.sh.anc1.con19.ful18", "com_bytedance_android_shopping_anchorv4_containers_FullScreenGalleryDialogActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Serializable serializable;
        String string;
        Bundle extras;
        GalleryViewerParams galleryViewerParams;
        Bundle extras2;
        IECPadSplitService padSplitService;
        String name = FullScreenGalleryDialogActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0c5a);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(getWindow(), Integer.MIN_VALUE);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(getWindow(), ViewCompat.MEASURED_STATE_MASK);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.con19.ful18", "com_bytedance_android_shopping_anchorv4_containers_FullScreenGalleryDialogActivity__onCreate$___twin___", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
        if (Build.VERSION.SDK_INT != 26) {
            ECBaseHostService eCBaseHostService = ECBaseHostService.INSTANCE;
            IECPadSplitService padSplitService2 = eCBaseHostService.getPadSplitService();
            if (padSplitService2 != null && padSplitService2.LJI() && (padSplitService = eCBaseHostService.getPadSplitService()) != null && padSplitService.isInPadLandscapeMode()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, 3);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, 1);
            }
        }
        Intent intent = getIntent();
        if (intent != null && (extras2 = intent.getExtras()) != null) {
            serializable = extras2.getSerializable("anchor_v4_gallery");
        } else {
            serializable = null;
        }
        if ((serializable instanceof GalleryViewerParams) && (galleryViewerParams = (GalleryViewerParams) serializable) != null) {
            this.b = galleryViewerParams;
        }
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        Intent intent2 = getIntent();
        if (intent2 != null && (extras = intent2.getExtras()) != null) {
            string = extras.getString("btm_source_token");
        } else {
            string = null;
        }
        btmSDK.registerBtmPageOnCreate(this, "a1.b34986", string);
        IECFeedHostService iECFeedHostService = C2399541Ipp.LIZIZ.getIECFeedHostService();
        if (iECFeedHostService != null) {
            iECFeedHostService.bindOtherFeedHostActivity(this);
        }
        C322310CdW.LIZ.getClass();
        Fragment fragment = C322310CdW.LIZIZ;
        if (fragment != null) {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
            Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
            fragmentTransactionBeginTransaction.add(R.id.ix7, fragment);
            fragmentTransactionBeginTransaction.commit();
        } else {
            fragment = null;
        }
        this.a = fragment;
        C322310CdW.LIZIZ = null;
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(false);
        immersionBarWith.init();
        Map<String, String> map = C334710CxW.LIZJ;
        C334690CxU.LIZ(-15461356, this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), FullScreenGalleryDialogActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
