package com.bytedance.ies.ugc.aweme.ttsetting;

import android.content.Context;
import android.text.TextUtils;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.ies.ugc.aweme.ttsetting.TTSettingDataManager;
import com.bytedance.keva.Keva;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.SsResponse;
import com.google.gson.JsonElement;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.services.IRetrofit;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes.dex */
public final class FetchTTSettingTask implements LegoTask {
    public final long a;
    public final String b;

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
        return WorkType.BACKGROUND;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Task.delay(this.a).continueWith(new Continuation() { // from class: com.bytedance.ies.ugc.aweme.ttsetting.FetchTTSettingTask.run.1
            @Override // bolts.Continuation
            public final Object then(Task<Void> task) {
                TTSettingDataManager tTSettingDataManager = TTSettingDataManager.INSTANCE;
                String host = FetchTTSettingTask.this.b;
                BDNetworkTagContextProviderAdapter bDNetworkTagContextProviderAdapter = new BDNetworkTagContextProviderAdapter() { // from class: com.bytedance.ies.ugc.aweme.ttsetting.FetchTTSettingTask.run.1.1
                    @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                    public final int triggerType() {
                        return 0;
                    }
                };
                tTSettingDataManager.getClass();
                Intrinsics.checkNotNullParameter(host, "host");
                IRetrofit iRetrofitCreateNewRetrofit = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(host);
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = "";
                TTSettingDataApi$SettingApi tTSettingDataApi$SettingApi = (TTSettingDataApi$SettingApi) iRetrofitCreateNewRetrofit.create(TTSettingDataApi$SettingApi.class);
                String str = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(bDNetworkTagContextProviderAdapter).second;
                ALog.i("TTSettingDataManager", "start getTTSettingDataFromNet");
                TrackerAttributionWrapper.LIZLLL("settings_v2_get_response", "com.bytedance.ies.ugc.aweme.ttsetting.TTSettingDataManager", "com.bytedance.ies.ugc.aweme.ttsetting.TTSettingDataManager", "getTTSettingDataFromNet$ttsettings_release", "(Ljava/lang/String;Lcom/ss/android/ugc/quota/IBDNetworkTagContextProvider;)V", "0");
                Intrinsics.checkNotNull(str);
                tTSettingDataApi$SettingApi.getResponse(str, !TextUtils.isEmpty(Keva.getRepo("TTSettingData").getString("settingData", "")), 1, 1, TTSettingDataManager.LJ.getLong("key_settings_time_for_v2", 0L)).enqueue(new Callback<JsonElement>() { // from class: X.0jhP
                    @Override // com.bytedance.retrofit2.Callback
                    public final void onResponse(Call<JsonElement> call, final SsResponse<JsonElement> ssResponse) {
                        ExecutorService backgroundExecutor = ThreadPoolHelper.getBackgroundExecutor();
                        final Ref.ObjectRef<String> objectRef2 = objectRef;
                        backgroundExecutor.submit(new Runnable() { // from class: X.0jhR
                            public CallbackRunnable _d_p;

                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Removed duplicated region for block: B:17:0x0072  */
                            @Override // java.lang.Runnable
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void run() {
                                /*
                                    Method dump skipped, instructions count: 314
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1295180jhR.run():void");
                            }
                        });
                    }

                    @Override // com.bytedance.retrofit2.Callback
                    public final void onFailure(Call<JsonElement> call, Throwable t2) {
                        Intrinsics.checkNotNullParameter(call, "call");
                        Intrinsics.checkNotNullParameter(t2, "t");
                        TTSettingDataManager tTSettingDataManager2 = TTSettingDataManager.INSTANCE;
                        String strValueOf = String.valueOf(t2.getMessage());
                        tTSettingDataManager2.getClass();
                        TTSettingDataManager.LIZLLL(strValueOf, false);
                        if (TTSettingDataManager.LIZLLL) {
                            ThreadPoolHelper.getBackgroundExecutor().submit(new Runnable() { // from class: X.0jhQ
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    TTSettingDataManager.INSTANCE.getClass();
                                    TTSettingDataManager.LIZIZ();
                                }
                            });
                        } else {
                            TTSettingDataManager.LIZIZ();
                        }
                    }
                });
                return null;
            }
        }, Task.BACKGROUND_EXECUTOR);
    }

    public FetchTTSettingTask(String host, long j) {
        Intrinsics.checkNotNullParameter(host, "host");
        this.a = j;
        this.b = host;
    }
}
