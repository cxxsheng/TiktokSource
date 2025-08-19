package com.ss.android.ugc.aweme.legoImp.task;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.util.LongSparseArray;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.common.utility.reflect.JavaCalls;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;

/* loaded from: classes.dex */
public class PreloadResCleanerTask implements LegoTask {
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
        return WorkType.BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        int i = 0;
        if (!SettingsManager.getInstance().getBooleanValue("enable_preload_opt", false)) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            try {
                Object field = JavaCalls.getField(context.getApplicationContext().getResources(), "mResourcesImpl");
                if (field != null) {
                    Object field2 = JavaCalls.getField(field, "sPreloadedDrawables");
                    if (field2 instanceof LongSparseArray[]) {
                        LongSparseArray[] longSparseArrayArr = (LongSparseArray[]) field2;
                        int length = longSparseArrayArr.length;
                        while (i < length) {
                            CollectionUtils.clear(longSparseArrayArr[i]);
                            i++;
                        }
                    } else {
                        CollectionUtils.clear((LongSparseArray) field2);
                    }
                    CollectionUtils.clear(JavaCalls.getField(field, "sPreloadedColorDrawables"));
                    CollectionUtils.clear(JavaCalls.getField(field, "sPreloadedComplexColors"));
                    Object field3 = JavaCalls.getField(field, "mDrawableCache");
                    if (field3 != null) {
                        CollectionUtils.clear(JavaCalls.getField(field3, "mNullThemedEntries"));
                        CollectionUtils.clear(JavaCalls.getField(field3, "mThemedEntries"));
                        CollectionUtils.clear(JavaCalls.getField(field3, "mUnthemedEntries"));
                    }
                    CollectionUtils.clear(JavaCalls.getField(field, "mDrawableCache"));
                    CollectionUtils.clear(JavaCalls.getField(field, "mColorDrawableCache"));
                    CollectionUtils.clear(JavaCalls.getField(field, "mColorStateListCache"));
                    return;
                }
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.pre23", "preres4cle3", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        try {
            Resources resources = context.getApplicationContext().getResources();
            Object field4 = JavaCalls.getField(resources, "sPreloadedDrawables");
            if (field4 instanceof LongSparseArray[]) {
                LongSparseArray[] longSparseArrayArr2 = (LongSparseArray[]) field4;
                int length2 = longSparseArrayArr2.length;
                while (i < length2) {
                    CollectionUtils.clear(longSparseArrayArr2[i]);
                    i++;
                }
            } else {
                CollectionUtils.clear((LongSparseArray) field4);
            }
            CollectionUtils.clear(JavaCalls.getField(resources, "sPreloadedColorDrawables"));
            CollectionUtils.clear(JavaCalls.getField(resources, "sPreloadedColorStateLists"));
            CollectionUtils.clear(JavaCalls.getField(resources, "mDrawableCache"));
            CollectionUtils.clear(JavaCalls.getField(resources, "mColorDrawableCache"));
            CollectionUtils.clear(JavaCalls.getField(resources, "mColorStateListCache"));
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.le.ta.pre23", "preres4cle3fom", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }
}
