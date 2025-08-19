package com.ss.android.ugc.aweme.school.detail.data.api;

import X.C0XH1;
import X.C0XKJ;
import X.C858850Xfs;
import com.bytedance.ies.ezlist.paging.EzPagingResult;
import com.bytedance.ies.ezlist.paging.EzPagingSource;
import com.ss.android.ugc.aweme.school.model.PullType;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;

/* loaded from: classes14.dex */
public final class SchoolDetailFlowSource implements EzPagingSource<Long, C858850Xfs> {
    public final C0XKJ a;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(540));

    @Override // com.bytedance.ies.ezlist.paging.EzPagingSource
    public final Object getKey() {
        return EzPagingSource.DefaultImpls.getKey(this);
    }

    public SchoolDetailFlowSource(C0XKJ c0xkj) {
        this.a = c0xkj;
    }

    @Override // com.bytedance.ies.ezlist.paging.EzPagingSource
    public final Object loadMore(C0XH1<Long> c0xh1, Continuation<? super EzPagingResult<Long, C858850Xfs>> continuation) {
        return LIZ(c0xh1, PullType.LOAD_MORE, continuation);
    }

    @Override // com.bytedance.ies.ezlist.paging.EzPagingSource
    public final Object refresh(C0XH1<Long> c0xh1, Continuation<? super EzPagingResult<Long, C858850Xfs>> continuation) {
        return LIZ(c0xh1, PullType.REFRESH, continuation);
    }

    @Override // com.bytedance.ies.ezlist.paging.EzPagingSource
    public final Object loadLatest(C0XH1<Long> c0xh1, Continuation<? super EzPagingResult<Long, C858850Xfs>> continuation) {
        EzPagingResult.Companion.getClass();
        return EzPagingResult.Companion.LIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01bd A[Catch: Exception -> 0x01e4, TryCatch #2 {Exception -> 0x01e4, blocks: (B:33:0x00b4, B:34:0x00b7, B:36:0x00c4, B:37:0x00cd, B:39:0x00d3, B:41:0x00de, B:43:0x00e4, B:45:0x00ea, B:48:0x00f2, B:49:0x00f7, B:51:0x00fe, B:53:0x0108, B:54:0x010c, B:56:0x0112, B:57:0x0116, B:59:0x011c, B:68:0x012c, B:47:0x00ee, B:69:0x0130, B:70:0x013f, B:72:0x0145, B:74:0x0151, B:76:0x0161, B:82:0x016d, B:92:0x018b, B:93:0x0196, B:85:0x0179, B:87:0x017f, B:94:0x019a, B:96:0x01a0, B:98:0x01a6, B:100:0x01aa, B:101:0x01b4, B:103:0x01bd, B:105:0x01d2), top: B:118:0x00b4 }] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01d2 A[Catch: Exception -> 0x01e4, TryCatch #2 {Exception -> 0x01e4, blocks: (B:33:0x00b4, B:34:0x00b7, B:36:0x00c4, B:37:0x00cd, B:39:0x00d3, B:41:0x00de, B:43:0x00e4, B:45:0x00ea, B:48:0x00f2, B:49:0x00f7, B:51:0x00fe, B:53:0x0108, B:54:0x010c, B:56:0x0112, B:57:0x0116, B:59:0x011c, B:68:0x012c, B:47:0x00ee, B:69:0x0130, B:70:0x013f, B:72:0x0145, B:74:0x0151, B:76:0x0161, B:82:0x016d, B:92:0x018b, B:93:0x0196, B:85:0x0179, B:87:0x017f, B:94:0x019a, B:96:0x01a0, B:98:0x01a6, B:100:0x01aa, B:101:0x01b4, B:103:0x01bd, B:105:0x01d2), top: B:118:0x00b4 }] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0072 A[Catch: Exception -> 0x0077, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x0077, blocks: (B:17:0x005f, B:19:0x0063, B:24:0x0072), top: B:116:0x005f }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c4 A[Catch: Exception -> 0x01e4, TryCatch #2 {Exception -> 0x01e4, blocks: (B:33:0x00b4, B:34:0x00b7, B:36:0x00c4, B:37:0x00cd, B:39:0x00d3, B:41:0x00de, B:43:0x00e4, B:45:0x00ea, B:48:0x00f2, B:49:0x00f7, B:51:0x00fe, B:53:0x0108, B:54:0x010c, B:56:0x0112, B:57:0x0116, B:59:0x011c, B:68:0x012c, B:47:0x00ee, B:69:0x0130, B:70:0x013f, B:72:0x0145, B:74:0x0151, B:76:0x0161, B:82:0x016d, B:92:0x018b, B:93:0x0196, B:85:0x0179, B:87:0x017f, B:94:0x019a, B:96:0x01a0, B:98:0x01a6, B:100:0x01aa, B:101:0x01b4, B:103:0x01bd, B:105:0x01d2), top: B:118:0x00b4 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(X.C0XH1<java.lang.Long> r21, com.ss.android.ugc.aweme.school.model.PullType r22, kotlin.coroutines.Continuation<? super com.bytedance.ies.ezlist.paging.EzPagingResult<java.lang.Long, X.C858850Xfs>> r23) throws java.lang.IllegalAccessException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 506
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.school.detail.data.api.SchoolDetailFlowSource.LIZ(X.0XH1, com.ss.android.ugc.aweme.school.model.PullType, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
