package com.ss.android.ugc.aweme.live.extend;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.quick.uimodule.action.BottomActionViewPriority;
import com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionClientModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;

/* loaded from: classes16.dex */
public final class FeedLiveBottomExtendModule extends FeedBottomActionClientModule {
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(915));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(916));

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionBaseModule, X.InterfaceC816750VuA
    public final int LJIILL() {
        return 33;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionClientModule
    public final int LJJIJIIJI() {
        return R.layout.__res_0x7f0d091d;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedLiveBottomExtendModule";
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        int i = BottomActionViewPriority.LIZ;
        return BottomActionViewPriority.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionBaseModule
    public final QIPresenter LJJIIZI() {
        return (QIPresenter) this.d.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0022 A[PHI: r0
      0x0022: PHI (r0v7 java.lang.String) = (r0v4 java.lang.String), (r0v8 java.lang.String) binds: [B:10:0x0020, B:8:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionBaseModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJIJ(com.ss.android.ugc.aweme.kiwi.model.QModel r4) {
        /*
            r3 = this;
            boolean r0 = r4 instanceof com.ss.android.ugc.aweme.feed.model.VideoItemParams
            r2 = 0
            if (r0 == 0) goto L2b
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r4 = (com.ss.android.ugc.aweme.feed.model.VideoItemParams) r4
        L7:
            X.0aQv r0 = com.ss.android.ugc.aweme.live.extend.FeedLiveBottomExtendPresenter.C
            kotlin.Lazy r0 = r3.c
            java.lang.Object r1 = r0.getValue()
            com.bytedance.keva.Keva r1 = (com.bytedance.keva.Keva) r1
            java.lang.String r0 = "<get-keva>(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            if (r4 == 0) goto L1e
            java.lang.String r0 = r4.getEventType()
            if (r0 != 0) goto L22
        L1e:
            java.lang.String r0 = ""
            if (r4 == 0) goto L26
        L22:
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r4.getAweme()
        L26:
            boolean r0 = X.C939080aR5.LIZIZ(r1, r0, r2)
            return r0
        L2b:
            r4 = r2
            goto L7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.extend.FeedLiveBottomExtendModule.LJJIJ(com.ss.android.ugc.aweme.kiwi.model.QModel):boolean");
    }
}
