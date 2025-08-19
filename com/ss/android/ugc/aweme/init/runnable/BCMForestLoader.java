package com.ss.android.ugc.aweme.init.runnable;

import X.C1532150pre;
import X.InterfaceC1532090prY;
import X.InterfaceC2302981EyT;
import android.content.Context;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.livesdk.gecko.LiveResourcesDistribution;
import com.bytedance.forest.Forest;
import com.bytedance.forest.model.RequestOperation;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.model.Response;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.model.UpdatePackage;
import com.ss.android.ugc.aweme.init.runnable.BCMForestLoader;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.io.InputStream;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.ALambdaS556S0200000_31;
import kotlin.jvm.internal.ALambdaS82S0100100_31;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class BCMForestLoader implements InterfaceC2302981EyT {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final Lazy LIZLLL;
    public volatile boolean LJ;
    public long LJFF;

    @Override // X.InterfaceC2302981EyT
    public void LIZ() {
    }

    @Override // X.InterfaceC2302981EyT
    public JSONObject getDefault() {
        return null;
    }

    public RequestOperation LIZJ() {
        RequestParams requestParams = new RequestParams(null, 1, null);
        requestParams.setChannel(this.LIZ);
        requestParams.setBundle(this.LIZIZ);
        requestParams.setDisableCdn(true);
        requestParams.setOnlyLocal(true);
        requestParams.setWaitGeckoUpdate(true);
        requestParams.setDisableBuiltin(true);
        requestParams.setEnableCDNCache(Boolean.FALSE);
        return ((Forest) this.LIZLLL.getValue()).createSyncRequest("", requestParams);
    }

    @Override // X.InterfaceC2302981EyT
    public final void LIZIZ(final InterfaceC1532090prY onResourceObtainCallback) {
        Intrinsics.checkNotNullParameter(onResourceObtainCallback, "onResourceObtainCallback");
        Lego.Transaction transaction = Lego.INSTANCE.transaction();
        transaction.add(new LegoTask() { // from class: com.ss.android.ugc.aweme.init.runnable.BCMForestLoader$fetchResourceAsync$1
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
            public final /* synthetic */ int targetProcess() {
                return LegoComponent.CC.$default$targetProcess(this);
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoComponent
            public final /* synthetic */ TriggerType triggerType() {
                return TriggerType.TASK_BOOT_FINISH;
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask
            public final WorkType type() {
                return WorkType.BOOT_FINISH;
            }

            @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
            public final void run(Context context) {
                Response responseExecute;
                long version;
                RequestOperation requestOperationLIZJ = this.LIZJ();
                InputStream inputStreamProvideInputStream = null;
                if (requestOperationLIZJ != null) {
                    responseExecute = requestOperationLIZJ.execute();
                } else {
                    responseExecute = null;
                }
                ALogger aLogger = ALogger.INSTANCE;
                aLogger.bcm("BcmConfig", false, new ALambdaS556S0200000_31(this, responseExecute, 64));
                BCMForestLoader bCMForestLoader = this;
                if (responseExecute != null) {
                    version = responseExecute.getVersion();
                } else {
                    version = -1;
                }
                bCMForestLoader.LJFF = version;
                InterfaceC1532090prY interfaceC1532090prY = onResourceObtainCallback;
                if (responseExecute != null) {
                    inputStreamProvideInputStream = responseExecute.provideInputStream();
                }
                interfaceC1532090prY.LIZ(inputStreamProvideInputStream);
                final BCMForestLoader bCMForestLoader2 = this;
                if (bCMForestLoader2.LIZJ) {
                    final InterfaceC1532090prY interfaceC1532090prY2 = onResourceObtainCallback;
                    if (!bCMForestLoader2.LJ) {
                        bCMForestLoader2.LJ = true;
                    }
                    aLogger.bcm("BcmConfig", false, AFLambdaS329S0000000_31.get$arr$(324));
                    GeckoGlobalManager.registerGeckoUpdateListener(new GeckoUpdateListener() { // from class: com.ss.android.ugc.aweme.init.runnable.BCMForestLoader$registerGeckoUpdateCallback$2
                        public final String LIZ;

                        {
                            String strLIZIZ = C1532150pre.LJ.LIZIZ();
                            this.LIZ = strLIZIZ == null ? "" : strLIZIZ;
                        }

                        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                        public final void onUpdateSuccess(UpdatePackage updatePackage, long j) {
                            String channel;
                            super.onUpdateSuccess(updatePackage, j);
                            String str = bCMForestLoader2.LIZ;
                            if (updatePackage != null) {
                                channel = updatePackage.getChannel();
                            } else {
                                channel = null;
                            }
                            if (Intrinsics.areEqual(str, channel) && Intrinsics.areEqual(this.LIZ, updatePackage.getAccessKey())) {
                                BCMForestLoader bCMForestLoader3 = bCMForestLoader2;
                                if (j != bCMForestLoader3.LJFF) {
                                    ALogger.INSTANCE.bcm("BcmConfig", false, new ALambdaS82S0100100_31(bCMForestLoader3, j, 2));
                                    ExecutorService defaultExecutor = ThreadPoolHelper.getDefaultExecutor();
                                    final InterfaceC1532090prY interfaceC1532090prY3 = interfaceC1532090prY2;
                                    final BCMForestLoader bCMForestLoader4 = bCMForestLoader2;
                                    defaultExecutor.execute(new Runnable() { // from class: X.0prX
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            InterfaceC1532090prY interfaceC1532090prY4 = interfaceC1532090prY3;
                                            LiveResourcesDistribution liveResourcesDistribution = LiveResourcesDistribution.INSTANCE;
                                            BCMForestLoader bCMForestLoader5 = bCMForestLoader4;
                                            interfaceC1532090prY4.LIZ(liveResourcesDistribution.getInputStream(bCMForestLoader5.LIZIZ, bCMForestLoader5.LIZ));
                                        }
                                    });
                                }
                            }
                        }
                    });
                }
            }
        });
        transaction.commit();
    }

    public BCMForestLoader(String channel, boolean z) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.LIZ = channel;
        this.LIZIZ = "bcm_check_conf.json";
        this.LIZJ = z;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 381));
        this.LJFF = -1L;
    }
}
