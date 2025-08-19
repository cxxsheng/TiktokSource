package com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask;

import X.AbstractC21338218Vt;
import X.C18Y5;
import X.C18Y7;
import X.ViewTreeObserverOnPreDrawListenerC21345718Yq;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class TopViewMaskManager {
    public final AwemeSplashMask LIZ;
    public final Aweme LIZIZ;
    public final IFeedViewHolder LIZJ;
    public final ViewGroup LIZLLL;
    public final Fragment LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;

    public final C18Y5 LIZ() {
        return (C18Y5) this.LJIIIZ.getValue();
    }

    public final void LIZIZ(boolean z) {
        AwemeSplashBottomLayerManager awemeSplashBottomLayerManager = (AwemeSplashBottomLayerManager) this.LJI.getValue();
        C18Y7 c18y7 = (C18Y7) awemeSplashBottomLayerManager.LIZJ.getValue();
        ViewTreeObserverOnPreDrawListenerC21345718Yq viewTreeObserverOnPreDrawListenerC21345718Yq = c18y7.LIZIZ;
        if (viewTreeObserverOnPreDrawListenerC21345718Yq != null) {
            viewTreeObserverOnPreDrawListenerC21345718Yq.LIZJ();
        }
        c18y7.LIZIZ = null;
        awemeSplashBottomLayerManager.LIZLLL = null;
        AbstractC21338218Vt abstractC21338218Vt = (AbstractC21338218Vt) this.LJFF.getValue();
        if (abstractC21338218Vt != null) {
            abstractC21338218Vt.LJIIIZ(LIZ(), z);
        }
    }

    public TopViewMaskManager(AwemeSplashMask maskView, Aweme aweme, IFeedViewHolder viewHolder, ViewGroup viewHolderView, Fragment feedItemFragment) {
        Intrinsics.checkNotNullParameter(maskView, "maskView");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(viewHolderView, "viewHolderView");
        Intrinsics.checkNotNullParameter(feedItemFragment, "feedItemFragment");
        this.LIZ = maskView;
        this.LIZIZ = aweme;
        this.LIZJ = viewHolder;
        this.LIZLLL = viewHolderView;
        this.LJ = feedItemFragment;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.LJFF = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS871S0100000_40(this, 7));
        this.LJI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS875S0100000_44(this, 15));
        this.LJII = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS875S0100000_44(this, 16));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS342S0000000_44.get$arr$(54));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS875S0100000_44(this, 17));
    }
}
