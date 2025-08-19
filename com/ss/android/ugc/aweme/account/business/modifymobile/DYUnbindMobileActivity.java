package com.ss.android.ugc.aweme.account.business.modifymobile;

import X.C0VMG;
import X.C0X1W;
import X.C1261510ip8;
import X.C1261570ipE;
import Y.AConsumerS106S0100000_19;
import Y.ADListenerS707S0100000_19;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.FrameLayout;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.dialog.alert.StyleController;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.modifymobile.DYUnbindMobileActivity;
import com.ss.android.ugc.aweme.account.business.network.NetworkHelper;
import com.ss.android.ugc.aweme.account.business.popview.SubAccountBackupDialogSettings;
import com.ss.android.ugc.aweme.account.business.popview.SubAccountConfigData;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.utils.AccountMobHelper;
import com.ss.android.ugc.aweme.account.utils.DuxDialogUtils;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import io.reactivex.Maybe;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.operators.maybe.MaybeCallbackObserver;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.ALambdaS595S0200000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS956S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class DYUnbindMobileActivity extends BaseAccountFlowActivity {
    public MaybeCallbackObserver g;
    public boolean h;
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 158));

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity
    public final void j4(Bundle bundle) {
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        finish();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        MaybeCallbackObserver maybeCallbackObserver = this.g;
        if (maybeCallbackObserver != null && !maybeCallbackObserver.isDisposed()) {
            maybeCallbackObserver.dispose();
        }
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

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ac.bu.mod18.DYUnbindMobileActivity", "com_ss_android_ugc_aweme_account_business_modifymobile_DYUnbindMobileActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ac.bu.mod18.DYUnbindMobileActivity", "com_ss_android_ugc_aweme_account_business_modifymobile_DYUnbindMobileActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity
    public final void k4(Bundle bundle) {
        finish();
    }

    public final void t4(Bundle bundle) {
        C0X1W.LIZJ((Dialog) this.i.getValue());
        Maybe maybeDoOnSuccess = NetworkHelper.LJI(this, "unbind_safe_mobile", "unbind_safe_mobile", "").doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS492S0200000_19(this, bundle, 18), 44));
        final ALambdaS492S0200000_19 aLambdaS492S0200000_19 = new ALambdaS492S0200000_19(this, bundle, 19);
        this.g = (MaybeCallbackObserver) maybeDoOnSuccess.LJIIJ(new Predicate(aLambdaS492S0200000_19) { // from class: X.0VH1
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aLambdaS492S0200000_19, "function");
                this.a = aLambdaS492S0200000_19;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).LJIIL();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        final Bundle bundle2;
        String name = DYUnbindMobileActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (intent == null || (bundle2 = intent.getExtras()) == null) {
            bundle2 = new Bundle();
        }
        if (TextUtils.equals(bundle2.getString("is_need_bind_phone_first", ""), "true")) {
            Bundle bundle3 = new Bundle();
            bundle3.putInt("next_page_need_to_jump", Step.SUB_ACCOUNT_BIND_PHONE_UNBIND_SAFE.getValue());
            ((C0VMG) AccountProxyService.bindService()).LIZIZ(this, bundle2.getString("enter_from"), bundle3, new IAccountService.OnLoginAndLogoutResult() { // from class: X.0VH3
                @Override // com.ss.android.ugc.aweme.account.service.IAccountService.OnLoginAndLogoutResult
                public final void onResult(int i, int i2, Object obj) {
                    String afterBindTitle;
                    if (i == 7 && i2 == 1) {
                        DYUnbindMobileActivity dYUnbindMobileActivity = this.a;
                        Bundle bundle4 = bundle2;
                        dYUnbindMobileActivity.getClass();
                        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(dYUnbindMobileActivity);
                        SubAccountConfigData subAccountConfigDataLIZ = SubAccountBackupDialogSettings.LIZ();
                        if (subAccountConfigDataLIZ == null || (afterBindTitle = subAccountConfigDataLIZ.getAfterBindTitle()) == null) {
                            afterBindTitle = "";
                        }
                        duxAlertDialogBuilder.title(afterBindTitle);
                        duxAlertDialogBuilder.body(new StyleController() { // from class: X.0VH4
                            @Override // com.bytedance.dux.dialog.alert.StyleController
                            public final void attachToDialog(DuxAlertDialog dialog) {
                                Intrinsics.checkNotNullParameter(dialog, "dialog");
                            }

                            @Override // com.bytedance.dux.dialog.alert.StyleController
                            public final void attachToParent(Context context, FrameLayout parent) {
                                String afterBindBeforeContent;
                                String afterBindAfterContent;
                                Intrinsics.checkNotNullParameter(context, "context");
                                Intrinsics.checkNotNullParameter(parent, "parent");
                                StringBuilder sb = StringBuilderCache.get();
                                SubAccountConfigData subAccountConfigDataLIZ2 = SubAccountBackupDialogSettings.LIZ();
                                String str = "";
                                if (subAccountConfigDataLIZ2 == null || (afterBindBeforeContent = subAccountConfigDataLIZ2.getAfterBindBeforeContent()) == null) {
                                    afterBindBeforeContent = "";
                                }
                                sb.append(afterBindBeforeContent);
                                sb.append(AccountProxyService.userService().getSafeMobileInfo());
                                SubAccountConfigData subAccountConfigDataLIZ3 = SubAccountBackupDialogSettings.LIZ();
                                if (subAccountConfigDataLIZ3 != null && (afterBindAfterContent = subAccountConfigDataLIZ3.getAfterBindAfterContent()) != null) {
                                    str = afterBindAfterContent;
                                }
                                sb.append(str);
                                DuxDialogUtils.LIZ(context, StringBuilderCache.release(sb), parent);
                            }
                        });
                        String string = dYUnbindMobileActivity.getString(R.string.__res_0x7f110199);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        duxAlertDialogBuilder.negativeButton(string, new ALambdaS956S0100000_19(dYUnbindMobileActivity, 11));
                        String string2 = dYUnbindMobileActivity.getString(R.string.__res_0x7f110900);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        duxAlertDialogBuilder.positiveButton(string2, new ALambdaS595S0200000_19(dYUnbindMobileActivity, bundle4, 4));
                        duxAlertDialogBuilder.cancelable(true);
                        duxAlertDialogBuilder.onDismiss(new ADListenerS707S0100000_19(dYUnbindMobileActivity, 4));
                        C0X1W.LIZJ(duxAlertDialogBuilder.build());
                        AccountMobHelper.LJIIJJI("delete_second_mobile");
                        return;
                    }
                    this.a.finish();
                }
            });
        } else {
            C0X1W.LIZJ((Dialog) this.i.getValue());
            t4(bundle2);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), DYUnbindMobileActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void v4(X.C795420V2b r5, android.os.Bundle r6) {
        /*
            r4 = this;
            r1 = 1
            if (r5 == 0) goto L6a
            boolean r0 = r5.LIZIZ
            if (r0 != r1) goto L6a
            r0 = 1
        L8:
            java.lang.String r3 = "ticket"
            if (r0 == 0) goto L66
            java.lang.String r0 = r5.LIZ
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
            int r0 = r0.length()
            if (r0 <= 0) goto L66
            java.lang.String r0 = r5.LIZ
            r6.putString(r3, r0)
        L1c:
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Env safe: "
            r2.append(r0)
            r1 = 0
            if (r5 == 0) goto L64
            boolean r0 = r5.LIZIZ
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L2e:
            r2.append(r0)
            java.lang.String r0 = ", ticket: "
            r2.append(r0)
            if (r5 == 0) goto L3a
            java.lang.String r1 = r5.LIZ
        L3a:
            r2.append(r1)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            java.lang.String r0 = "DYUnbindMobileActivity"
            com.ss.android.ugc.aweme.account.log.AccountLog.LIZJ(r0, r1)
            kotlin.Lazy r0 = r4.i
            java.lang.Object r0 = r0.getValue()
            android.app.Dialog r0 = (android.app.Dialog) r0
            X.C0X1W.LIZ(r0)
            java.lang.String r0 = r6.getString(r3)
            boolean r0 = com.ss.android.ugc.aweme.utils.StringUtilsKt.isNonNullOrEmpty(r0)
            if (r0 == 0) goto L6c
            com.ss.android.ugc.aweme.account.business.modifymobile.UnbindSafePhoneFragment r0 = new com.ss.android.ugc.aweme.account.business.modifymobile.UnbindSafePhoneFragment
            r0.<init>()
            r4.W3(r0, r6)
            return
        L64:
            r0 = r1
            goto L2e
        L66:
            r6.remove(r3)
            goto L1c
        L6a:
            r0 = 0
            goto L8
        L6c:
            X.0V4F r0 = new X.0V4F
            r0.<init>()
            r4.W3(r0, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.business.modifymobile.DYUnbindMobileActivity.v4(X.0V2b, android.os.Bundle):void");
    }
}
