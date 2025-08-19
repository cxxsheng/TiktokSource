package com.ss.android.ugc.aweme.task.commontask.videotask.rule.evade;

import X.C1103040ehX;
import X.InterfaceC1102410egW;
import com.ss.android.agilelogger.ALog;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes19.dex */
public final class VideoTaskEvadeRuleManagerForGroot extends VideoTaskEvadeRuleManager {
    public final boolean defaultEvade = true;

    @Override // com.ss.android.ugc.aweme.task.commontask.videotask.rule.evade.VideoTaskEvadeRuleManager
    public boolean getDefaultEvade() {
        return this.defaultEvade;
    }

    @Subscribe
    public final void onExitPage(C1103040ehX xxx) {
        Intrinsics.checkNotNullParameter(xxx, "xxx");
        ALog.i("VideoTaskEvadeRuleManagerForGroot", "on exit");
        setCanRefresh(true);
    }

    public final void onResultChange(boolean z) {
        if (!z) {
            ALog.i("VideoTaskEvadeRuleManagerForGroot", "on enter");
            setCanRefresh(false);
        } else {
            ALog.i("VideoTaskEvadeRuleManagerForGroot", "on not enter");
        }
    }

    @Override // com.ss.android.ugc.aweme.task.commontask.videotask.rule.api.BaseRuleManager
    public void bindRule(InterfaceC1102410egW task, Function1<? super Boolean, Unit> onRuleChange) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(onRuleChange, "onRuleChange");
        super.bindRule(task, new ALambdaS492S0200000_19(this, (VideoTaskEvadeRuleManagerForGroot) onRuleChange, (Function1<? super Boolean, Unit>) 118));
    }
}
