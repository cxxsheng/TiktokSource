package com.ss.android.ugc.aweme.feed.quick.uimodule;

import X.C916520Zqh;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionClientModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

/* loaded from: classes36.dex */
public final class FeedLiveReserveNoTimeModule extends FeedBottomActionClientModule {
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(434));

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionBaseModule, X.InterfaceC816750VuA
    public final int LJIILL() {
        return 28;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedLiveReserveNoTimeModule";
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        return 9490;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionBaseModule
    public final QIPresenter LJJIIZI() {
        return (QIPresenter) this.c.getValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionClientModule
    public final int LJJIJIIJI() {
        if (C916520Zqh.LIZ && LargeFontModeService.LIZ().getCurrentFontScale() > 1.0f) {
            return R.layout.__res_0x7f0d0920;
        }
        return R.layout.__res_0x7f0d091f;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0065  */
    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionBaseModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJIJ(com.ss.android.ugc.aweme.kiwi.model.QModel r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.feed.model.VideoItemParams
            r6 = 0
            if (r0 == 0) goto L75
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r10 = (com.ss.android.ugc.aweme.feed.model.VideoItemParams) r10
            if (r10 == 0) goto L75
            java.lang.String r3 = r10.getEventType()
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = r10.getAweme()
            if (r4 == 0) goto L77
            com.ss.ugc.aweme.LiveAppointmentDetail r7 = r4.liveAppointmentInfo
        L15:
            r8 = 1
            if (r4 == 0) goto L30
            java.util.List r1 = r4.getInteractStickerStructs()
            if (r1 == 0) goto L30
            boolean r0 = r1 instanceof java.util.Collection
            if (r0 == 0) goto L5b
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L5b
        L2b:
            r0 = 0
        L2c:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r0)
        L30:
            X.0Uic r0 = com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.bottomaction.ab.BottomActionReverseConfig.LIZ
            r0 = 28
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = "live_appointment"
            boolean r5 = com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.bottomaction.ab.BottomActionReverseConfig.LIZIZ(r4, r1, r3, r0)
            if (r7 == 0) goto L79
            long r3 = r7.type
            r1 = 2
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L79
            long r3 = r7.status
            r1 = 1
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 == 0) goto L79
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 == 0) goto L79
            if (r5 != 0) goto L79
            return r8
        L5b:
            java.util.Iterator r2 = r1.iterator()
        L5f:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L2b
            java.lang.Object r0 = r2.next()
            com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct r0 = (com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct) r0
            int r1 = r0.getType()
            r0 = 11
            if (r1 != r0) goto L5f
            r0 = 1
            goto L2c
        L75:
            r3 = r6
            r4 = r6
        L77:
            r7 = r6
            goto L15
        L79:
            r8 = 0
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.quick.uimodule.FeedLiveReserveNoTimeModule.LJJIJ(com.ss.android.ugc.aweme.kiwi.model.QModel):boolean");
    }
}
