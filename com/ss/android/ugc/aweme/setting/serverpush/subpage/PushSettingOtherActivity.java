package com.ss.android.ugc.aweme.setting.serverpush.subpage;

import X.C0W4I;
import X.C0W5K;
import X.C0W5M;
import X.C0W6B;
import X.C0W6I;
import X.C1261510ip8;
import X.C1261570ipE;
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
public final class PushSettingOtherActivity extends AmeSSActivity {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f12278m = 0;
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
    public CommonItemView k;
    public CommonItemView l;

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
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ser6.sub1.PushSettingOtherActivity", "com_ss_android_ugc_aweme_setting_serverpush_subpage_PushSettingOtherActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.set.ser6.sub1.PushSettingOtherActivity", "com_ss_android_ugc_aweme_setting_serverpush_subpage_PushSettingOtherActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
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
        int iLJJLIIIJLJLI;
        int iLLZZZIL;
        int iLLJJLIIIJLLLLLLLZ;
        int iLLJ;
        int iN;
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
            textView.setText(R.string.__res_0x7f117f48);
        }
        this.b = (ViewGroup) findViewById(R.id.sr_);
        View viewFindViewById2 = findViewById(R.id.back_btn);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS16S0200000_2(viewFindViewById2, this, 1006));
            view = viewFindViewById2;
        }
        this.c = view;
        this.g = (CommonItemView) findViewById(R.id.mcc);
        this.h = (CommonItemView) findViewById(R.id.mdb);
        this.i = (CommonItemView) findViewById(R.id.mcy);
        this.j = (CommonItemView) findViewById(R.id.mdg);
        this.k = (CommonItemView) findViewById(R.id.mdh);
        this.l = (CommonItemView) findViewById(R.id.mcz);
        C0W4I[] c0w4iArr = new C0W4I[6];
        CommonItemView commonItemView = this.g;
        int iLLLLZI = 0;
        if (value != null) {
            iLJJLIIIJLJLI = value.LJJLIIIJLJLI();
        } else {
            iLJJLIIIJLJLI = 0;
        }
        c0w4iArr[0] = new C0W4I(iLJJLIIIJLJLI, commonItemView, "activity_push");
        CommonItemView commonItemView2 = this.h;
        if (value != null) {
            iLLZZZIL = value.LLZZZIL();
        } else {
            iLLZZZIL = 0;
        }
        c0w4iArr[1] = new C0W4I(iLLZZZIL, commonItemView2, "shoot_push");
        CommonItemView commonItemView3 = this.i;
        if (value != null) {
            iLLJJLIIIJLLLLLLLZ = value.LLJJLIIIJLLLLLLLZ();
        } else {
            iLLJJLIIIJLLLLLLLZ = 0;
        }
        c0w4iArr[2] = new C0W4I(iLLJJLIIIJLLLLLLLZ, commonItemView3, "im_other_user_push");
        CommonItemView commonItemView4 = this.j;
        if (value != null) {
            iLLJ = value.LLJ();
        } else {
            iLLJ = 0;
        }
        c0w4iArr[3] = new C0W4I(iLLJ, commonItemView4, "finance_push");
        CommonItemView commonItemView5 = this.k;
        if (value != null) {
            iN = value.n();
        } else {
            iN = 0;
        }
        c0w4iArr[4] = new C0W4I(iN, commonItemView5, "user_security_push");
        CommonItemView commonItemView6 = this.l;
        if (value != null) {
            iLLLLZI = value.LLLLZI();
        }
        c0w4iArr[5] = new C0W4I(iLLLLZI, commonItemView6, "other_subscribe_push");
        for (C0W4I c0w4i : CollectionsKt__CollectionsKt.listOf((Object[]) c0w4iArr)) {
            PushSettingHelper pushSettingHelper = PushSettingHelper.LIZ;
            HashMap<String, Boolean> map = this.d;
            C0W5K c0w5k = this.f;
            C0W6I c0w6i = this.e;
            CommonItemView commonItemView7 = c0w4i.LIZ;
            String str = c0w4i.LIZIZ;
            int i = c0w4i.LIZJ;
            pushSettingHelper.getClass();
            PushSettingHelper.LJI(map, c0w5k, c0w6i, commonItemView7, str, i);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Map map;
        String name = PushSettingOtherActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d32e8);
        this.f = new C0W5K((Object) null);
        this.e = new C0W6I(true, true);
        C0W5K c0w5k = this.f;
        if (c0w5k != null) {
            c0w5k.LJJ(new C0W5M() { // from class: X.0W4b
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
            c0w6i.LJJ(new C0W6B() { // from class: X.0W4a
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
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new PushSettingOtherActivity$initMob$1(map, null), 2, null);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), PushSettingOtherActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
