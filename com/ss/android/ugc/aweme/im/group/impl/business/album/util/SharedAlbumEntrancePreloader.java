package com.ss.android.ugc.aweme.im.group.impl.business.album.util;

import com.bytedance.common.utility.UIUtils;
import com.common.utils.UExKt;
import com.im.platform.PlatformAbility;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

/* loaded from: classes6.dex */
public final class SharedAlbumEntrancePreloader {
    public static final SharedAlbumEntrancePreloader LIZ = new SharedAlbumEntrancePreloader();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(276));

    public static int LIZ() {
        if (UIUtils.getScreenWidth(PlatformAbility.LIZIZ.getApplication().getApplicationContext()) > UExKt.LIZIZ(528)) {
            return 5;
        }
        return 4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(java.lang.String r12, kotlin.coroutines.Continuation<? super X.C0LTB> r13) {
        /*
            r11 = this;
            boolean r0 = r13 instanceof com.ss.android.ugc.aweme.im.group.impl.business.album.util.SharedAlbumEntrancePreloader$loadEntranceDataAndSave$1
            if (r0 == 0) goto Laf
            r10 = r13
            com.ss.android.ugc.aweme.im.group.impl.business.album.util.SharedAlbumEntrancePreloader$loadEntranceDataAndSave$1 r10 = (com.ss.android.ugc.aweme.im.group.impl.business.album.util.SharedAlbumEntrancePreloader$loadEntranceDataAndSave$1) r10
            int r2 = r10.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Laf
            int r2 = r2 - r1
            r10.label = r2
        L12:
            java.lang.Object r5 = r10.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r10.label
            r3 = 0
            r2 = 1
            if (r0 == 0) goto L6e
            if (r0 != r2) goto Lda
            java.lang.Object r12 = r10.L$0
            kotlin.ResultKt.throwOnFailure(r5)
        L25:
            X.0FOh r5 = (X.C393520FOh) r5
            if (r5 == 0) goto Lb6
            boolean r0 = r5.LIZLLL()
            if (r0 != r2) goto L65
            r4 = r5
            X.0LTB r4 = (X.C0LTB) r4
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "preloadEntranceData size: "
            r1.append(r0)
            java.util.List r0 = r4.LJFF()
            if (r0 == 0) goto L6c
            int r0 = r0.size()
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)
        L49:
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C556850Llw.LIZIZ(r0)
            java.lang.String r0 = "convId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.group.impl.business.album.util.SharedAlbumEntrancePreloader.LIZIZ
            java.lang.Object r0 = r0.getValue()
            java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0
            r0.put(r12, r4)
            if (r5 == 0) goto Lb6
        L65:
            boolean r0 = r5.LIZLLL()
            if (r0 != r2) goto Lb6
            return r5
        L6c:
            r0 = r3
            goto L49
        L6e:
            kotlin.ResultKt.throwOnFailure(r5)
            boolean r0 = X.C559050LpU.LIZ(r12)
            if (r0 != 0) goto L78
            return r3
        L78:
            X.14qf r0 = X.C1723450uqC.LIZ()
            com.bytedance.im.core.model.Conversation r0 = r0.LJII(r12)
            boolean r0 = X.C552440Lep.LIZIZ(r0)
            if (r0 != 0) goto L8c
            java.lang.String r0 = "preloadEntranceData failed has no shared album"
            X.C556850Llw.LIZIZ(r0)
            return r3
        L8c:
            com.ss.android.ugc.aweme.im.group.impl.business.album.util.SharedAlbumDataController r1 = com.ss.android.ugc.aweme.im.group.impl.business.album.util.SharedAlbumDataController.LIZ
            java.lang.Long r0 = kotlin.text.StringsKt.toLongOrNull(r12)
            if (r0 == 0) goto Lac
            long r5 = r0.longValue()
        L98:
            r7 = 0
            int r9 = LIZ()
            r10.L$0 = r12
            r10.label = r2
            r1.getClass()
            java.lang.Object r5 = com.ss.android.ugc.aweme.im.group.impl.business.album.util.SharedAlbumDataController.LJ(r5, r7, r9, r10)
            if (r5 != r4) goto L25
            return r4
        Lac:
            r5 = 0
            goto L98
        Laf:
            com.ss.android.ugc.aweme.im.group.impl.business.album.util.SharedAlbumEntrancePreloader$loadEntranceDataAndSave$1 r10 = new com.ss.android.ugc.aweme.im.group.impl.business.album.util.SharedAlbumEntrancePreloader$loadEntranceDataAndSave$1
            r10.<init>(r11, r13)
            goto L12
        Lb6:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "preloadEntranceData error "
            r1.append(r0)
            if (r5 == 0) goto Ld8
            int r0 = r5.LIZ()
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)
        Lc9:
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            if (r5 == 0) goto Ld4
            java.lang.Throwable r3 = r5.LIZJ
        Ld4:
            X.C556850Llw.LIZ(r0, r3)
            return r5
        Ld8:
            r0 = r3
            goto Lc9
        Lda:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.album.util.SharedAlbumEntrancePreloader.LIZIZ(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
