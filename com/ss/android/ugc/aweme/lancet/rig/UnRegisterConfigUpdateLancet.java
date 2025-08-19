package com.ss.android.ugc.aweme.lancet.rig;

import X.CallableC489801oj;
import android.content.Context;
import bolts.Task;
import com.GlobalProxyLancet;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.strategy.C2UnRegisterConfigHelper;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.strategy.C2UnRegisterConfigOpt;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.strategy.C2UnRegisterConfigStoreDelayAB;
import com.ss.android.ugc.aweme.lancet.UnRegisterConfigUpdateJsonOpt;
import com.ss.android.ugc.aweme.lancet.rig.UnRegisterConfigUpdateLancet;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes.dex */
public class UnRegisterConfigUpdateLancet {
    public static JsonObject unregisterJson;

    public synchronized JsonObject getUnregisteredJsonObject() {
        JsonObject jsonObject;
        jsonObject = unregisterJson;
        if (jsonObject == null) {
            jsonObject = (JsonObject) Origin.call();
        }
        C2UnRegisterConfigHelper.LIZIZ = true;
        return jsonObject;
    }

    public static void storeJsonAsync(final JsonObject jsonObject) {
        Task.BACKGROUND_EXECUTOR.execute(new Runnable() { // from class: X.02EN
            @Override // java.lang.Runnable
            public final void run() {
                UnRegisterConfigUpdateLancet.lambda$storeJsonAsync$0(jsonObject);
            }
        });
    }

    public static /* synthetic */ void lambda$storeJsonAsync$0(JsonObject jsonObject) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("unregistered_config", 1).storeString("key_unregistered_config", jsonObject.toString());
        This.putField(jsonObject, "unregisteredJsonObject");
    }

    public synchronized void storeJsonObject(JsonObject jsonObject) {
        if (UnRegisterConfigUpdateJsonOpt.isEnableStoreJson()) {
            unregisterJson = jsonObject;
        }
        if (UnRegisterConfigUpdateJsonOpt.isEnableKevaAsync()) {
            storeJsonAsync(jsonObject);
        } else {
            Origin.callVoid();
        }
        storeC2UnRegisterConfig(jsonObject);
    }

    public static void storeC2UnRegisterConfig(final JsonObject jsonObject) {
        if (((Number) C2UnRegisterConfigStoreDelayAB.LIZ.getValue()).intValue() == 1) {
            Lego.Transaction transaction = Lego.INSTANCE.transaction();
            transaction.add(new LegoTask() { // from class: com.ss.android.ugc.aweme.lancet.rig.UnRegisterConfigUpdateLancet.1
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
                public WorkType type() {
                    return WorkType.BOOT_FINISH;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                public void run(Context context) {
                    JsonObject jsonObject2 = jsonObject;
                    boolean zIsEnableStoreJson = UnRegisterConfigUpdateJsonOpt.isEnableStoreJson();
                    Lazy lazy = C2UnRegisterConfigHelper.LIZ;
                    Intrinsics.checkNotNullParameter(jsonObject2, "jsonObject");
                    if (((Number) C2UnRegisterConfigOpt.LIZ.getValue()).intValue() == 1) {
                        C2UnRegisterConfigHelper.LIZIZ = zIsEnableStoreJson;
                        Task.callInBackground(new CallableC489801oj(jsonObject2));
                    }
                }
            });
            transaction.commit();
            return;
        }
        boolean zIsEnableStoreJson = UnRegisterConfigUpdateJsonOpt.isEnableStoreJson();
        Lazy lazy = C2UnRegisterConfigHelper.LIZ;
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        if (((Number) C2UnRegisterConfigOpt.LIZ.getValue()).intValue() != 1) {
            return;
        }
        C2UnRegisterConfigHelper.LIZIZ = zIsEnableStoreJson;
        Task.callInBackground(new CallableC489801oj(jsonObject));
    }
}
