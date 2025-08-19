package com.ss.android.ugc.aweme.aggregation.component;

import X.C03I5;
import X.C03I6;
import X.C1328480kZ9;
import X.C21629519e6;
import X.InterfaceC1657860t8P;
import X.InterfaceC1659530tB6;
import X.InterfaceC1659860tBd;
import X.InterfaceC1669210tQi;
import X.InterfaceC1670850tTM;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedAggregatedBizComponent extends AbsFeedComponent {
    public final Lazy j;
    public final C03I5 k;
    public final C03I6 l;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FeedAggregatedBizComponent";
    }

    public final boolean LJJZ() {
        int iO90;
        Aweme awemeLIZIZ = this.a.feedDataContext().LIZIZ(LJJLIL());
        if (C21629519e6.LJJLIIIJLJLI(awemeLIZIZ)) {
            InterfaceC1657860t8P interfaceC1657860t8P = (InterfaceC1657860t8P) this.j.getValue();
            if (interfaceC1657860t8P != null) {
                int iVq = interfaceC1657860t8P.Vq(awemeLIZIZ);
                InterfaceC1657860t8P interfaceC1657860t8P2 = (InterfaceC1657860t8P) this.j.getValue();
                if (interfaceC1657860t8P2 != null) {
                    iO90 = interfaceC1657860t8P2.o90(awemeLIZIZ);
                } else {
                    iO90 = 0;
                }
                if (iVq != iO90 - 1) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.03I5] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.03I6] */
    public FeedAggregatedBizComponent(InterfaceC1659530tB6 context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 99));
        this.k = new InterfaceC1659860tBd() { // from class: X.03I5
            @Override // X.InterfaceC1659860tBd
            public final boolean canMoveToNext() {
                return this.LIZ.LJJZ();
            }
        };
        this.l = new InterfaceC1670850tTM() { // from class: X.03I6
            @Override // X.InterfaceC1670850tTM
            public final boolean canMoveToNext() {
                return this.LIZ.LJJZ();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        Fragment fragment = getFragment();
        if (fragment != null && fragment.isAdded()) {
            InterfaceC1669210tQi interfaceC1669210tQiLIZ = C1328480kZ9.LIZ(fragment);
            interfaceC1669210tQiLIZ.LIZIZ(InterfaceC1659860tBd.class, this.k);
            interfaceC1669210tQiLIZ.LIZIZ(InterfaceC1670850tTM.class, this.l);
        }
    }
}
