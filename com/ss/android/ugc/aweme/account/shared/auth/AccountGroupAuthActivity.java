package com.ss.android.ugc.aweme.account.shared.auth;

import X.C0VZ8;
import X.C0VZB;
import X.C0X1W;
import X.C1261510ip8;
import X.C1261570ipE;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.bytedance.squirtle.security.inlet.entry.ExportedComposeEntry;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.account.TTAccountInit;
import com.ss.android.account.group_onekey.BaseAccountGroupAuthActivity;
import com.ss.android.token.TTTokenManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.ui.dialog.DmtLoadingDialog;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import org.json.JSONException;

/* loaded from: classes13.dex */
public final class AccountGroupAuthActivity extends BaseAccountGroupAuthActivity {
    public DoubleColorBallAnimationView s;

    /* renamed from: t, reason: collision with root package name */
    public DmtLoadingDialog f8456t;
    public boolean u;

    @Override // com.ss.android.account.group_onekey.BaseAccountGroupAuthActivity
    public final void LIZJ() {
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.s;
        if (doubleColorBallAnimationView != null) {
            doubleColorBallAnimationView.stopAnimate();
        }
        DmtLoadingDialog dmtLoadingDialog = this.f8456t;
        if (dmtLoadingDialog != null) {
            C0X1W.LIZ(dmtLoadingDialog);
        }
    }

    @Override // com.ss.android.account.group_onekey.BaseAccountGroupAuthActivity
    public final boolean LJ() {
        return BDAccountDelegate.instance(getApplicationContext()).isLogin();
    }

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        LIZJ();
        super.onDestroy();
        ImmersionBar.with(this).destroy();
    }

    @Override // android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.account.group_onekey.BaseAccountGroupAuthActivity
    public final void LJFF() {
        DmtLoadingDialog dmtLoadingDialog;
        if (this.u) {
            DoubleColorBallAnimationView doubleColorBallAnimationView = this.s;
            if (doubleColorBallAnimationView != null) {
                doubleColorBallAnimationView.startAnimate();
                return;
            }
            return;
        }
        if (this.f8456t == null) {
            this.f8456t = new DmtLoadingDialog(this);
        }
        DmtLoadingDialog dmtLoadingDialog2 = this.f8456t;
        if (dmtLoadingDialog2 != null && !dmtLoadingDialog2.isShowing() && (dmtLoadingDialog = this.f8456t) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(dmtLoadingDialog);
        }
    }

    @Override // com.ss.android.account.group_onekey.BaseAccountGroupAuthActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ac.sha28.aut.AccountGroupAuthActivity", "com_ss_android_ugc_aweme_account_shared_auth_AccountGroupAuthActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ac.sha28.aut.AccountGroupAuthActivity", "com_ss_android_ugc_aweme_account_shared_auth_AccountGroupAuthActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.account.group_onekey.BaseAccountGroupAuthActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws JSONException {
        ExportedComposeEntry.onExportedActivityInlet(this);
        IAccountService iAccountServiceLIZLLL = AccountService.LIZLLL();
        TTAccountInit.LIZIZ = iAccountServiceLIZLLL.getTTAccountConfig();
        C0VZB tTTokenConfig = iAccountServiceLIZLLL.getTTTokenConfig();
        boolean z = TTTokenManager.LIZ;
        C0VZ8.LJJI(this, tTTokenConfig);
        boolean booleanExtra = getIntent().getBooleanExtra("use_ui_opt", false);
        this.u = booleanExtra;
        if (booleanExtra) {
            ImmersionBar.with(this).init();
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d035e);
            this.s = (DoubleColorBallAnimationView) findViewById(R.id.loading);
            View viewFindViewById = findViewById(R.id.status_bar);
            if (viewFindViewById != null) {
                viewFindViewById.getLayoutParams().height = StatusBarUtil.getStatusBarHeight();
            }
            TextView textView = (TextView) findViewById(R.id.hint);
            if (textView != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(getResources().getString(R.string.app_name));
                sb.append("验证中");
                textView.setText(StringBuilderCache.release(sb));
            }
        }
        super.onCreate(bundle);
        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), AccountGroupAuthActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
