package com.ss.ugc.aweme.visitor.impl;

import X.C1025120cfr;
import X.C1328330kYu;
import X.C1328480kZ9;
import X.C818150VwQ;
import X.InterfaceC1328530kZE;
import X.InterfaceC1669210tQi;
import X.InterfaceC860503Hs;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;

/* loaded from: classes22.dex */
public final class VisitorFeedDiggExtensionPresenter extends C818150VwQ {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(712));

    @Override // X.C818150VwQ
    public final void unBindSafe() {
        C1025120cfr c1025120cfr;
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null) {
            InterfaceC1669210tQi interfaceC1669210tQiLIZ = C1328480kZ9.LIZ(c1025120cfr);
            if (C1328330kYu.LIZIZ.LJ()) {
                interfaceC1669210tQiLIZ.LIZLLL(InterfaceC1328530kZE.class, (InterfaceC860503Hs) this.a.getValue());
            }
        }
        super.unBindSafe();
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        C1025120cfr c1025120cfr;
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null) {
            InterfaceC1669210tQi interfaceC1669210tQiLIZ = C1328480kZ9.LIZ(c1025120cfr);
            if (C1328330kYu.LIZIZ.LJ()) {
                interfaceC1669210tQiLIZ.LIZIZ(InterfaceC1328530kZE.class, (InterfaceC860503Hs) this.a.getValue());
            }
        }
        super.onBindSafe(qModel);
    }
}
