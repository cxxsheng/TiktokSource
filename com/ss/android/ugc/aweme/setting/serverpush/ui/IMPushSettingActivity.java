package com.ss.android.ugc.aweme.setting.serverpush.ui;

import X.C0W5K;
import X.C0W5M;
import X.C0W6B;
import X.C0W6I;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1314804yV;
import X.C2251331CxM;
import Y.ACListenerS0S1300000_2;
import Y.ACListenerS16S0200000_2;
import Y.ACallableS406S0100000_19;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import com.ss.android.ugc.aweme.setting.serverpush.ui.IMPushSettingActivity;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class IMPushSettingActivity extends AmeSSActivity {
    public static final MutableLiveData<Boolean> k = new MutableLiveData<>(Boolean.FALSE);
    public static final String l = "not_from_push_settings";
    public View a;
    public C0W6I b;
    public C0W5K c;
    public CommonItemView d;
    public CommonItemView e;
    public CommonItemView f;
    public CommonItemView g;
    public CommonItemView h;
    public ViewGroup i;
    public final HashMap<String, Boolean> j = new HashMap<>();

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        k.setValue(Boolean.FALSE);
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
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ser6.ui.imp29", "com_ss_android_ugc_aweme_setting_serverpush_ui_IMPushSettingActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.set.ser6.ui.imp29", "com_ss_android_ugc_aweme_setting_serverpush_ui_IMPushSettingActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        StatusBarUtil.setStatusBarColor(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.BGPrimary));
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(!TiktokSkinHelper.isNightMode());
        immersionBarWith.init();
        View viewFindViewById = findViewById(R.id.container);
        if (viewFindViewById != null) {
            viewFindViewById.setFitsSystemWindows(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Y3() {
        /*
            r4 = this;
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
            X.0yIQ r0 = r0.getSettings()
            X.0W5I r2 = r0.LIZLLL()
            if (r2 != 0) goto Ld
            return
        Ld:
            com.bytedance.ies.dmt.ui.common.views.CommonItemView r1 = r4.d
            java.lang.Integer r0 = r2.LIZIZ()
            Z3(r1, r0)
            com.bytedance.ies.dmt.ui.common.views.CommonItemView r1 = r4.e
            java.lang.Integer r0 = r2.LIZ()
            Z3(r1, r0)
            com.bytedance.ies.dmt.ui.common.views.CommonItemView r1 = r4.f
            java.lang.Integer r0 = r2.LIZJ()
            Z3(r1, r0)
            com.bytedance.ies.dmt.ui.common.views.CommonItemView r1 = r4.g
            java.lang.Integer r0 = r2.LJ()
            Z3(r1, r0)
            java.lang.Integer r0 = r2.LIZLLL()
            r3 = 0
            if (r0 == 0) goto L61
            int r2 = r0.intValue()
            if (r2 == 0) goto L62
            r0 = 1
            if (r2 == r0) goto L62
            r1 = 8
        L43:
            com.bytedance.ies.dmt.ui.common.views.CommonItemView r0 = r4.h
            if (r0 == 0) goto L4a
            r0.setVisibility(r1)
        L4a:
            boolean r0 = X.C821460W4f.LIZ()
            if (r0 == 0) goto L57
            com.bytedance.ies.dmt.ui.common.views.CommonItemView r0 = r4.h
            if (r0 == 0) goto L57
            r0.setVisibility(r3)
        L57:
            com.bytedance.ies.dmt.ui.common.views.CommonItemView r1 = r4.h
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            Z3(r1, r0)
            return
        L61:
            r2 = 0
        L62:
            r1 = 0
            goto L43
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.setting.serverpush.ui.IMPushSettingActivity.Y3():void");
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        ViewGroup.LayoutParams layoutParams;
        String name = IMPushSettingActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d32bb);
        this.b = new C0W6I(true, false);
        C0W5K c0w5k = new C0W5K(0);
        this.c = c0w5k;
        c0w5k.LJJ(new C0W5M() { // from class: X.0W5H
            @Override // X.C0W5M
            public final void onFailed(Exception exc) {
                DuxToast.showToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f116154, (Drawable) null);
            }

            @Override // X.C0W5M
            public final void onSuccess(PushSettings pushSettings) {
                IMPushSettingActivity.Z3(this.a.d, Integer.valueOf(pushSettings.LLJLILLLLZIIL()));
                IMPushSettingActivity.Z3(this.a.e, Integer.valueOf(pushSettings.LLJLIL()));
                IMPushSettingActivity.Z3(this.a.f, Integer.valueOf(pushSettings.LLJLL()));
                IMPushSettingActivity.Z3(this.a.g, Integer.valueOf(pushSettings.LLJZIJLIL()));
            }
        });
        C0W6I c0w6i = this.b;
        if (c0w6i != null) {
            c0w6i.LJJ(new C0W6B() { // from class: X.0W5G
                @Override // X.C0W6B
                public final void onChangeFailed() {
                    this.a.j.clear();
                    DuxToast.showToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f116154, (Drawable) null);
                    this.a.Y3();
                }

                @Override // X.C0W6B
                public final void onChangeSuccess() {
                    IMPushSettingActivity.k.setValue(Boolean.TRUE);
                    for (String str : this.a.j.keySet()) {
                        Boolean bool = this.a.j.get(str);
                        if (bool != null) {
                            C0W50.LIZLLL(str, bool.booleanValue(), "message_setting");
                        }
                    }
                    this.a.j.clear();
                }
            });
        }
        if (Intrinsics.areEqual(getIntent().getStringExtra(l), ProfileManager.VERSION)) {
            C0W5K c0w5k2 = this.c;
            if (c0w5k2 != null) {
                c0w5k2.sendRequest("settings_page");
            }
            k.observe(this, new C1314804yV(new ALambdaS903S0100000_19(this, 582)));
        }
        this.a = findViewById(R.id.status_bar);
        TextView textView = (TextView) findViewById(R.id.title);
        if (textView != null) {
            textView.setText(R.string.__res_0x7f117f40);
        }
        View viewFindViewById = findViewById(R.id.back_btn);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS16S0200000_2(viewFindViewById, this, 1013));
        }
        this.d = (CommonItemView) findViewById(R.id.mc2);
        this.e = (CommonItemView) findViewById(R.id.mci);
        this.f = (CommonItemView) findViewById(R.id.mdn);
        this.g = (CommonItemView) findViewById(R.id.mdm);
        this.h = (CommonItemView) findViewById(R.id.mc__res_0x7f0a53b0);
        this.i = (ViewGroup) findViewById(R.id.sr_);
        View view = this.a;
        if (view != null) {
            layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = StatusBarUtil.getStatusBarHeight();
            }
        } else {
            layoutParams = null;
        }
        View view2 = this.a;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
        }
        X3(this.d, "im_private_push");
        X3(this.e, "im_group_push");
        X3(this.f, "im_kefu_push");
        X3(this.g, "im_voip_push");
        X3(this.h, "im_urge_reply_push");
        Y3();
        C2251331CxM.LJ(this, this.i, getIntent());
        try {
            Serializable serializableExtra = getIntent().getSerializableExtra("mob_value");
            Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
            Task.callInBackground(new ACallableS406S0100000_19((Map) serializableExtra, 49));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ser6.ui.imp29", "m", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void Z3(com.bytedance.ies.dmt.ui.common.views.CommonItemView r2, java.lang.Integer r3) {
        /*
            if (r3 == 0) goto Lf
            int r0 = r3.intValue()
            r1 = 1
            if (r0 != r1) goto Lf
        L9:
            if (r2 == 0) goto Le
            r2.setChecked(r1)
        Le:
            return
        Lf:
            r1 = 0
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.setting.serverpush.ui.IMPushSettingActivity.Z3(com.bytedance.ies.dmt.ui.common.views.CommonItemView, java.lang.Integer):void");
    }

    public final void X3(CommonItemView commonItemView, String str) {
        if (commonItemView == null) {
            return;
        }
        commonItemView.setTag(str);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView, new ACListenerS0S1300000_2(commonItemView, str, commonItemView, this, 9));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), IMPushSettingActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
