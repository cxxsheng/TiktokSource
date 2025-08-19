package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.pad.managers.v2;

import X.InterfaceC1659530tB6;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class FeedAutoPlayV2Component extends AbsFeedComponent {
    public Observer<BreakPointUpdate> j;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FeedAutoPlayV2Component";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        Observer<BreakPointUpdate> observer = this.j;
        if (observer != null) {
            DuxWindowAdaptManager.INSTANCE.getClass();
            DuxWindowAdaptManager.LJIJ(observer);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedAutoPlayV2Component(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0018  */
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r3, android.os.Bundle r4) {
        /*
            r2 = this;
            androidx.fragment.app.Fragment r0 = r2.getFragment()
            boolean r0 = r0 instanceof X.C1BXO
            if (r0 == 0) goto L18
            X.1BSL r1 = com.ss.android.ugc.aweme.ability.EzHomePage.getIMPFPageAbility()
            if (r1 == 0) goto L2d
            java.lang.String r0 = "homepage_familiar"
            X.13u2 r0 = r1.zi0(r0)
        L14:
            boolean r0 = r0 instanceof X.C1BTI
            if (r0 != 0) goto L20
        L18:
            androidx.fragment.app.Fragment r0 = r2.getFragment()
            boolean r0 = r0 instanceof X.InterfaceC1688750twE
            if (r0 == 0) goto L2c
        L20:
            boolean r0 = com.ss.android.ugc.aweme.feed.pad.exp.FeedLargeScreenAdaption.LIZJ()
            if (r0 == 0) goto L2c
            com.ss.android.ugc.aweme.compat.nullable.Observer r0 = com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.pad.managers.v2.LargeScreenRightSizeHelper.LIZ(r3)
            r2.j = r0
        L2c:
            return
        L2d:
            r0 = 0
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.pad.managers.v2.FeedAutoPlayV2Component.onViewCreated(android.view.View, android.os.Bundle):void");
    }
}
