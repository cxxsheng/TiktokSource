package com.ss.android.ugc.aweme.im.streak.fake.common;

import androidx.collection.RenamedLruCache;
import com.google.gson.reflect.TypeToken;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public abstract class CommonFakeStore<T> {
    public final RenamedLruCache<String, T> LIZ;

    public CommonFakeStore() {
        this(0);
    }

    public abstract String LIZIZ();

    public abstract TypeToken<T> LIZJ();

    public CommonFakeStore(int i) {
        this.LIZ = new RenamedLruCache<>(100);
    }

    public Object LIZLLL(Object obj, Object obj2) {
        return Boxing.boxBoolean(!Intrinsics.areEqual(obj, obj2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009d A[RETURN] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(java.lang.String r8, kotlin.coroutines.Continuation<? super T> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.im.streak.fake.common.CommonFakeStore$get$1
            if (r0 == 0) goto L27
            r4 = r9
            com.ss.android.ugc.aweme.im.streak.fake.common.CommonFakeStore$get$1 r4 = (com.ss.android.ugc.aweme.im.streak.fake.common.CommonFakeStore$get$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L27
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r1 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r2 = 1
            r6 = 0
            if (r0 == 0) goto L35
            if (r0 != r2) goto L2d
            java.lang.Object r8 = r4.L$1
            java.lang.Object r5 = r4.L$0
            com.ss.android.ugc.aweme.im.streak.fake.common.CommonFakeStore r5 = (com.ss.android.ugc.aweme.im.streak.fake.common.CommonFakeStore) r5
            goto L4f
        L27:
            com.ss.android.ugc.aweme.im.streak.fake.common.CommonFakeStore$get$1 r4 = new com.ss.android.ugc.aweme.im.streak.fake.common.CommonFakeStore$get$1
            r4.<init>(r7, r9)
            goto L12
        L2d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L35:
            kotlin.ResultKt.throwOnFailure(r1)
            androidx.collection.RenamedLruCache<java.lang.String, T> r0 = r7.LIZ
            java.lang.Object r1 = r0.get(r8)
            if (r1 != 0) goto L9c
            r4.L$0 = r7     // Catch: java.lang.Throwable -> L7a
            r4.L$1 = r8     // Catch: java.lang.Throwable -> L7a
            r4.label = r2     // Catch: java.lang.Throwable -> L7a
            java.lang.Object r1 = com.ss.android.ugc.aweme.im.streak.fake.ext.FakeExtKt.LIZIZ(r8, r4)     // Catch: java.lang.Throwable -> L7a
            if (r1 != r3) goto L4d
            return r3
        L4d:
            r5 = r7
            goto L52
        L4f:
            kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.lang.Throwable -> L78
        L52:
            com.bytedance.im.core.model.Conversation r1 = (com.bytedance.im.core.model.Conversation) r1     // Catch: java.lang.Throwable -> L78
            if (r1 == 0) goto L76
            java.util.Map r1 = r1.getLocalKV()     // Catch: java.lang.Throwable -> L78
            java.lang.String r0 = r5.LIZIZ()     // Catch: java.lang.Throwable -> L78
            java.lang.Object r1 = r1.get(r0)     // Catch: java.lang.Throwable -> L78
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L78
            if (r1 == 0) goto L76
            com.google.gson.reflect.TypeToken r0 = r5.LIZJ()     // Catch: java.lang.Throwable -> L78
            java.lang.reflect.Type r0 = r0.getType()     // Catch: java.lang.Throwable -> L78
            java.lang.Object r1 = com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil.LJIIIIZZ(r1, r0)     // Catch: java.lang.Throwable -> L78
        L72:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L78
            goto L8e
        L76:
            r1 = r6
            goto L72
        L78:
            r4 = move-exception
            goto L7c
        L7a:
            r4 = move-exception
            r5 = r7
        L7c:
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.i.str4.fak1.com.com137"
            java.lang.String r0 = "g"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L8e:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 == 0) goto L95
            r1 = r6
        L95:
            if (r1 == 0) goto L9d
            androidx.collection.RenamedLruCache<java.lang.String, T> r0 = r5.LIZ
            r0.put(r8, r1)
        L9c:
            return r1
        L9d:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.streak.fake.common.CommonFakeStore.LIZ(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJ(java.lang.String r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.im.streak.fake.common.CommonFakeStore$remove$1
            if (r0 == 0) goto L80
            r5 = r10
            com.ss.android.ugc.aweme.im.streak.fake.common.CommonFakeStore$remove$1 r5 = (com.ss.android.ugc.aweme.im.streak.fake.common.CommonFakeStore$remove$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L80
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r7 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r6 = 2
            r0 = 1
            if (r1 == 0) goto L32
            if (r1 == r0) goto L28
            if (r1 != r6) goto L86
            kotlin.ResultKt.throwOnFailure(r7)
        L25:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L28:
            java.lang.Object r9 = r5.L$1
            java.lang.Object r3 = r5.L$0
            com.ss.android.ugc.aweme.im.streak.fake.common.CommonFakeStore r3 = (com.ss.android.ugc.aweme.im.streak.fake.common.CommonFakeStore) r3
            kotlin.ResultKt.throwOnFailure(r7)
            goto L43
        L32:
            kotlin.ResultKt.throwOnFailure(r7)
            r5.L$0 = r8
            r5.L$1 = r9
            r5.label = r0
            java.lang.Object r7 = com.ss.android.ugc.aweme.im.streak.fake.ext.FakeExtKt.LIZIZ(r9, r5)
            if (r7 != r4) goto L42
            return r4
        L42:
            r3 = r8
        L43:
            com.bytedance.im.core.model.Conversation r7 = (com.bytedance.im.core.model.Conversation) r7
            if (r7 != 0) goto L4a
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L4a:
            androidx.collection.RenamedLruCache<java.lang.String, T> r0 = r3.LIZ
            r0.remove(r9)
            java.lang.String r2 = r3.LIZIZ()
            java.lang.String r1 = ""
            r0 = 0
            com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LLLII(r7, r2, r1, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "store: "
            r1.append(r0)
            java.lang.String r0 = r3.LIZIZ()
            r1.append(r0)
            java.lang.String r0 = " removed!"
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r0 = 0
            r5.L$0 = r0
            r5.L$1 = r0
            r5.label = r6
            java.lang.Object r0 = com.ss.android.ugc.aweme.im.streak.fake.ext.FakeExtKt.LIZ(r1, r5)
            if (r0 != r4) goto L25
            return r4
        L80:
            com.ss.android.ugc.aweme.im.streak.fake.common.CommonFakeStore$remove$1 r5 = new com.ss.android.ugc.aweme.im.streak.fake.common.CommonFakeStore$remove$1
            r5.<init>(r8, r10)
            goto L12
        L86:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.streak.fake.common.CommonFakeStore.LJ(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0101  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJFF(java.lang.String r12, T r13, kotlin.coroutines.Continuation<? super java.lang.Boolean> r14) {
        /*
            Method dump skipped, instructions count: 281
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.streak.fake.common.CommonFakeStore.LJFF(java.lang.String, java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
