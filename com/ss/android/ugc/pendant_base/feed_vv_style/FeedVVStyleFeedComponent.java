package com.ss.android.ugc.pendant_base.feed_vv_style;

import X.C1134510fWI;
import X.C1690660tzJ;
import X.InterfaceC1132430fSw;
import X.InterfaceC1659530tB6;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.pendant.ability.GoldPendantService;
import com.ss.android.ugc.pendant.feed_vv_style.FeedVVType;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class FeedVVStyleFeedComponent extends AbsFeedComponent {
    public static final /* synthetic */ int j = 0;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FeedVVStyleFeedComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        boolean z = C1134510fWI.LIZ;
        ALog.d("yzq_playlet", "PendantPlayletSpeedManager onDestroy");
        C1134510fWI.LIZIZ.clear();
        C1134510fWI.LIZJ.clear();
        C1134510fWI.LIZLLL = null;
        C1134510fWI.LJ = null;
        C1134510fWI.LJI = 1.0f;
        C1134510fWI.LJII = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJL() {
        /*
            r6 = this;
            X.0tB6 r0 = r6.a
            com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r0 = r0.getCurrentViewHolderP()
            r5 = 0
            if (r0 == 0) goto L7e
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r0.getAweme()
        Ld:
            com.ss.android.ugc.pendant.feed_vv_style.FeedVVType r4 = com.ss.android.ugc.pendant.feed_vv_style.FeedVVType.NORMAL
            r3 = 1
            if (r2 == 0) goto L75
            boolean r0 = r2.isSeriesAweme()
            if (r0 != r3) goto L75
            com.ss.android.ugc.pendant.feed_vv_style.FeedVVType r4 = com.ss.android.ugc.pendant.feed_vv_style.FeedVVType.PLAYLET
        L1a:
            if (r2 == 0) goto L72
            java.lang.String r1 = r2.getSeriesId()
            com.ss.ugc.aweme.SeriesStructV2 r0 = r2.seriesInfo
            if (r0 == 0) goto L2c
            boolean r0 = X.C1694940u6D.LJFF(r0)
            if (r0 != 0) goto L36
            if (r2 == 0) goto L73
        L2c:
            com.ss.ugc.aweme.SeriesStructV2 r0 = r2.seriesInfo
            if (r0 == 0) goto L73
            boolean r0 = X.C1694940u6D.LJII(r0)
            if (r0 == 0) goto L73
        L36:
            r0 = 1
        L37:
            r6.LJJZ(r4, r1, r0)
            com.ss.android.ugc.pendant.ability.GoldPendantService r1 = com.ss.android.ugc.pendant.ability.GoldPendantService.INSTANCE
            java.lang.Class<X.0fSS> r0 = X.InterfaceC1132130fSS.class
            com.ss.android.ugc.pendant.ability.IGoldPendantAbility r0 = r1.query(r0)
            X.0fSS r0 = (X.InterfaceC1132130fSS) r0
            if (r0 == 0) goto L6f
            boolean r0 = r0.LLIIIZ()
            if (r0 != r3) goto L6f
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "handleVV,setOutFlowSpeedUpId "
            r1.append(r0)
            if (r2 == 0) goto L70
            java.lang.String r0 = r2.getSeriesId()
        L5b:
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1135420fXl.LIZ(r0)
            boolean r0 = X.C1134510fWI.LIZ
            if (r2 == 0) goto L6d
            java.lang.String r5 = r2.getSeriesId()
        L6d:
            X.C1134510fWI.LJFF = r5
        L6f:
            return
        L70:
            r0 = r5
            goto L5b
        L72:
            r1 = r5
        L73:
            r0 = 0
            goto L37
        L75:
            boolean r0 = X.C20034313Kg.LIZ(r2)
            if (r0 == 0) goto L1a
            com.ss.android.ugc.pendant.feed_vv_style.FeedVVType r4 = com.ss.android.ugc.pendant.feed_vv_style.FeedVVType.LIFE
            goto L1a
        L7e:
            r2 = r5
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.pendant_base.feed_vv_style.FeedVVStyleFeedComponent.LJL():void");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        LJL();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedVVStyleFeedComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LJJZ(FeedVVType.NONE, null, false);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LJL();
    }

    public final void LJJZ(FeedVVType feedVVType, String str, boolean z) {
        InterfaceC1132430fSw interfaceC1132430fSw;
        if (Intrinsics.areEqual(this.a.getFeedParamP().getEventType(), "homepage_hot")) {
            InterfaceC1132430fSw interfaceC1132430fSw2 = (InterfaceC1132430fSw) GoldPendantService.INSTANCE.query(InterfaceC1132430fSw.class);
            if (interfaceC1132430fSw2 != null) {
                interfaceC1132430fSw2.LLLLIIL(feedVVType, str, z, false);
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(this.a.getFeedParamP().getEventType(), "homepage_playlet_stream") || (interfaceC1132430fSw = (InterfaceC1132430fSw) GoldPendantService.INSTANCE.query(InterfaceC1132430fSw.class)) == null) {
            return;
        }
        interfaceC1132430fSw.LLLLIIL(feedVVType, str, z, true);
    }
}
