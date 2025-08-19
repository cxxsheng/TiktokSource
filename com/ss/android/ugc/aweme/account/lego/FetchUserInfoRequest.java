package com.ss.android.ugc.aweme.account.lego;

import X.C1008460cEz;
import X.C809130Vhs;
import X.C809140Vht;
import X.C809190Vhy;
import X.RunnableC809170Vhw;
import Y.ACallableS406S0100000_19;
import Y.AContinuationS305S0200000_19;
import android.content.Context;
import android.util.Pair;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.client.Header;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.common.LoginMethodManager;
import com.ss.android.ugc.aweme.account.lego.FetchUserInfoRequest;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.utils.AccountDataMonitor;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.hotsoon.core.api.IAwemeHotsoonService;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.aweme.lego.LegoRequest;
import com.ss.android.ugc.aweme.lego.RequestType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FetchUserInfoRequest implements LegoRequest {
    public static final AtomicBoolean b = new AtomicBoolean();
    public C809140Vht a;

    @Override // com.ss.android.ugc.aweme.lego.LegoRequest, com.ss.android.ugc.nimbleworker.Worker
    public final /* synthetic */ Worker.Result doWork() {
        return LegoRequest.CC.$default$doWork(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoRequest, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ int getPriority() {
        return LegoRequest.CC.$default$getPriority(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoRequest, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ResourceType getResourceType() {
        return ResourceType.REMOTE_IO;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoRequest, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ScheduleType getScheduleType() {
        return LegoRequest.CC.$default$getScheduleType(this);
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

    @Override // com.ss.android.ugc.aweme.lego.LegoRequest, com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ void run(Context context) {
        LegoRequest.CC.$default$run(this, context);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ int targetProcess() {
        return LegoComponent.CC.$default$targetProcess(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoRequest, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final Condition getCondition() {
        return C809190Vhy.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoRequest
    public final RequestType type() {
        return RequestType.NORMAL;
    }

    public static void LIZ() {
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            AccountLog.LIZJ("FetchUserInfoRequest", "teenMode is on, don't queryProfileUser");
        } else {
            AccountDataMonitor.LIZIZ(1);
            if (AccountProxyService.userService().isLogin()) {
                AccountProxyService.userService().queryUserWhenLaunch();
            }
        }
        if (AccountProxyService.userService().isLogin()) {
            AccountProxyService.userService().refreshPassportUser(AFLambdaS377S0000000_19.get$arr$(252));
            BDNetworkTagContextProviderAdapter bDNetworkTagContextProviderAdapter = new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.account.lego.FetchUserInfoRequest$doRequest$1
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return 0;
                }
            };
            String str = C809130Vhs.LIZ;
            Pair<String, String> pairBuildBDNetworkTag = BDNetworkTagManager.getInstance().buildBDNetworkTag(bDNetworkTagContextProviderAdapter);
            ArrayList arrayList = new ArrayList();
            arrayList.add(new Header((String) pairBuildBDNetworkTag.first, (String) pairBuildBDNetworkTag.second));
            C1008460cEz.LIZIZ().LIZ(null, new ACallableS406S0100000_19(arrayList, 16), 0);
            return;
        }
        LoginMethodManager.LIZ.getClass();
        LoginMethodManager.LJFF(Task.UI_THREAD_EXECUTOR).continueWith(new Continuation() { // from class: X.0VHq
            @Override // bolts.Continuation
            public final Object then(Task task) {
                if (C0VO9.LJ(task) && (!LoginMethodManager.LIZJ.isEmpty())) {
                    LoginMethodManager.LIZ.getClass();
                    LoginMethodManager.LIZJ();
                }
                return Unit.INSTANCE;
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [T, kotlin.Unit] */
    public final void LIZJ(Context context) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (((IAwemeHotsoonService) ServiceManager.get().getService(IAwemeHotsoonService.class)).LJIIIZ()) {
                LIZ();
            } else {
                ((IAwemeHotsoonService) ServiceManager.get().getService(IAwemeHotsoonService.class)).LJIILIIL(new RunnableC809170Vhw(this, context));
            }
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoRequest
    public final void request(final Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!b.compareAndSet(false, true)) {
            return;
        }
        AccountLog.LIZJ("FetchUserInfoRequest", "Lego fetch user request start");
        try {
            if (SettingsManager.getInstance().getBooleanValue("enable_delay_fetch_user_req", false)) {
                LegoExecutor.INSTANCE.getLegoHandler().postDelayed(new Runnable() { // from class: X.0Vhu
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ExecutorService executorServiceRequestExecutor = LegoExecutor.INSTANCE.requestExecutor(RequestType.IDLE);
                        final FetchUserInfoRequest fetchUserInfoRequest = this.a;
                        final Context context2 = context;
                        executorServiceRequestExecutor.execute(new Runnable(context2) { // from class: X.0Vhv
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                this.a.getClass();
                                FetchUserInfoRequest.LIZ();
                            }
                        });
                    }
                }, 20000L);
                return;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.ex.del17", "isena", "java/lang/Exception", ProfileManager.VERSION);
        }
        long longValue = PageSessionHandleDelay.DEFAULT;
        try {
            longValue = SettingsManager.getInstance().getLongValue("delay_fetch_user_time", PageSessionHandleDelay.DEFAULT);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ac.ex.del18", "del1ti", "java/lang/Exception", ProfileManager.VERSION);
        }
        Task.delay(longValue).continueWith(new AContinuationS305S0200000_19(context, this, 4), Task.BACKGROUND_EXECUTOR);
    }
}
