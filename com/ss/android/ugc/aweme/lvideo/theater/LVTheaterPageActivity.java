package com.ss.android.ugc.aweme.lvideo.theater;

import X.C09HW;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1697090u9g;
import X.C2227308hI;
import X.InterfaceC19404810p9;
import Y.ACListenerS16S0200000_2;
import Y.ADListenerS83S1200000_19;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.ImageView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.infopanel.DuxInfoPanelView;
import com.bytedance.dux.infopanel.action.DuxInfoPanelSingleBtnActionView;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenHelper;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.entertainment.mob.spi.IEntertainApiMobService;
import com.ss.android.ugc.aweme.feed.model.longvideo.GuideConfig;
import com.ss.android.ugc.aweme.feed.model.longvideo.GuideCoverText;
import com.ss.android.ugc.aweme.feed.model.longvideo.RevisitGuide;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.lvideo.ab.TheaterNewPageVersionAB;
import com.ss.android.ugc.aweme.lvideo.theater.newui.LVTheaterPageFragmentV3;
import com.ss.android.ugc.aweme.lvideo.theater.player.LVTPlayerViewModel;
import com.ss.android.ugc.aweme.ml.video.utils.LVTheaterRevisitHelper;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.MutableStateFlow;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes13.dex */
public final class LVTheaterPageActivity extends AmeSSActivity implements InterfaceC19404810p9 {
    @Override // X.InterfaceC19404810p9
    public final boolean F0() {
        return false;
    }

    @Override // X.InterfaceC19404810p9
    public final boolean I3() {
        return true;
    }

    @Override // X.InterfaceC19404810p9
    public final boolean K3() {
        return false;
    }

    public final Fragment getFragment() {
        try {
            return getSupportFragmentManager().findFragmentById(R.id.syu);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lv.th.lvt4", "gfr", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
        Fragment fragment = getFragment();
        if (fragment != null) {
            fragment.setUserVisibleHint(true);
        }
    }

    public final LVTPlayerViewModel X3() {
        try {
            Fragment fragment = getFragment();
            if (fragment != null) {
                return (LVTPlayerViewModel) ViewModelProviders.of(fragment).get(LVTPlayerViewModel.class);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lv.th.lvt4", "gplavm", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        IEntertainApiMobService iEntertainApiMobService;
        super.onDestroy();
        Fragment fragment = getFragment();
        if (fragment != null) {
            fragment.setUserVisibleHint(false);
        }
        ImmersionBar.with(this).destroy();
        ServiceManager serviceManager = ServiceManager.get();
        if (serviceManager != null && (iEntertainApiMobService = (IEntertainApiMobService) serviceManager.getService(IEntertainApiMobService.class)) != null) {
            iEntertainApiMobService.LJJIJ("lvideo_page");
        }
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lv.th.lvt4", "com_ss_android_ugc_aweme_lvideo_theater_LVTheaterPageActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.lv.th.lvt4", "com_ss_android_ugc_aweme_lvideo_theater_LVTheaterPageActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19, types: [T, com.bytedance.dux.panel.DuxBasicPanel] */
    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        LVTheaterPageFragmentV2 lVTheaterPageFragmentV2;
        RevisitGuide revisitGuideLIZ;
        String title;
        String subTitle;
        List<String> urlList;
        Fragment fragment = getFragment();
        String str = null;
        if ((fragment instanceof LVTheaterPageFragmentV2) && (lVTheaterPageFragmentV2 = (LVTheaterPageFragmentV2) fragment) != null && lVTheaterPageFragmentV2.getActivity() != null) {
            Lazy lazy = LVTheaterRevisitHelper.LIZ;
            FragmentActivity activity = lVTheaterPageFragmentV2.getActivity();
            long j = lVTheaterPageFragmentV2.C;
            GuideConfig value = lVTheaterPageFragmentV2.vV().g.getValue();
            if (value != null) {
                revisitGuideLIZ = value.LIZ();
            } else {
                revisitGuideLIZ = null;
            }
            String str2 = lVTheaterPageFragmentV2.xV().g;
            if (activity != null && LVTheaterRevisitHelper.LIZ(revisitGuideLIZ)) {
                long jCurrentTimeMillis = System.currentTimeMillis() - j;
                Intrinsics.checkNotNull(revisitGuideLIZ);
                if (jCurrentTimeMillis >= revisitGuideLIZ.LJFF() * 1000) {
                    UrlModel urlModelLIZ = revisitGuideLIZ.LIZ();
                    if (urlModelLIZ != null && (urlList = urlModelLIZ.getUrlList()) != null) {
                        str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
                    }
                    if (LightenHelper.isImageDownloaded(str)) {
                        Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        BasicPanelDefaultHeader basicPanelDefaultHeader = new BasicPanelDefaultHeader(activity, null, null, false, false, 30, null);
                        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                        DuxInfoPanelSingleBtnActionView duxInfoPanelSingleBtnActionView = new DuxInfoPanelSingleBtnActionView(activity, DuxInfoPanelSingleBtnActionView.Style.PRIMARY);
                        CharSequence text = activity.getText(R.string.__res_0x7f117544);
                        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                        duxInfoPanelSingleBtnActionView.setBtnText(text);
                        duxInfoPanelSingleBtnActionView.setBtnOnClickListener(new ACListenerS16S0200000_2(objectRef, objectRef2, 814));
                        DuxInfoPanelView duxInfoPanelView = new DuxInfoPanelView(activity, 0);
                        duxInfoPanelView.setBottomActionView(duxInfoPanelSingleBtnActionView, true);
                        ImageView topBannerView = duxInfoPanelView.getTopBannerView();
                        topBannerView.getLayoutParams().width = -1;
                        topBannerView.getLayoutParams().height = DuxUnitExtensionKt.LIZJ(activity) / 2;
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(revisitGuideLIZ.LIZ()));
                        lightenImageRequestBuilderLoad.autoPlayAnimations(true);
                        lightenImageRequestBuilderLoad.intoImageView(topBannerView);
                        lightenImageRequestBuilderLoad.callerId("TheaterGuideComponent");
                        lightenImageRequestBuilderLoad.display();
                        GuideCoverText guideCoverTextLIZIZ = revisitGuideLIZ.LIZIZ();
                        String str3 = "";
                        if (guideCoverTextLIZIZ == null || (title = guideCoverTextLIZIZ.getTitle()) == null) {
                            title = "";
                        }
                        duxInfoPanelView.setTitle(title);
                        GuideCoverText guideCoverTextLIZIZ2 = revisitGuideLIZ.LIZIZ();
                        if (guideCoverTextLIZIZ2 != null && (subTitle = guideCoverTextLIZIZ2.getSubTitle()) != null) {
                            str3 = subTitle;
                        }
                        duxInfoPanelView.setDesc(str3);
                        DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
                        builder.content(duxInfoPanelView);
                        builder.allowHeaderFloating(true);
                        builder.header(basicPanelDefaultHeader);
                        builder.LJIIIZ = true;
                        builder.LJIIJJI = new ADListenerS83S1200000_19(activity, str2, objectRef, 0);
                        builder.LJJIIZ = new ACListenerS16S0200000_2(objectRef, objectRef2, 812);
                        objectRef2.element = builder.build();
                        basicPanelDefaultHeader.setOnCloseClickListener(new ACListenerS16S0200000_2(objectRef, objectRef2, 813));
                        ((DialogFragment) objectRef2.element).show(activity.getSupportFragmentManager(), "LVTheaterRevisitDialog");
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
                        eventMapBuilderNewBuilder.appendParam("guide_type", "homepage_line");
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("lvideo_animation_guide_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.utils.LVTheaterRevisitDialogHelper", "com.ss.android.ugc.aweme.ml.video.utils.LVTheaterRevisitDialogHelper", "eventGuideShow", "(Ljava/lang/String;)V", "0");
                        LVTheaterRevisitHelper.LIZIZ().storeInt("revisit_count", LVTheaterRevisitHelper.LIZIZ().getInt("revisit_count", 0) + 1);
                        LVTheaterRevisitHelper.LIZIZ().storeLong("revisit_timestamp", System.currentTimeMillis());
                        return;
                    }
                }
            }
        }
        super.onBackPressed();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onTheaterStatusBarColorGradient(C09HW event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event.LIZ, String.valueOf(hashCode()))) {
            boolean z = event.LIZIZ;
            if (!TiktokSkinHelper.isNightMode()) {
                if (z) {
                    ImmersionBar immersionBarWith = ImmersionBar.with(this);
                    immersionBarWith.reset();
                    immersionBarWith.statusBarDarkFont(false);
                    immersionBarWith.init();
                    return;
                }
                ImmersionBar immersionBarWith2 = ImmersionBar.with(this);
                immersionBarWith2.reset();
                immersionBarWith2.statusBarDarkFont(true);
                immersionBarWith2.init();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Bundle bundle2;
        Fragment lVTheaterPageFragmentV2;
        String name = LVTheaterPageActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d237c);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.reset();
        immersionBarWith.statusBarDarkFont(!TiktokSkinHelper.isNightMode());
        immersionBarWith.init();
        Intent intent = getIntent();
        if (intent == null || (bundle2 = intent.getExtras()) == null) {
            bundle2 = new Bundle();
        }
        if (getSupportFragmentManager().findFragmentById(R.id.syu) == null) {
            if (((Number) TheaterNewPageVersionAB.LIZ.getValue()).intValue() != 0) {
                lVTheaterPageFragmentV2 = new LVTheaterPageFragmentV3();
            } else {
                lVTheaterPageFragmentV2 = new LVTheaterPageFragmentV2();
            }
            lVTheaterPageFragmentV2.setArguments(bundle2);
            FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.replace(R.id.syu, lVTheaterPageFragmentV2);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        C1697090u9g.LJIJJ("lvideo_page", null);
        EventBusWrapper.register(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        LVTPlayerViewModel lVTPlayerViewModelX3;
        MutableStateFlow<Boolean> mutableStateFlow;
        LVTPlayerViewModel lVTPlayerViewModelX32;
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), LVTheaterPageActivity.class.getName(), null);
        }
        if (i == 24 && (lVTPlayerViewModelX3 = X3()) != null && (mutableStateFlow = lVTPlayerViewModelX3.a) != null && mutableStateFlow.getValue().booleanValue() && (lVTPlayerViewModelX32 = X3()) != null) {
            lVTPlayerViewModelX32.el1();
        }
        return super.onKeyDown(i, keyEvent);
    }
}
