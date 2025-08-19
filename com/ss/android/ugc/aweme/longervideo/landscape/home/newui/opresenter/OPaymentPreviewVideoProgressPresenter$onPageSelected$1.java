package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter;

import X.C1693090u3E;
import X.C1697760uAl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes15.dex */
public /* synthetic */ class OPaymentPreviewVideoProgressPresenter$onPageSelected$1 extends FunctionReferenceImpl implements Function1<Aweme, Boolean> {
    public OPaymentPreviewVideoProgressPresenter$onPageSelected$1(Object obj) {
        super(1, obj, OPaymentPreviewVideoProgressPresenter.class, "isAwemePaid", "isAwemePaid(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(Aweme aweme) {
        boolean zLJIIJ;
        this.receiver.getClass();
        if (aweme != null) {
            if (C1697760uAl.LIZIZ.LJIILIIL(aweme)) {
                zLJIIJ = aweme.isPaidSeries();
            } else {
                zLJIIJ = C1693090u3E.LJIIJ(aweme);
            }
        } else {
            zLJIIJ = false;
        }
        return Boolean.valueOf(zLJIIJ);
    }
}
