package com.ss.android.ugc.aweme.setting.ui;

import X.C01VX;
import X.C0XE4;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1488905lU;
import X.C20049013Px;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.content.Intent;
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
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.aweme.views.VideoQualityModeItemView;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes23.dex */
public final class SettingVideoQualityActivity extends C0XE4 {
    public static final /* synthetic */ int k = 0;
    public View a;
    public TextView b;
    public VideoQualityModeItemView c;
    public VideoQualityModeItemView d;
    public VideoQualityModeItemView e;
    public List<VideoQualityModeItemView> f;
    public View g;
    public int h = 1;
    public int i = 1;
    public boolean j;

    @Override // X.C0XE4
    public final int getLayout() {
        return R.layout.__res_0x7f0d3333;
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

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ui.SettingVideoQualityActivity", "com_ss_android_ugc_aweme_setting_ui_SettingVideoQualityActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.set.ui.SettingVideoQualityActivity", "com_ss_android_ugc_aweme_setting_ui_SettingVideoQualityActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        setResult(-1, new Intent().putExtra("mode_type", this.h));
        super.finish();
        Keva.getRepo("video_quality_keva").storeInt("video_quality_type", this.h);
        if (this.j && !C1488905lU.LIZ) {
            Keva.getRepo("video_quality_notification").storeBoolean("has_show_video_quality_notification", true);
            C1488905lU.LIZ = true;
        }
        if (NetworkUtils.getNetworkTypeFast(this).isWifi() && this.h == 3) {
            C01VX.LIZ().setBitrateQuality(1);
        } else {
            C01VX.LIZ().setBitrateQuality(this.h);
        }
        int i = this.i;
        int i2 = this.h;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Scene.SCENE_SERVICE, 0);
        jSONObject.put("before_mode", i);
        jSONObject.put("after_mode", i2);
        jSONObject.put("select_count", 0);
        jSONObject.put("internet_speed", C20049013Px.LIZLLL());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("video_quality_selection", jSONObject, "com.ss.android.ugc.aweme.setting.ui.SettingVideoQualityActivity", "com.ss.android.ugc.aweme.setting.ui.SettingVideoQualityActivity", "logVideoQualitySelect", "(III)V", "0");
        C1488905lU.LIZJ = Integer.valueOf(this.h);
    }

    @Override // X.C0XE4
    public final void init() {
        super.init();
        View viewFindViewById = findViewById(R.id.status_bar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.a = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.b = textView;
        View viewFindViewById3 = findViewById(R.id.l_s_res_0x7f0a52fa);
        VideoQualityModeItemView videoQualityModeItemView = (VideoQualityModeItemView) viewFindViewById3;
        videoQualityModeItemView.setTag(R.id.xzd, 2);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "apply(...)");
        this.d = videoQualityModeItemView;
        View viewFindViewById4 = findViewById(R.id.meg);
        VideoQualityModeItemView videoQualityModeItemView2 = (VideoQualityModeItemView) viewFindViewById4;
        videoQualityModeItemView2.setTag(R.id.xzd, 1);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "apply(...)");
        this.c = videoQualityModeItemView2;
        View viewFindViewById5 = findViewById(R.id.md2);
        VideoQualityModeItemView videoQualityModeItemView3 = (VideoQualityModeItemView) viewFindViewById5;
        videoQualityModeItemView3.setTag(R.id.xzd, 3);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "apply(...)");
        this.e = videoQualityModeItemView3;
        VideoQualityModeItemView[] videoQualityModeItemViewArr = new VideoQualityModeItemView[3];
        VideoQualityModeItemView videoQualityModeItemView4 = this.d;
        VideoQualityModeItemView videoQualityModeItemView5 = null;
        if (videoQualityModeItemView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemHD");
            videoQualityModeItemView4 = null;
        }
        videoQualityModeItemViewArr[0] = videoQualityModeItemView4;
        VideoQualityModeItemView videoQualityModeItemView6 = this.e;
        if (videoQualityModeItemView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemSave");
            videoQualityModeItemView6 = null;
        }
        videoQualityModeItemViewArr[1] = videoQualityModeItemView6;
        VideoQualityModeItemView videoQualityModeItemView7 = this.c;
        if (videoQualityModeItemView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemSmart");
        } else {
            videoQualityModeItemView5 = videoQualityModeItemView7;
        }
        videoQualityModeItemViewArr[2] = videoQualityModeItemView5;
        List<VideoQualityModeItemView> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(videoQualityModeItemViewArr);
        Intrinsics.checkNotNullParameter(listMutableListOf, "<set-?>");
        this.f = listMutableListOf;
        View viewFindViewById6 = findViewById(R.id.back_btn);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        setBack(viewFindViewById6);
    }

    public final void setBack(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.g = view;
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = SettingVideoQualityActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        int intExtra = getIntent().getIntExtra("video_quality_type", 1);
        this.i = intExtra;
        this.h = intExtra;
        TextView textView = this.b;
        View view = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_TITLE);
            textView = null;
        }
        textView.setText(R.string.__res_0x7f117bb8);
        View view2 = this.a;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusBar");
            view2 = null;
        }
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        layoutParams.height = StatusBarUtil.getStatusBarHeight();
        View view3 = this.a;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusBar");
            view3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams);
        List<VideoQualityModeItemView> list = this.f;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("items");
            list = null;
        }
        for (VideoQualityModeItemView videoQualityModeItemView : list) {
            if (Intrinsics.areEqual(videoQualityModeItemView.getTag(R.id.xzd), Integer.valueOf(this.i))) {
                videoQualityModeItemView.getSelectIcon().setVisibility(0);
            } else {
                videoQualityModeItemView.getSelectIcon().setVisibility(8);
            }
        }
        List<VideoQualityModeItemView> list2 = this.f;
        if (list2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("items");
            list2 = null;
        }
        for (VideoQualityModeItemView videoQualityModeItemView2 : list2) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(videoQualityModeItemView2, new ACListenerS16S0200000_2(this, videoQualityModeItemView2, 1031));
        }
        View view4 = this.g;
        if (view4 != null) {
            view = view4;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("back");
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 3846));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), SettingVideoQualityActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
