package com.ss.android.ugc.aweme.effectplatform;

import com.google.common.base.Stopwatch;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IModFavoriteList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.ALambdaS38S0200100_29;
import kotlin.jvm.internal.ALambdaS55S0100100_29;

/* loaded from: classes24.dex */
public final class MobEventFavoriteStickerListener implements IModFavoriteList {
    public static final /* synthetic */ int LJFF = 0;
    public final String LIZ;
    public final IModFavoriteList LIZIZ;
    public final List<String> LIZJ;
    public final boolean LIZLLL;
    public final Stopwatch LJ = Stopwatch.createStarted();

    @Override // com.ss.android.ugc.effectmanager.effect.listener.IModFavoriteList
    public final void onFail(ExceptionResult exceptionResult) {
        long jElapsed = this.LJ.elapsed(TimeUnit.MILLISECONDS);
        IModFavoriteList iModFavoriteList = this.LIZIZ;
        if (iModFavoriteList != null) {
            iModFavoriteList.onFail(exceptionResult);
        }
        CreativeMonitorExperiment.LJII("effect_favorite_change_success_rate", new ALambdaS38S0200100_29(this, jElapsed, exceptionResult, 1));
    }

    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
    public final void onSuccess(List<String> list) {
        long jElapsed = this.LJ.elapsed(TimeUnit.MILLISECONDS);
        IModFavoriteList iModFavoriteList = this.LIZIZ;
        if (iModFavoriteList != null) {
            iModFavoriteList.onSuccess(list);
        }
        CreativeMonitorExperiment.LJII("effect_favorite_change_success_rate", new ALambdaS55S0100100_29(this, jElapsed, 0));
    }

    public MobEventFavoriteStickerListener(String str, IModFavoriteList iModFavoriteList, List list, boolean z) {
        this.LIZ = str;
        this.LIZIZ = iModFavoriteList;
        this.LIZJ = list;
        this.LIZLLL = z;
    }
}
