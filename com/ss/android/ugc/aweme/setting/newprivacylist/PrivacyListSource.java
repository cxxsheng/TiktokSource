package com.ss.android.ugc.aweme.setting.newprivacylist;

import X.C0XH1;
import X.C0XKK;
import X.C0XKL;
import com.bytedance.ies.ezlist.paging.EzPagingResult;
import com.bytedance.ies.ezlist.paging.EzPagingSource;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class PrivacyListSource implements EzPagingSource<Long, C0XKL> {
    public final C0XKK a;

    @Override // com.bytedance.ies.ezlist.paging.EzPagingSource
    public final Object getKey() {
        return EzPagingSource.DefaultImpls.getKey(this);
    }

    public PrivacyListSource(C0XKK vm) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        this.a = vm;
    }

    @Override // com.bytedance.ies.ezlist.paging.EzPagingSource
    public final Object loadMore(C0XH1<Long> c0xh1, Continuation<? super EzPagingResult<Long, C0XKL>> continuation) {
        return LIZ(c0xh1, false, continuation);
    }

    @Override // com.bytedance.ies.ezlist.paging.EzPagingSource
    public final Object refresh(C0XH1<Long> c0xh1, Continuation<? super EzPagingResult<Long, C0XKL>> continuation) {
        return LIZ(c0xh1, true, continuation);
    }

    @Override // com.bytedance.ies.ezlist.paging.EzPagingSource
    public final Object loadLatest(C0XH1<Long> c0xh1, Continuation<? super EzPagingResult<Long, C0XKL>> continuation) {
        EzPagingResult.Companion.getClass();
        return EzPagingResult.Companion.LIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(X.C0XH1<java.lang.Long> r10, boolean r11, kotlin.coroutines.Continuation<? super com.bytedance.ies.ezlist.paging.EzPagingResult<java.lang.Long, X.C0XKL>> r12) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.setting.newprivacylist.PrivacyListSource.LIZ(X.0XH1, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
