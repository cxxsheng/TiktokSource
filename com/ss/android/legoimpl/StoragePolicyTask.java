package com.ss.android.legoimpl;

import X.AbstractC1265860iw9;
import X.C1266960ixv;
import X.C2319031FjG;
import X.C385001Uv;
import X.C443860HLx;
import X.HandlerThreadC1252510iac;
import X.InterfaceC1266970ixw;
import Y.ACallableS122S0200000_27;
import android.content.Context;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ConfigurationCallbacks;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.HeaderList;
import com.bytedance.retrofit2.http.MaxLength;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.Streaming;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.storage.StorageIntercepterManager;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class StoragePolicyTask implements LegoTask {

    /* loaded from: classes3.dex */
    public interface DownloadApi {
        @GET
        @Streaming
        Call<TypedInput> get(@Url String str, @HeaderList List<Header> list, @QueryMap Map<String, String> map);
    }

    /* loaded from: classes3.dex */
    public interface StoragePoster {
        @POST
        ListenableFuture<String> doPost(@Url String str, @Body TypedOutput typedOutput, @MaxLength int i, @HeaderList List<Header> list);
    }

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
        if (!C2319031FjG.LJ() && !C385001Uv.LJ("ab_repo_cold_boot").LIZ("storage_policy_task_opt_enable", "com/ss/android/ugc/aweme/experiment/StoragePolicyTaskOptExperiment", "ExpGroup1", false)) {
            return WorkType.BACKGROUND;
        }
        return WorkType.BOOT_FINISH;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0ixs, java.lang.Object] */
    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(final Context context) {
        final ?? r1 = new AbstractC1265860iw9() { // from class: X.0ixs
            @Override // X.AbstractC1265860iw9
            public final void LIZ() {
                Keva.getRepo("crash_marker_repo").storeLong("key_last_time", System.currentTimeMillis());
            }
        };
        C1266960ixv.LIZ = r1;
        if (AbstractC1265860iw9.LIZIZ) {
            HandlerThreadC1252510iac.post(new Runnable() { // from class: X.0iwE
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Iterator<C1265870iwA> it = AbstractC1265860iw9.LIZJ.iterator();
                    while (it.hasNext()) {
                        it.next();
                        r1.LIZ();
                    }
                    r1.getClass();
                }
            });
        } else {
            AbstractC1265860iw9.LIZ.add(r1);
        }
        if (context != null) {
            C443860HLx.LJIIIIZZ(context);
            C443860HLx.LJIIIIZZ(context);
        }
        SettingsManager.getInstance().registerConfigurationCallbacks(new ConfigurationCallbacks() { // from class: X.0ixu
            @Override // com.bytedance.ies.abmock.ConfigurationCallbacks
            public final void onChanged() {
                Context context2 = context;
                if (context2 != null) {
                    Task.call(new ACallableS122S0200000_27(context2, this, 1), ThreadPoolHelper.getBackgroundExecutor());
                }
            }
        });
    }

    public static boolean LIZ(Context context, String str, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (context.getPackageName() != null && str != null) {
            try {
                StorageIntercepterManager.StorageIntercepterConfig storageIntercepterConfig = (StorageIntercepterManager.StorageIntercepterConfig) SettingsManager.getInstance().getValueSafely("storage_holder_key", StorageIntercepterManager.StorageIntercepterConfig.class, InterfaceC1266970ixw.LIZ);
                if (StorageIntercepterManager.needReportOnDelete(str, storageIntercepterConfig)) {
                    StorageIntercepterManager.LJFF(new File(str), "exception_delete_log", str2, new RuntimeException(), StorageIntercepterManager.reportPath(storageIntercepterConfig));
                }
                if (StorageIntercepterManager.needDowngradeOnDelete(str, storageIntercepterConfig)) {
                    StorageIntercepterManager.LJFF(new File(str), "exception_handle", str2, new RuntimeException(), StorageIntercepterManager.reportPath(storageIntercepterConfig));
                    return false;
                }
                return true;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.leg2.sto7", "hdel", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return true;
            }
        }
        return true;
    }
}
