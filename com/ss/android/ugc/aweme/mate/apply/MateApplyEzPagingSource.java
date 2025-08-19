package com.ss.android.ugc.aweme.mate.apply;

import X.C0XH1;
import X.InterfaceC391130FFc;
import com.bytedance.ies.ezlist.paging.EzPagingResult;
import com.bytedance.ies.ezlist.paging.EzPagingSource;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.RelationLog;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class MateApplyEzPagingSource implements EzPagingSource<Long, InterfaceC391130FFc> {
    public final MateApplyViewModel a;

    @Override // com.bytedance.ies.ezlist.paging.EzPagingSource
    public final Object getKey() {
        return EzPagingSource.DefaultImpls.getKey(this);
    }

    public MateApplyEzPagingSource(MateApplyViewModel mateViewModel) {
        Intrinsics.checkNotNullParameter(mateViewModel, "mateViewModel");
        this.a = mateViewModel;
    }

    @Override // com.bytedance.ies.ezlist.paging.EzPagingSource
    public final Object loadLatest(C0XH1<Long> c0xh1, Continuation<? super EzPagingResult<Long, InterfaceC391130FFc>> continuation) {
        EzPagingResult.Companion.getClass();
        return EzPagingResult.Companion.LIZ();
    }

    @Override // com.bytedance.ies.ezlist.paging.EzPagingSource
    public final Object loadMore(C0XH1<Long> c0xh1, Continuation<? super EzPagingResult<Long, InterfaceC391130FFc>> continuation) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadMore called with param: ");
        sb.append(c0xh1);
        RelationLog.i("Social_Friends_MateApplyEzPagingSource", StringBuilderCache.release(sb));
        return LIZ(c0xh1, continuation);
    }

    @Override // com.bytedance.ies.ezlist.paging.EzPagingSource
    public final Object refresh(C0XH1<Long> c0xh1, Continuation<? super EzPagingResult<Long, InterfaceC391130FFc>> continuation) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refresh called with param: ");
        sb.append(c0xh1);
        RelationLog.i("Social_Friends_MateApplyEzPagingSource", StringBuilderCache.release(sb));
        return LIZ(c0xh1, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0114  */
    /* JADX WARN: Type inference failed for: r1v11, types: [T, com.bytedance.ies.ezlist.paging.EzPagingResult$Success] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(final X.C0XH1<java.lang.Long> r15, kotlin.coroutines.Continuation<? super com.bytedance.ies.ezlist.paging.EzPagingResult<java.lang.Long, X.InterfaceC391130FFc>> r16) {
        /*
            Method dump skipped, instructions count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.mate.apply.MateApplyEzPagingSource.LIZ(X.0XH1, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
