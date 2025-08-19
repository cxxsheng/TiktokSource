package com.ss.android.ugc.aweme.feed.quick.uimodule;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionClientModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

/* loaded from: classes36.dex */
public final class FeedLiveReserveTimeModule extends FeedBottomActionClientModule {
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(435));

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionBaseModule, X.InterfaceC816750VuA
    public final int LJIILL() {
        return 28;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionClientModule
    public final int LJJIJIIJI() {
        return R.layout.__res_0x7f0d091f;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedLiveReserveTimeModule";
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        return 9490;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionBaseModule
    public final QIPresenter LJJIIZI() {
        return (QIPresenter) this.c.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0063  */
    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionBaseModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJIJ(com.ss.android.ugc.aweme.kiwi.model.QModel r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.feed.model.VideoItemParams
            r7 = 0
            if (r0 == 0) goto L73
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r10 = (com.ss.android.ugc.aweme.feed.model.VideoItemParams) r10
            if (r10 == 0) goto L73
            java.lang.String r3 = r10.getEventType()
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = r10.getAweme()
            if (r4 == 0) goto L75
            com.ss.ugc.aweme.LiveAppointmentDetail r6 = r4.liveAppointmentInfo
        L15:
            r8 = 1
            if (r4 == 0) goto L30
            java.util.List r1 = r4.getInteractStickerStructs()
            if (r1 == 0) goto L30
            boolean r0 = r1 instanceof java.util.Collection
            if (r0 == 0) goto L59
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L59
        L2b:
            r0 = 0
        L2c:
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r0)
        L30:
            X.0Uic r0 = com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.bottomaction.ab.BottomActionReverseConfig.LIZ
            r0 = 28
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = "live_appointment"
            boolean r5 = com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.bottomaction.ab.BottomActionReverseConfig.LIZIZ(r4, r1, r3, r0)
            if (r6 == 0) goto L77
            long r1 = r6.type
            r3 = 1
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 != 0) goto L77
            long r1 = r6.status
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 == 0) goto L77
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r0)
            if (r0 == 0) goto L77
            if (r5 != 0) goto L77
            return r8
        L59:
            java.util.Iterator r2 = r1.iterator()
        L5d:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L2b
            java.lang.Object r0 = r2.next()
            com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct r0 = (com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct) r0
            int r1 = r0.getType()
            r0 = 11
            if (r1 != r0) goto L5d
            r0 = 1
            goto L2c
        L73:
            r3 = r7
            r4 = r7
        L75:
            r6 = r7
            goto L15
        L77:
            r8 = 0
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.quick.uimodule.FeedLiveReserveTimeModule.LJJIJ(com.ss.android.ugc.aweme.kiwi.model.QModel):boolean");
    }
}
