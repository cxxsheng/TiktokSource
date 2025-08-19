package com.ss.android.ugc.aweme.legoImp.task;

import X.C1238510iE2;
import X.C1251120iYN;
import X.C1251150iYQ;
import android.content.Context;
import com.ss.android.ugc.aweme.experiment.FeedPreloadRequestLinkOptAB;
import com.ss.android.ugc.aweme.feed.cache.FeedCacheLoader;
import com.ss.android.ugc.aweme.feed.cache.experiment.FeedCachePrePickExp;
import com.ss.android.ugc.aweme.feed.cache.loader.store.ItemInfoSaver;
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
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class FeedCacheOptTask implements LegoTask {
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
    public final ProcessType process() {
        return ProcessType.ALL;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.MAIN;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        C1251120iYN c1251120iYN = C1251150iYQ.LIZLLL;
        if (c1251120iYN != null && c1251120iYN.LIZJ) {
            Lazy lazy = FeedPreloadRequestLinkOptAB.LIZ;
            String str = c1251120iYN.LJII;
            if ((((Number) FeedPreloadRequestLinkOptAB.LIZ.getValue()).intValue() & 1) == 1 && (Intrinsics.areEqual(str, "com.ss.android.ugc.aweme.main.MainActivity") || Intrinsics.areEqual(str, "com.ss.android.ugc.aweme.splash.SplashActivity"))) {
                C1238510iE2.LIZIZ();
                FeedCacheLoader.LIZ.getClass();
                FeedCacheLoader.LJIIIIZZ();
            }
        }
        if (FeedCachePrePickExp.LIZ()) {
            FeedCacheLoader.LIZ.getClass();
            ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0iGZ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String strLJIIIIZZ;
                    String string;
                    synchronized (FeedCacheLoader.LIZJ) {
                        FeedCacheLoader.LIZ.getClass();
                        strLJIIIIZZ = FeedCacheLoader.LIZLLL().LJIIIIZZ();
                    }
                    Lazy lazy2 = ItemInfoSaver.LIZ;
                    if (strLJIIIIZZ != null && (string = ItemInfoSaver.LIZ().getString(strLJIIIIZZ, null)) != null) {
                        JSONObject jSONObject = new JSONObject(string);
                        C395401Yv.LIZ.LIZ(jSONObject.optInt("type", -1), jSONObject);
                    }
                }
            });
        }
    }
}
