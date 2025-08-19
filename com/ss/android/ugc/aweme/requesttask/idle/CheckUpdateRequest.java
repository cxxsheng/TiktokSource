package com.ss.android.ugc.aweme.requesttask.idle;

import X.C19769112Gg;
import X.C19770412Gt;
import X.C19771612Hf;
import X.InterfaceC19769212Gh;
import X.InterfaceC19770612Gv;
import X.InterfaceC19771812Hh;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.aweme.lego.LegoRequest;
import com.ss.android.ugc.aweme.lego.RequestType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.requesttask.idle.CheckUpdateRequest;
import com.ss.android.ugc.aweme.update.UpdateLogKt;
import com.ss.android.ugc.aweme.update.UpdateManager;
import com.ss.android.ugc.aweme.update.UpdatePackageCacheManager;
import com.ss.android.ugc.aweme.update.ab.UpdateColdBootCheckDelayTimeExp;
import com.ss.android.ugc.aweme.update.ab.UpdateDownloadingCacheExpiredTimeExp;
import com.ss.android.ugc.aweme.update.ab.UpdateDownloadingCacheOptExp;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.IBDNetworkTagContextProvider;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes35.dex */
public final class CheckUpdateRequest implements LegoRequest {
    @Override // com.ss.android.ugc.aweme.lego.LegoRequest, com.ss.android.ugc.nimbleworker.Worker
    public final /* synthetic */ Worker.Result doWork() {
        return LegoRequest.CC.$default$doWork(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoRequest, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Condition getCondition() {
        return LegoRequest.CC.$default$getCondition(this);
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

    @Override // com.ss.android.ugc.aweme.lego.LegoRequest
    public final RequestType type() {
        return RequestType.SPARSE;
    }

    public static void LIZ(IBDNetworkTagContextProvider iBDNetworkTagContextProvider) {
        Object objCreateFailure;
        UpdatePackageCacheManager.LIZ.getClass();
        if (((Boolean) UpdateDownloadingCacheOptExp.LIZ.getValue()).booleanValue()) {
            try {
                for (String str : (List) UpdatePackageCacheManager.LIZIZ.getValue()) {
                    File file = new File(str);
                    if (file.exists()) {
                        long jCurrentTimeMillis = System.currentTimeMillis() - file.lastModified();
                        Lazy lazy = UpdateDownloadingCacheExpiredTimeExp.LIZ;
                        if (jCurrentTimeMillis > ((Number) lazy.getValue()).intValue()) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                            UpdateLogKt.LIZ("delete downloading cache, path:" + str + " cacheExpiredTimeMills:" + ((Number) lazy.getValue()).intValue());
                        }
                    }
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.upd.upd14", "trdeldow7ca", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
            }
        }
        UpdateManager updateManager = UpdateManager.LIZ;
        updateManager.LJIILIIL(true);
        UpdateManager.LIZ(updateManager, iBDNetworkTagContextProvider, false, 1, true, 2);
    }

    public final void LIZJ(final BDNetworkTagContextProviderAdapter provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        UpdateManager.LIZ.getClass();
        if (UpdateManager.LJII) {
            C19771612Hf.LIZIZ.LIZ(new InterfaceC19771812Hh() { // from class: X.12Gl
                @Override // X.InterfaceC19771812Hh
                public final void LIZ() {
                    CheckUpdateRequest checkUpdateRequest = this.LIZ;
                    IBDNetworkTagContextProvider iBDNetworkTagContextProvider = provider;
                    checkUpdateRequest.getClass();
                    CheckUpdateRequest.LIZ(iBDNetworkTagContextProvider);
                }
            });
            return;
        }
        C19769112Gg c19769112Gg = C19769112Gg.LIZ;
        InterfaceC19770612Gv interfaceC19770612Gv = new InterfaceC19770612Gv() { // from class: X.12Gm
            @Override // X.InterfaceC19770612Gv
            public final boolean LIZ() {
                return false;
            }
        };
        InterfaceC19769212Gh interfaceC19769212Gh = new InterfaceC19769212Gh() { // from class: X.12Gf
            @Override // X.InterfaceC19769212Gh
            public final void LIZ() {
                this.LIZ.getClass();
                UpdateManager.LIZ.getClass();
                String channel = AppContextManager.INSTANCE.getChannel();
                Iterator it = ArrayIteratorKt.iterator(C19768912Ge.LIZIZ);
                while (it.hasNext()) {
                    if (StringsKt__StringsJVMKt.equals((String) it.next(), channel, true)) {
                        return;
                    }
                }
                CheckUpdateRequest checkUpdateRequest = this.LIZ;
                IBDNetworkTagContextProvider iBDNetworkTagContextProvider = provider;
                checkUpdateRequest.getClass();
                CheckUpdateRequest.LIZ(iBDNetworkTagContextProvider);
            }
        };
        if (!SettingsManager.getInstance().getBooleanValue("enable_outer_test", true)) {
            CrashlyticsWrapper.log(4, "OuterTestHelper", "no need to check versions without enable");
            interfaceC19769212Gh.LIZ();
        } else {
            if (!AccountProxyService.userService().isLogin()) {
                CrashlyticsWrapper.log(4, "OuterTestHelper", "no need to check versions without login");
                interfaceC19769212Gh.LIZ();
                return;
            }
            C19769112Gg.LIZJ = interfaceC19769212Gh;
            EventBusWrapper.register(c19769112Gg);
            CrashlyticsWrapper.log(4, "OuterTestHelper", "check versions");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("test_invitation_check", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("event_type", "precheck"), TuplesKt.to("action_type", "before-switch"), TuplesKt.to("params_for_special", "outertest_sdk")), "com.ss.android.ugc.aweme.update.OuterTestHelper", "com.ss.android.ugc.aweme.update.OuterTestHelper", "checkOuterTest", "(Lcom/bytedance/ies/outertest/IOuterTestCheckScene;Lcom/ss/android/ugc/aweme/update/OnOuterTestCallback;)V", "0");
            C19770412Gt.LIZ.LIZIZ(false, -1L, c19769112Gg, false, interfaceC19770612Gv);
        }
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoRequest
    public final void request(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (AppContextManager.INSTANCE.isDouyinOS()) {
            return;
        }
        UpdateManager.LIZ.getClass();
        if (!UpdateManager.LJII) {
            LegoExecutor.INSTANCE.getLegoHandler().postDelayed(new Runnable() { // from class: com.ss.android.ugc.aweme.requesttask.idle.CheckUpdateRequest.request.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ExecutorService executorServiceRequestExecutor = LegoExecutor.INSTANCE.requestExecutor(RequestType.IDLE);
                    final CheckUpdateRequest checkUpdateRequest = CheckUpdateRequest.this;
                    executorServiceRequestExecutor.execute(new Runnable() { // from class: com.ss.android.ugc.aweme.requesttask.idle.CheckUpdateRequest.request.1.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            checkUpdateRequest.LIZJ(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.requesttask.idle.CheckUpdateRequest.request.1.1.1
                                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                                public final int triggerType() {
                                    return 0;
                                }
                            });
                        }
                    });
                }
            }, ((Number) UpdateColdBootCheckDelayTimeExp.LIZ.getValue()).longValue());
        } else {
            LIZJ(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.requesttask.idle.CheckUpdateRequest.request.2
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return 0;
                }
            });
        }
    }
}
