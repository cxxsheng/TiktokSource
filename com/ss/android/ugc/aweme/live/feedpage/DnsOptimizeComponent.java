package com.ss.android.ugc.aweme.live.feedpage;

import X.InterfaceC1659530tB6;
import Y.ACallableS393S0100000_6;
import bolts.Task;
import com.bytedance.common.utility.Lists;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class DnsOptimizeComponent extends AbsFeedComponent {
    public final List<Aweme> j;
    public boolean k;
    public int l;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "DnsOptimizeComponent";
    }

    public final void LJJZ() {
        if (Lists.isEmpty(this.j)) {
            return;
        }
        Task.callInBackground(new ACallableS393S0100000_6(this, 11));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageScrollStateChanged(int i) {
        if (i == 0) {
            this.k = false;
            this.l = -1;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DnsOptimizeComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = new ArrayList();
        this.l = -1;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onRefreshResult(List<? extends Aweme> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        ((ArrayList) this.j).clear();
        ((ArrayList) this.j).addAll(list);
        LJJZ();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        super.onPageSelected(i);
        if (!Lists.isEmpty(this.j) && getCurrentAweme() != null) {
            if (this.l != 0 || ((ArrayList) this.j).get(0) != getCurrentAweme()) {
                if (this.l == 1) {
                    ArrayList arrayList = (ArrayList) this.j;
                    if (arrayList.get(arrayList.size() - 1) != getCurrentAweme()) {
                        return;
                    }
                } else {
                    return;
                }
            }
            ((ArrayList) this.j).clear();
            int iMax = Math.max(0, i - 6);
            int iMin = Math.min(this.a.feedDataContext().getItemCount(), i + 6);
            if (iMax < iMin) {
                ((ArrayList) this.j).addAll(this.a.feedDataContext().v3().subList(iMax, iMin));
                LJJZ();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJJLIIIJJI(List<? extends Aweme> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        ((ArrayList) this.j).clear();
        int iMax = Math.max(0, LJJLIL() - 6);
        int iMin = Math.min(this.a.feedDataContext().getItemCount(), LJJLIL() + 6);
        if (iMax < iMin) {
            ((ArrayList) this.j).addAll(this.a.feedDataContext().v3().subList(iMax, iMin));
            LJJZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageScrolled(int i, float f, int i2) {
        if (i == LJJLIL()) {
            if (!this.k) {
                this.l = 1;
                this.k = true;
                return;
            }
            return;
        }
        if (this.k) {
            return;
        }
        this.l = 0;
        this.k = true;
    }
}
