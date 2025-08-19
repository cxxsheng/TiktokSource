package com.ss.android.ugc.aweme.effectplatform;

import com.google.common.base.Stopwatch;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchPanelInfoListener;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.ALambdaS38S0200100_29;
import kotlin.jvm.internal.ALambdaS55S0100100_29;

/* loaded from: classes24.dex */
public final class MobEventFetchPanelInfoListener implements IFetchPanelInfoListener {
    public static final /* synthetic */ int LJII = 0;
    public final String LIZ;
    public final IFetchPanelInfoListener LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final Stopwatch LJI = Stopwatch.createStarted();

    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchPanelInfoListener
    public final void onFail(ExceptionResult exceptionResult) {
        long jElapsed = this.LJI.elapsed(TimeUnit.MILLISECONDS);
        IFetchPanelInfoListener iFetchPanelInfoListener = this.LIZIZ;
        if (iFetchPanelInfoListener != null) {
            iFetchPanelInfoListener.onFail(exceptionResult);
        }
        CreativeMonitorExperiment.LJII("tool_performance_api", new ALambdaS38S0200100_29(this, jElapsed, exceptionResult, 5));
    }

    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
    public final void onSuccess(PanelInfoModel panelInfoModel) {
        long jElapsed = this.LJI.elapsed(TimeUnit.MILLISECONDS);
        IFetchPanelInfoListener iFetchPanelInfoListener = this.LIZIZ;
        if (iFetchPanelInfoListener != null) {
            iFetchPanelInfoListener.onSuccess(panelInfoModel);
        }
        CreativeMonitorExperiment.LJII("tool_performance_api", new ALambdaS55S0100100_29(this, jElapsed, 2));
    }

    public MobEventFetchPanelInfoListener(String str, IFetchPanelInfoListener iFetchPanelInfoListener, boolean z, boolean z2, boolean z3, boolean z4) {
        this.LIZ = str;
        this.LIZIZ = iFetchPanelInfoListener;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = z3;
        this.LJFF = z4;
    }
}
