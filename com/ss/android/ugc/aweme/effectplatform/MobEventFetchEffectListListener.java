package com.ss.android.ugc.aweme.effectplatform;

import com.google.common.base.Stopwatch;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.ALambdaS38S0200100_29;
import kotlin.jvm.internal.ALambdaS55S0100100_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MobEventFetchEffectListListener implements IFetchEffectChannelListener {
    public final String LIZ;
    public final IFetchEffectChannelListener LIZIZ;
    public final boolean LIZJ;
    public final Stopwatch LIZLLL;

    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener
    public final void onFail(ExceptionResult exceptionResult) {
        long jElapsed = this.LIZLLL.elapsed(TimeUnit.MILLISECONDS);
        IFetchEffectChannelListener iFetchEffectChannelListener = this.LIZIZ;
        if (iFetchEffectChannelListener != null) {
            iFetchEffectChannelListener.onFail(exceptionResult);
        }
        CreativeMonitorExperiment.LJII("tool_performance_api", new ALambdaS38S0200100_29(this, jElapsed, exceptionResult, 3));
    }

    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
    public final void onSuccess(EffectChannelResponse effectChannelResponse) {
        long jElapsed = this.LIZLLL.elapsed(TimeUnit.MILLISECONDS);
        IFetchEffectChannelListener iFetchEffectChannelListener = this.LIZIZ;
        if (iFetchEffectChannelListener != null) {
            iFetchEffectChannelListener.onSuccess(effectChannelResponse);
        }
        CreativeMonitorExperiment.LJII("tool_performance_api", new ALambdaS55S0100100_29(this, jElapsed, 1));
    }

    public MobEventFetchEffectListListener(String panel, boolean z, IFetchEffectChannelListener iFetchEffectChannelListener) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        this.LIZ = panel;
        this.LIZIZ = iFetchEffectChannelListener;
        this.LIZJ = z;
        this.LIZLLL = Stopwatch.createStarted();
    }
}
