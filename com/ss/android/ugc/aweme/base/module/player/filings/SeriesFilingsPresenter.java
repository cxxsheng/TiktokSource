package com.ss.android.ugc.aweme.base.module.player.filings;

import X.C0Y9S;
import X.C860990XjK;
import X.C861310Xjq;
import X.C861320Xjr;
import X.C865370XqO;
import X.InterfaceC872350Y3y;
import Y.AObjectS159S0100000_21;
import android.widget.TextView;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.discover.series.SeriesFilingsExperiment;
import com.ss.android.ugc.aweme.discover.series.SeriesFilingsHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.jvm.internal.ALambdaS494S0200000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SeriesFilingsPresenter extends SearchBasePresenter {
    public final SeriesFilingsHolder i = new SeriesFilingsHolder();
    public final AObjectS159S0100000_21 j = new AObjectS159S0100000_21(this, 83);
    public final AObjectS159S0100000_21 k = new AObjectS159S0100000_21(this, 82);
    public final AObjectS159S0100000_21 l = new AObjectS159S0100000_21(this, 84);

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void X() {
        QLiveData<Boolean> qLiveData;
        QLiveData<C860990XjK> qLiveData2;
        QLiveData<C860990XjK> qLiveData3;
        super.X();
        C865370XqO c865370XqOU = U();
        if (c865370XqOU != null && (qLiveData3 = c865370XqOU.h) != null) {
            qLiveData3.observe(getQContext().lifecycleOwner(), this.j);
        }
        C865370XqO c865370XqOU2 = U();
        if (c865370XqOU2 != null && (qLiveData2 = c865370XqOU2.e) != null) {
            qLiveData2.observe(getQContext().lifecycleOwner(), this.k);
        }
        C865370XqO c865370XqOU3 = U();
        if (c865370XqOU3 != null && (qLiveData = c865370XqOU3.K) != null) {
            qLiveData.observe(getQContext().lifecycleOwner(), this.l);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Y(SearchCardParams model) {
        C0Y9S c0y9s;
        Intrinsics.checkNotNullParameter(model, "model");
        TextView textView = (TextView) getQuery().viewNullable();
        if (SeriesFilingsExperiment.LIZ()) {
            Aweme aweme = model.f8617m;
            final ALambdaS494S0200000_21 aLambdaS494S0200000_21 = new ALambdaS494S0200000_21(this, textView, 1);
            if (aweme != null && aweme.isBrief) {
                C861320Xjr c861320XjrLIZ = C861310Xjq.LIZ(getQContext().context());
                if (c861320XjrLIZ != null && (c0y9s = c861320XjrLIZ.a) != null) {
                    c0y9s.LIZJ(getQContext().getUiManager().rootView(), new InterfaceC872350Y3y<Aweme>() { // from class: X.0Xjv
                        @Override // X.InterfaceC872350Y3y
                        public final void LJI(Aweme data) {
                            Intrinsics.checkNotNullParameter(data, "data");
                            aLambdaS494S0200000_21.invoke(data);
                        }
                    }, aweme.fp);
                    return;
                }
                return;
            }
            aLambdaS494S0200000_21.invoke(aweme);
        }
    }
}
