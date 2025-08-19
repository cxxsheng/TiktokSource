package com.ss.ugc.effectplatform.task;

import X.InterfaceC2315181Fd3;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class FetchEffectFromCacheTask extends BaseTask {
    public final EffectConfig LJIIIZ;
    public final Effect LJIIJ;
    public final String LJIIJJI;

    @Override // com.ss.ugc.effectplatform.task.BaseTask
    public final void LJFF() {
        LJIIIIZZ(new ALambdaS881S0100000_50(this, 482));
    }

    @Override // com.ss.ugc.effectplatform.task.BaseTask
    public final void LIZLLL() {
        Effect effect;
        if (this.LJIIJ == null || this.LJIIIZ.LJJIII.LIZ == null) {
            LJIIIIZZ(new ALambdaS575S0200000_50(this, new ExceptionResult(10003), 104));
        }
        InterfaceC2315181Fd3 interfaceC2315181Fd3 = this.LJIIIZ.LJJIII.LIZ;
        if (interfaceC2315181Fd3 == null || (effect = this.LJIIJ) == null) {
            return;
        }
        try {
            if (interfaceC2315181Fd3.has(effect.getId())) {
                LJIIIIZZ(new ALambdaS575S0200000_50(this, effect, 103));
            } else {
                LJIIIIZZ(new ALambdaS575S0200000_50(this, new ExceptionResult(10003), 104));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.eff1.ta.FetchEffectFromCacheTask", "exe", "java/lang/Exception", ProfileManager.VERSION);
            LJIIIIZZ(new ALambdaS575S0200000_50(this, new ExceptionResult(e), 104));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FetchEffectFromCacheTask(Effect effect, EffectConfig effectConfig, String taskFlag) {
        super(taskFlag, null);
        Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
        Intrinsics.checkNotNullParameter(taskFlag, "taskFlag");
        this.LJIIIZ = effectConfig;
        this.LJIIJ = effect;
        this.LJIIJJI = taskFlag;
    }
}
