package com.bytedance.ies.ugc.aweme.photos.detail.flow.page.related_recommend;

import X.C03IW;
import X.C1071660dsv;
import X.C1B8J;
import android.os.Bundle;
import android.view.View;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import kotlin.jvm.internal.ALambdaS499S0200000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class RelatedRecUIComponent extends C1B8J {
    public final C1071660dsv b;

    public RelatedRecUIComponent(C1071660dsv rootPageVM) {
        Intrinsics.checkNotNullParameter(rootPageVM, "rootPageVM");
        this.b = rootPageVM;
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        SmartRefreshLayout smartRefreshLayout = LJIILIIL().getViewContext().LIZIZ;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.F = true;
            smartRefreshLayout.W = true;
            smartRefreshLayout.G = true;
            this.b.F.LIZLLL(LJIILIIL().getFragment(), new C03IW(new ALambdaS499S0200000_26(smartRefreshLayout, this, 5)));
        }
    }
}
