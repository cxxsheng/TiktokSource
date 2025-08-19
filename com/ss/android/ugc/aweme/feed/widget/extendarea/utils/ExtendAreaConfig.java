package com.ss.android.ugc.aweme.feed.widget.extendarea.utils;

import X.AbstractC924020a2n;
import X.InterfaceC923930a2e;
import android.view.animation.Animation;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewExtendArea;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ExtendAreaConfig {
    public final Function1<PreviewExtendArea, Boolean> LIZ;
    public final AbstractC924020a2n LIZIZ;
    public final InterfaceC923930a2e LIZJ;
    public final Animation LIZLLL;
    public final Animation LJ;
    public final String LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public final Function1<PreviewExtendArea, Boolean> LJIIIZ;

    public ExtendAreaConfig() {
        throw null;
    }

    public static final class Builder {
        public AbstractC924020a2n LIZJ;
        public InterfaceC923930a2e LIZLLL;
        public Animation LJ;
        public Animation LJFF;
        public boolean LJII;
        public boolean LJIIIIZZ;
        public boolean LJIIIZ;
        public Function1<? super PreviewExtendArea, Boolean> LIZ = AFLambdaS380S0000000_22.get$arr$(203);
        public Function1<? super PreviewExtendArea, Boolean> LIZIZ = AFLambdaS380S0000000_22.get$arr$(204);
        public String LJI = "Default";

        public final ExtendAreaConfig LIZ() {
            return new ExtendAreaConfig(this.LIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, this.LIZIZ);
        }

        public final void LIZIZ(Function1 canShow) {
            Intrinsics.checkNotNullParameter(canShow, "canShow");
            this.LIZ = canShow;
        }
    }

    public ExtendAreaConfig(Function1 function1, AbstractC924020a2n abstractC924020a2n, InterfaceC923930a2e interfaceC923930a2e, Animation animation, Animation animation2, String str, boolean z, boolean z2, boolean z3, Function1 function12) {
        this.LIZ = function1;
        this.LIZIZ = abstractC924020a2n;
        this.LIZJ = interfaceC923930a2e;
        this.LIZLLL = animation;
        this.LJ = animation2;
        this.LJFF = str;
        this.LJI = z;
        this.LJII = z2;
        this.LJIIIIZZ = z3;
        this.LJIIIZ = function12;
    }
}
