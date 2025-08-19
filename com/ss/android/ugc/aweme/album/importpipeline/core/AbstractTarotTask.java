package com.ss.android.ugc.aweme.album.importpipeline.core;

import X.AbstractC1880330yvE;
import X.C1880220yv3;
import X.C1880290yvA;
import X.InterfaceC1880260yv7;
import X.InterfaceC1880350yvG;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.album.importpipeline.core.AbstractTarotTask;
import com.ss.android.ugc.aweme.album.importpipeline.core.TaskCallback;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public abstract class AbstractTarotTask<T> implements InterfaceC1880260yv7<T> {
    public final InterfaceC1880260yv7<T> LIZ;
    public final Lazy LIZIZ;

    public abstract void LIZJ(TaskCallback<T> taskCallback, T t2, int i, C1880290yvA c1880290yvA, C1880220yv3 c1880220yv3);

    public abstract String LIZLLL();

    public final TaskInstrumentation LIZIZ() {
        return (TaskInstrumentation) this.LIZIZ.getValue();
    }

    public AbstractTarotTask(InterfaceC1880260yv7<T> dependencyTask) {
        Intrinsics.checkNotNullParameter(dependencyTask, "dependencyTask");
        this.LIZ = dependencyTask;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 282));
    }

    @Override // X.InterfaceC1880260yv7
    public void LIZ(final TaskCallback<T> taskCallback, final C1880290yvA taskContext, final C1880220yv3 pipelineContext) {
        Intrinsics.checkNotNullParameter(taskCallback, "taskCallback");
        Intrinsics.checkNotNullParameter(taskContext, "taskContext");
        Intrinsics.checkNotNullParameter(pipelineContext, "pipelineContext");
        try {
            this.LIZ.LIZ(new AbstractC1880330yvE<T>(taskCallback, pipelineContext, this, taskContext) { // from class: X.0yvF
                public final /* synthetic */ TaskCallback<T> LIZIZ;
                public final /* synthetic */ C1880220yv3 LIZJ;
                public final /* synthetic */ AbstractTarotTask<T> LIZLLL;
                public final /* synthetic */ C1880290yvA LJ;

                @Override // X.AbstractC1880330yvE, com.ss.android.ugc.aweme.album.importpipeline.core.TaskCallback
                public final void onCancel() {
                    super.onCancel();
                    C1880220yv3 c1880220yv3 = this.LIZJ;
                    InterfaceC1880350yvG interfaceC1880350yvG = c1880220yv3.LJFF;
                    if (interfaceC1880350yvG != null) {
                        interfaceC1880350yvG.LIZJ(c1880220yv3, this.LIZLLL.LIZLLL());
                    }
                }

                @Override // X.AbstractC1880330yvE, com.ss.android.ugc.aweme.album.importpipeline.core.TaskCallback
                public final void onFailure(Throwable t2) {
                    Intrinsics.checkNotNullParameter(t2, "t");
                    super.onFailure(t2);
                    C1880220yv3 c1880220yv3 = this.LIZJ;
                    InterfaceC1880350yvG interfaceC1880350yvG = c1880220yv3.LJFF;
                    if (interfaceC1880350yvG != null) {
                        interfaceC1880350yvG.LIZLLL(c1880220yv3, this.LIZLLL.LIZLLL(), t2);
                    }
                }

                @Override // X.AbstractC1880330yvE, com.ss.android.ugc.aweme.album.importpipeline.core.TaskCallback
                public final void onProgressUpdate(float f) {
                    super.onProgressUpdate(f);
                    C1880220yv3 c1880220yv3 = this.LIZJ;
                    InterfaceC1880350yvG interfaceC1880350yvG = c1880220yv3.LJFF;
                    if (interfaceC1880350yvG != null) {
                        interfaceC1880350yvG.onTaskEvent(c1880220yv3, this.LIZLLL.LIZLLL(), "update");
                    }
                }

                @Override // com.ss.android.ugc.aweme.album.importpipeline.core.TaskCallback
                public final void onResult(int i, Object obj) {
                    C1880220yv3 c1880220yv3 = this.LIZJ;
                    InterfaceC1880350yvG interfaceC1880350yvG = c1880220yv3.LJFF;
                    if (interfaceC1880350yvG != null) {
                        interfaceC1880350yvG.LJ(c1880220yv3, this.LIZLLL.LIZLLL());
                    }
                    this.LIZLLL.LIZJ(this.LIZIZ, obj, i, this.LJ, this.LIZJ);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(taskCallback);
                    this.LIZIZ = taskCallback;
                    this.LIZJ = pipelineContext;
                    this.LIZLLL = this;
                    this.LJ = taskContext;
                }
            }, taskContext, pipelineContext);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.imp2.co.abs126", "pr", "java/lang/Exception", ProfileManager.VERSION);
            InterfaceC1880350yvG interfaceC1880350yvG = pipelineContext.LJFF;
            if (interfaceC1880350yvG != null) {
                interfaceC1880350yvG.LIZLLL(pipelineContext, LIZLLL(), e);
            }
            taskCallback.onFailure(e);
        }
    }
}
