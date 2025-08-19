package com.ss.android.ugc.aweme.search.inner;

import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes6.dex */
public final class SearchInnerStayInfoComponent extends AbsFeedComponent {
    public Integer j;
    public long k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public long f12136m;
    public long n;
    public int o;
    public int p;
    public boolean q;
    public long r;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "SearchInnerStayInfoComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPause() {
        super.onPause();
        this.r += System.currentTimeMillis() - this.k;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onResume() {
        super.onResume();
        this.k = System.currentTimeMillis();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x010a  */
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDestroy() {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.inner.SearchInnerStayInfoComponent.onDestroy():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchInnerStayInfoComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.l = "";
        this.p = 1;
        this.q = true;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        super.onPageSelected(i);
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null) {
            Integer num = this.j;
            if (num == null) {
                this.j = Integer.valueOf(i);
                this.l = currentAweme.getAid();
                this.n = this.a.feedPlayerContext().LJIIIIZZ();
                this.o = currentAweme.getAwemeType();
                return;
            }
            int i2 = this.p;
            Intrinsics.checkNotNull(num);
            int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(i2, (i - num.intValue()) + 1);
            this.p = iCoerceAtLeast;
            if (iCoerceAtLeast != 2 || !this.q) {
                return;
            }
            this.q = false;
            this.f12136m = this.r + (System.currentTimeMillis() - this.k);
        }
    }
}
