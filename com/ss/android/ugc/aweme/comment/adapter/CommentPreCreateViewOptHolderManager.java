package com.ss.android.ugc.aweme.comment.adapter;

import X.C1041570d6O;
import X.C1041610d6S;
import X.C1041760d6h;
import X.C1041770d6i;
import X.C1179530ggu;
import X.InterfaceC782630UgE;
import X.RunnableC782620UgD;
import android.content.Context;
import android.util.SparseArray;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.ab.CommentItemPreCreateTaskOpt;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentPreCreateViewOptHolderManager {
    public final InterfaceC782630UgE LIZ;
    public final ViewGroup LIZIZ;
    public final C1041610d6S[] LIZJ;
    public final Map<Integer, List<RecyclerView.ViewHolder>> LIZLLL;
    public final SparseArray<C1041610d6S> LJ;

    /* loaded from: classes13.dex */
    public final class PreCreateViewHolderLegoTask implements LegoTask {
        public final int a;
        public final int b;
        public final boolean c;
        public final Function1<Integer, Unit> d;
        public final /* synthetic */ CommentPreCreateViewOptHolderManager e;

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

        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
        public final void run(Context context) {
            new RunnableC782620UgD(this.a, this.b, this.e, this.d, this.c).run();
        }

        public PreCreateViewHolderLegoTask(int i, int i2, CommentPreCreateViewOptHolderManager commentPreCreateViewOptHolderManager, Function1 callback, boolean z) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.e = commentPreCreateViewOptHolderManager;
            this.a = i;
            this.b = i2;
            this.c = z;
            this.d = callback;
        }
    }

    public final void LIZ() {
        for (C1041610d6S c1041610d6S : this.LIZJ) {
            LIZIZ(c1041610d6S.LIZ, c1041610d6S.LIZIZ, false);
        }
    }

    public CommentPreCreateViewOptHolderManager(C1041570d6O creator, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(creator, "creator");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.LIZ = creator;
        this.LIZIZ = parent;
        C1041760d6h c1041760d6h = C1041770d6i.LIZ;
        int i = 0;
        C1041610d6S[] c1041610d6SArr = {new C1041610d6S(1, c1041760d6h.LIZJ(), c1041760d6h.LIZLLL()), new C1041610d6S(2, c1041760d6h.LJ(), c1041760d6h.LJFF()), new C1041610d6S(11, c1041760d6h.LIZ(), c1041760d6h.LIZIZ())};
        this.LIZJ = c1041610d6SArr;
        this.LIZLLL = new LinkedHashMap();
        this.LJ = new SparseArray<>();
        do {
            C1041610d6S c1041610d6S = c1041610d6SArr[i];
            this.LJ.put(c1041610d6S.LIZ, c1041610d6S);
            i++;
        } while (i < 3);
    }

    public final void LIZIZ(int i, int i2, boolean z) {
        C1041610d6S c1041610d6S = this.LJ.get(i);
        if (c1041610d6S != null && !c1041610d6S.LIZLLL) {
            C1041610d6S c1041610d6S2 = this.LJ.get(i);
            if (c1041610d6S2 != null) {
                c1041610d6S2.LIZLLL = true;
            }
            ALambdaS908S0100000_24 aLambdaS908S0100000_24 = new ALambdaS908S0100000_24(this, 140);
            int iIntValue = ((Number) CommentItemPreCreateTaskOpt.LIZ.getValue()).intValue();
            if (iIntValue == 1) {
                C1179530ggu.LIZ.post(new RunnableC782620UgD(i, i2, this, aLambdaS908S0100000_24, z));
            } else {
                if (iIntValue == 2) {
                    LegoExecutor.INSTANCE.getLegoHandler().post(new RunnableC782620UgD(i, i2, this, aLambdaS908S0100000_24, z));
                    return;
                }
                Lego.TaskTransaction taskTransaction = Lego.INSTANCE.taskTransaction();
                taskTransaction.addTask((LegoTask) new PreCreateViewHolderLegoTask(i, i2, this, aLambdaS908S0100000_24, z));
                taskTransaction.commit();
            }
        }
    }
}
