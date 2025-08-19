package com.ss.android.ugc.aweme.shortvideo.ui;

import X.C0S1E;
import X.C0TH7;
import X.C2317371Fga;
import X.C277690Ank;
import X.C715310Ruw;
import Y.AObjectS26S0000000_17;
import Y.AObjectS309S0100000_18;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.port.in.recommend.RecommendCoverBean;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.vechoosecover.crop.ChooseCoverVideoPlayerController;
import com.ss.android.ugc.aweme.shortvideo.widget.VEVideoPublishPreviewSurfaceView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class RecommendCoverTaskObserver implements LifecycleEventObserver {
    public final VideoPublishEditModel a;
    public final Function0<Unit> b;
    public final Function1<RecommendCoverBean, Unit> c;
    public final ChooseCoverVideoPlayerController d;
    public volatile boolean e;

    public final void LIZ(LifecycleOwner lifecycleOwner) {
        if (!this.e) {
            this.e = true;
            lifecycleOwner.getLifecycle().removeObserver(this);
            this.d.LJIIIZ().LJ();
        }
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner owner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(event, "event");
        if (owner instanceof C0TH7) {
            Fragment fragment = (Fragment) owner;
            if (fragment.getContext() != null) {
                int i = C277690Ank.LIZ[event.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        return;
                    }
                    LIZ(owner);
                    return;
                }
                ChooseCoverVideoPlayerController chooseCoverVideoPlayerController = this.d;
                Context contextRequireContext = fragment.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                chooseCoverVideoPlayerController.LJ(contextRequireContext, owner, this.a);
                C0S1E c0s1eLJIIIZ = this.d.LJIIIZ();
                Context contextRequireContext2 = fragment.requireContext();
                Context contextRequireContext3 = fragment.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
                c0s1eLJIIIZ.LIZJ(contextRequireContext2, owner, new VEVideoPublishPreviewSurfaceView(contextRequireContext3));
                ChooseCoverVideoPlayerController chooseCoverVideoPlayerController2 = this.d;
                ALambdaS542S0200000_17 aLambdaS542S0200000_17 = new ALambdaS542S0200000_17(this, owner, 34);
                chooseCoverVideoPlayerController2.getClass();
                chooseCoverVideoPlayerController2.LJIIJ = aLambdaS542S0200000_17;
            }
        }
    }

    public RecommendCoverTaskObserver(VideoPublishEditModel model, AObjectS26S0000000_17 startCallback, AObjectS309S0100000_18 onCoverGenerated) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(startCallback, "startCallback");
        Intrinsics.checkNotNullParameter(onCoverGenerated, "onCoverGenerated");
        this.a = model;
        this.b = startCallback;
        this.c = onCoverGenerated;
        this.d = new ChooseCoverVideoPlayerController(ChooseCoverVideoPlayerController.InitFrom.COVER_GENERATOR);
        C2317371Fga.LJ();
        C715310Ruw.LJ("CoverTaskObserver#init", new ALambdaS848S0100000_17(this, 213));
    }
}
