package com.ss.android.ugc.aweme.teen.detailfeed.mine.work.module.root;

import X.C0XUE;
import X.C2203208dP;
import X.C2203508dS;
import X.C2203608dT;
import X.InterfaceC1312030k8c;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class TeenFeedViewHolderRootLongPressPresent extends QPresenter {
    public final Lazy a = C0XUE.LIZJ(C2203608dT.class, new ALambdaS835S0100000_4(this, 676));

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C2203508dS c2203508dS;
        final Aweme aweme;
        if ((qModel instanceof C2203508dS) && (c2203508dS = (C2203508dS) qModel) != null && (aweme = c2203508dS.a) != null) {
            final LongPressLayout longPressLayout = (LongPressLayout) getQuery().find(R.id.ie6).view();
            C2203208dP.LIZ(longPressLayout, C2203208dP.LIZJ(new ALambdaS888S0100000_4(aweme, 732)));
            longPressLayout.setListener(new InterfaceC1312030k8c() { // from class: X.08dY
                @Override // X.InterfaceC1312030k8c
                public final void LIZ(float f, float f2) {
                    C2203408dR.LIZ(longPressLayout);
                    C2203608dT c2203608dT = (C2203608dT) this.a.getValue();
                    if (c2203608dT != null) {
                        Aweme aweme2 = aweme;
                        Intrinsics.checkNotNullParameter(aweme2, "aweme");
                        c2203608dT.a.setValue(new C2203708dU<>(aweme2, 4));
                    }
                    UiExtKt.LJIJJ(longPressLayout);
                }
            });
        }
    }
}
