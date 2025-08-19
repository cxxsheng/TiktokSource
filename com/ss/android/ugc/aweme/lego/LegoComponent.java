package com.ss.android.ugc.aweme.lego;

import android.content.Context;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.Task;
import com.ss.android.ugc.nimbleworker.Worker;

/* loaded from: classes21.dex */
public interface LegoComponent extends Task, Worker {
    @Override // com.ss.android.ugc.nimbleworker.Task
    Condition getCondition();

    @Override // com.ss.android.ugc.nimbleworker.Task
    Worker getWorker();

    @Override // com.ss.android.ugc.nimbleworker.Task
    String key();

    void run(Context context);

    int targetProcess();

    TriggerType triggerType();

    /* renamed from: com.ss.android.ugc.aweme.lego.LegoComponent$-CC, reason: invalid class name */
    /* loaded from: classes17.dex */
    public final /* synthetic */ class CC {
        public static Condition $default$getCondition(LegoComponent legoComponent) {
            return null;
        }

        public static Worker $default$getWorker(LegoComponent legoComponent) {
            return legoComponent;
        }

        public static int $default$targetProcess(LegoComponent legoComponent) {
            return 233832311;
        }
    }
}
