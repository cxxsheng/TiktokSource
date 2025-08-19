package com.ss.android.ugc.aweme.legoImp.task.mainProcessTask;

import X.AbstractC658502aq;
import X.AbstractC660702bC;
import X.C658602ar;
import X.C660002b5;
import X.C660802bD;
import X.C661402bJ;
import X.C666802cB;
import X.C667002cD;
import X.C667102cE;
import X.C667602cJ;
import X.InterfaceC695502go;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Message;
import android.os.MessageQueue;
import android.os.SystemClock;
import android.util.Pair;
import android.view.Choreographer;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.idle.IdleArrayList;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.qmi.QmiDebugModeAB;
import com.ss.android.ugc.aweme.qmi.QmiIdleOptV2;
import com.ss.android.ugc.aweme.qmi.QmiVsyncHookV2;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;

/* loaded from: classes.dex */
public final class InitQmiTask implements LegoTask {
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
        return WorkType.MAIN;
    }

    /* JADX WARN: Type inference failed for: r0v50, types: [X.02b1] */
    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        boolean z;
        boolean z2;
        final boolean z3;
        AbstractC660702bC abstractC660702bC;
        final boolean z4;
        final int i;
        Application application = ApplicationHolder.getApplication();
        Lazy lazy = QmiDebugModeAB.LIZ;
        boolean zLJI = false;
        if (((((Number) lazy.getValue()).intValue() >> 1) & 1) > 0) {
            z = true;
        } else {
            z = false;
        }
        ((Number) lazy.getValue()).intValue();
        Lazy lazy2 = QmiIdleOptV2.LIZ;
        if ((((Number) lazy2.getValue()).intValue() & 3) == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            C667102cE c667102cE = new C667102cE();
            if ((((Number) lazy2.getValue()).intValue() & 1) == 1) {
                if (z) {
                    i = 1;
                } else {
                    i = 2;
                }
                c667102cE.LIZIZ = new InterfaceC695502go(i) { // from class: X.02c9
                    public final int LIZ;

                    @Override // X.InterfaceC695502go
                    public final void LJFF() {
                    }

                    {
                        this.LIZ = i;
                    }

                    @Override // X.InterfaceC695502go
                    public final void LIZ(int i2) {
                        int i3 = this.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("*********dispatchIdle[");
                        sb.append(i2);
                        sb.append("]******************");
                        C666702cA.LIZ(i3, StringBuilderCache.release(sb));
                    }

                    @Override // X.InterfaceC695502go
                    public final void LIZIZ(MessageQueue.IdleHandler idleHandler) {
                        int i2 = this.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("addIdle: ");
                        sb.append(idleHandler);
                        C666702cA.LIZ(i2, StringBuilderCache.release(sb));
                    }

                    @Override // X.InterfaceC695502go
                    public final void LIZJ(String str) {
                        int i2 = this.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("MQ--toArray");
                        sb.append(str);
                        C666702cA.LIZ(i2, StringBuilderCache.release(sb));
                    }

                    @Override // X.InterfaceC695502go
                    public final void LIZLLL(Object obj, boolean z5) {
                        int i2 = this.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("removeIdle[");
                        sb.append(z5);
                        sb.append("]: ");
                        sb.append(obj);
                        C666702cA.LIZ(i2, StringBuilderCache.release(sb));
                    }

                    @Override // X.InterfaceC695502go
                    public final void LJ(int i2, int i3, long j) {
                        int i4 = this.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("=========dispatchIdle ");
                        sb.append(i3);
                        sb.append("/");
                        sb.append(i2);
                        sb.append(" span: ");
                        sb.append(j);
                        sb.append("==================");
                        C666702cA.LIZ(i4, StringBuilderCache.release(sb));
                        Message message = (Message) C625802Pl.LJI(C625802Pl.LIZIZ(MessageQueue.class, "mMessages"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                        if (message == null) {
                            C666702cA.LIZ(this.LIZ, "dumpNextTime no message...");
                            return;
                        }
                        long when = message.getWhen() - SystemClock.uptimeMillis();
                        if (message.getTarget() == null) {
                            int i5 = this.LIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("dumpNextTime barrier, diff: ");
                            sb2.append(when);
                            sb2.append("ms");
                            C666702cA.LIZ(i5, StringBuilderCache.release(sb2));
                            return;
                        }
                        int i6 = this.LIZ;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("dumpNextTime msg(");
                        sb3.append(message.isAsynchronous());
                        sb3.append("), diff: ");
                        sb3.append(when);
                        sb3.append("ms");
                        C666702cA.LIZ(i6, StringBuilderCache.release(sb3));
                    }

                    @Override // X.InterfaceC695502go
                    public final void LJI(int i2, MessageQueue.IdleHandler idleHandler, long j, boolean z5) {
                        int i3 = this.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("queueIdle[");
                        sb.append(i2);
                        sb.append("][keep: ");
                        sb.append(z5);
                        sb.append("]: ");
                        sb.append(idleHandler);
                        sb.append(" span: ");
                        sb.append(j);
                        C666702cA.LIZ(i3, StringBuilderCache.release(sb));
                    }
                };
            }
            if ((((Number) lazy2.getValue()).intValue() & 2) == 2) {
                c667102cE.LIZ = 1;
            }
            if (C667002cD.LIZ == null) {
                synchronized (C667002cD.class) {
                    if (C667002cD.LIZ == null) {
                        C667002cD.LIZ = new C667002cD();
                    }
                }
            }
            C667002cD c667002cD = C667002cD.LIZ;
            C666802cB c666802cB = new C666802cB(c667102cE);
            c667002cD.getClass();
            if (!C667002cD.LIZIZ) {
                C667002cD.LIZIZ = true;
                SystemClock.uptimeMillis();
                InterfaceC695502go interfaceC695502go = c666802cB.LIZIZ;
                if (interfaceC695502go != null) {
                    C667002cD.LIZLLL = interfaceC695502go;
                }
                if ((c666802cB.LIZ & 1) == 1) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                MessageQueue queue = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper().getQueue();
                if (queue != null) {
                    new AbstractC658502aq<MessageQueue>(z4) { // from class: X.02b1
                        public final boolean LIZ;

                        {
                            this.LIZ = z4;
                        }

                        public final boolean LIZIZ(Object obj) {
                            MessageQueue messageQueue = (MessageQueue) obj;
                            SystemClock.uptimeMillis();
                            try {
                                Field fieldLIZIZ = C625802Pl.LIZIZ(MessageQueue.class, "mIdleHandlers");
                                Object objLJI = C625802Pl.LJI(fieldLIZIZ, messageQueue);
                                if (objLJI instanceof ArrayList) {
                                    AbstractC658502aq.LIZ(messageQueue, fieldLIZIZ, new IdleArrayList((ArrayList) objLJI, messageQueue, this.LIZ));
                                    return true;
                                }
                                return false;
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.qmi.idl1.IdleInject", "inj", "java/lang/Exception", ProfileManager.VERSION);
                                return false;
                            }
                        }
                    }.LIZIZ(queue);
                }
            }
        }
        C660002b5.LIZ(application, z);
        C661402bJ.LIZ().getClass();
        C658602ar.LIZ = z;
        Lazy lazy3 = QmiVsyncHookV2.LIZ;
        if (((((Number) lazy3.getValue()).intValue() >> 0) & 1) > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        final int iIntValue = (((Number) lazy3.getValue()).intValue() >> 1) & 7;
        C661402bJ c661402bJLIZ = C661402bJ.LIZ();
        ExecutorService backgroundExecutor = ThreadPoolHelper.getBackgroundExecutor();
        if (!c661402bJLIZ.LIZJ && iIntValue >= 1 && iIntValue <= 3 && (abstractC660702bC = c661402bJLIZ.LIZLLL) != null && abstractC660702bC.LIZJ == 0) {
            c661402bJLIZ.LIZIZ = backgroundExecutor;
            if (Build.VERSION.SDK_INT <= 30) {
                if (abstractC660702bC.LIZ != z3) {
                    c661402bJLIZ.LIZLLL = new C660802bD(z3);
                }
            } else if (iIntValue != 2 && iIntValue != 3) {
                if (abstractC660702bC.LIZ != z3) {
                    c661402bJLIZ.LIZLLL = new C660802bD(z3);
                }
            } else {
                c661402bJLIZ.LIZLLL = new AbstractC660702bC(iIntValue, z3) { // from class: X.02bE
                    public final int LIZLLL;

                    @Override // X.AbstractC660702bC
                    public final boolean LJI() {
                        return false;
                    }

                    @Override // X.AbstractC660702bC
                    public final int LIZLLL() {
                        return this.LIZLLL;
                    }

                    @Override // X.AbstractC660702bC
                    public final boolean LJFF() {
                        if (this.LIZLLL == 2) {
                            return true;
                        }
                        return false;
                    }

                    {
                        super(z3);
                        this.LIZLLL = iIntValue;
                    }

                    @Override // X.AbstractC660702bC
                    public final Pair<C658702as, Boolean> LIZJ(int i2, Choreographer choreographer) {
                        boolean z5;
                        SystemClock.uptimeMillis();
                        C658702as c658702asLIZ = LIZ(2, choreographer);
                        boolean z6 = true;
                        if (c658702asLIZ != null && !c658702asLIZ.LIZLLL && c658702asLIZ.LIZIZ()) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        Pair<C658702as, Boolean> pair = new Pair<>(c658702asLIZ, Boolean.valueOf(z5));
                        if (!((Boolean) pair.second).booleanValue()) {
                            C658702as c658702asLIZ2 = LIZ(1, choreographer);
                            if (c658702asLIZ2 == null || c658702asLIZ2.LIZLLL || !c658702asLIZ2.LIZIZ()) {
                                z6 = false;
                            }
                            pair = new Pair<>(c658702asLIZ2, Boolean.valueOf(z6));
                        }
                        if (!((Boolean) pair.second).booleanValue()) {
                            this.LIZJ = 3;
                            LJ(i2, 2, false);
                        }
                        return pair;
                    }
                };
            }
            c661402bJLIZ.LIZJ = true;
        }
        if (!C667602cJ.LIZIZ) {
            C667602cJ.LIZ = z;
            if (Build.VERSION.SDK_INT > 30) {
                C661402bJ c661402bJLIZ2 = C661402bJ.LIZ();
                c661402bJLIZ2.getClass();
                AbstractC660702bC abstractC660702bC2 = c661402bJLIZ2.LIZLLL;
                if (abstractC660702bC2 != null) {
                    zLJI = abstractC660702bC2.LJI();
                }
                C667602cJ.LIZJ = zLJI;
            }
            C667602cJ.LIZIZ = true;
        }
    }
}
