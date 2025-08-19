package com.ss.android.ugc.aweme.ml.video.panel.source;

import X.C0XH1;
import X.C850470XHu;
import com.bytedance.ies.ezlist.paging.EzPagingResult;
import com.bytedance.ies.ezlist.paging.EzPagingSource;
import com.ss.android.ugc.aweme.lvideo.PageResponse;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public abstract class BasePageDataSource<Value, Resp extends PageResponse> implements EzPagingSource<C850470XHu, Value> {
    public final String a;

    public abstract int LIZ();

    public abstract Object LIZIZ(C850470XHu c850470XHu, Continuation<? super Resp> continuation);

    public abstract Object LIZLLL(PageResponse pageResponse);

    @Override // com.bytedance.ies.ezlist.paging.EzPagingSource
    public final Object getKey() {
        return EzPagingSource.DefaultImpls.getKey(this);
    }

    public BasePageDataSource(String albumId) {
        Intrinsics.checkNotNullParameter(albumId, "albumId");
        this.a = albumId;
    }

    @Override // com.bytedance.ies.ezlist.paging.EzPagingSource
    public final Object loadLatest(C0XH1<C850470XHu> c0xh1, Continuation<? super EzPagingResult<C850470XHu, Value>> continuation) {
        return LIZJ(this, c0xh1.LIZIZ, -1, continuation);
    }

    @Override // com.bytedance.ies.ezlist.paging.EzPagingSource
    public final Object loadMore(C0XH1<C850470XHu> c0xh1, Continuation<? super EzPagingResult<C850470XHu, Value>> continuation) {
        return LIZJ(this, c0xh1.LIZIZ, 1, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static <Value, Resp extends com.ss.android.ugc.aweme.lvideo.PageResponse> java.lang.Object LIZJ(com.ss.android.ugc.aweme.ml.video.panel.source.BasePageDataSource<Value, Resp> r7, X.C850470XHu r8, int r9, kotlin.coroutines.Continuation<? super com.bytedance.ies.ezlist.paging.EzPagingResult<X.C850470XHu, Value>> r10) {
        /*
            Method dump skipped, instructions count: 251
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.panel.source.BasePageDataSource.LIZJ(com.ss.android.ugc.aweme.ml.video.panel.source.BasePageDataSource, X.0XHu, int, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
