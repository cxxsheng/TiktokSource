package com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.c2feed;

import X.AbstractC2204171B8i;
import X.C1BGL;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;

/* loaded from: classes42.dex */
public final class DppCardValidShowMobPresenter extends AbstractC2204171B8i {
    public C1BGL a;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 444));

    @Override // X.AbstractC2204171B8i
    public final void onViewRecycled() {
        C1BGL c1bgl = this.a;
        if (c1bgl != null) {
            c1bgl.LJIIIZ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00e6  */
    @Override // X.AbstractC2204171B8i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindData(com.ss.android.ugc.aweme.feed.model.Aweme r8) {
        /*
            r7 = this;
            java.lang.String r0 = "aweme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2CardContext r0 = r7.getCardContext()
            r0.LIZ()
            com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2CardContext r0 = r7.getCardContext()
            android.view.View r6 = r0.k
            if (r6 == 0) goto L92
            com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2CardContext r0 = r7.getCardContext()
            int r1 = r0.LIZ()
            r0 = 4
            java.lang.String r5 = "requireActivity(...)"
            java.lang.String r2 = "DppCardValidShow"
            if (r1 >= r0) goto L93
            kotlin.Lazy r0 = r7.b
            java.lang.Object r0 = r0.getValue()
            X.1B8d r0 = (X.C2204121B8d) r0
            kotlin.jvm.functions.Function0<com.bytedance.ies.sight.SightBuilder> r0 = r0.LIZ
            if (r0 == 0) goto Le6
            java.lang.Object r4 = r0.invoke()
            com.bytedance.ies.sight.SightBuilder r4 = (com.bytedance.ies.sight.SightBuilder) r4
            if (r4 == 0) goto Le6
            X.1BDY r0 = new X.1BDY
            r0.<init>()
            r4.repeatId(r0)
            r0 = 1061997773(0x3f4ccccd, float:0.8)
            r4.minVisiblePercent(r0)
            r0 = 1045220557(0x3e4ccccd, float:0.2)
            r4.minInvisiblePercent(r0)
            r0 = 400(0x190, double:1.976E-321)
            r4.minDuration(r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r2)
            X.0ME3 r0 = r7.getPageContext()
            int r0 = r0.hashCode()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r4.groupId(r0)
            r0 = 1
            r3 = 0
            r1 = 0
            r4.sightAppState(r1, r0, r3)
            X.0ME3 r0 = r7.getPageContext()
            androidx.fragment.app.Fragment r0 = r0.getFragment()
            androidx.fragment.app.FragmentActivity r0 = r0.requireActivity()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r5)
            r4.sightActivityState(r0, r3, r1)
            X.1BGL r1 = r4.build(r6)
        L86:
            r7.a = r1
            if (r1 == 0) goto L92
            X.1BDB r0 = new X.1BDB
            r0.<init>()
            r1.LIZLLL(r0)
        L92:
            return
        L93:
            kotlin.Lazy r0 = r7.b
            java.lang.Object r0 = r0.getValue()
            X.1B8d r0 = (X.C2204121B8d) r0
            kotlin.jvm.functions.Function0<com.bytedance.ies.sight.SightBuilder> r0 = r0.LIZ
            if (r0 == 0) goto Le6
            java.lang.Object r4 = r0.invoke()
            com.bytedance.ies.sight.SightBuilder r4 = (com.bytedance.ies.sight.SightBuilder) r4
            if (r4 == 0) goto Le6
            X.1BDW r0 = new X.1BDW
            r0.<init>()
            r4.repeatId(r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r2)
            X.0ME3 r0 = r7.getPageContext()
            int r0 = r0.hashCode()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r4.groupId(r0)
            r0 = 1
            r3 = 0
            r1 = 0
            r4.sightAppState(r1, r0, r3)
            X.0ME3 r0 = r7.getPageContext()
            androidx.fragment.app.Fragment r0 = r0.getFragment()
            androidx.fragment.app.FragmentActivity r0 = r0.requireActivity()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r5)
            r4.sightActivityState(r0, r3, r1)
            X.1BGL r1 = r4.build(r6)
            goto L86
        Le6:
            r1 = 0
            goto L86
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.c2feed.DppCardValidShowMobPresenter.onBindData(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }
}
