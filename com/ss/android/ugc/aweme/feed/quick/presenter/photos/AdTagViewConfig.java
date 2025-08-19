package com.ss.android.ugc.aweme.feed.quick.presenter.photos;

import android.content.Context;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class AdTagViewConfig extends TagViewConfig {
    public final float LJIILIIL;
    public final float LJIILJJIL;
    public boolean LJIILL;
    public final Lazy LJIILLIIL;
    public final Lazy LJIIZILJ;
    public final Lazy LJIJ;
    public final Lazy LJIJI;
    public final Lazy LJIJJ;
    public final Lazy LJIJJLI;
    public final Lazy LJIL;
    public final Lazy LJJ;

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.photos.TagViewConfig
    public final float LJI() {
        return this.LJIILIIL;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.photos.TagViewConfig
    public final float LJII() {
        return this.LJIILJJIL;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.photos.TagViewConfig
    public final boolean LJIIJJI() {
        return this.LJIILL;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.photos.TagViewConfig
    public final float LIZIZ() {
        return ((Number) this.LJIJI.getValue()).floatValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.photos.TagViewConfig
    public final float LIZJ() {
        return ((Number) this.LJIJJ.getValue()).floatValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.photos.TagViewConfig
    public final float LIZLLL() {
        return ((Number) this.LJIJ.getValue()).floatValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.photos.TagViewConfig
    public final float LJ() {
        return ((Number) this.LJIJJLI.getValue()).floatValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.photos.TagViewConfig
    public final float LJFF() {
        return ((Number) this.LJIL.getValue()).floatValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.photos.TagViewConfig
    public final int LJIIIIZZ() {
        return ((Number) this.LJIIZILJ.getValue()).intValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.photos.TagViewConfig
    public final int LJIIIZ() {
        return ((Number) this.LJIILLIIL.getValue()).intValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.photos.TagViewConfig
    public final int LJIIJ() {
        return ((Number) this.LJJ.getValue()).intValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.photos.TagViewConfig
    public final void LJIIL(boolean z) {
        this.LJIILL = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdTagViewConfig(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.LJIILIIL = 13.0f;
        this.LJIILJJIL = 13.0f;
        this.LJIILL = true;
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 417));
        this.LJIIZILJ = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 416));
        this.LJIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 413));
        this.LJIJI = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 411));
        this.LJIJJ = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 412));
        this.LJIJJLI = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 414));
        this.LJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 415));
        this.LJJ = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 418));
    }
}
