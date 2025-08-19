package com.ss.android.ugc.aweme.legoImp.task.performanceopt;

import X.C01EN;
import X.C21314118Mm;
import Y.ARunnableS384S0100000_48;
import android.content.Context;
import android.graphics.RenderNode;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.views.CheckHiddenFrameLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.lang.reflect.Field;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public class LayoutFactoryTask implements LegoTask {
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
        return WorkType.MAIN;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        boolean z;
        if (C21314118Mm.LIZIZ) {
            if (!C21314118Mm.LIZLLL) {
                if ((C01EN.LIZ & 2) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    ThreadPoolHelper.getScheduledExecutor().schedule(new Runnable() { // from class: X.1CSE
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Object objLIZ;
                            if (C1CS8.r == null) {
                                if (Build.VERSION.SDK_INT >= 29) {
                                    RenderNode renderNode = new RenderNode("empty");
                                    renderNode.beginRecording(0, 0);
                                    renderNode.endRecording();
                                    objLIZ = renderNode;
                                } else {
                                    try {
                                        objLIZ = C5847029q.LIZ();
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vie21.ren15", "crennod", "java/lang/Throwable", ProfileManager.VERSION);
                                        objLIZ = null;
                                    }
                                }
                                C1CS8.r = objLIZ;
                            }
                        }
                    }, 5000L, TimeUnit.MICROSECONDS);
                } else {
                    ThreadPoolHelper.getScheduledExecutor().schedule(new Runnable() { // from class: X.0zTB
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (C1CS8.r == null) {
                                Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(View.class.getDeclaredMethod("updateDisplayListIfDirty", new Class[0]), new View(C840820Wrt.LIZJ()), new Object[0]);
                                Intrinsics.checkNotNullExpressionValue(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, "invoke(...)");
                                C1CS8.r = objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
                            }
                        }
                    }, 5000L, TimeUnit.MICROSECONDS);
                }
            } else if (C21314118Mm.LJ) {
                ThreadPoolHelper.getDefaultExecutor().submit(new Runnable() { // from class: X.1BKo
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws SecurityException {
                        Field fieldLIZ = C625102Pe.LIZ(View.class, "mViewFlags");
                        if (fieldLIZ != null) {
                            try {
                                fieldLIZ.setAccessible(true);
                            } catch (SecurityException e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vie21.ViewPagerSyncStrategyOpt$Companion$postCreateRenderNode$3", "ru", "java/lang/SecurityException", ProfileManager.VERSION);
                            }
                        }
                        C1CS8.s = fieldLIZ;
                    }
                });
            }
        }
        if (C21314118Mm.LIZJ) {
            LegoExecutor.INSTANCE.getUIResource().post(new ARunnableS384S0100000_48(this, 28));
        }
    }

    public static CheckHiddenFrameLayout LIZ(String str, Context context, AttributeSet attributeSet) {
        if ("FrameLayout".equals(str)) {
            if (attributeSet != null) {
                return new CheckHiddenFrameLayout(context, attributeSet);
            }
            return new CheckHiddenFrameLayout(context);
        }
        return null;
    }
}
