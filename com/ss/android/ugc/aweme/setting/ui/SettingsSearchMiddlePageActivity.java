package com.ss.android.ugc.aweme.setting.ui;

import X.C0XE4;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C855730Xaq;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS56S0100000_19;
import Y.ACListenerS57S0100000_20;
import android.app.TaskStackBuilder;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.titlebar.ButtonTitleBar;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.setting.SearchMiddlePageSettings;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class SettingsSearchMiddlePageActivity extends C0XE4 {
    public boolean g;

    /* renamed from: m, reason: collision with root package name */
    public SimpleDraweeView f12313m;
    public CommonItemView n;
    public CommonItemView o;
    public View p;
    public ButtonTitleBar q;
    public int r;
    public final int a = 1;
    public final int b = 2;
    public final String c = "dual_switch";
    public final String d = "landing_tab";
    public final String e = "GUESS";
    public final String f = "HOT";
    public String h = "GUESS";
    public String i = "";
    public String j = "setting_page";
    public String k = "setting_page";
    public final Map<SettingGuideView, String> l = new LinkedHashMap();

    @Override // X.C0XE4
    public final int getLayout() {
        return R.layout.__res_0x7f0d327b;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class SettingGuideView {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SettingGuideView[] $VALUES;
        public static final SettingGuideView GUESS_VIEW_TAB_IMG;
        public static final SettingGuideView GUESS_VIEW_TAB_NIGHT_IMG;
        public static final SettingGuideView HOT_TAB_WITHOUT_GUESS_VIEW_IMG;
        public static final SettingGuideView HOT_TAB_WITHOUT_GUESS_VIEW_NIGHT_IMG;
        public static final SettingGuideView HOT_TAB_WITH_GUESS_VIEW_IMG;
        public static final SettingGuideView HOT_TAB_WITH_GUESS_VIEW_NIGHT_IMG;
        public static final SettingGuideView NO_DEFAULT_LANDING_TAB_IMG;
        public static final SettingGuideView NO_DEFAULT_LANDING_TAB_NIGHT_IMG;

        public static EnumEntries<SettingGuideView> getEntries() {
            return $ENTRIES;
        }

        public static SettingGuideView[] values() {
            return (SettingGuideView[]) $VALUES.clone();
        }

        static {
            SettingGuideView settingGuideView = new SettingGuideView("GUESS_VIEW_TAB_IMG", 0);
            GUESS_VIEW_TAB_IMG = settingGuideView;
            SettingGuideView settingGuideView2 = new SettingGuideView("GUESS_VIEW_TAB_NIGHT_IMG", 1);
            GUESS_VIEW_TAB_NIGHT_IMG = settingGuideView2;
            SettingGuideView settingGuideView3 = new SettingGuideView("HOT_TAB_WITH_GUESS_VIEW_IMG", 2);
            HOT_TAB_WITH_GUESS_VIEW_IMG = settingGuideView3;
            SettingGuideView settingGuideView4 = new SettingGuideView("HOT_TAB_WITH_GUESS_VIEW_NIGHT_IMG", 3);
            HOT_TAB_WITH_GUESS_VIEW_NIGHT_IMG = settingGuideView4;
            SettingGuideView settingGuideView5 = new SettingGuideView("HOT_TAB_WITHOUT_GUESS_VIEW_IMG", 4);
            HOT_TAB_WITHOUT_GUESS_VIEW_IMG = settingGuideView5;
            SettingGuideView settingGuideView6 = new SettingGuideView("HOT_TAB_WITHOUT_GUESS_VIEW_NIGHT_IMG", 5);
            HOT_TAB_WITHOUT_GUESS_VIEW_NIGHT_IMG = settingGuideView6;
            SettingGuideView settingGuideView7 = new SettingGuideView("NO_DEFAULT_LANDING_TAB_IMG", 6);
            NO_DEFAULT_LANDING_TAB_IMG = settingGuideView7;
            SettingGuideView settingGuideView8 = new SettingGuideView("NO_DEFAULT_LANDING_TAB_NIGHT_IMG", 7);
            NO_DEFAULT_LANDING_TAB_NIGHT_IMG = settingGuideView8;
            SettingGuideView[] settingGuideViewArr = {settingGuideView, settingGuideView2, settingGuideView3, settingGuideView4, settingGuideView5, settingGuideView6, settingGuideView7, settingGuideView8};
            $VALUES = settingGuideViewArr;
            $ENTRIES = EnumEntriesKt.enumEntries(settingGuideViewArr);
        }

        public static SettingGuideView valueOf(String str) {
            return (SettingGuideView) Enum.valueOf(SettingGuideView.class, str);
        }

        public SettingGuideView(String str, int i) {
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        SimpleDraweeView simpleDraweeView = this.f12313m;
        if (simpleDraweeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("guideView");
            simpleDraweeView = null;
        }
        simpleDraweeView.setController(null);
        super.onDestroy();
        ImmersionBar.with(this).destroy();
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        StatusBarUtil.setStatusBarColor(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.BGPrimary));
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(!TiktokSkinHelper.isNightMode());
        immersionBarWith.init();
    }

    public final int X3() {
        CommonItemView commonItemView = this.n;
        if (commonItemView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showGuessViewSwitch");
            commonItemView = null;
        }
        if (commonItemView.LJIIIZ()) {
            if (Intrinsics.areEqual(this.i, this.e)) {
                return this.a;
            }
            return this.b;
        }
        return 0;
    }

    public final void a4() {
        int i = this.r;
        CommonItemView commonItemView = null;
        if (i == this.a) {
            CommonItemView commonItemView2 = this.o;
            if (commonItemView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("defaultLandingTabSwitch");
            } else {
                commonItemView = commonItemView2;
            }
            commonItemView.setRightText(getString(R.string.__res_0x7f117cce));
            return;
        }
        if (i != this.b) {
            return;
        }
        CommonItemView commonItemView3 = this.o;
        if (commonItemView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("defaultLandingTabSwitch");
        } else {
            commonItemView = commonItemView3;
        }
        commonItemView.setRightText(getString(R.string.__res_0x7f117c5d));
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        String str;
        super.onStop();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.k);
        eventMapBuilderNewBuilder.appendParam("enter_method", this.j);
        String str2 = "open";
        if (this.g) {
            str = "open";
        } else {
            str = "close";
        }
        eventMapBuilderNewBuilder.appendParam("start_switching_state", str);
        eventMapBuilderNewBuilder.appendParam("start_landing_tab", this.h);
        CommonItemView commonItemView = this.n;
        if (commonItemView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showGuessViewSwitch");
            commonItemView = null;
        }
        if (!commonItemView.LJIIIZ()) {
            str2 = "close";
        }
        eventMapBuilderNewBuilder.appendParam("end_switching_state", str2);
        eventMapBuilderNewBuilder.appendParam("end_landing_tab", this.i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("exit_middle_page_dual_setting", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.SettingsSearchMiddlePageActivity", "com.ss.android.ugc.aweme.setting.ui.SettingsSearchMiddlePageActivity", "mobExitSettingPage", "()V", "0");
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ui.SettingsSearchMiddlePageActivity", "com_ss_android_ugc_aweme_setting_ui_SettingsSearchMiddlePageActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.set.ui.SettingsSearchMiddlePageActivity", "com_ss_android_ugc_aweme_setting_ui_SettingsSearchMiddlePageActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // android.app.Activity
    public final void onPrepareNavigateUpTaskStack(TaskStackBuilder taskStackBuilder) {
        super.onPrepareNavigateUpTaskStack(taskStackBuilder);
    }

    public final void Z3(String str) {
        String str2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.k);
        eventMapBuilderNewBuilder.appendParam("enter_method", this.j);
        eventMapBuilderNewBuilder.appendParam("click_button", str);
        if (this.g) {
            str2 = "open";
        } else {
            str2 = "close";
        }
        eventMapBuilderNewBuilder.appendParam("start_switching_state", str2);
        eventMapBuilderNewBuilder.appendParam("start_landing_tab", this.h);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("middle_page_dual_setting_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.SettingsSearchMiddlePageActivity", "com.ss.android.ugc.aweme.setting.ui.SettingsSearchMiddlePageActivity", "mobSettingClick", "(Ljava/lang/String;)V", "0");
    }

    public final String Y3(String str) {
        boolean zIsNightMode = TiktokSkinHelper.isNightMode();
        CommonItemView commonItemView = this.n;
        if (commonItemView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showGuessViewSwitch");
            commonItemView = null;
        }
        if (commonItemView.LJIIIZ()) {
            if (Intrinsics.areEqual(str, this.e)) {
                if (zIsNightMode) {
                    return (String) ((LinkedHashMap) this.l).get(SettingGuideView.GUESS_VIEW_TAB_NIGHT_IMG);
                }
                return (String) ((LinkedHashMap) this.l).get(SettingGuideView.GUESS_VIEW_TAB_IMG);
            }
            if (!Intrinsics.areEqual(str, this.f)) {
                return null;
            }
            if (zIsNightMode) {
                return (String) ((LinkedHashMap) this.l).get(SettingGuideView.HOT_TAB_WITH_GUESS_VIEW_NIGHT_IMG);
            }
            return (String) ((LinkedHashMap) this.l).get(SettingGuideView.HOT_TAB_WITH_GUESS_VIEW_IMG);
        }
        if (zIsNightMode) {
            return (String) ((LinkedHashMap) this.l).get(SettingGuideView.HOT_TAB_WITHOUT_GUESS_VIEW_NIGHT_IMG);
        }
        return (String) ((LinkedHashMap) this.l).get(SettingGuideView.HOT_TAB_WITHOUT_GUESS_VIEW_IMG);
    }

    public final void c4(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        SimpleDraweeView simpleDraweeView = null;
        if (z) {
            SimpleDraweeView simpleDraweeView2 = this.f12313m;
            if (simpleDraweeView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("guideView");
            } else {
                simpleDraweeView = simpleDraweeView2;
            }
            simpleDraweeView.setVisibility(8);
            return;
        }
        try {
            ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(Y3(str)));
            imageRequestBuilderNewBuilderWithSource.setCacheChoice(ImageRequest.CacheChoice.DEFAULT);
            ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuild);
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = pipelineDraweeControllerBuilderNewDraweeControllerBuilder;
            SimpleDraweeView simpleDraweeView3 = this.f12313m;
            if (simpleDraweeView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("guideView");
                simpleDraweeView3 = null;
            }
            pipelineDraweeControllerBuilder.setOldController(simpleDraweeView3.getController());
            pipelineDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0Xau
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFailure(String str2, Throwable th) {
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final /* bridge */ /* synthetic */ void onFinalImageSet(String str2, Object obj, Animatable animatable) {
                }
            });
            AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilder.build();
            SimpleDraweeView simpleDraweeView4 = this.f12313m;
            if (simpleDraweeView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("guideView");
            } else {
                simpleDraweeView = simpleDraweeView4;
            }
            simpleDraweeView.setController(abstractDraweeControllerBuild);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.SettingsSearchMiddlePageActivity", "switchGuideViewImg", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        boolean z;
        String str;
        String str2;
        String name = SettingsSearchMiddlePageActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        this.j = getIntent().getStringExtra("enter_method");
        this.k = getIntent().getStringExtra("enter_from");
        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
        Map<SettingGuideView, String> map = this.l;
        map.put(SettingGuideView.GUESS_VIEW_TAB_IMG, SearchMiddlePageSettings.getConfig().getSelectGuessViewTabImg());
        map.put(SettingGuideView.GUESS_VIEW_TAB_NIGHT_IMG, SearchMiddlePageSettings.getConfig().getSelectGuessViewTabNightImg());
        map.put(SettingGuideView.HOT_TAB_WITH_GUESS_VIEW_IMG, SearchMiddlePageSettings.getConfig().getSelectHotTabWithGuessViewImg());
        map.put(SettingGuideView.HOT_TAB_WITH_GUESS_VIEW_NIGHT_IMG, SearchMiddlePageSettings.getConfig().getSelectHotTabWithGuessViewNightImg());
        map.put(SettingGuideView.HOT_TAB_WITHOUT_GUESS_VIEW_IMG, SearchMiddlePageSettings.getConfig().getSelectHotTabWithoutGuessViewImg());
        map.put(SettingGuideView.HOT_TAB_WITHOUT_GUESS_VIEW_NIGHT_IMG, SearchMiddlePageSettings.getConfig().getSelectHotTabWithoutGuessViewNightImg());
        map.put(SettingGuideView.NO_DEFAULT_LANDING_TAB_IMG, SearchMiddlePageSettings.getConfig().getNoDefaultLandingTabImg());
        map.put(SettingGuideView.NO_DEFAULT_LANDING_TAB_NIGHT_IMG, SearchMiddlePageSettings.getConfig().getNoDefaultLandingTabNightImg());
        View viewFindViewById = findViewById(R.id.lds);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.f12313m = (SimpleDraweeView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.x_9_res_0x7f0a9ea5);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.n = (CommonItemView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.ftp);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.o = (CommonItemView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.status_bar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.p = viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.zub);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.q = (ButtonTitleBar) viewFindViewById5;
        View view = this.p;
        CommonItemView commonItemView = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusBar");
            view = null;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = StatusBarUtil.getStatusBarHeight();
        }
        View view2 = this.p;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusBar");
            view2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
        int iLIZ = C855730Xaq.LIZJ.LIZ(0, "show_search_feed");
        this.r = iLIZ;
        if (iLIZ <= 0) {
            CommonItemView commonItemView2 = this.o;
            if (commonItemView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("defaultLandingTabSwitch");
                commonItemView2 = null;
            }
            commonItemView2.setVisibility(8);
        }
        if (!NetworkUtils.isNetworkAvailable(this)) {
            SimpleDraweeView simpleDraweeView = this.f12313m;
            if (simpleDraweeView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("guideView");
                simpleDraweeView = null;
            }
            simpleDraweeView.setVisibility(8);
        }
        ButtonTitleBar buttonTitleBar = this.q;
        if (buttonTitleBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleLayout");
            buttonTitleBar = null;
        }
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(buttonTitleBar, R.id.title)).setText(SearchMiddlePageSettings.getConfig().getSetGuessViewTitleText());
        if (this.r > 0) {
            z = true;
        } else {
            z = false;
        }
        this.g = z;
        CommonItemView commonItemView3 = this.n;
        if (commonItemView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showGuessViewSwitch");
            commonItemView3 = null;
        }
        commonItemView3.setChecked(this.g);
        commonItemView3.setLeftText(SearchMiddlePageSettings.getConfig().getShowGuessViewTitleText());
        CommonItemView commonItemView4 = this.n;
        if (commonItemView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showGuessViewSwitch");
            commonItemView4 = null;
        }
        if (!commonItemView4.LJIIIZ() && ((str2 = this.i) == null || str2.length() == 0)) {
            this.i = this.e;
        }
        CommonItemView commonItemView5 = this.o;
        if (commonItemView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("defaultLandingTabSwitch");
            commonItemView5 = null;
        }
        commonItemView5.setLeftText(SearchMiddlePageSettings.getConfig().getSetGuessViewTitleText());
        int i = this.r;
        if (i == this.a) {
            CommonItemView commonItemView6 = this.o;
            if (commonItemView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("defaultLandingTabSwitch");
                commonItemView6 = null;
            }
            commonItemView6.setRightText(getString(R.string.__res_0x7f117cce));
            this.h = this.e;
        } else if (i == this.b) {
            CommonItemView commonItemView7 = this.o;
            if (commonItemView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("defaultLandingTabSwitch");
                commonItemView7 = null;
            }
            commonItemView7.setRightText(getString(R.string.__res_0x7f117c5d));
            this.h = this.f;
        }
        String str3 = this.h;
        this.i = str3;
        c4(str3);
        ButtonTitleBar buttonTitleBar2 = this.q;
        if (buttonTitleBar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleLayout");
            buttonTitleBar2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(buttonTitleBar2, R.id.back_btn), new ACListenerS40S0100000_2(this, 3830));
        CommonItemView commonItemView8 = this.n;
        if (commonItemView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showGuessViewSwitch");
            commonItemView8 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView8, new ACListenerS56S0100000_19(this, 74));
        CommonItemView commonItemView9 = this.o;
        if (commonItemView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("defaultLandingTabSwitch");
        } else {
            commonItemView = commonItemView9;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView, new ACListenerS57S0100000_20(this, 161));
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.k);
        eventMapBuilderNewBuilder.appendParam("enter_method", this.j);
        if (this.g) {
            str = "open";
        } else {
            str = "close";
        }
        eventMapBuilderNewBuilder.appendParam("start_switching_state", str);
        eventMapBuilderNewBuilder.appendParam("start_landing_tab", this.h);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_middle_page_dual_setting", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.SettingsSearchMiddlePageActivity", "com.ss.android.ugc.aweme.setting.ui.SettingsSearchMiddlePageActivity", "mobEnterSettingPage", "()V", "0");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), SettingsSearchMiddlePageActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
