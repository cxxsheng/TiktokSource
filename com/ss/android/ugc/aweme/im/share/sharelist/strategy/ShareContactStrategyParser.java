package com.ss.android.ugc.aweme.im.share.sharelist.strategy;

import X.C1856560yIt;
import X.C1856700yJ7;
import X.InterfaceC1856650yJ2;
import X.InterfaceC498090JYm;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.ShareListConfig;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;

/* loaded from: classes47.dex */
public final class ShareContactStrategyParser implements InterfaceC498090JYm {
    public final String LIZ;
    public final InterfaceC1856650yJ2 LIZIZ;
    public final Map<String, String> LIZJ;
    public final int LIZLLL;
    public int LJ;
    public ShareListConfig LJFF;
    public final CopyOnWriteArrayList<IMContact> LJI;
    public boolean LJII;
    public final AtomicBoolean LJIIIIZZ;

    @Override // X.InterfaceC498090JYm
    public final Map<String, String> getMobExt() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC498090JYm
    public final boolean hasMore() {
        return this.LJII;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJFF(kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.im.sdk.chat.strategy.ShareListConfig> r22) {
        /*
            r21 = this;
            r3 = r22
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.im.share.sharelist.strategy.ShareContactStrategyParser$getContactListParseConfig$1
            r5 = r21
            if (r0 == 0) goto Lb9
            r4 = r3
            com.ss.android.ugc.aweme.im.share.sharelist.strategy.ShareContactStrategyParser$getContactListParseConfig$1 r4 = (com.ss.android.ugc.aweme.im.share.sharelist.strategy.ShareContactStrategyParser$getContactListParseConfig$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lb9
            int r2 = r2 - r1
            r4.label = r2
        L16:
            java.lang.Object r1 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r2 = 1
            if (r0 == 0) goto L8c
            if (r0 != r2) goto Lc0
            java.lang.Object r3 = r4.L$0
            com.ss.android.ugc.aweme.im.share.sharelist.strategy.ShareContactStrategyParser r3 = (com.ss.android.ugc.aweme.im.share.sharelist.strategy.ShareContactStrategyParser) r3
            kotlin.ResultKt.throwOnFailure(r1)
        L2a:
            com.ss.android.ugc.aweme.im.internal.IChatRoomService r1 = X.C1754270vdu.LIZIZ()
            X.0v0v r4 = new X.0v0v
            r5 = 0
            java.lang.String r14 = r3.LIZ
            r19 = 0
            r20 = 64511(0xfbff, float:9.0399E-41)
            r6 = r5
            r7 = r5
            r8 = r5
            r9 = r5
            r10 = r5
            r11 = r5
            r12 = r5
            r13 = r5
            r15 = r5
            r16 = r5
            r17 = r5
            r18 = r5
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            java.lang.String r0 = "share_list_rule"
            com.ss.android.ugc.aweme.im.service.model.IBusinessData r5 = r1.LJJJJLL(r0, r4)
            boolean r0 = r5 instanceof com.ss.android.ugc.aweme.im.sdk.chat.strategy.ShareListConfig
            if (r0 != 0) goto L55
            r5 = 0
        L55:
            r0 = 2
            kotlin.Pair[] r4 = new kotlin.Pair[r0]
            java.lang.String r1 = "enter_from"
            java.lang.String r0 = r3.LIZ
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            r0 = 0
            r4[r19] = r1
            if (r5 == 0) goto L66
            r0 = 1
        L66:
            java.lang.String r1 = X.C404380Fmb.LJFF(r0)
            java.lang.String r0 = "success"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            r4[r2] = r0
            java.util.Map r1 = kotlin.collections.MapsKt.mapOf(r4)
            java.lang.String r0 = "tech_growth_share_list_strategy"
            X.C1866710yZG.LJFF(r0, r1)
            if (r5 != 0) goto L8b
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.share.settings.IMShareContactListStrategyConfig.LIZIZ
            java.lang.Object r1 = r0.getValue()
            java.util.Map r1 = (java.util.Map) r1
            java.lang.String r0 = r3.LIZ
            java.lang.Object r5 = r1.get(r0)
        L8b:
            return r5
        L8c:
            kotlin.ResultKt.throwOnFailure(r1)
            com.ss.android.ugc.aweme.im.sdk.chat.strategy.ShareListConfig r0 = r5.LJFF
            if (r0 == 0) goto L94
            return r0
        L94:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "parse "
            r1.append(r0)
            java.lang.String r0 = r5.LIZ
            r1.append(r0)
            java.lang.String r0 = " start"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r4.L$0 = r5
            r4.label = r2
            kotlin.Unit r0 = X.C1856690yJ6.LIZ(r0, r4)
            if (r0 != r3) goto Lb6
            return r3
        Lb6:
            r3 = r5
            goto L2a
        Lb9:
            com.ss.android.ugc.aweme.im.share.sharelist.strategy.ShareContactStrategyParser$getContactListParseConfig$1 r4 = new com.ss.android.ugc.aweme.im.share.sharelist.strategy.ShareContactStrategyParser$getContactListParseConfig$1
            r4.<init>(r5, r3)
            goto L16
        Lc0:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.share.sharelist.strategy.ShareContactStrategyParser.LJFF(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJI(kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.im.service.model.IMContact>> r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.im.share.sharelist.strategy.ShareContactStrategyParser$loadMoreInternal$1
            if (r0 == 0) goto La3
            r5 = r10
            com.ss.android.ugc.aweme.im.share.sharelist.strategy.ShareContactStrategyParser$loadMoreInternal$1 r5 = (com.ss.android.ugc.aweme.im.share.sharelist.strategy.ShareContactStrategyParser$loadMoreInternal$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto La3
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r8 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r6 = 2
            r3 = 0
            r7 = 1
            if (r0 == 0) goto L3a
            if (r0 == r7) goto L32
            if (r0 != r6) goto Laa
            java.lang.Object r2 = r5.L$0
            com.ss.android.ugc.aweme.im.share.sharelist.strategy.ShareContactStrategyParser r2 = (com.ss.android.ugc.aweme.im.share.sharelist.strategy.ShareContactStrategyParser) r2
            kotlin.ResultKt.throwOnFailure(r8)
        L2a:
            java.util.concurrent.atomic.AtomicBoolean r0 = r2.LJIIIIZZ
            r0.set(r3)
        L2f:
            java.util.concurrent.CopyOnWriteArrayList<com.ss.android.ugc.aweme.im.service.model.IMContact> r0 = r2.LJI
            return r0
        L32:
            java.lang.Object r2 = r5.L$0
            com.ss.android.ugc.aweme.im.share.sharelist.strategy.ShareContactStrategyParser r2 = (com.ss.android.ugc.aweme.im.share.sharelist.strategy.ShareContactStrategyParser) r2
            kotlin.ResultKt.throwOnFailure(r8)
            goto L55
        L3a:
            kotlin.ResultKt.throwOnFailure(r8)
            boolean r0 = r9.LJII
            if (r0 == 0) goto La1
            java.util.concurrent.atomic.AtomicBoolean r0 = r9.LJIIIIZZ
            boolean r0 = r0.compareAndSet(r3, r7)
            if (r0 == 0) goto La1
            r5.L$0 = r9
            r5.label = r7
            java.lang.Object r8 = r9.LJII(r5)
            if (r8 != r4) goto L54
            return r4
        L54:
            r2 = r9
        L55:
            java.util.List r8 = (java.util.List) r8
            java.util.concurrent.CopyOnWriteArrayList<com.ss.android.ugc.aweme.im.service.model.IMContact> r0 = r2.LJI
            r0.addAll(r8)
            java.util.concurrent.CopyOnWriteArrayList<com.ss.android.ugc.aweme.im.service.model.IMContact> r0 = r2.LJI
            int r1 = r0.size()
            com.ss.android.ugc.aweme.im.sdk.chat.strategy.ShareListConfig r0 = r2.LJFF
            if (r0 == 0) goto L9e
            java.lang.Integer r0 = r0.LIZLLL()
            if (r0 == 0) goto L9e
            int r0 = r0.intValue()
        L70:
            if (r1 < r0) goto L9c
            r1 = 1
        L73:
            boolean r0 = r8.isEmpty()
            if (r1 != 0) goto L9a
            if (r0 != 0) goto L9a
        L7b:
            r2.LJII = r7
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "hasMore: "
            r1.append(r0)
            boolean r0 = r2.LJII
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r5.L$0 = r2
            r5.label = r6
            kotlin.Unit r0 = X.C1856690yJ6.LIZ(r0, r5)
            if (r0 != r4) goto L2a
            return r4
        L9a:
            r7 = 0
            goto L7b
        L9c:
            r1 = 0
            goto L73
        L9e:
            int r0 = r2.LIZLLL
            goto L70
        La1:
            r2 = r9
            goto L2f
        La3:
            com.ss.android.ugc.aweme.im.share.sharelist.strategy.ShareContactStrategyParser$loadMoreInternal$1 r5 = new com.ss.android.ugc.aweme.im.share.sharelist.strategy.ShareContactStrategyParser$loadMoreInternal$1
            r5.<init>(r9, r10)
            goto L12
        Laa:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.share.sharelist.strategy.ShareContactStrategyParser.LJI(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0131 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0132 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJII(kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.im.service.model.IMContact>> r15) {
        /*
            Method dump skipped, instructions count: 312
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.share.sharelist.strategy.ShareContactStrategyParser.LJII(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // X.InterfaceC498090JYm
    public final Object LIZ(Integer num, Continuation<? super List<? extends IMContact>> continuation) {
        if (num != null) {
            this.LJ = num.intValue();
        }
        if (continuation.getContext().get(C1856700yJ7.b) == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(System.currentTimeMillis());
            sb.append('#');
            sb.append(hashCode());
            return BuildersKt.withContext(continuation.getContext().plus(new C1856700yJ7(StringBuilderCache.release(sb))), new ShareContactStrategyParser$loadMore$2(this, null), continuation);
        }
        return LJI(continuation);
    }

    public ShareContactStrategyParser(String scene, int i, int i2) {
        C1856560yIt contactLoader;
        i = (i2 & 2) != 0 ? UserPublishActiveness.INVALID_VALUE : i;
        if ((i2 & 4) != 0) {
            contactLoader = new C1856560yIt();
        } else {
            contactLoader = null;
        }
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(contactLoader, "contactLoader");
        this.LIZ = scene;
        this.LIZIZ = contactLoader;
        this.LIZJ = new LinkedHashMap();
        this.LIZLLL = 25;
        this.LJ = i;
        this.LJI = new CopyOnWriteArrayList<>();
        this.LJII = true;
        this.LJIIIIZZ = new AtomicBoolean(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJ(java.util.Map<java.lang.String, java.lang.String> r16, com.ss.android.ugc.aweme.im.sdk.chat.strategy.ShareListConfig r17, java.util.List<java.lang.String> r18, java.util.List<? extends com.ss.android.ugc.aweme.im.service.model.IMContact> r19, int r20, kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.im.service.model.IMContact>> r21) {
        /*
            Method dump skipped, instructions count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.share.sharelist.strategy.ShareContactStrategyParser.LJ(java.util.Map, com.ss.android.ugc.aweme.im.sdk.chat.strategy.ShareListConfig, java.util.List, java.util.List, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0097, code lost:
    
        if (r6 == null) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d4 A[LOOP:0: B:32:0x00ce->B:34:0x00d4, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0120  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(java.lang.String r22, int r23, java.util.List<? extends com.ss.android.ugc.aweme.im.service.model.IMContact> r24, java.util.List<java.lang.String> r25, java.util.Map<java.lang.String, java.lang.String> r26, com.ss.android.ugc.aweme.im.sdk.chat.strategy.ShareListConfig r27, int r28, kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.im.service.model.IMContact>> r29) {
        /*
            Method dump skipped, instructions count: 303
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.share.sharelist.strategy.ShareContactStrategyParser.LIZLLL(java.lang.String, int, java.util.List, java.util.List, java.util.Map, com.ss.android.ugc.aweme.im.sdk.chat.strategy.ShareListConfig, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Path cross not found for [B:50:0x0189, B:59:0x01d9], limit reached: 75 */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01d8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01f7  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x00bd -> B:13:0x0056). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00d5 -> B:13:0x0056). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x01d6 -> B:13:0x0056). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(java.util.Map<java.lang.String, java.lang.String> r29, java.util.List<com.ss.android.ugc.aweme.im.sdk.chat.strategy.ShareListInfo> r30, java.util.List<java.lang.String> r31, java.util.List<? extends com.ss.android.ugc.aweme.im.service.model.IMContact> r32, java.util.List<com.ss.android.ugc.aweme.im.service.model.IMContact> r33, int r34, int r35, kotlin.coroutines.Continuation<? super kotlin.Unit> r36) {
        /*
            Method dump skipped, instructions count: 521
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.share.sharelist.strategy.ShareContactStrategyParser.LIZIZ(java.util.Map, java.util.List, java.util.List, java.util.List, java.util.List, int, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Path cross not found for [B:76:0x020b, B:85:0x025c], limit reached: 98 */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x025b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x027a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x00bd -> B:13:0x0056). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00d5 -> B:13:0x0056). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:83:0x0259 -> B:13:0x0056). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(java.util.Map<java.lang.String, java.lang.String> r31, java.util.List<com.ss.android.ugc.aweme.im.sdk.chat.strategy.InsertListInfo> r32, java.util.List<java.lang.String> r33, java.util.List<? extends com.ss.android.ugc.aweme.im.service.model.IMContact> r34, java.util.List<com.ss.android.ugc.aweme.im.service.model.IMContact> r35, int r36, int r37, kotlin.coroutines.Continuation<? super kotlin.Unit> r38) {
        /*
            Method dump skipped, instructions count: 652
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.share.sharelist.strategy.ShareContactStrategyParser.LIZJ(java.util.Map, java.util.List, java.util.List, java.util.List, java.util.List, int, int, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
