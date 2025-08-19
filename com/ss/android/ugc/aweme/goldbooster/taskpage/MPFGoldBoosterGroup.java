package com.ss.android.ugc.aweme.goldbooster.taskpage;

import O.O;
import X.C781500UeP;
import X.C793260UxN;
import androidx.lifecycle.ViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.goldbooster.taskpage.core_event.IncentiveCoreEventComponent;
import com.ss.android.ugc.aweme.goldbooster.taskpage.memory_opt.TaskPageAnrOptExperiment;
import com.ss.android.ugc.aweme.goldbooster.taskpage.memory_opt.TaskPageMemoryOptExperiment;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.BaseComponentGroup;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

/* loaded from: classes13.dex */
public final class MPFGoldBoosterGroup extends BaseComponentGroup<ViewModel> {
    public final MPFTaskPageComponent f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
    public final String LIZLLL() {
        return "";
    }

    public MPFGoldBoosterGroup() {
        MPFTaskPageComponent mPFTaskPageComponent = new MPFTaskPageComponent();
        this.f = mPFTaskPageComponent;
        MPFTaskPageGuideComponent mPFTaskPageGuideComponent = new MPFTaskPageGuideComponent();
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(637));
        this.g = lazy;
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(635));
        this.h = lazy2;
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(636));
        LIZ(mPFTaskPageComponent);
        LIZ(mPFTaskPageGuideComponent);
        if (((C793260UxN) TaskPageMemoryOptExperiment.LIZIZ.getValue()).LIZLLL()) {
            LIZIZ((BaseComponent) lazy.getValue());
        }
        if (((C781500UeP) TaskPageAnrOptExperiment.LIZIZ.getValue()).LIZLLL()) {
            LIZIZ((BaseComponent) lazy2.getValue());
        }
        LIZ(new IncentiveCoreEventComponent());
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.go.tas1.memory_opt.TaskPageLeavePredictSettings", "isena", "java/lang/Throwable", ProfileManager.VERSION);
            ALog.e("TaskPageLeavePredictSettings", O.C("get TaskPageLeavePredictSettings error:", th.getMessage()));
        }
        if (SettingsManager.getInstance().getBooleanValue("task_page_leave_predict", true)) {
            LIZIZ((BaseComponent) this.i.getValue());
        }
    }
}
