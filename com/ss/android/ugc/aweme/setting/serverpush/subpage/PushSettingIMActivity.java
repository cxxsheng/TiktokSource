package com.ss.android.ugc.aweme.setting.serverpush.subpage;

import X.C0W4I;
import X.C0W5K;
import X.C0W5M;
import X.C0W6B;
import X.C0W6I;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C821460W4f;
import X.C821480W4h;
import Y.ACListenerS16S0200000_2;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.LifecycleOwnerKt;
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
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes13.dex */
public final class PushSettingIMActivity extends AmeSSActivity {
    public static final /* synthetic */ int k = 0;
    public View a;
    public ViewGroup b;
    public View c;
    public final HashMap<String, Boolean> d = new HashMap<>();
    public C0W6I e;
    public C0W5K f;
    public CommonItemView g;
    public CommonItemView h;
    public CommonItemView i;
    public CommonItemView j;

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
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ser6.sub1.PushSettingIMActivity", "com_ss_android_ugc_aweme_setting_serverpush_subpage_PushSettingIMActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.set.ser6.sub1.PushSettingIMActivity", "com_ss_android_ugc_aweme_setting_serverpush_subpage_PushSettingIMActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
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

    public final void initView() {
        int i;
        int iLLJLILLLLZIIL;
        int iLLJLIL;
        int iLLJZIJLIL;
        PushSettings value = C821480W4h.LIZ.getValue();
        View viewFindViewById = findViewById(R.id.status_bar);
        View view = null;
        if (viewFindViewById != null) {
            ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = StatusBarUtil.getStatusBarHeight();
            } else {
                layoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById, layoutParams);
        } else {
            viewFindViewById = null;
        }
        this.a = viewFindViewById;
        TextView textView = (TextView) findViewById(R.id.title);
        if (textView != null) {
            textView.setText(R.string.__res_0x7f117ee3);
        }
        this.b = (ViewGroup) findViewById(R.id.sr_);
        View viewFindViewById2 = findViewById(R.id.back_btn);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS16S0200000_2(viewFindViewById2, this, 1002));
            view = viewFindViewById2;
        }
        this.c = view;
        this.g = (CommonItemView) findViewById(R.id.mc2);
        this.h = (CommonItemView) findViewById(R.id.mci);
        this.i = (CommonItemView) findViewById(R.id.mdm);
        CommonItemView commonItemView = (CommonItemView) findViewById(R.id.mc__res_0x7f0a53b0);
        int iLLJLLL = 0;
        if (!C821460W4f.LIZ() && value != null && value.LLJLLL() == -1) {
            i = 8;
        } else {
            i = 0;
        }
        commonItemView.setVisibility(i);
        this.j = commonItemView;
        C0W4I[] c0w4iArr = new C0W4I[4];
        CommonItemView commonItemView2 = this.g;
        if (value != null) {
            iLLJLILLLLZIIL = value.LLJLILLLLZIIL();
        } else {
            iLLJLILLLLZIIL = 0;
        }
        c0w4iArr[0] = new C0W4I(iLLJLILLLLZIIL, commonItemView2, "im_private_push");
        CommonItemView commonItemView3 = this.h;
        if (value != null) {
            iLLJLIL = value.LLJLIL();
        } else {
            iLLJLIL = 0;
        }
        c0w4iArr[1] = new C0W4I(iLLJLIL, commonItemView3, "im_group_push");
        CommonItemView commonItemView4 = this.i;
        if (value != null) {
            iLLJZIJLIL = value.LLJZIJLIL();
        } else {
            iLLJZIJLIL = 0;
        }
        c0w4iArr[2] = new C0W4I(iLLJZIJLIL, commonItemView4, "im_voip_push");
        CommonItemView commonItemView5 = this.j;
        if (value != null) {
            iLLJLLL = value.LLJLLL();
        }
        c0w4iArr[3] = new C0W4I(iLLJLLL, commonItemView5, "im_urge_reply_push");
        for (C0W4I c0w4i : CollectionsKt__CollectionsKt.listOf((Object[]) c0w4iArr)) {
            PushSettingHelper pushSettingHelper = PushSettingHelper.LIZ;
            HashMap<String, Boolean> map = this.d;
            C0W5K c0w5k = this.f;
            C0W6I c0w6i = this.e;
            CommonItemView commonItemView6 = c0w4i.LIZ;
            String str = c0w4i.LIZIZ;
            int i2 = c0w4i.LIZJ;
            pushSettingHelper.getClass();
            PushSettingHelper.LJI(map, c0w5k, c0w6i, commonItemView6, str, i2);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Map map;
        String name = PushSettingIMActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d32e7);
        this.f = new C0W5K((Object) null);
        this.e = new C0W6I(true, true);
        C0W5K c0w5k = this.f;
        if (c0w5k != null) {
            c0w5k.LJJ(new C0W5M() { // from class: X.0W4e
                @Override // X.C0W5M
                public final void onFailed(Exception exc) {
                    DuxToast.showToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f116154, (Drawable) null);
                }

                @Override // X.C0W5M
                public final void onSuccess(PushSettings pushSettings) {
                    C821480W4h.LIZ.setValue(pushSettings);
                    this.a.initView();
                }
            });
        }
        C0W6I c0w6i = this.e;
        if (c0w6i != null) {
            c0w6i.LJJ(new C0W6B() { // from class: X.0W4d
                @Override // X.C0W6B
                public final void onChangeFailed() {
                    this.a.d.clear();
                    DuxToast.showToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f116154, (Drawable) null);
                }

                @Override // X.C0W6B
                public final void onChangeSuccess() {
                    for (String str : this.a.d.keySet()) {
                        Boolean bool = this.a.d.get(str);
                        if (bool != null) {
                            C0W50.LIZLLL(str, bool.booleanValue(), "message_setting");
                        }
                    }
                    this.a.d.clear();
                }
            });
        }
        initView();
        Serializable serializableExtra = getIntent().getSerializableExtra("mob_value");
        if (!(serializableExtra instanceof Map) || (map = (Map) serializableExtra) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new PushSettingIMActivity$initMob$1(map, null), 2, null);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), PushSettingIMActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
