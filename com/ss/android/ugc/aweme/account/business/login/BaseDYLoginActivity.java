package com.ss.android.ugc.aweme.account.business.login;

import X.C0V2E;
import X.C0V32;
import X.C0V3X;
import X.C0V5P;
import X.C0VB8;
import X.C0VBY;
import X.C0VH0;
import X.C0VHP;
import X.C0VI1;
import X.C0VIP;
import X.C0X1W;
import X.C305660Brl;
import X.C793560Uxr;
import X.C793650Uy0;
import X.C795290V1o;
import X.C795670V3a;
import X.C796490V6e;
import X.C796700V6z;
import X.C797950VBu;
import X.C798280VDb;
import X.C798360VDj;
import X.C798460VDt;
import X.C799130VGi;
import X.C799420VHl;
import X.C800150VKg;
import X.C800170VKi;
import X.C800370VLc;
import X.C800450VLk;
import X.C800460VLl;
import X.C801500VPl;
import Y.AConsumerS106S0100000_19;
import Y.AContinuationS305S0200000_19;
import Y.AContinuationS668S0100000_19;
import Y.ADListenerS707S0100000_19;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.BaseLoginMethod;
import com.ss.android.ugc.aweme.account.business.common.LoginMethodName;
import com.ss.android.ugc.aweme.account.business.common.PhoneLoginMethod;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.experiment.AccountLoginSuccessThreadExperiment;
import com.ss.android.ugc.aweme.account.business.experiment.AccountLoginThreadOptToastSettings;
import com.ss.android.ugc.aweme.account.business.experiment.AccountRestartSMSLoginSettings;
import com.ss.android.ugc.aweme.account.business.login.BaseDYLoginActivity;
import com.ss.android.ugc.aweme.account.business.login.loginpriority.DowngradeType;
import com.ss.android.ugc.aweme.account.business.login.loginpriority.LoginMethodController;
import com.ss.android.ugc.aweme.account.business.login.loginpriority.PriorityBaseLoginMethod;
import com.ss.android.ugc.aweme.account.business.logout.AccountSwitcher;
import com.ss.android.ugc.aweme.account.business.multiaccounts.MultiAccountsDataManager;
import com.ss.android.ugc.aweme.account.business.network.NetworkHelper;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.PhoneSmsLoginInputPhoneFragmentV2;
import com.ss.android.ugc.aweme.account.business.settings.AccountLoginStackUseSingTopSetting;
import com.ss.android.ugc.aweme.account.business.settings.AccountLoginSuccessMonitorSettings;
import com.ss.android.ugc.aweme.account.common.GlobalListener;
import com.ss.android.ugc.aweme.account.experiment.AccountLoginAnimationOptExp;
import com.ss.android.ugc.aweme.account.experiment.AccountLoginSuccessThreadPart2Experiment;
import com.ss.android.ugc.aweme.account.experiment.AccountMultiTrustUserWhenLoginNewUiExperiment;
import com.ss.android.ugc.aweme.account.experiment.LoginPriorityInfo;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.model.CommonUserInfo;
import com.ss.android.ugc.aweme.account.monitor.AccountTimeConsumingMonitor;
import com.ss.android.ugc.aweme.account.ui.dialog.AccountStatusViewDialog;
import com.ss.android.ugc.aweme.account.ui.theme.LoginShowThemeHelperV2;
import com.ss.android.ugc.aweme.account.utils.AccountMobHelper;
import com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.login.LoginUtilsServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.user.UserManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import io.reactivex.functions.Action;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS82S0210000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class BaseDYLoginActivity extends BaseAccountFlowActivity implements C0VI1 {
    public static boolean o;
    public boolean j;
    public boolean k;
    public Map<Integer, View> g = new LinkedHashMap();
    public final boolean h = ComplianceServiceProvider.teenModeService().isTeenModeON();
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 129));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 130));

    /* renamed from: m, reason: collision with root package name */
    public final List<Runnable> f8391m = new ArrayList();
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 131));

    public final LoginMethodController B4() {
        return (LoginMethodController) this.l.getValue();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity
    public final void n4() {
        BaseAccountFlowFragment baseAccountFlowFragmentD4 = d4();
        if (baseAccountFlowFragmentD4 != null) {
            AccountMobHelper.LJIILJJIL(baseAccountFlowFragmentD4, "login_return");
        }
    }

    public final AccountStatusViewDialog w4() {
        return (AccountStatusViewDialog) this.i.getValue();
    }

    public static void F4() {
        if (AccountLoginSuccessThreadPart2Experiment.LIZIZ()) {
            User userLIZJ = C800460VLl.LIZJ();
            Intrinsics.checkNotNullExpressionValue(userLIZJ, "getCurUser(...)");
            C800450VLk.LIZIZ(userLIZJ);
            return;
        }
        C800460VLl.LJII(C800460VLl.LIZJ());
    }

    public static void H4() {
        boolean z;
        C797950VBu c797950VBu = C798360VDj.LIZIZ;
        if (((Number) AccountLoginSuccessMonitorSettings.LIZ.getValue()).intValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        c797950VBu.LJFF("login_success_monitor_v2", !z);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ac.bu.log4.bas83", "com_ss_android_ugc_aweme_account_business_login_BaseDYLoginActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (!this.h && ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            DmtDialog.Builder builder = new DmtDialog.Builder(this);
            builder.setMessage(getString(R.string.__res_0x7f110864));
            builder.setPositiveButton(R.string.__res_0x7f110ebe, new DialogInterface.OnClickListener() { // from class: X.0VH6
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            });
            Dialog dialogShowDmtDialog = builder.create().showDmtDialog();
            dialogShowDmtDialog.setCanceledOnTouchOutside(false);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(dialogShowDmtDialog, new ADListenerS707S0100000_19(this, 3));
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        o = false;
        if (this.k) {
            C797950VBu c797950VBu = C798360VDj.LIZIZ;
            if (c797950VBu.LIZLLL) {
                C793560Uxr c793560Uxr = c797950VBu.LJFF;
                if (c793560Uxr != null) {
                    c793560Uxr.LIZJ = ((System.currentTimeMillis() - c797950VBu.LIZIZ) - c793560Uxr.LIZIZ) - c793560Uxr.LIZ;
                }
                C793650Uy0 c793650Uy0 = new C793650Uy0();
                c793650Uy0.LIZIZ(System.currentTimeMillis() - c797950VBu.LIZIZ, "total_duration");
                C793560Uxr c793560Uxr2 = c797950VBu.LJFF;
                if (c793560Uxr2 != null) {
                    c793650Uy0.LIZIZ(((System.currentTimeMillis() - c797950VBu.LIZIZ) - c793560Uxr2.LIZIZ) - c793560Uxr2.LIZ, "login_response_to_page_destroy_duration");
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("login_success_monitor_v2_for_thread_opt", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.monitor.monitorv2.AccountLoginSuccessMonitorV2", "com.ss.android.ugc.aweme.account.monitor.monitorv2.AccountLoginSuccessMonitorV2", "reportLoginSuccessDurationForThreadOpt", "()V", "0");
                c797950VBu.LIZLLL = false;
                c797950VBu.LIZIZ = 0L;
            }
            if (((Number) AccountLoginSuccessMonitorSettings.LIZ.getValue()).intValue() > 0) {
                c797950VBu.LJFF("login_success_monitor_v3", true);
            }
            if (AccountLoginSuccessThreadPart2Experiment.LIZIZ()) {
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass1(null), 2, null);
            }
        }
        if (((Boolean) AccountLoginThreadOptToastSettings.LIZ.getValue()).booleanValue() && getIntent().getBooleanExtra("not_login_success_toast", false)) {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new AnonymousClass2(null), 2, null);
        }
        if (TextUtils.equals(C0VIP.LIZ, "login")) {
            C0VIP.LIZ = null;
            C0VIP.LIZIZ = null;
        }
        ((CopyOnWriteArrayList) GlobalListener.LIZ).remove(this);
        C0V32.LIZ = null;
        C0V32.LIZJ = null;
        C796490V6e.LIZIZ = null;
        C796490V6e.LIZ = null;
        LoginShowThemeHelperV2.LIZLLL = null;
        EventCenter.unregisterJsEventSubscriber("douyin_mobile_bind_conflict_complete", (C795290V1o) this.n.getValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x024d A[PHI: r2
      0x024d: PHI (r2v6 int) = (r2v4 int), (r2v7 int) binds: [B:131:0x0301, B:107:0x024b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:153:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v2 */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void finish() {
        /*
            Method dump skipped, instructions count: 850
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.business.login.BaseDYLoginActivity.finish():void");
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.account.business.login.BaseDYLoginActivity$onDestroy$1", f = "BaseDYLoginActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.account.business.login.BaseDYLoginActivity$onDestroy$1, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BaseDYLoginActivity.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Iterator<Runnable> it = BaseDYLoginActivity.this.f8391m.iterator();
                while (it.hasNext()) {
                    it.next().run();
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity
    public final View _$_findCachedViewById(int i) {
        if (this.g == null) {
            this.g = new LinkedHashMap();
        }
        View viewFindViewById = this.g.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.g.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    public final void t4(final Bundle bundle) {
        if (AccountLoginSuccessThreadPart2Experiment.LIZIZ()) {
            ((ArrayList) this.f8391m).add(new Runnable() { // from class: X.0VLq
                public CallbackRunnable _d_p;

                /* JADX WARN: Removed duplicated region for block: B:9:0x004b  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        r10 = this;
                        java.lang.String r0 = com.ss.android.ugc.aweme.user.UserManager.c
                        com.ss.android.ugc.aweme.user.UserManager r2 = X.C0VMX.LIZ
                        com.ss.android.ugc.aweme.profile.model.User r5 = r2.LIZIZ()
                        java.lang.String r0 = "user"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                        java.util.ArrayList r1 = new java.util.ArrayList
                        java.util.List<com.ss.android.ugc.aweme.account.service.IAccountUserService$IAccountUserChangeListener> r0 = r2.a
                        r1.<init>(r0)
                        java.util.ArrayList r8 = new java.util.ArrayList
                        r8.<init>()
                        java.util.Iterator r9 = r1.iterator()
                    L1d:
                        boolean r0 = r9.hasNext()
                        if (r0 == 0) goto L5e
                        java.lang.Object r7 = r9.next()
                        r6 = r7
                        com.ss.android.ugc.aweme.account.service.IAccountUserService$IAccountUserChangeListener r6 = (com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener) r6
                        com.ss.android.ugc.aweme.account.model.AccountListenerParam r0 = r6.getListenerParam()
                        com.ss.android.ugc.aweme.account.model.AccountListenerWorkType r0 = r0.LIZ
                        com.ss.android.ugc.aweme.account.model.AccountListenerWorkType r4 = com.ss.android.ugc.aweme.account.model.AccountListenerWorkType.AFTER_LOGIN_WORKER_THREAD
                        java.lang.String r3 = "getListenerTag(...)"
                        if (r0 != r4) goto L4b
                        java.lang.String r2 = r6.getListenerTag()
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
                        com.ss.android.ugc.aweme.account.experiment.AccountListenerTypeManager$Type r1 = com.ss.android.ugc.aweme.account.experiment.AccountListenerTypeManager.Type.USER
                        com.ss.android.ugc.aweme.account.model.AccountListenerParam r0 = r6.getListenerParam()
                        com.ss.android.ugc.aweme.account.model.AccountListenerWorkType r0 = r0.LIZ
                        boolean r0 = com.ss.android.ugc.aweme.account.experiment.AccountListenerTypeManager.LIZIZ(r2, r1, r0)
                        if (r0 != 0) goto L5a
                    L4b:
                        java.lang.String r1 = r6.getListenerTag()
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r3)
                        com.ss.android.ugc.aweme.account.experiment.AccountListenerTypeManager$Type r0 = com.ss.android.ugc.aweme.account.experiment.AccountListenerTypeManager.Type.USER
                        boolean r0 = com.ss.android.ugc.aweme.account.experiment.AccountListenerTypeManager.LIZ(r1, r0, r4)
                        if (r0 == 0) goto L1d
                    L5a:
                        r8.add(r7)
                        goto L1d
                    L5e:
                        java.util.Iterator r1 = r8.iterator()
                    L62:
                        boolean r0 = r1.hasNext()
                        if (r0 == 0) goto L72
                        java.lang.Object r0 = r1.next()
                        com.ss.android.ugc.aweme.account.service.IAccountUserService$IAccountUserChangeListener r0 = (com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener) r0
                        r0.onUserLogin(r5)
                        goto L62
                    L72:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC800510VLq.run():void");
                }
            });
            ((ArrayList) this.f8391m).add(new Runnable() { // from class: X.0VLf
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    LoginUtilsServiceImpl.LJ().LIZLLL(bundle);
                }
            });
            ((ArrayList) this.f8391m).add(new Runnable() { // from class: X.0VGz
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String str = UserManager.c;
                    C800450VLk.LIZ(C0VMX.LIZ.LIZIZ());
                }
            });
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.account.business.login.BaseDYLoginActivity$onDestroy$2", f = "BaseDYLoginActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.account.business.login.BaseDYLoginActivity$onDestroy$2, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if (currentActivity != null) {
                    DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                    String string = currentActivity.getString(R.string.__res_0x7f1108a5);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    Object[] objArr = new Object[1];
                    String nickname = C800460VLl.LIZJ().getNickname();
                    if (nickname == null) {
                        nickname = "";
                    }
                    objArr[0] = nickname;
                    String str = String.format(string, Arrays.copyOf(objArr, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    DuxToastV2.makeShowSystemToast$default(duxToastV2, currentActivity, str, null, null, 0, false, null, false, 252, null);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        String string;
        Bundle extras;
        super.onNewIntent(intent);
        Bundle bundle = null;
        if (intent != null && (extras = intent.getExtras()) != null) {
            string = extras.getString("enter_from");
        } else {
            string = null;
        }
        if (Intrinsics.areEqual(string, "h5")) {
            MediatorLiveData<Bundle> mediatorLiveData = ((C0V5P) ViewModelProviders.of(this).get(C0V5P.class)).a;
            Bundle extras2 = intent.getExtras();
            if (extras2 != null) {
                extras2.putBoolean("clear_back_stack", true);
                extras2.putInt("next_page_need_to_jump", Step.PHONE_SMS_LOGIN.getValue());
                bundle = extras2;
            }
            mediatorLiveData.postValue(bundle);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void E4(Bundle bundle) {
        String string;
        boolean zBooleanValue = 0;
        if (!bundle.getBoolean("is_callback_from_login_success", false)) {
            return;
        }
        C795670V3a c795670V3a = Step.Companion;
        int i = bundle.getInt("current_show_page", Step.NONE.getValue());
        c795670V3a.getClass();
        Step stepLIZ = C795670V3a.LIZ(i);
        Boolean value = ((C798280VDb) ViewModelProviders.of(this).get(C798280VDb.class)).a.getValue();
        if (value != null) {
            zBooleanValue = value.booleanValue();
        }
        switch (C0V3X.LIZ[stepLIZ.ordinal()]) {
            case 1:
            case 2:
                string = "quick_login";
                break;
            case 3:
            case 4:
            case 5:
                string = "sms_login";
                break;
            case 6:
                string = "password_login";
                break;
            case 7:
                string = "third_login";
                break;
            case 8:
                string = "upsms_login";
                break;
            case 9:
                string = "trusted_env_login";
                break;
            case 10:
                string = "find_password_login";
                break;
            case 11:
                string = "douyin_chain_onekey_login";
                break;
            case 12:
                string = "douyin_open_login";
                break;
            default:
                string = stepLIZ.toString();
                break;
        }
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        int i2 = !zBooleanValue;
        c793650Uy0.LIZ(i2, "status");
        c793650Uy0.LJFF("enter_from", string);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("has_manually_agreed_login_policy", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.login.BaseDYLoginActivity", "com.ss.android.ugc.aweme.account.business.login.BaseDYLoginActivity", "mobIsManuallyAgreedLoginPolicy", "(Landroid/os/Bundle;)V", "0");
        C0VHP.LJIILIIL(i2, string);
    }

    @Override // X.C0VI1
    public final void LLLLZIL(int i) {
        if (i == 5) {
            C793650Uy0 c793650Uy0 = new C793650Uy0();
            c793650Uy0.LIZLLL("platform", "find_account");
            c793650Uy0.LIZLLL("enter_from", Z3());
            c793650Uy0.LIZLLL("enter_method", a4());
            c793650Uy0.LIZLLL("login_panel_type", "fullscreen");
            c793650Uy0.LIZLLL("login_method", "douyin_one_click");
            c793650Uy0.LIZLLL("params_for_special", "uc_login");
            c793650Uy0.LIZLLL("is_intermediate_process", "0");
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            c793650Uy0.LIZLLL("sub_channel", appContextManager.getSubChannel());
            Map<String, String> map = c793650Uy0.LIZ;
            Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
            AccountMobHelper.LJIILIIL(map);
            C793650Uy0 c793650Uy02 = new C793650Uy0();
            c793650Uy02.LIZLLL("platform", "find_account");
            c793650Uy02.LIZLLL("enter_from", Z3());
            c793650Uy02.LIZLLL("enter_method", a4());
            c793650Uy02.LIZLLL("login_panel_type", "fullscreen");
            c793650Uy02.LIZLLL("login_method", "douyin_one_click");
            c793650Uy02.LIZLLL("params_for_special", "uc_login");
            c793650Uy02.LIZLLL("sub_channel", appContextManager.getSubChannel());
            C0V2E.LIZJ(0, new HashMap(c793650Uy02.LIZ));
        }
        finish();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity
    public final void k4(final Bundle bundle) {
        final boolean z;
        String strLJFF;
        if (bundle != null) {
            AccountLog.LIZJ("DYLoginActivity", "activity on handle success");
            if (bundle.containsKey("is_switching_account") && bundle.getBoolean("is_switching_account", false)) {
                z = true;
                String nickname = "";
                String string = bundle.getString("multi_current_uid", "");
                C801500VPl c801500VPlLJFF = MultiAccountsDataManager.LJFF(C800460VLl.LIZLLL());
                String nickname2 = C800460VLl.LIZJ().getNickname();
                if (nickname2 != null && nickname2.length() != 0) {
                    nickname = C800460VLl.LIZJ().getNickname();
                } else if (c801500VPlLJFF != null && (strLJFF = c801500VPlLJFF.LJFF()) != null) {
                    nickname = strLJFF;
                }
                if (Intrinsics.areEqual(string, C800460VLl.LIZLLL())) {
                    bundle.putString("switch_account_toast", getString(R.string.__res_0x7f1101a5, nickname));
                } else {
                    bundle.putString("switch_account_toast", getString(R.string.__res_0x7f1102a3));
                }
                C800460VLl.LJIIJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handleSuccess() switchAccount, isSameUid: ");
                sb.append(Intrinsics.areEqual(string, C800460VLl.LIZLLL()));
                AccountLog.LIZJ("DYLoginActivity", StringBuilderCache.release(sb));
            } else {
                z = false;
            }
            Lazy lazy = AccountLoginSuccessThreadExperiment.LIZ;
            if (((Number) AccountLoginSuccessThreadExperiment.LIZ.getValue()).intValue() > 0) {
                C800370VLc.LIZIZ(new ALambdaS82S0210000_19(this, bundle, z, 0), bundle, new ALambdaS850S0100000_19(this, 128));
                return;
            }
            Task<Bundle> taskLIZ = C800370VLc.LIZ(bundle);
            AContinuationS305S0200000_19 aContinuationS305S0200000_19 = new AContinuationS305S0200000_19(bundle, this, 0);
            Executor executor = Task.UI_THREAD_EXECUTOR;
            taskLIZ.continueWith(aContinuationS305S0200000_19, executor).continueWith((bolts.Continuation<TContinuationResult, TContinuationResult>) new bolts.Continuation(this) { // from class: X.0VGq
                public final /* synthetic */ BaseDYLoginActivity b;

                {
                    this.b = this;
                }

                @Override // bolts.Continuation
                public final Object then(Task task) throws JSONException {
                    if (!task.isFaulted()) {
                        if (z) {
                            C800460VLl.LJIIIZ(C800460VLl.LIZJ(), true);
                        } else {
                            this.b.getClass();
                            BaseDYLoginActivity.F4();
                        }
                        Lazy<AccountTimeConsumingMonitor> lazy2 = AccountTimeConsumingMonitor.LJI;
                        C793460Uxh.LIZ().LIZIZ.LIZIZ();
                        if (!bundle.getBoolean("need_restart")) {
                            C793460Uxh.LIZ().LIZIZ.LIZJ(true);
                        }
                        if (!z && !bundle.getBoolean("not_login_success_toast", false)) {
                            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                            BaseDYLoginActivity baseDYLoginActivity = this.b;
                            String string2 = baseDYLoginActivity.getString(R.string.__res_0x7f1108a5);
                            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                            Object[] objArr = new Object[1];
                            String nickname3 = C800460VLl.LIZJ().getNickname();
                            if (nickname3 == null) {
                                nickname3 = "";
                            }
                            objArr[0] = nickname3;
                            String str = String.format(string2, Arrays.copyOf(objArr, 1));
                            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                            DuxToastV2.makeShowSystemToast$default(duxToastV2, baseDYLoginActivity, str, null, null, 0, false, null, false, 252, null);
                        }
                        BaseDYLoginActivity baseDYLoginActivity2 = this.b;
                        baseDYLoginActivity2.k = true;
                        baseDYLoginActivity2.t4(bundle);
                    }
                    C800150VKg.LIZJ();
                    this.b.getClass();
                    BaseDYLoginActivity.H4();
                    this.b.finish();
                    return Unit.INSTANCE;
                }
            }, executor).continueWith(new AContinuationS668S0100000_19(this, 1), executor).continueWith(new bolts.Continuation() { // from class: X.02hT
                @Override // bolts.Continuation
                public final Object then(Task task) {
                    if (task.getError() != null) {
                        EnsureManager.ensureNotReachHere(task.getError(), "aweme-account-throwable");
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void J4(android.os.Bundle r12) {
        /*
            Method dump skipped, instructions count: 504
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.business.login.BaseDYLoginActivity.J4(android.os.Bundle):void");
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity
    public final void j4(Bundle bundle) {
        boolean z;
        Bundle bundle2;
        BaseAccountFlowFragment phoneSmsLoginInputPhoneFragmentV2;
        Bundle extras;
        Bundle arguments;
        if (bundle != null && bundle.containsKey("restart_sms_login")) {
            z = true;
        } else {
            z = false;
        }
        String strVV = null;
        if (z) {
            Bundle bundle3 = new Bundle();
            BaseAccountFlowFragment baseAccountFlowFragmentD4 = d4();
            if (baseAccountFlowFragmentD4 != null && (arguments = baseAccountFlowFragmentD4.getArguments()) != null) {
                if (arguments.getBoolean("is_switching_account", false)) {
                    AccountSwitcher.LIZ.getClass();
                    bundle3.putAll(AccountSwitcher.LIZ(false));
                }
                if (arguments.getBoolean("need_show_recommend_user", false)) {
                    bundle3.putBoolean("need_show_recommend_user", true);
                }
            }
            if (((Boolean) AccountRestartSMSLoginSettings.LIZ.getValue()).booleanValue()) {
                Intent intent = getIntent();
                if (intent == null || (extras = intent.getExtras()) == null) {
                    extras = bundle3;
                }
                bundle3.putBoolean("SHOW_HALF_PAGE_WHEN_LOGIN", C305660Brl.LIZ(extras));
                phoneSmsLoginInputPhoneFragmentV2 = LoginFlowFactory.LIZJ.LIZJ(Step.PHONE_SMS_LOGIN, bundle3);
            } else {
                phoneSmsLoginInputPhoneFragmentV2 = new PhoneSmsLoginInputPhoneFragmentV2();
            }
            bundle3.putBoolean("clear_back_stack", true);
            ((C0VB8) ViewModelProviders.of(this).get(C0VB8.class)).a.setValue(null);
            q4(phoneSmsLoginInputPhoneFragmentV2, bundle3);
            return;
        }
        if (bundle != null && bundle.containsKey("next_page_need_to_jump")) {
            C795670V3a c795670V3a = Step.Companion;
            int i = bundle.getInt("next_page_need_to_jump", Step.ONE_KEY_LOGIN.getValue());
            c795670V3a.getClass();
            Step stepLIZ = C795670V3a.LIZ(i);
            int i2 = bundle.getInt("current_show_page", -1);
            boolean z2 = bundle.getBoolean("need_add_fragment", false);
            Object objClone = bundle.clone();
            if (!(objClone instanceof Bundle) || (bundle2 = (Bundle) objClone) == null) {
                bundle2 = new Bundle();
            }
            bundle2.putInt("last_page_jump_here", i2);
            bundle2.putInt("current_show_page", stepLIZ.getValue());
            bundle2.remove("next_page_need_to_jump");
            String tag = String.valueOf(stepLIZ.getValue());
            Intrinsics.checkNotNullParameter(tag, "tag");
            if (bundle2.containsKey("check_back") && bundle2.getBoolean("check_back")) {
                bundle2.remove("check_back");
                int backStackEntryCount = getSupportFragmentManager().getBackStackEntryCount();
                if (backStackEntryCount >= 2) {
                    FragmentManager.BackStackEntry backStackEntryAt = getSupportFragmentManager().getBackStackEntryAt(backStackEntryCount - 2);
                    Intrinsics.checkNotNullExpressionValue(backStackEntryAt, "getBackStackEntryAt(...)");
                    if (Intrinsics.areEqual(backStackEntryAt.getName(), tag)) {
                        o4(false, false);
                        return;
                    }
                }
            }
            if (((Number) AccountLoginStackUseSingTopSetting.LIZ.getValue()).intValue() != 1) {
                int backStackEntryCount2 = getSupportFragmentManager().getBackStackEntryCount();
                for (int i3 = 0; i3 < backStackEntryCount2; i3++) {
                    if (StringsKt__StringsJVMKt.equals$default(getSupportFragmentManager().getBackStackEntryAt(i3).getName(), String.valueOf(stepLIZ.getValue()), false, 2, null)) {
                        getSupportFragmentManager().popBackStack(String.valueOf(stepLIZ.getValue()), 0);
                        return;
                    }
                }
            }
            BaseAccountFlowFragment baseAccountFlowFragmentLIZJ = LoginFlowFactory.LIZJ.LIZJ(stepLIZ, bundle2);
            BaseAccountFlowFragment baseAccountFlowFragmentD42 = d4();
            if (baseAccountFlowFragmentD42 != null) {
                strVV = baseAccountFlowFragmentD42.VV();
            }
            if (TextUtils.equals(strVV, baseAccountFlowFragmentLIZJ.VV())) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Handling transition, currPage: ");
            Step.Companion.getClass();
            sb.append(C795670V3a.LIZ(i2));
            sb.append(", nextPage: ");
            sb.append(stepLIZ);
            AccountLog.LIZJ("DYLoginActivity", StringBuilderCache.release(sb));
            if (stepLIZ != Step.THIRD_PARTY_LOGIN && stepLIZ != Step.ONE_KEY_FORCE_BIND && stepLIZ != Step.PHONE_FORCE_BIND && !z2) {
                q4(baseAccountFlowFragmentLIZJ, bundle2);
            } else {
                W3(baseAccountFlowFragmentLIZJ, bundle2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v65, types: [T, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment] */
    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws JSONException {
        Bundle extras;
        Bundle bundle2;
        LoginPriorityInfo loginPriorityInfo;
        String firstShowPanel;
        BaseAccountFlowFragment baseAccountFlowFragmentLIZIZ;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        o = true;
        C0VIP.LIZ("login");
        C796700V6z.LIZ = false;
        C796700V6z.LIZIZ = false;
        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("force_system_ui_color")) {
            Intent intent2 = getIntent();
            int intExtra = -1;
            if (intent2 != null) {
                intExtra = intent2.getIntExtra("force_system_ui_color", -1);
            }
            l4(intExtra);
        } else {
            l4(0);
        }
        ((C798280VDb) ViewModelProviders.of(this).get(C798280VDb.class)).a.setValue(Boolean.FALSE);
        if (d4() == null) {
            Intent intent3 = getIntent();
            if (intent3 == null || (bundle2 = intent3.getExtras()) == null) {
                bundle2 = new Bundle();
            }
            bundle2.putString("current_login_uid", AccountProxyService.userService().getCurUserId());
            LoginShowThemeHelperV2.LIZLLL(bundle2);
            bundle2.putBoolean("SHOW_HALF_PAGE_WHEN_LOGIN", C305660Brl.LIZ(bundle2));
            bundle2.putBoolean("oversea_login_style", C799130VGi.LIZIZ());
            LoginMethodController loginMethodControllerB4 = B4();
            loginMethodControllerB4.getClass();
            Intent intent4 = loginMethodControllerB4.LIZ.getIntent();
            BaseDYLoginActivity baseDYLoginActivity = loginMethodControllerB4.LIZ;
            if (!bundle2.getBoolean("is_cold_start_guide") && C0VH0.LIZ) {
                baseDYLoginActivity.getClass();
                if (C0VH0.LIZIZ) {
                    baseAccountFlowFragmentLIZIZ = LoginFlowFactory.LIZJ.LIZIZ(bundle2, "PHONE_ONE_KEY");
                } else if (C0VH0.LIZJ) {
                    baseAccountFlowFragmentLIZIZ = LoginFlowFactory.LIZJ.LIZJ(Step.CHAIN_ONE_KEY_LOGIN, bundle2);
                } else if (C0VH0.LIZLLL) {
                    CallScope callScope = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope.getHasMatched()) {
                        callScope.getCallResult().value = LoginFlowFactory.LIZJ.LIZIZ(bundle2, "PHONE_SMS");
                    }
                    baseAccountFlowFragmentLIZIZ = (BaseAccountFlowFragment) callScope.getCallResult().value;
                } else if (C0VH0.LJ) {
                    baseAccountFlowFragmentLIZIZ = LoginFlowFactory.LIZJ.LIZIZ(bundle2, "QR_SMS_DIALOG");
                } else {
                    baseAccountFlowFragmentLIZIZ = LoginFlowFactory.LIZJ.LIZIZ(bundle2, "PHONE_SMS");
                }
                baseDYLoginActivity.q4(baseAccountFlowFragmentLIZIZ, bundle2);
            } else {
                BaseDYLoginActivity baseDYLoginActivity2 = loginMethodControllerB4.LIZ;
                if (intent4 != null && intent4.hasExtra("FORCE_LOGIN_METHOD")) {
                    String string = bundle2.getString("FORCE_LOGIN_METHOD");
                    if (bundle2.getBoolean("is_cold_start_guide") && CollectionsKt___CollectionsKt.contains(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"PHONE_SMS", "PHONE_NUMBER_PASS"}), string)) {
                        bundle2.putBoolean("auto_fill_phone_number", true);
                    }
                    baseDYLoginActivity2.q4(LoginFlowFactory.LIZJ.LIZIZ(bundle2, string), bundle2);
                } else {
                    BaseDYLoginActivity baseDYLoginActivity3 = loginMethodControllerB4.LIZ;
                    if (bundle2.getBoolean("use_one_key_login_half_screen_force", false)) {
                        baseDYLoginActivity3.q4(new C0VBY(), bundle2);
                    } else {
                        if (AccountMultiTrustUserWhenLoginNewUiExperiment.LIZ() || (loginPriorityInfo = LoginMethodController.LJIIIZ.get(loginMethodControllerB4.LJIIIIZZ.getValue())) == null || (firstShowPanel = loginPriorityInfo.getFirstShowPanel()) == null) {
                            firstShowPanel = C798460VDt.LIZIZ;
                            if (firstShowPanel != null) {
                            }
                        }
                        if (!AccountLoginAnimationOptExp.LIZ()) {
                            C0X1W.LIZJ(loginMethodControllerB4.LIZ.w4());
                        }
                        Map<Step, PriorityBaseLoginMethod> map = loginMethodControllerB4.LJII;
                        LoginPriorityInfo loginPriorityInfo2 = C798460VDt.LIZ;
                        PriorityBaseLoginMethod priorityBaseLoginMethod = (PriorityBaseLoginMethod) ((LinkedHashMap) map).get(C798460VDt.LIZ(firstShowPanel));
                        if (priorityBaseLoginMethod != null) {
                            priorityBaseLoginMethod.LJ(null, true, DowngradeType.FAIL_DOWNGRADE, bundle2);
                        }
                    }
                }
            }
        }
        Intent intent5 = getIntent();
        if (intent5 != null && !intent5.hasExtra("current_scene") && (extras = getIntent().getExtras()) != null) {
            extras.putInt("current_scene", Scene.LOGIN.getValue());
        }
        ((CopyOnWriteArrayList) GlobalListener.LIZ).add(this);
        EventCenter.registerJsEventSubscriber("douyin_mobile_bind_conflict_complete", (C795290V1o) this.n.getValue());
        C800170VKi c800170VKi = C800150VKg.LIZ;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("has_device_id", C800150VKg.LIZ() ? 1 : 0);
        C800150VKg.LIZIZ("login_device_id_status", jSONObject);
    }

    public static BaseLoginMethod v4(LoginMethodName loginMethodName, PhoneNumberUtil.PhoneNumber phoneNumber) {
        if (phoneNumber != null && PhoneNumberUtil.LJ(phoneNumber)) {
            String strLIZLLL = C800460VLl.LIZLLL();
            Intrinsics.checkNotNullExpressionValue(strLIZLLL, "getCurUserId(...)");
            C799420VHl c799420VHl = CommonUserInfo.Companion;
            User userLIZJ = C800460VLl.LIZJ();
            Intrinsics.checkNotNullExpressionValue(userLIZJ, "getCurUser(...)");
            c799420VHl.getClass();
            return new PhoneLoginMethod(strLIZLLL, loginMethodName, phoneNumber, C799420VHl.LIZ(userLIZJ));
        }
        String strLIZLLL2 = C800460VLl.LIZLLL();
        Intrinsics.checkNotNullExpressionValue(strLIZLLL2, "getCurUserId(...)");
        C799420VHl c799420VHl2 = CommonUserInfo.Companion;
        User userLIZJ2 = C800460VLl.LIZJ();
        Intrinsics.checkNotNullExpressionValue(userLIZJ2, "getCurUser(...)");
        c799420VHl2.getClass();
        return new BaseLoginMethod(strLIZLLL2, loginMethodName, C799420VHl.LIZ(userLIZJ2), new Date(System.currentTimeMillis() + 2592000000L));
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        BaseAccountFlowFragment baseAccountFlowFragmentD4;
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(getClass().getSimpleName());
        }
        super.onActivityResult(i, i2, intent);
        if (intent != null && i == 1000 && (baseAccountFlowFragmentD4 = d4()) != null) {
            String stringExtra = intent.getStringExtra("login_continue_phone_number");
            String str = "";
            if (stringExtra == null) {
                stringExtra = "";
            }
            String stringExtra2 = intent.getStringExtra("login_continue_sms_code_key");
            if (stringExtra2 != null) {
                str = stringExtra2;
            }
            NetworkHelper.LJJIJLIJ(baseAccountFlowFragmentD4, stringExtra, str, null).doOnSuccess(new AConsumerS106S0100000_19((Function1) AFLambdaS377S0000000_19.get$arr$(139), 42)).doOnComplete(new Action() { // from class: X.0V3n
                @Override // io.reactivex.functions.Action
                public final void run() {
                    C796200V5b.LIZ().LIZIZ(2);
                }
            }).LJIIL();
        }
        SceneContextTracker.pop(zPush);
    }
}
