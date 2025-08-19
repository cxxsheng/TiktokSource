package com.ss.android.ugc.aweme.effectplatform;

import com.google.common.base.Stopwatch;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.ALambdaS18S0300100_29;
import kotlin.jvm.internal.ALambdaS38S0200100_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MobEventFetchEffectProgressListener implements IEffectDownloadProgressListener {
    public static final /* synthetic */ int LJ = 0;
    public final String LIZ;
    public final IFetchEffectListener LIZIZ;
    public final boolean LIZJ;
    public final Stopwatch LIZLLL;

    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
    public final void onStart(Effect effect) {
        IFetchEffectListener iFetchEffectListener = this.LIZIZ;
        if (iFetchEffectListener != null) {
            iFetchEffectListener.onStart(effect);
        }
    }

    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
    public final void onSuccess(Effect effect) {
        Effect effect2 = effect;
        long jElapsed = this.LIZLLL.elapsed(TimeUnit.MILLISECONDS);
        IFetchEffectListener iFetchEffectListener = this.LIZIZ;
        if (iFetchEffectListener != null) {
            iFetchEffectListener.onSuccess(effect2);
        }
        CreativeMonitorExperiment.LJII("tool_performance_resource_download", new ALambdaS38S0200100_29(this, jElapsed, effect2, 4));
    }

    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
    public final void onFail(Effect effect, ExceptionResult e) {
        Intrinsics.checkNotNullParameter(e, "e");
        long jElapsed = this.LIZLLL.elapsed(TimeUnit.MILLISECONDS);
        IFetchEffectListener iFetchEffectListener = this.LIZIZ;
        if (iFetchEffectListener != null) {
            iFetchEffectListener.onFail(effect, e);
        }
        CreativeMonitorExperiment.LJII("tool_performance_resource_download", new ALambdaS18S0300100_29(this, jElapsed, effect, e, 1));
    }

    @Override // com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener
    public final void onProgress(Effect effect, int i, long j) {
        IFetchEffectListener iFetchEffectListener = this.LIZIZ;
        if (iFetchEffectListener instanceof IEffectDownloadProgressListener) {
            ((IEffectDownloadProgressListener) iFetchEffectListener).onProgress(effect, i, j);
        }
    }

    public MobEventFetchEffectProgressListener(IFetchEffectListener iFetchEffectListener, String str, boolean z) {
        this.LIZ = str;
        this.LIZIZ = iFetchEffectListener;
        this.LIZJ = z;
        Stopwatch stopwatchCreateStarted = Stopwatch.createStarted();
        Intrinsics.checkNotNullExpressionValue(stopwatchCreateStarted, "createStarted(...)");
        this.LIZLLL = stopwatchCreateStarted;
    }
}
