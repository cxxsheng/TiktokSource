package com.ss.android.ugc.aweme.feed.detail_page_panel.model;

import X.C411230Fxe;
import Y.AFunctionS443S0100000_9;
import com.ss.android.ugc.aweme.feed.detail_page_panel.api.DPPPlayletApi;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import io.reactivex.Observable;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class DetailPagePanelPlayletFlow extends DetailPagePanelFlow {
    public final Aweme L0;
    public final int P0;

    @Override // com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelFlow
    public final Observable<FeedItemList> Zl1() {
        DPPPlayletApi.LIZ.getClass();
        Observable map = C411230Fxe.LIZ().getPlayletCardFeed(0, this.P0, null, "related_series", 0).map(new AFunctionS443S0100000_9(AFLambdaS362S0000000_9.get$arr$(130), 4));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004a A[PHI: r5
      0x004a: PHI (r5v1 java.lang.String) = (r5v0 java.lang.String), (r5v0 java.lang.String), (r5v0 java.lang.String), (r5v2 java.lang.String) binds: [B:19:0x003f, B:4:0x0012, B:9:0x0020, B:15:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelFlow
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.reactivex.Observable<com.ss.android.ugc.aweme.feed.model.FeedItemList> am1() {
        /*
            r12 = this;
            X.0Fxe r0 = com.ss.android.ugc.aweme.feed.detail_page_panel.api.DPPPlayletApi.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.feed.detail_page_panel.api.DPPPlayletApi r6 = X.C411230Fxe.LIZ()
            int r8 = r12.P0
            r5 = 0
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r12.L0     // Catch: java.lang.Exception -> L3e
            boolean r0 = r0.isSeriesAweme()     // Catch: java.lang.Exception -> L3e
            if (r0 != 0) goto L4a
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r12.L0     // Catch: java.lang.Exception -> L3e
            com.ss.ugc.aweme.RelatedVideoInfo r0 = r0.relatedVideoInfo     // Catch: java.lang.Exception -> L3e
            if (r0 == 0) goto L3c
            java.lang.String r0 = r0.extra     // Catch: java.lang.Exception -> L3e
        L1c:
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Exception -> L3e
            if (r0 != 0) goto L4a
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> L3e
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r12.L0     // Catch: java.lang.Exception -> L3e
            com.ss.ugc.aweme.RelatedVideoInfo r0 = r0.relatedVideoInfo     // Catch: java.lang.Exception -> L3e
            if (r0 == 0) goto L3a
            java.lang.String r0 = r0.extra     // Catch: java.lang.Exception -> L3e
        L2c:
            r1.<init>(r0)     // Catch: java.lang.Exception -> L3e
            java.lang.String r0 = "related_series_id"
            java.lang.String r9 = r1.optString(r0)     // Catch: java.lang.Exception -> L3e
            if (r9 != 0) goto L4b
            java.lang.String r5 = ""
            goto L4a
        L3a:
            r0 = r5
            goto L2c
        L3c:
            r0 = r5
            goto L1c
        L3e:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.f.det4.mo.det38"
            java.lang.String r0 = "gguid"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L4a:
            r9 = r5
        L4b:
            r7 = 0
            java.lang.String r10 = "related_series"
            r11 = r7
            io.reactivex.Observable r3 = r6.getPlayletCardFeed(r7, r8, r9, r10, r11)
            r0 = 131(0x83, float:1.84E-43)
            kotlin.jvm.internal.AFLambdaS362S0000000_9 r2 = kotlin.jvm.internal.AFLambdaS362S0000000_9.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS362S0000000_9 r2 = (kotlin.jvm.internal.AFLambdaS362S0000000_9) r2
            Y.AFunctionS443S0100000_9 r1 = new Y.AFunctionS443S0100000_9
            r0 = 4
            r1.<init>(r2, r0)
            io.reactivex.Observable r1 = r3.map(r1)
            java.lang.String r0 = "map(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelPlayletFlow.am1():io.reactivex.Observable");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DetailPagePanelPlayletFlow(Aweme aweme, boolean z) {
        super(aweme, z);
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.L0 = aweme;
        this.P0 = 10;
    }
}
