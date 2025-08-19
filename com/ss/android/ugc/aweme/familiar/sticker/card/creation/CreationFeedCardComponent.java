package com.ss.android.ugc.aweme.familiar.sticker.card.creation;

import X.AbstractC1676830td0;
import X.C1023090cca;
import X.InterfaceC1659530tB6;
import X.InterfaceC1677010tdI;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class CreationFeedCardComponent extends AbstractC1676830td0 {
    public final InterfaceC1659530tB6 b;
    public final Lazy c;
    public boolean d;

    public CreationFeedCardComponent(InterfaceC1659530tB6 feedContext) {
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.b = feedContext;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 267));
    }

    @Override // X.AbstractC1676830td0
    public void onRecommendRefreshResult(C1023090cca refreshInfo) {
        Intrinsics.checkNotNullParameter(refreshInfo, "refreshInfo");
        super.onRecommendRefreshResult(refreshInfo);
        InterfaceC1677010tdI interfaceC1677010tdI = (InterfaceC1677010tdI) this.c.getValue();
        if (interfaceC1677010tdI != null) {
            interfaceC1677010tdI.LIZ(refreshInfo.LIZ);
        }
    }

    @Override // X.AbstractC1676830td0
    public void handleLoadMore(List<? extends Aweme> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        super.handleLoadMore(list, z);
        if ((list.size() > 1 || !z) && this.d) {
            InterfaceC1677010tdI interfaceC1677010tdI = (InterfaceC1677010tdI) this.c.getValue();
            if (interfaceC1677010tdI != null) {
                interfaceC1677010tdI.LIZ(list);
            }
            this.d = false;
        }
    }

    @Override // X.AbstractC1676830td0
    public void handleRefreshResult(List<? extends Aweme> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        super.handleRefreshResult(list, z);
        if (list.size() <= 1 && z) {
            this.d = true;
            return;
        }
        InterfaceC1677010tdI interfaceC1677010tdI = (InterfaceC1677010tdI) this.c.getValue();
        if (interfaceC1677010tdI != null) {
            interfaceC1677010tdI.LIZ(list);
        }
    }
}
