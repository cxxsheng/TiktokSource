package com.ss.android.ugc.aweme.legoImp.inflate;

import X.C0IE6;
import X.C2234501CQz;
import Y.ARunnableS376S0100000_40;
import android.app.Activity;
import android.content.Context;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoInflate;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Task;
import com.ss.android.ugc.nimbleworker.Worker;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes36.dex */
public abstract class X2CBaseInflate implements LegoInflate {
    public int isX2COpen = -1;
    public List<SparseArray<View>> viewCaches = new ArrayList();
    public boolean mRecycled = false;
    public LegoTask inflateReleaseTask = new LegoTask() { // from class: com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate.2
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
            X2CBaseInflate.this.recycleView();
        }
    };

    @Override // com.ss.android.ugc.aweme.lego.LegoInflate
    public abstract Class<? extends Activity> activity();

    public int cacheCount() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoInflate, com.ss.android.ugc.nimbleworker.Worker
    public final /* synthetic */ Worker.Result doWork() {
        return LegoInflate.CC.$default$doWork(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Condition getCondition() {
        return LegoComponent.CC.$default$getCondition(this);
    }

    @Override // com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ int getPriority() {
        return Task.CC.$default$getPriority(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoInflate, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ResourceType getResourceType() {
        return ResourceType.DIRECT;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoInflate, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ScheduleType getScheduleType() {
        return ScheduleType.IMMEDIATELY;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Worker getWorker() {
        LegoComponent.CC.$default$getWorker(this);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public /* synthetic */ String key() {
        return getClass().getSimpleName();
    }

    public abstract int[] layoutResId();

    public boolean recycleOnDestroy() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoInflate, com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ void run(Context context) {
        LegoInflate.CC.$default$run(this, context);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ int targetProcess() {
        return LegoComponent.CC.$default$targetProcess(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoInflate
    public int theme() {
        return R.style.__res_0x7f1200b0;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoInflate
    public /* synthetic */ boolean threadSafe() {
        return LegoInflate.CC.$default$threadSafe(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    public void clearCache() {
        this.viewCaches.clear();
    }

    private void addBootFinishTask() {
        Lego.TaskTransaction taskTransaction = Lego.INSTANCE.taskTransaction();
        taskTransaction.addTask(this.inflateReleaseTask);
        taskTransaction.commit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$recycleView$0() {
        synchronized (this.viewCaches) {
            this.viewCaches.clear();
        }
    }

    public boolean isX2COpen() {
        if (this.isX2COpen == -1) {
            this.isX2COpen = C0IE6.LIZIZ;
        }
        if (this.isX2COpen == 1) {
            return true;
        }
        return false;
    }

    public boolean isX2CAsyncInflateOpen() {
        if (this.isX2COpen == -1) {
            this.isX2COpen = C0IE6.LIZIZ;
        }
        if (this.isX2COpen == 2) {
            return true;
        }
        return false;
    }

    public boolean isX2CClose() {
        if (this.isX2COpen == -1) {
            this.isX2COpen = C0IE6.LIZIZ;
        }
        if (this.isX2COpen == -2) {
            return true;
        }
        return false;
    }

    public void recycleView() {
        this.mRecycled = true;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "X2CBaseInflate_recycleView");
        transmitHandler.post(new ARunnableS376S0100000_40(this, 5));
    }

    public void addRecycleTask(Activity activity) {
        if (recycleOnDestroy()) {
            addDestroyTask(activity);
        } else {
            addBootFinishTask();
        }
    }

    public void addViewCache(SparseArray<View> sparseArray) {
        synchronized (this.viewCaches) {
            this.viewCaches.add(sparseArray);
        }
    }

    private void addDestroyTask(Activity activity) {
        if (activity != null) {
            final int iHashCode = activity.hashCode();
            AppMonitor.INSTANCE.getActivityDestoryedOb().subscribe(new Consumer<Activity>() { // from class: X.141v
                @Override // io.reactivex.functions.Consumer
                public final void accept(Activity activity2) {
                    if (!this.b.mRecycled && activity2.hashCode() == iHashCode) {
                        this.b.recycleView();
                    }
                }
            });
        }
    }

    public boolean hasView(int i) {
        Iterator<SparseArray<View>> it = this.viewCaches.iterator();
        while (it.hasNext()) {
            if (it.next().get(i) != null) {
                return true;
            }
        }
        return false;
    }

    public View getView(Context context, int i) {
        if (isX2CAsyncInflateOpen()) {
            for (SparseArray<View> sparseArray : this.viewCaches) {
                View view = sparseArray.get(i);
                if (view != null) {
                    sparseArray.remove(i);
                    return view;
                }
            }
            return onCallAndInflate(context, i, false);
        }
        if (isX2CClose()) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i, new FrameLayout(context), false);
        }
        return onCallAndInflate(context, i, false);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoInflate
    public void inflate(Context context, Activity activity) {
        if (activity != null && isX2CAsyncInflateOpen()) {
            for (int i = 0; i < cacheCount(); i++) {
                addViewCache(new SparseArray<>());
            }
            for (SparseArray<View> sparseArray : this.viewCaches) {
                for (int i2 : layoutResId()) {
                    try {
                        sparseArray.put(i2, onCallAndInflate(activity, i2, false));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.inf4.x2c1", "inf", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
            addRecycleTask(activity);
        }
    }

    public View onCallAndInflate(Context context, int i, boolean z) {
        return C2234501CQz.LIZIZ(context, i, new FrameLayout(context), z, -1);
    }
}
