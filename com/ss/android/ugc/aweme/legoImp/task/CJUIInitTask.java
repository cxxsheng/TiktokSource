package com.ss.android.ugc.aweme.legoImp.task;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import com.bytedance.caijing.sdk.infra.base.api.env.plugin.PluginState;
import com.bytedance.caijing.sdk.infra.base.core.support.CJCallback;
import com.bytedance.caijing.sdk.infra.base.core.support.CJResult;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.api.ICJApiService;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.legoImp.task.allProcessTask.MiraPluginServiceInitTask;
import com.ss.android.ugc.aweme.utils.Logger;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class CJUIInitTask implements LegoTask {
    public static final AtomicBoolean c = new AtomicBoolean(false);
    public final Intent a;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(640));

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
        return WorkType.BACKGROUND;
    }

    public CJUIInitTask(Intent intent) {
        this.a = intent;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        String string;
        Bundle extras;
        if (c.getAndSet(true)) {
            return;
        }
        SystemClock.elapsedRealtime();
        if (this.a != null) {
            ((ICJApiService) this.b.getValue()).LJ(this.a);
            new MiraPluginServiceInitTask("CJUIInitTask").run(context);
            ICJApiService iCJApiService = (ICJApiService) this.b.getValue();
            CJCallback<PluginState> cJCallback = new CJCallback<PluginState>() { // from class: X.11Jw
                @Override // com.bytedance.caijing.sdk.infra.base.core.support.CJCallback
                public final void onResult(CJResult<PluginState> result) {
                    Boolean boolValueOf;
                    Intrinsics.checkNotNullParameter(result, "result");
                    if (result.isSuccess()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("cjplugin ready ");
                        PluginState data = result.getData();
                        if (data != null) {
                            boolValueOf = Boolean.valueOf(data.isReadyBefore());
                        } else {
                            boolValueOf = null;
                        }
                        sb.append(boolValueOf);
                        Logger.i("CJUIInitTask", StringBuilderCache.release(sb));
                        ((ICJApiService) this.LIZ.b.getValue()).initCJSDK("CJUIInitTask");
                        if (C709802j7.LIZIZ()) {
                            ((ICJApiService) this.LIZ.b.getValue()).preLoadOptConfigFromAB();
                        }
                        ((ICJApiService) this.LIZ.b.getValue()).LIZ(this.LIZ.a);
                    }
                }
            };
            Intent intent = this.a;
            if (intent == null || (extras = intent.getExtras()) == null || (string = extras.getString("merchantId")) == null) {
                string = "";
            }
            iCJApiService.LIZJ("launch_task_intent", cJCallback, string);
        }
    }
}
