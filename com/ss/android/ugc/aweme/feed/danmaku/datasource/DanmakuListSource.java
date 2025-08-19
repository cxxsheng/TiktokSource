package com.ss.android.ugc.aweme.feed.danmaku.datasource;

import X.C0XH1;
import com.bytedance.ies.ezlist.paging.EzPagingResult;
import com.bytedance.ies.ezlist.paging.EzPagingSource;
import com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuStruct;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public final class DanmakuListSource implements EzPagingSource<Long, DanmakuStruct> {
    public final Aweme a;
    public final String b;
    public final String c;
    public final Set<String> d;

    @Override // com.bytedance.ies.ezlist.paging.EzPagingSource
    public final Object getKey() {
        return EzPagingSource.DefaultImpls.getKey(this);
    }

    public DanmakuListSource(Aweme aweme, String str) {
        String aid;
        this.a = aweme;
        this.b = str;
        this.c = (aweme == null || (aid = aweme.getAid()) == null) ? "" : aid;
        this.d = new LinkedHashSet();
    }

    @Override // com.bytedance.ies.ezlist.paging.EzPagingSource
    public final Object loadLatest(C0XH1<Long> c0xh1, Continuation<? super EzPagingResult<Long, DanmakuStruct>> continuation) {
        long jLongValue;
        Long l = c0xh1.LIZIZ;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        return LIZ(jLongValue, c0xh1.LIZ, continuation);
    }

    @Override // com.bytedance.ies.ezlist.paging.EzPagingSource
    public final Object loadMore(C0XH1<Long> c0xh1, Continuation<? super EzPagingResult<Long, DanmakuStruct>> continuation) {
        long jLongValue;
        Long l = c0xh1.LIZIZ;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        return LIZ(jLongValue, c0xh1.LIZ, continuation);
    }

    @Override // com.bytedance.ies.ezlist.paging.EzPagingSource
    public final Object refresh(C0XH1<Long> c0xh1, Continuation<? super EzPagingResult<Long, DanmakuStruct>> continuation) {
        long jLongValue;
        Long l = c0xh1.LIZIZ;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        return LIZ(jLongValue, c0xh1.LIZ, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0189  */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(long r21, long r23, kotlin.coroutines.Continuation<? super com.bytedance.ies.ezlist.paging.EzPagingResult<java.lang.Long, com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuStruct>> r25) {
        /*
            Method dump skipped, instructions count: 395
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.danmaku.datasource.DanmakuListSource.LIZ(long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
