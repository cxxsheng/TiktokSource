package com.ss.android.ugc.aweme.hotspot.fop.hotspot;

import X.AbstractC1320090kLc;
import X.C1320040kLX;
import X.C1320470kME;
import X.C1320520kMJ;
import Y.AConsumerS115S0100000_28;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import com.ss.android.ugc.aweme.hotspot.data.HotSpotRequestType;
import com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotMainViewModel;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS129S0101000_28;
import kotlin.jvm.internal.ALambdaS78S0201000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class HotSpotHiddenVideoNode extends HotSpotNode {
    @Override // com.ss.android.ugc.aweme.hotspot.fop.hotspot.HotSpotNode, X.AbstractC1320090kLc
    public final AbstractC1320090kLc LIZIZ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.hotspot.fop.hotspot.HotSpotNode, X.AbstractC1320090kLc
    public final int LJ() {
        return 3;
    }

    @Override // com.ss.android.ugc.aweme.hotspot.fop.hotspot.HotSpotNode, X.AbstractC1320090kLc
    public final boolean LJFF() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.hotspot.fop.hotspot.HotSpotNode
    public final C1320520kMJ LJIIIIZZ() {
        return new C1320520kMJ(this.LIZ.LIZIZ, HotSpotRequestType.HIDDEN_VIDEO, 4);
    }

    @Override // com.ss.android.ugc.aweme.hotspot.fop.hotspot.HotSpotNode, X.AbstractC1320090kLc
    public final String LIZLLL() {
        String word;
        HotSearchItem hotSearchItem = this.LJIIL;
        if (hotSearchItem == null) {
            return "";
        }
        String word2 = hotSearchItem.getWord();
        HotSearchItem parentWord = hotSearchItem.getParentWord();
        if (parentWord != null) {
            word = parentWord.getWord();
        } else {
            word = null;
        }
        return C1320040kLX.LIZIZ(word2, word);
    }

    @Override // com.ss.android.ugc.aweme.hotspot.fop.hotspot.HotSpotNode, X.AbstractC1320090kLc
    public final Disposable LJII(int i) {
        return C1320470kME.LIZ(LJIIIZ(i)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS78S0201000_28(this, LJIIIZ(i), i, 2), 51), new AConsumerS115S0100000_28((Function1) new ALambdaS129S0101000_28(this, i, 3), 51));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotSpotHiddenVideoNode(HotSearchItem item, HotSpotMainViewModel mainViewModel) {
        super(item, mainViewModel);
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(mainViewModel, "mainViewModel");
    }
}
