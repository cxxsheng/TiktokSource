package com.ss.android.ugc.aweme.hotspot.fop.hotspot;

import X.AbstractC1320230kLq;
import X.C1320040kLX;
import X.C1320360kM3;
import X.InterfaceC1319930kLM;
import Y.AConsumerS115S0100000_28;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS129S0101000_28;

/* loaded from: classes22.dex */
public final class HotSpotConfigNode extends AbstractC1320230kLq {
    public final InterfaceC1319930kLM LJIIL;
    public final String LJIILIIL;
    public final String LJIILJJIL;
    public final HotSearchItem LJIILL;

    @Override // X.AbstractC1320090kLc
    public final int LJ() {
        return 0;
    }

    @Override // X.AbstractC1320090kLc
    public final String LIZLLL() {
        return C1320040kLX.LIZIZ(this.LJIILIIL, null);
    }

    @Override // X.AbstractC1320090kLc
    /* renamed from: LJIIIIZZ, reason: merged with bridge method [inline-methods] */
    public final C1320360kM3 LIZ() {
        return new C1320360kM3(this.LJIILIIL, null, this.LJIILL, 8);
    }

    @Override // X.AbstractC1320090kLc
    public final Disposable LJII(int i) {
        return Observable.just("").subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS129S0101000_28(this, i, 2), 50));
    }

    public HotSpotConfigNode(InterfaceC1319930kLM interfaceC1319930kLM, String str, String str2, HotSearchItem hotSearchItem) {
        this.LJIIL = interfaceC1319930kLM;
        this.LJIILIIL = str;
        this.LJIILJJIL = str2;
        this.LJIILL = hotSearchItem;
    }
}
