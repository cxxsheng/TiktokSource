package com.ss.android.ugc.aweme.hotspot.fop.hotspot;

import X.AbstractC1320230kLq;
import X.C1320040kLX;
import X.C1320360kM3;
import Y.AConsumerS115S0100000_28;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS129S0101000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class HotSpotNormalVideoNode extends AbstractC1320230kLq {
    public final String LJIIL;
    public final String LJIILIIL;
    public final String LJIILJJIL;
    public final C1320360kM3 LJIILL;

    @Override // X.AbstractC1320090kLc
    public final int LJ() {
        return 1;
    }

    @Override // X.AbstractC1320090kLc
    public final Object LIZ() {
        return this.LJIILL;
    }

    @Override // X.AbstractC1320090kLc
    public final String LIZLLL() {
        return C1320040kLX.LIZIZ(this.LJIIL, this.LJIILIIL);
    }

    @Override // X.AbstractC1320090kLc
    public final Disposable LJII(int i) {
        return Observable.just("").subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS129S0101000_28(this, i, 6), 54));
    }

    public HotSpotNormalVideoNode(String word, String str, String itemIds) {
        Intrinsics.checkNotNullParameter(word, "word");
        Intrinsics.checkNotNullParameter(itemIds, "itemIds");
        this.LJIIL = word;
        this.LJIILIIL = str;
        this.LJIILJJIL = itemIds;
        this.LJIILL = new C1320360kM3(word, null, null, 14);
    }
}
