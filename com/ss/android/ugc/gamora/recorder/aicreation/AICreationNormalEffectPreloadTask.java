package com.ss.android.ugc.gamora.recorder.aicreation;

import com.ss.android.ugc.aweme.shortvideo.ui.task.ITask;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AICreationNormalEffectPreloadTask implements ITask {
    public final List<Effect> a;

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.task.ITask
    public final boolean directlyRun() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.task.ITask
    public final void run() {
        ThreadExtensionKt.LIZIZ(new ALambdaS840S0100000_9(this, 519));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AICreationNormalEffectPreloadTask(List<? extends Effect> effects) {
        Intrinsics.checkNotNullParameter(effects, "effects");
        this.a = effects;
    }
}
