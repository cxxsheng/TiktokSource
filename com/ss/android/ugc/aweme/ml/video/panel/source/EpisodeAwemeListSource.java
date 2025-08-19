package com.ss.android.ugc.aweme.ml.video.panel.source;

import X.C0XH1;
import X.C850470XHu;
import com.bytedance.ies.ezlist.paging.EzPagingResult;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lvideo.AwemeListResp;
import com.ss.android.ugc.aweme.lvideo.PageResponse;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class EpisodeAwemeListSource extends BasePageDataSource<Aweme, AwemeListResp> {
    public final String b;
    public final Function0<Integer> c;

    @Override // com.ss.android.ugc.aweme.ml.video.panel.source.BasePageDataSource
    public final int LIZ() {
        return 10;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.panel.source.BasePageDataSource
    public final Object LIZLLL(PageResponse pageResponse) {
        List<Aweme> awemeList = ((AwemeListResp) pageResponse).getAwemeList();
        if (awemeList == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return awemeList;
    }

    @Override // com.bytedance.ies.ezlist.paging.EzPagingSource
    public final Object refresh(C0XH1<C850470XHu> c0xh1, Continuation<? super EzPagingResult<C850470XHu, Aweme>> continuation) {
        return BasePageDataSource.LIZJ(this, new C850470XHu(this.a, Math.max(0, this.c.invoke().intValue() - 5), 10), 0, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003c A[PHI: r2
      0x003c: PHI (r2v3 java.lang.String) = (r2v1 java.lang.String), (r2v4 java.lang.String) binds: [B:18:0x003a, B:16:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0072  */
    @Override // com.ss.android.ugc.aweme.ml.video.panel.source.BasePageDataSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(X.C850470XHu r10, kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.lvideo.AwemeListResp> r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof com.ss.android.ugc.aweme.ml.video.panel.source.EpisodeAwemeListSource$load$1
            if (r0 == 0) goto L72
            r8 = r11
            com.ss.android.ugc.aweme.ml.video.panel.source.EpisodeAwemeListSource$load$1 r8 = (com.ss.android.ugc.aweme.ml.video.panel.source.EpisodeAwemeListSource$load$1) r8
            int r2 = r8.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L72
            int r2 = r2 - r1
            r8.label = r2
        L12:
            java.lang.Object r4 = r8.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r0 = 1
            if (r1 == 0) goto L56
            if (r1 != r0) goto L86
            java.lang.Object r0 = r8.L$0
            kotlin.ResultKt.throwOnFailure(r4)
        L24:
            r3 = r4
            com.ss.android.ugc.aweme.lvideo.AwemeListResp r3 = (com.ss.android.ugc.aweme.lvideo.AwemeListResp) r3
            r0.getClass()
            if (r3 == 0) goto L38
            com.ss.android.ugc.aweme.feed.model.LogPbBean r0 = r3.getLogPb()
            if (r0 == 0) goto L38
            java.lang.String r2 = r0.getImprId()
            if (r2 != 0) goto L3c
        L38:
            java.lang.String r2 = ""
            if (r3 == 0) goto L78
        L3c:
            java.util.List r0 = r3.getAwemeList()
            if (r0 == 0) goto L78
            java.util.Iterator r1 = r0.iterator()
        L46:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L78
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            r0.setRequestId(r2)
            goto L46
        L56:
            kotlin.ResultKt.throwOnFailure(r4)
            com.ss.android.ugc.aweme.ml.video.panel.LongVideoPlusApi r3 = com.ss.android.ugc.aweme.ml.video.panel.LvEpisodeApi.LIZ()
            java.lang.String r4 = r10.LIZ
            java.lang.String r5 = r9.b
            int r6 = r10.LIZIZ
            int r7 = r10.LIZJ
            r8.L$0 = r9
            r8.label = r0
            java.lang.Object r4 = r3.queryAwemeList(r4, r5, r6, r7, r8)
            if (r4 != r2) goto L70
            return r2
        L70:
            r0 = r9
            goto L24
        L72:
            com.ss.android.ugc.aweme.ml.video.panel.source.EpisodeAwemeListSource$load$1 r8 = new com.ss.android.ugc.aweme.ml.video.panel.source.EpisodeAwemeListSource$load$1
            r8.<init>(r9, r11)
            goto L12
        L78:
            X.0Ycn r1 = X.C1972707hK.LIZ
            if (r3 == 0) goto L84
            com.ss.android.ugc.aweme.feed.model.LogPbBean r0 = r3.getLogPb()
        L80:
            r1.LJII(r0, r2)
            return r4
        L84:
            r0 = 0
            goto L80
        L86:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.panel.source.EpisodeAwemeListSource.LIZIZ(X.0XHu, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EpisodeAwemeListSource(String albumId, String seriesId, Function0<Integer> initCursorGetter) {
        super(albumId);
        Intrinsics.checkNotNullParameter(albumId, "albumId");
        Intrinsics.checkNotNullParameter(seriesId, "seriesId");
        Intrinsics.checkNotNullParameter(initCursorGetter, "initCursorGetter");
        this.b = seriesId;
        this.c = initCursorGetter;
    }
}
