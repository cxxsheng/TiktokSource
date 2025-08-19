package com.ss.android.ugc.aweme.iesapi;

import X.C01YJ;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1362860lSb;
import X.C351601Hz;
import X.C808100VgD;
import X.C808130VgG;
import X.C808140VgH;
import X.C808190VgM;
import X.C808200VgN;
import X.C808260VgT;
import X.InterfaceC817150Vuo;
import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.text.Html;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.titlebar.TextTitleBar;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.squirtle.security.inlet.entry.ExportedComposeEntry;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.iesapi.AuthActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class AuthActivity extends AbsActivity {
    public C808140VgH b;
    public boolean f;
    public Map<Integer, View> a = new LinkedHashMap();
    public int c = -1;
    public String d = "";
    public boolean e = true;
    public final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(665));
    public final Lazy h = LazyKt__LazyJVMKt.lazy((AuthActivity$v2Settings$2) new Function0<C808100VgD>() { // from class: com.ss.android.ugc.aweme.iesapi.AuthActivity$v2Settings$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C808100VgD invoke() {
            return C351601Hz.LIZ();
        }
    });

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // android.app.Activity
    public final void finish() {
        C808140VgH c808140VgH;
        if (this.e && (c808140VgH = this.b) != null && !this.f) {
            new C808190VgM(this).LIZ(new C808200VgN(c808140VgH, this.c, this.d), null);
            this.f = true;
        }
        super.finish();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        this.e = false;
        finish();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ies1.AuthActivity", "com_ss_android_ugc_aweme_iesapi_AuthActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ies1.AuthActivity", "com_ss_android_ugc_aweme_iesapi_AuthActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        C01YJ c01yjLIZ;
        String strLIZJ;
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        C808130VgG.LIZ().isLogin();
        if (!C808130VgG.LIZ().isLogin()) {
            IAccountService.LoginParamBuilder loginParamBuilder = new IAccountService.LoginParamBuilder();
            loginParamBuilder.setActivity(this);
            loginParamBuilder.setOnLoginAndLogoutResult(new IAccountService.OnLoginAndLogoutResult() { // from class: X.058j
                @Override // com.ss.android.ugc.aweme.account.service.IAccountService.OnLoginAndLogoutResult
                public final void onResult(int i, int i2, Object obj) {
                    if (i == 1 && i2 == 2) {
                        AuthActivity authActivity = this.a;
                        authActivity.c = -1;
                        authActivity.d = "";
                        authActivity.finish();
                    }
                }
            });
            IAccountService.LoginParam loginParamBuild = loginParamBuilder.build();
            IAccountService iAccountServiceLIZLLL = AccountService.LIZLLL();
            Intrinsics.checkNotNullExpressionValue(iAccountServiceLIZLLL, "getService(...)");
            iAccountServiceLIZLLL.loginService().showLoginAndRegisterView(loginParamBuild);
            return;
        }
        String stringExtra = getIntent().getStringExtra("vcd_uid");
        Object value = this.g.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (!Intrinsics.areEqual(((User) value).getUid(), stringExtra)) {
            String string = getString(R.string.__res_0x7f110ac2);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.c = -2;
            this.d = string;
            finish();
            return;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d4423);
        ((TextTitleBar) _$_findCachedViewById(R.id.a_7_res_0x7f0a0c6b)).getBackBtn().setImageResource(R.drawable.__res_0x7f087430);
        ((TextTitleBar) _$_findCachedViewById(R.id.a_7_res_0x7f0a0c6b)).setOnTitleBarClickListener(new InterfaceC817150Vuo() { // from class: X.0VgF
            @Override // X.InterfaceC817150Vuo
            public final void onEndBtnClick(View view) {
            }

            @Override // X.InterfaceC817150Vuo
            public final void onBackClick(View view) {
                this.a.onBackPressed();
            }
        });
        RemoteImageView remoteImageView = (RemoteImageView) _$_findCachedViewById(R.id.a_5_res_0x7f0a0c69);
        C808100VgD c808100VgD = (C808100VgD) this.h.getValue();
        String strLIZIZ = null;
        if (c808100VgD != null) {
            c01yjLIZ = c808100VgD.LIZ();
        } else {
            c01yjLIZ = null;
        }
        FrescoHelper.bindImage(remoteImageView, C808260VgT.LIZJ(c01yjLIZ));
        RemoteImageView remoteImageView2 = (RemoteImageView) _$_findCachedViewById(R.id.a_2_res_0x7f0a0c66);
        Object value2 = this.g.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        FrescoHelper.bindImage(remoteImageView2, C808260VgT.LIZIZ(((User) value2).getAvatarThumb()));
        TextView textView = (TextView) _$_findCachedViewById(R.id.a_3_res_0x7f0a0c67);
        Object value3 = this.g.getValue();
        Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
        textView.setText(((User) value3).getNickname());
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.a_z_res_0x7f0a0c63);
        C808100VgD c808100VgD2 = (C808100VgD) this.h.getValue();
        if (c808100VgD2 != null) {
            strLIZJ = c808100VgD2.LIZJ();
        } else {
            strLIZJ = null;
        }
        textView2.setText(strLIZJ);
        TextView textView3 = (TextView) _$_findCachedViewById(R.id.a_y_res_0x7f0a0c62);
        C808100VgD c808100VgD3 = (C808100VgD) this.h.getValue();
        if (c808100VgD3 != null) {
            strLIZIZ = c808100VgD3.LIZIZ();
        }
        textView3.setText(Html.fromHtml(strLIZIZ));
        C1362860lSb.LIZJ(_$_findCachedViewById(R.id.a_w_res_0x7f0a0c60));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.a_w_res_0x7f0a0c60), new ACListenerS40S0100000_2(this, 4545));
    }

    public final View _$_findCachedViewById(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewFindViewById = this.a.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.a.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        ExportedComposeEntry.onExportedActivityInlet(this);
        String name = AuthActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            extras = new Bundle();
        }
        this.b = new C808140VgH(extras);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), AuthActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
