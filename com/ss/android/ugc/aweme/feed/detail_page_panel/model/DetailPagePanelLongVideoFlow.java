package com.ss.android.ugc.aweme.feed.detail_page_panel.model;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class DetailPagePanelLongVideoFlow extends DetailPagePanelFlow {
    public final Aweme L0;

    /* JADX WARN: Removed duplicated region for block: B:13:0x0025 A[PHI: r4
      0x0025: PHI (r4v4 java.lang.String) = (r4v0 java.lang.String), (r4v5 java.lang.String) binds: [B:12:0x0023, B:10:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002d A[PHI: r4
      0x002d: PHI (r4v1 java.lang.String) = (r4v0 java.lang.String), (r4v4 java.lang.String), (r4v4 java.lang.String) binds: [B:12:0x0023, B:14:0x0027, B:16:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0030 A[PHI: r4 r5
      0x0030: PHI (r4v3 java.lang.String) = (r4v1 java.lang.String), (r4v4 java.lang.String) binds: [B:18:0x002e, B:16:0x002b] A[DONT_GENERATE, DONT_INLINE]
      0x0030: PHI (r5v2 java.lang.String) = (r5v0 java.lang.String), (r5v3 java.lang.String) binds: [B:18:0x002e, B:16:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelFlow
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.reactivex.Observable<com.ss.android.ugc.aweme.feed.model.FeedItemList> Zl1() {
        /*
            r9 = this;
            X.0Fxc r0 = com.ss.android.ugc.aweme.feed.detail_page_panel.api.DPPLongVideoApi.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.feed.detail_page_panel.api.DPPLongVideoApi r2 = X.C411210Fxc.LIZ()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r9.L0
            java.lang.String r3 = r0.getAid()
            java.lang.String r6 = ""
            if (r3 != 0) goto L14
            r3 = r6
        L14:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r9.L0
            com.ss.ugc.aweme.LVideoBriefStruct r1 = r0.lvideoBrief
            if (r1 == 0) goto L22
            com.ss.ugc.aweme.AlbumInfoStruct r0 = r1.albumInfo
            if (r0 == 0) goto L22
            java.lang.String r4 = r0.albumId
            if (r4 != 0) goto L25
        L22:
            r4 = r6
            if (r1 == 0) goto L2d
        L25:
            com.ss.ugc.aweme.AlbumInfoStruct r0 = r1.albumInfo
            if (r0 == 0) goto L2d
            java.lang.String r5 = r0.awemeId
            if (r5 != 0) goto L30
        L2d:
            r5 = r6
            if (r1 == 0) goto L39
        L30:
            com.ss.ugc.aweme.EpisodeInfoStructNew r0 = r1.episodeInfo
            if (r0 == 0) goto L39
            java.lang.String r0 = r0.episodeId
            if (r0 == 0) goto L39
            r6 = r0
        L39:
            r7 = 0
            r8 = 0
            io.reactivex.Observable r3 = r2.getCardFeed(r3, r4, r5, r6, r7, r8)
            r0 = 128(0x80, float:1.794E-43)
            kotlin.jvm.internal.AFLambdaS362S0000000_9 r2 = kotlin.jvm.internal.AFLambdaS362S0000000_9.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS362S0000000_9 r2 = (kotlin.jvm.internal.AFLambdaS362S0000000_9) r2
            Y.AFunctionS443S0100000_9 r1 = new Y.AFunctionS443S0100000_9
            r0 = 3
            r1.<init>(r2, r0)
            io.reactivex.Observable r1 = r3.map(r1)
            java.lang.String r0 = "map(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelLongVideoFlow.Zl1():io.reactivex.Observable");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0025 A[PHI: r4
      0x0025: PHI (r4v4 java.lang.String) = (r4v0 java.lang.String), (r4v5 java.lang.String) binds: [B:12:0x0023, B:10:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002d A[PHI: r4
      0x002d: PHI (r4v1 java.lang.String) = (r4v0 java.lang.String), (r4v4 java.lang.String), (r4v4 java.lang.String) binds: [B:12:0x0023, B:14:0x0027, B:16:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0030 A[PHI: r4 r5
      0x0030: PHI (r4v3 java.lang.String) = (r4v1 java.lang.String), (r4v4 java.lang.String) binds: [B:18:0x002e, B:16:0x002b] A[DONT_GENERATE, DONT_INLINE]
      0x0030: PHI (r5v2 java.lang.String) = (r5v0 java.lang.String), (r5v3 java.lang.String) binds: [B:18:0x002e, B:16:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelFlow
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.reactivex.Observable<com.ss.android.ugc.aweme.feed.model.FeedItemList> am1() {
        /*
            r9 = this;
            X.0Fxc r0 = com.ss.android.ugc.aweme.feed.detail_page_panel.api.DPPLongVideoApi.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.feed.detail_page_panel.api.DPPLongVideoApi r2 = X.C411210Fxc.LIZ()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r9.L0
            java.lang.String r3 = r0.getAid()
            java.lang.String r6 = ""
            if (r3 != 0) goto L14
            r3 = r6
        L14:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r9.L0
            com.ss.ugc.aweme.LVideoBriefStruct r1 = r0.lvideoBrief
            if (r1 == 0) goto L22
            com.ss.ugc.aweme.AlbumInfoStruct r0 = r1.albumInfo
            if (r0 == 0) goto L22
            java.lang.String r4 = r0.albumId
            if (r4 != 0) goto L25
        L22:
            r4 = r6
            if (r1 == 0) goto L2d
        L25:
            com.ss.ugc.aweme.AlbumInfoStruct r0 = r1.albumInfo
            if (r0 == 0) goto L2d
            java.lang.String r5 = r0.awemeId
            if (r5 != 0) goto L30
        L2d:
            r5 = r6
            if (r1 == 0) goto L39
        L30:
            com.ss.ugc.aweme.EpisodeInfoStructNew r0 = r1.episodeInfo
            if (r0 == 0) goto L39
            java.lang.String r0 = r0.episodeId
            if (r0 == 0) goto L39
            r6 = r0
        L39:
            r7 = 0
            r8 = 0
            io.reactivex.Observable r3 = r2.getCardFeed(r3, r4, r5, r6, r7, r8)
            r0 = 129(0x81, float:1.81E-43)
            kotlin.jvm.internal.AFLambdaS362S0000000_9 r2 = kotlin.jvm.internal.AFLambdaS362S0000000_9.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS362S0000000_9 r2 = (kotlin.jvm.internal.AFLambdaS362S0000000_9) r2
            Y.AFunctionS443S0100000_9 r1 = new Y.AFunctionS443S0100000_9
            r0 = 3
            r1.<init>(r2, r0)
            io.reactivex.Observable r1 = r3.map(r1)
            java.lang.String r0 = "map(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelLongVideoFlow.am1():io.reactivex.Observable");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DetailPagePanelLongVideoFlow(Aweme aweme, boolean z) {
        super(aweme, z);
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.L0 = aweme;
    }
}
