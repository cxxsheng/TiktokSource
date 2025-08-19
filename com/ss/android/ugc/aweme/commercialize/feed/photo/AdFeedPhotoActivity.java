package com.ss.android.ugc.aweme.commercialize.feed.photo;

import X.C1080670e7S;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1573830qws;
import X.C1672970tWm;
import X.C1678990tgU;
import X.C19818112Zc;
import X.C951690alQ;
import Y.AObjectS170S0100000_33;
import android.os.Bundle;
import android.transition.Fade;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.page_params.base.BasePageData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.commercialize.feed.photo.model.AdPhotoDetailParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes28.dex */
public final class AdFeedPhotoActivity extends AmeSSActivity {
    public static final C1672970tWm d;
    public static final /* synthetic */ KProperty<Object>[] e;
    public C1080670e7S a;
    public final C1678990tgU b = new C1678990tgU(AdPhotoDetailParams.class);
    public boolean c = true;

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(R.anim.__res_0x7f010019, R.anim.__res_0x7f01001a);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0tWm] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AdFeedPhotoActivity.class, "adPhotoDetailParams", "getAdPhotoDetailParams()Lcom/ss/android/ugc/aweme/commercialize/feed/photo/model/AdPhotoDetailParams;", 0);
        Reflection.property1(propertyReference1Impl);
        e = new KProperty[]{propertyReference1Impl};
        d = new Object() { // from class: X.0tWm
        };
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        supportStartPostponedEnterTransition();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        AwemeRawAd awemeRawAdLIZIZ;
        if (this.c) {
            Aweme awemeById = AwemeService.LJIJI().getAwemeById(((AdPhotoDetailParams) this.b.getValue(this, e[0])).getAwemeId());
            if (awemeById != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeById);
            } else {
                awemeRawAdLIZIZ = null;
            }
            C19818112Zc c19818112ZcLIZIZ = C1573830qws.LIZIZ(awemeRawAdLIZIZ, "close");
            c19818112ZcLIZIZ.LIZLLL("mobile_back", "refer");
            c19818112ZcLIZIZ.LJIIIZ();
        }
        super.onBackPressed();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        QArchLiveData<Object> qArchLiveData;
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
        C1080670e7S c1080670e7S = this.a;
        if (c1080670e7S != null && (qArchLiveData = c1080670e7S.a) != null) {
            qArchLiveData.observe(this, new AObjectS170S0100000_33(this, 110));
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.f.pho.AdFeedPhotoActivity", "com_ss_android_ugc_aweme_commercialize_feed_photo_AdFeedPhotoActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com1.f.pho.AdFeedPhotoActivity", "com_ss_android_ugc_aweme_commercialize_feed_photo_AdFeedPhotoActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        String name = AdFeedPhotoActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        overridePendingTransition(R.anim.__res_0x7f010019, R.anim.__res_0x7f01001a);
        requestWindowFeature(12);
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d00c6);
        StatusBarUtils.setTransparentSystemUI(this);
        Fade fade = new Fade();
        Window window = getWindow();
        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            fade.excludeTarget(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, R.id.action_bar_container), true);
            fade.excludeTarget(android.R.id.statusBarBackground, true);
            fade.excludeTarget(android.R.id.navigationBarBackground, true);
            Window window2 = getWindow();
            if (window2 != null) {
                window2.setEnterTransition(fade);
            }
            Window window3 = getWindow();
            if (window3 != null) {
                window3.setExitTransition(fade);
            }
        }
        supportPostponeEnterTransition();
        C1080670e7S c1080670e7S = null;
        ViewModelProvider viewModelProviderLIZIZ = C951690alQ.LIZIZ(this, null, true);
        if (viewModelProviderLIZIZ != null) {
            c1080670e7S = (C1080670e7S) viewModelProviderLIZIZ.get(C1080670e7S.class);
        }
        this.a = c1080670e7S;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("ad_feed_image_fragment");
        if (!(fragmentFindFragmentByTag instanceof AdFeedPhotoDetailFragment) || fragmentFindFragmentByTag == null) {
            BasePageData adParams = (BasePageData) this.b.getValue(this, e[0]);
            Intrinsics.checkNotNullParameter(adParams, "adParams");
            fragmentFindFragmentByTag = new AdFeedPhotoDetailFragment();
            fragmentFindFragmentByTag.setArguments(adParams.getOriginBundle());
        }
        FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
        fragmentTransactionBeginTransaction.replace(R.id.container, fragmentFindFragmentByTag, "ad_feed_image_fragment");
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), AdFeedPhotoActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
