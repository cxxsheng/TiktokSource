package com.ss.android.ugc.aweme.feed.presenter.handler;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.plato.business.search.longbar.viewmodel.SearchLongBarViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class FeedFetchListHandler extends RecommendFeedFetchHandler {
    public final String TAG;
    public final Fragment fragment;
    public final int mPoiClassCode;
    public final Lazy searchLongBarViewModel$delegate;

    public final Fragment getFragment() {
        return this.fragment;
    }

    private final SearchLongBarViewModel getSearchLongBarViewModel() {
        return (SearchLongBarViewModel) this.searchLongBarViewModel$delegate.getValue();
    }

    public FeedFetchListHandler(Fragment fragment, int i) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.fragment = fragment;
        this.mPoiClassCode = i;
        this.TAG = "FeedFetchModel";
        this.searchLongBarViewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 283));
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00b4  */
    @Override // X.InterfaceC1020310cY6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object handle(X.InterfaceC1020340cY9<X.AbstractC1020580cYX, X.C1020630cYc> r16, kotlin.coroutines.Continuation<? super kotlin.Unit> r17) {
        /*
            r15 = this;
            r2 = r16
            java.lang.Object r4 = r2.request()
            X.0cYX r4 = (X.AbstractC1020580cYX) r4
            java.lang.Object r10 = r2.LIZIZ()
            X.0cYc r10 = (X.C1020630cYc) r10
            int r6 = r4.LIZJ
            int r7 = r4.LIZIZ
            java.lang.String r8 = r4.LJI
            int r0 = r4.LJFF
            r10.o = r0
            r9 = r15
            java.lang.String r3 = r9.TAG
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "start to fetchList,type:"
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = ",pullType:"
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = ",aids:"
            r1.append(r0)
            r1.append(r8)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r0 = 4
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r0, r3, r1)
            java.lang.String r0 = r4.LJIIIIZZ
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto Lb4
            java.lang.String r0 = r4.LIZLLL
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto Lb4
            boolean r0 = android.text.TextUtils.isEmpty(r8)
            if (r0 == 0) goto Lb4
            android.os.Bundle r1 = r4.LJII
            if (r1 == 0) goto L68
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            java.lang.String r0 = "gd_label"
            java.lang.String r0 = r1.getString(r0)
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto Lb4
        L68:
            r5 = 1
        L69:
            com.ss.android.ugc.aweme.feed.plato.business.search.longbar.viewmodel.SearchLongBarViewModel r1 = r9.getSearchLongBarViewModel()
            if (r1 == 0) goto L8f
            boolean r0 = X.C03AV.LIZ()
            if (r0 == 0) goto L8f
            if (r7 != 0) goto L8f
            if (r6 != 0) goto L8f
            boolean r0 = r1.b
            if (r0 == 0) goto L8f
            com.ss.android.ugc.aweme.feed.plato.business.search.longbar.viewmodel.SearchLongBarViewModel r1 = r9.getSearchLongBarViewModel()
            if (r1 == 0) goto L8f
            com.ss.android.ugc.aweme.feed.cache.FeedCacheLoader r0 = com.ss.android.ugc.aweme.feed.cache.FeedCacheLoader.LIZ
            r0.getClass()
            java.lang.String r0 = com.ss.android.ugc.aweme.feed.cache.FeedCacheLoader.LJFF()
            r1.cl1(r0)
        L8f:
            com.bytedance.common.utility.collection.WeakHandler r11 = r10.mHandler
            java.lang.String r0 = "mHandler"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r11, r0)
            X.0igz r3 = new X.0igz
            r3.<init>()
            r13 = 0
            r9 = r7
            r10 = r6
            r12 = r3
            r14 = r5
            X.C1259460ilp.LIZ(r9, r10, r11, r12, r13, r14)
            java.lang.Object r0 = r2.request()
            r1 = r17
            java.lang.Object r1 = r2.LIZ(r0, r1)
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r1 != r0) goto Lb6
            return r1
        Lb4:
            r5 = 0
            goto L69
        Lb6:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.presenter.handler.FeedFetchListHandler.handle(X.0cY9, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x011a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object doRealRequest(long r31, final int r33, final int r34, final java.lang.String r35, long r36, long r38, int r40, java.lang.Integer r41, java.lang.String r42, java.lang.String r43, java.lang.String r44, android.os.Bundle r45, int r46, java.util.Map<java.lang.String, java.lang.String> r47) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.presenter.handler.FeedFetchListHandler.doRealRequest(long, int, int, java.lang.String, long, long, int, java.lang.Integer, java.lang.String, java.lang.String, java.lang.String, android.os.Bundle, int, java.util.Map):java.lang.Object");
    }
}
