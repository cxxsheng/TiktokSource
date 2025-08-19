package com.ss.android.ugc.aweme.shortvideo.ui;

import X.C0S1E;
import X.C0TH7;
import X.C2317371Fga;
import X.C277700Anl;
import X.C715310Ruw;
import Y.AObjectS309S0100000_18;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.mob.CoverMobKt;
import com.ss.android.ugc.aweme.shortvideo.vechoosecover.crop.ChooseCoverVideoPlayerController;
import com.ss.android.ugc.aweme.shortvideo.widget.VEVideoPublishPreviewSurfaceView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class CoverTaskObserver implements LifecycleEventObserver {
    public final VideoPublishEditModel a;
    public final Function1<String, Unit> b;
    public final ChooseCoverVideoPlayerController c;
    public boolean d;

    public CoverTaskObserver(VideoPublishEditModel model, AObjectS309S0100000_18 onCoverGenerated) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(onCoverGenerated, "onCoverGenerated");
        this.a = model;
        this.b = onCoverGenerated;
        this.c = new ChooseCoverVideoPlayerController(ChooseCoverVideoPlayerController.InitFrom.COVER_GENERATOR);
        C2317371Fga.LJ();
        C715310Ruw.LJ("CoverTaskObserver#init", new ALambdaS848S0100000_17(this, 208));
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (source instanceof C0TH7) {
            Fragment fragment = (Fragment) source;
            if (fragment.getContext() != null) {
                int i = C277700Anl.LIZ[event.ordinal()];
                if (i != 1) {
                    if (i == 2 && !this.d) {
                        CoverMobKt.LIZIZ();
                        fragment.getLifecycle().removeObserver(this);
                        this.c.LJIIIZ().LJ();
                        return;
                    }
                    return;
                }
                CoverMobKt.LIZLLL();
                ChooseCoverVideoPlayerController chooseCoverVideoPlayerController = this.c;
                Context context = fragment.getContext();
                Intrinsics.checkNotNull(context);
                chooseCoverVideoPlayerController.LJ(context, source, this.a);
                C0S1E c0s1eLJIIIZ = this.c.LJIIIZ();
                Context context2 = fragment.getContext();
                Intrinsics.checkNotNull(context2);
                Context context3 = fragment.getContext();
                Intrinsics.checkNotNull(context3);
                c0s1eLJIIIZ.LIZJ(context2, source, new VEVideoPublishPreviewSurfaceView(context3));
                ChooseCoverVideoPlayerController chooseCoverVideoPlayerController2 = this.c;
                ALambdaS542S0200000_17 aLambdaS542S0200000_17 = new ALambdaS542S0200000_17(this, source, 33);
                chooseCoverVideoPlayerController2.getClass();
                chooseCoverVideoPlayerController2.LJIIJ = aLambdaS542S0200000_17;
            }
        }
    }
}
