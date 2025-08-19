package com.ss.android.ugc.aweme.hotspot.quick.presenter;

import X.AbstractC1319510kKg;
import X.C03LP;
import X.C1070900drh;
import X.C1319820kLB;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotMainViewModel;
import com.ss.android.ugc.aweme.search.model.HotSpotParam;
import kotlin.jvm.internal.ALambdaS106S0400000_28;
import kotlin.jvm.internal.ALambdaS251S0300000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class HotSpotDetailScrollListPresenter extends AbstractC1319510kKg {
    public HotSpotParam a;
    public boolean b;

    public final HotSpotParam W() {
        HotSpotParam hotSpotParam = this.a;
        if (hotSpotParam != null) {
            return hotSpotParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException("hotSpotParam");
        return null;
    }

    @Override // X.AbstractC1319510kKg
    public final void U(C1319820kLB hotSpotDetailPageContext) {
        Intrinsics.checkNotNullParameter(hotSpotDetailPageContext, "hotSpotDetailPageContext");
        FragmentActivity fragmentActivity = hotSpotDetailPageContext.b;
        Intrinsics.checkNotNull(fragmentActivity);
        HotSpotParam hotSpotParamLIZ = C1070900drh.LIZ(fragmentActivity);
        Intrinsics.checkNotNullParameter(hotSpotParamLIZ, "<set-?>");
        this.a = hotSpotParamLIZ;
        HotSpotMainViewModel hotSpotMainViewModel = hotSpotDetailPageContext.f;
        hotSpotDetailPageContext.g.s.observe(hotSpotDetailPageContext.a.getViewLifecycleOwner(), new C03LP(new ALambdaS106S0400000_28(hotSpotDetailPageContext, this, hotSpotMainViewModel, hotSpotDetailPageContext.h, 2)));
        hotSpotDetailPageContext.g.u.observe(hotSpotDetailPageContext.a.getViewLifecycleOwner(), new C03LP(new ALambdaS251S0300000_28(hotSpotDetailPageContext, this, hotSpotMainViewModel, 10)));
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x007d A[PHI: r4
      0x007d: PHI (r4v4 java.lang.String) = (r4v1 java.lang.String), (r4v5 java.lang.String) binds: [B:39:0x007b, B:37:0x0077] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00aa A[PHI: r4
      0x00aa: PHI (r4v2 java.lang.String) = (r4v1 java.lang.String), (r4v4 java.lang.String) binds: [B:39:0x007b, B:41:0x0081] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.AbstractC1320230kLq V(com.ss.android.ugc.aweme.discover.model.HotSearchItem r8, com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotMainViewModel r9) {
        /*
            r7 = this;
            if (r8 == 0) goto L29
            int r2 = r8.getTimeLineItemType()
        L6:
            X.0kLM r0 = r9.A
            r4 = 1
            r3 = 0
            if (r0 == 0) goto L27
            r0.LJI()
            r0 = 1
        L10:
            r6 = 0
            if (r0 == 0) goto L32
            com.ss.android.ugc.aweme.hotspot.fop.hotspot.HotSpotConfigNode r5 = new com.ss.android.ugc.aweme.hotspot.fop.hotspot.HotSpotConfigNode
            X.0kLM r1 = r9.A
            if (r8 == 0) goto L25
            java.lang.String r0 = r8.getWord()
            java.lang.String r6 = r8.getSentenceId()
        L21:
            r5.<init>(r1, r0, r6, r8)
            return r5
        L25:
            r0 = r6
            goto L21
        L27:
            r0 = 0
            goto L10
        L29:
            com.ss.android.ugc.aweme.search.model.HotSpotParam r0 = r7.W()
            int r2 = r0.getTimeLineItemType()
            goto L6
        L32:
            com.ss.android.ugc.aweme.search.model.HotSpotParam r0 = r7.W()
            boolean r0 = X.C786970UnE.LIZ(r0)
            if (r0 == 0) goto L69
            if (r8 == 0) goto L67
            java.lang.String r1 = r8.getWord()
        L42:
            com.ss.android.ugc.aweme.search.model.HotSpotParam r0 = r7.W()
            java.lang.String r0 = r0.getKeyword()
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto L69
            com.ss.android.ugc.aweme.hotspot.fop.hotspot.HotSearchNode r5 = new com.ss.android.ugc.aweme.hotspot.fop.hotspot.HotSearchNode
            com.ss.android.ugc.aweme.feed.param.FeedParam r2 = r9.j
            com.ss.android.ugc.aweme.search.model.HotSpotParam r1 = r9.bl1()
            if (r8 == 0) goto L61
            boolean r0 = r8.isOtherSpot()
            if (r0 != r4) goto L61
            r3 = 1
        L61:
            r0 = r3 ^ 1
            r5.<init>(r2, r1, r0)
            return r5
        L67:
            r1 = r6
            goto L42
        L69:
            boolean r0 = r9.f10430m
            if (r0 == 0) goto Lac
            if (r2 != 0) goto Lac
            com.ss.android.ugc.aweme.hotspot.fop.hotspot.HotSpotNormalVideoNode r5 = new com.ss.android.ugc.aweme.hotspot.fop.hotspot.HotSpotNormalVideoNode
            if (r8 == 0) goto L79
            java.lang.String r4 = r8.getWord()
            if (r4 != 0) goto L7d
        L79:
            java.lang.String r4 = ""
            if (r8 == 0) goto Laa
        L7d:
            com.ss.android.ugc.aweme.discover.model.HotSearchItem r0 = r8.getParentWord()
            if (r0 == 0) goto Laa
            java.lang.String r3 = r0.getWord()
        L87:
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            r0 = 91
            r2.append(r0)
            if (r8 == 0) goto L9a
            long r0 = r8.getTimeLineItemAwemeId()
            java.lang.Long r6 = java.lang.Long.valueOf(r0)
        L9a:
            r2.append(r6)
            r0 = 93
            r2.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            r5.<init>(r4, r3, r0)
            return r5
        Laa:
            r3 = r6
            goto L87
        Lac:
            com.ss.android.ugc.aweme.hotspot.fop.hotspot.HotSpotNode r5 = new com.ss.android.ugc.aweme.hotspot.fop.hotspot.HotSpotNode
            if (r8 != 0) goto Lb5
            com.ss.android.ugc.aweme.discover.model.HotSearchItem r8 = new com.ss.android.ugc.aweme.discover.model.HotSearchItem
            r8.<init>()
        Lb5:
            r5.<init>(r8, r9)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.hotspot.quick.presenter.HotSpotDetailScrollListPresenter.V(com.ss.android.ugc.aweme.discover.model.HotSearchItem, com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotMainViewModel):X.0kLq");
    }
}
