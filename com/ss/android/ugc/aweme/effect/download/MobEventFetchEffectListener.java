package com.ss.android.ugc.aweme.effect.download;

import X.C1FMN;
import com.google.common.base.Stopwatch;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.ALambdaS18S0300100_29;
import kotlin.jvm.internal.ALambdaS38S0200100_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MobEventFetchEffectListener implements IFetchEffectListener {
    public final IFetchEffectListener LIZIZ;
    public final String LIZ = "edit_effect";
    public final Stopwatch LIZJ = Stopwatch.createStarted();

    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
    public final void onStart(Effect effect) {
        IFetchEffectListener iFetchEffectListener = this.LIZIZ;
        if (iFetchEffectListener != null) {
            iFetchEffectListener.onStart(effect);
        }
    }

    public MobEventFetchEffectListener(C1FMN c1fmn) {
        this.LIZIZ = c1fmn;
    }

    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
    public final void onSuccess(Effect effect) {
        Effect effect2 = effect;
        long jElapsed = this.LIZJ.elapsed(TimeUnit.MILLISECONDS);
        IFetchEffectListener iFetchEffectListener = this.LIZIZ;
        if (iFetchEffectListener != null) {
            iFetchEffectListener.onSuccess(effect2);
        }
        CreativeMonitorExperiment.LJII("tool_performance_resource_download", new ALambdaS38S0200100_29(this, jElapsed, effect2, 0));
    }

    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
    public final void onFail(Effect effect, ExceptionResult e) {
        Intrinsics.checkNotNullParameter(e, "e");
        long jElapsed = this.LIZJ.elapsed(TimeUnit.MILLISECONDS);
        IFetchEffectListener iFetchEffectListener = this.LIZIZ;
        if (iFetchEffectListener != null) {
            iFetchEffectListener.onFail(effect, e);
        }
        CreativeMonitorExperiment.LJII("tool_performance_resource_download", new ALambdaS18S0300100_29(this, jElapsed, effect, e, 0));
    }
}
