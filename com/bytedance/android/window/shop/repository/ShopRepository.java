package com.bytedance.android.window.shop.repository;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS65S1000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ShopRepository {
    public static final ShopRepository LIZ = new ShopRepository();

    public static Function1 LIZJ(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return new ALambdaS65S1000000_14(path, 7);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static io.reactivex.subjects.ReplaySubject LIZ(com.bytedance.android.window.shop.repository.api.WindowComponentRequestParam r11) {
        /*
            java.lang.String r0 = "reqParam"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            io.reactivex.subjects.ReplaySubject r2 = io.reactivex.subjects.ReplaySubject.create()
            java.lang.String r0 = "create(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            X.0Nkr r0 = com.bytedance.android.window.shop.repository.api.ECWindowApi.LIZ
            r0.getClass()
            com.bytedance.android.window.shop.repository.api.ECWindowApi r3 = X.C607140Nkr.LIZIZ
            if (r3 == 0) goto L53
            int r0 = r11.isPrefetch()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            java.lang.String r5 = r11.getSecAuthorId()
            java.lang.String r6 = r11.getPassThroughApi()
            java.lang.Integer r7 = r11.getSourceType()
            java.lang.String r8 = r11.getExtraSchema()
            X.0Jjk r0 = r11.getSceneParams()
            r10 = 0
            if (r0 == 0) goto L6f
            X.0Jfp<T> r0 = r0.LIZ
            if (r0 == 0) goto L6f
            java.lang.String r9 = r0.LIZ
        L3c:
            X.0Jjk r0 = r11.getSceneParams()
            if (r0 == 0) goto L4d
            T r0 = r0.LIZIZ
            java.lang.String r10 = com.bytedance.android.ec.core.utils.GsonUtil.toJson(r0)
            java.lang.String r0 = "toJson(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r0)
        L4d:
            io.reactivex.Observable r1 = r3.getComponentData(r4, r5, r6, r7, r8, r9, r10)
            if (r1 != 0) goto L63
        L53:
            java.lang.Throwable r1 = new java.lang.Throwable
            java.lang.String r0 = "ECNetworkService not init"
            r1.<init>(r0)
            io.reactivex.Observable r1 = io.reactivex.Observable.error(r1)
            java.lang.String r0 = "error(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
        L63:
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()
            io.reactivex.Observable r0 = r1.subscribeOn(r0)
            r0.subscribe(r2)
            return r2
        L6f:
            r9 = r10
            goto L3c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.window.shop.repository.ShopRepository.LIZ(com.bytedance.android.window.shop.repository.api.WindowComponentRequestParam):io.reactivex.subjects.ReplaySubject");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static io.reactivex.subjects.ReplaySubject LIZIZ(X.InterfaceC607050Nki r19) {
        /*
            java.lang.String r0 = "reqParam"
            r2 = r19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            io.reactivex.subjects.ReplaySubject r1 = io.reactivex.subjects.ReplaySubject.create()
            java.lang.String r0 = "create(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r7 = r2.getPath()
            java.lang.String r4 = "error(...)"
            java.lang.String r3 = "ECNetworkService not init"
            if (r7 != 0) goto L32
            java.lang.Throwable r0 = new java.lang.Throwable
            r0.<init>(r3)
            io.reactivex.Observable r2 = io.reactivex.Observable.error(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r4)
        L26:
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()
            io.reactivex.Observable r0 = r2.subscribeOn(r0)
            r0.subscribe(r1)
            return r1
        L32:
            X.0Nkr r0 = com.bytedance.android.window.shop.repository.api.ECWindowApi.LIZ
            r0.getClass()
            com.bytedance.android.window.shop.repository.api.ECWindowApi r6 = X.C607140Nkr.LIZIZ
            if (r6 == 0) goto L99
            java.lang.String r8 = r2.getSecAuthorId()
            int r9 = r2.getTabType()
            int r10 = r2.getPageNum()
            int r0 = r2.getPageSize()
            java.lang.Integer r11 = java.lang.Integer.valueOf(r0)
            java.lang.String r12 = r2.getPassThroughApi()
            boolean r0 = r2 instanceof X.InterfaceC607160Nkt
            r18 = 0
            if (r0 == 0) goto Lac
            r5 = r2
            X.0Nkt r5 = (X.InterfaceC607160Nkt) r5
            if (r5 == 0) goto Lac
            java.lang.Long r13 = r5.getSortType()
        L62:
            if (r0 == 0) goto La9
            r5 = r2
            X.0Nkt r5 = (X.InterfaceC607160Nkt) r5
            if (r5 == 0) goto La9
            java.lang.Integer r14 = r5.getSort()
        L6d:
            java.lang.String r15 = r2.getCommonPassThroughParam()
            boolean r5 = r2.isFirstEnter()
            java.lang.Boolean r16 = java.lang.Boolean.valueOf(r5)
            if (r0 == 0) goto La6
            r5 = r2
            X.0Nkt r5 = (X.InterfaceC607160Nkt) r5
            if (r5 == 0) goto La6
            java.lang.String r17 = r5.getClickedProducts()
        L84:
            if (r0 == 0) goto L8f
            r0 = r2
            X.0Nkt r0 = (X.InterfaceC607160Nkt) r0
            if (r0 == 0) goto L8f
            java.lang.String r18 = r0.getTargetCategory()
        L8f:
            java.lang.String r19 = r2.getForceInsertInfo()
            io.reactivex.Observable r2 = r6.getGuessLike(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            if (r2 != 0) goto L26
        L99:
            java.lang.Throwable r0 = new java.lang.Throwable
            r0.<init>(r3)
            io.reactivex.Observable r2 = io.reactivex.Observable.error(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r4)
            goto L26
        La6:
            r17 = r18
            goto L84
        La9:
            r14 = r18
            goto L6d
        Lac:
            r13 = r18
            goto L62
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.window.shop.repository.ShopRepository.LIZIZ(X.0Nki):io.reactivex.subjects.ReplaySubject");
    }
}
