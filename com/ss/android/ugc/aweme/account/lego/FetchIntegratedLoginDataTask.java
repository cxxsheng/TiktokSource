package com.ss.android.ugc.aweme.account.lego;

import X.C00CR;
import X.C0VE2;
import X.C0VE7;
import X.HandlerC789710Ure;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.trusted.TrustedEnvFragmentConfig;
import com.ss.android.ugc.aweme.account.experiment.AccountRefreshShareInfoWhenCloseLoginSettings;
import com.ss.android.ugc.aweme.account.lego.FetchIntegratedLoginDataTask;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.user.trusted.TrustUserResponseModel;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes13.dex */
public final class FetchIntegratedLoginDataTask implements LegoTask {
    public static volatile Deferred<? extends List<TrustedEnvFragmentConfig>> b;
    public static volatile Deferred<? extends List<C0VE7>> c;
    public static volatile Deferred<? extends List<TrustUserResponseModel>> d;
    public static volatile HandlerC789710Ure<C0VE2> e;
    public static Deferred<Boolean> h;
    public static int i;
    public static final FetchIntegratedLoginDataTask a = new FetchIntegratedLoginDataTask();
    public static final AtomicBoolean f = new AtomicBoolean(false);
    public static CountDownLatch g = new CountDownLatch(2);

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
    public final /* synthetic */ Worker.Result doWork() {
        return LegoTask.CC.$default$doWork(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Condition getCondition() {
        return LegoTask.CC.$default$getCondition(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ int getPriority() {
        return LegoTask.CC.$default$getPriority(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ResourceType getResourceType() {
        return LegoTask.CC.$default$getResourceType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ScheduleType getScheduleType() {
        return LegoTask.CC.$default$getScheduleType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ int getState() {
        return LegoTask.CC.$default$getState(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Worker getWorker() {
        LegoComponent.CC.$default$getWorker(this);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ String key() {
        return getClass().getSimpleName();
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ ProcessType process() {
        return ProcessType.MAIN;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ boolean serialExecute() {
        return LegoTask.CC.$default$serialExecute(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final int targetProcess() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        int i2 = C00CR.LIZ;
        if (C00CR.LIZ == 1) {
            return WorkType.MAIN;
        }
        return WorkType.BACKGROUND;
    }

    public static Deferred LIZ() {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initDone, get group trust data task, task is null = ");
        if (d == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        AccountLog.LIZJ("IntegratedFetchTask", StringBuilderCache.release(sb));
        return d;
    }

    public static void LJ() {
        Lazy lazy = AccountRefreshShareInfoWhenCloseLoginSettings.LIZ;
        if (((Number) lazy.getValue()).intValue() <= 0 && i < ((Number) lazy.getValue()).intValue()) {
            c = BuildersKt__Builders_commonKt.async$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new FetchIntegratedLoginDataTask$refreshShareInfoTask$1(null), 2, null);
        }
    }

    public final void LJI(long j) {
        BuildersKt__Builders_commonKt.async$default(GlobalScope.INSTANCE, null, null, new FetchIntegratedLoginDataTask$startTimer$1(j, null), 3, null);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        if (PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy() && !AccountProxyService.userService().isLogin() && !ComplianceServiceProvider.businessService().isGuestMode()) {
            AccountLog.LIZJ("IntegratedFetchTask", "start fetch integrated login data");
            LJFF(CollectionsKt__CollectionsKt.emptyList(), false);
        }
        AccountProxyService.get().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.0VLm
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "FetchIntegratedLoginDataTask";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i2, boolean z, int i3, User user) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onAccountResult: type-");
                sb.append(i2);
                sb.append(", success-");
                sb.append(z);
                AccountLog.LIZJ("IntegratedFetchTask", StringBuilderCache.release(sb));
                if (z) {
                    FetchIntegratedLoginDataTask.a.getClass();
                    FetchIntegratedLoginDataTask.f.set(false);
                    FetchIntegratedLoginDataTask.b = null;
                    FetchIntegratedLoginDataTask.c = null;
                    FetchIntegratedLoginDataTask.h = null;
                    FetchIntegratedLoginDataTask.g = new CountDownLatch(2);
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(kotlin.coroutines.Continuation<? super kotlinx.coroutines.Deferred<? extends java.util.List<X.C0VE7>>> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.account.lego.FetchIntegratedLoginDataTask$getSharedInfo$1
            if (r0 == 0) goto L4f
            r4 = r6
            com.ss.android.ugc.aweme.account.lego.FetchIntegratedLoginDataTask$getSharedInfo$1 r4 = (com.ss.android.ugc.aweme.account.lego.FetchIntegratedLoginDataTask$getSharedInfo$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L4f
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r2 = 1
            if (r0 == 0) goto L3f
            if (r0 != r2) goto L55
            kotlin.ResultKt.throwOnFailure(r3)
        L22:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "initDone, get share data task, task is null = "
            r1.append(r0)
            kotlinx.coroutines.Deferred<? extends java.util.List<X.0VE7>> r0 = com.ss.android.ugc.aweme.account.lego.FetchIntegratedLoginDataTask.c
            if (r0 == 0) goto L30
            r2 = 0
        L30:
            r1.append(r2)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "IntegratedFetchTask"
            com.ss.android.ugc.aweme.account.log.AccountLog.LIZJ(r0, r1)
            kotlinx.coroutines.Deferred<? extends java.util.List<X.0VE7>> r0 = com.ss.android.ugc.aweme.account.lego.FetchIntegratedLoginDataTask.c
            return r0
        L3f:
            kotlin.ResultKt.throwOnFailure(r3)
            kotlinx.coroutines.Deferred<java.lang.Boolean> r0 = com.ss.android.ugc.aweme.account.lego.FetchIntegratedLoginDataTask.h
            if (r0 == 0) goto L22
            r4.label = r2
            java.lang.Object r0 = r0.await(r4)
            if (r0 != r1) goto L22
            return r1
        L4f:
            com.ss.android.ugc.aweme.account.lego.FetchIntegratedLoginDataTask$getSharedInfo$1 r4 = new com.ss.android.ugc.aweme.account.lego.FetchIntegratedLoginDataTask$getSharedInfo$1
            r4.<init>(r5, r6)
            goto L12
        L55:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.lego.FetchIntegratedLoginDataTask.LIZJ(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(kotlin.coroutines.Continuation<? super kotlinx.coroutines.Deferred<? extends java.util.List<com.ss.android.ugc.aweme.account.business.trusted.TrustedEnvFragmentConfig>>> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.account.lego.FetchIntegratedLoginDataTask$getTrustData$1
            if (r0 == 0) goto L4f
            r4 = r6
            com.ss.android.ugc.aweme.account.lego.FetchIntegratedLoginDataTask$getTrustData$1 r4 = (com.ss.android.ugc.aweme.account.lego.FetchIntegratedLoginDataTask$getTrustData$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L4f
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r2 = 1
            if (r0 == 0) goto L3f
            if (r0 != r2) goto L55
            kotlin.ResultKt.throwOnFailure(r3)
        L22:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "initDone, get trust data task, task is null = "
            r1.append(r0)
            kotlinx.coroutines.Deferred<? extends java.util.List<com.ss.android.ugc.aweme.account.business.trusted.TrustedEnvFragmentConfig>> r0 = com.ss.android.ugc.aweme.account.lego.FetchIntegratedLoginDataTask.b
            if (r0 == 0) goto L30
            r2 = 0
        L30:
            r1.append(r2)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "IntegratedFetchTask"
            com.ss.android.ugc.aweme.account.log.AccountLog.LIZJ(r0, r1)
            kotlinx.coroutines.Deferred<? extends java.util.List<com.ss.android.ugc.aweme.account.business.trusted.TrustedEnvFragmentConfig>> r0 = com.ss.android.ugc.aweme.account.lego.FetchIntegratedLoginDataTask.b
            return r0
        L3f:
            kotlin.ResultKt.throwOnFailure(r3)
            kotlinx.coroutines.Deferred<java.lang.Boolean> r0 = com.ss.android.ugc.aweme.account.lego.FetchIntegratedLoginDataTask.h
            if (r0 == 0) goto L22
            r4.label = r2
            java.lang.Object r0 = r0.await(r4)
            if (r0 != r1) goto L22
            return r1
        L4f:
            com.ss.android.ugc.aweme.account.lego.FetchIntegratedLoginDataTask$getTrustData$1 r4 = new com.ss.android.ugc.aweme.account.lego.FetchIntegratedLoginDataTask$getTrustData$1
            r4.<init>(r5, r6)
            goto L12
        L55:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.lego.FetchIntegratedLoginDataTask.LIZLLL(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static boolean LJFF(List trustUserFilterList, boolean z) {
        Intrinsics.checkNotNullParameter(trustUserFilterList, "trustUserFilterList");
        if (f.compareAndSet(false, true)) {
            GlobalScope globalScope = GlobalScope.INSTANCE;
            b = BuildersKt__Builders_commonKt.async$default(globalScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new FetchIntegratedLoginDataTask$startFetch$1(z, trustUserFilterList, null), 2, null);
            c = BuildersKt__Builders_commonKt.async$default(globalScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new FetchIntegratedLoginDataTask$startFetch$2(z, null), 2, null);
            g.countDown();
            h = BuildersKt__Builders_commonKt.async$default(globalScope, null, null, new FetchIntegratedLoginDataTask$startFetch$3(null), 3, null);
            return true;
        }
        AccountLog.LIZJ("IntegratedFetchTask", "fetch task already started, return");
        return false;
    }
}
