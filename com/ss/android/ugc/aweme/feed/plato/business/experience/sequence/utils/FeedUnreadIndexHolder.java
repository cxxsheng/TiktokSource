package com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.utils;

import X.AnonymousClass0223;
import X.InterfaceC8395039q;
import com.bytedance.android.ug.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedUnreadIndexHolder implements InterfaceC8395039q {
    public static final FeedUnreadIndexHolder LIZ = new FeedUnreadIndexHolder();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(443));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(444));

    public static ConcurrentHashMap LIZJ() {
        return (ConcurrentHashMap) LIZIZ.getValue();
    }

    public static List LIZIZ(String tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        return (List) LIZJ().get(tab);
    }

    @Override // X.InterfaceC8395039q
    public final void LJJL(String tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        LIZJ().remove(tab);
        ((ConcurrentHashMap) LIZJ.getValue()).remove(tab);
    }

    @Override // X.InterfaceC8395039q
    public final void LLJJJ(String tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        LIZJ().remove(tab);
        ((ConcurrentHashMap) LIZJ.getValue()).remove(tab);
    }

    public static int LJ(String str) {
        boolean z;
        String aid;
        List list = (List) LIZJ().get(str);
        int i = 0;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return -1;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList(list);
        Set set = (Set) ((ConcurrentHashMap) LIZJ.getValue()).get(str);
        if (set == null) {
            return 0;
        }
        int size = copyOnWriteArrayList.size() - 1;
        while (true) {
            if (-1 < size) {
                Aweme aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(copyOnWriteArrayList, size);
                if (aweme != null && (aid = aweme.getAid()) != null && set.contains(aid)) {
                    i = size;
                    break;
                }
                size--;
            } else {
                break;
            }
        }
        if (i == copyOnWriteArrayList.size() - 1) {
            return -1;
        }
        return i + 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZLLL(java.lang.String r7) {
        /*
            java.lang.String r0 = "tab"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r5 = -1
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.utils.UnreadFix.LIZ     // Catch: java.lang.Throwable -> L92
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L92
            java.lang.Number r0 = (java.lang.Number) r0     // Catch: java.lang.Throwable -> L92
            int r1 = r0.intValue()     // Catch: java.lang.Throwable -> L92
            r3 = 1
            java.lang.String r4 = "has_read_content"
            r6 = 0
            if (r1 == 0) goto L4c
            if (r1 == r3) goto L1e
            r0 = 2
            if (r1 != r0) goto L84
            goto L86
        L1e:
            java.util.concurrent.ConcurrentHashMap r0 = LIZJ()     // Catch: java.lang.Throwable -> L92
            java.lang.Object r0 = r0.get(r7)     // Catch: java.lang.Throwable -> L92
            java.util.List r0 = (java.util.List) r0     // Catch: java.lang.Throwable -> L92
            if (r0 == 0) goto L84
            java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Throwable -> L92
            r1 = 0
        L2f:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> L92
            if (r0 == 0) goto L84
            java.lang.Object r0 = r2.next()     // Catch: java.lang.Throwable -> L92
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0     // Catch: java.lang.Throwable -> L92
            java.lang.Object r0 = r0.getOtherParam(r4)     // Catch: java.lang.Throwable -> L92
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch: java.lang.Throwable -> L92
            if (r0 == 0) goto L8a
            int r0 = r0.intValue()     // Catch: java.lang.Throwable -> L92
            if (r0 < r3) goto L8a
            int r1 = r1 + 1
            goto L2f
        L4c:
            java.util.concurrent.ConcurrentHashMap r0 = LIZJ()     // Catch: java.lang.Throwable -> L92
            java.lang.Object r2 = r0.get(r7)     // Catch: java.lang.Throwable -> L92
            java.util.List r2 = (java.util.List) r2     // Catch: java.lang.Throwable -> L92
            if (r2 == 0) goto L84
            int r1 = r2.size()     // Catch: java.lang.Throwable -> L92
            int r1 = r1 - r3
        L5d:
            if (r5 >= r1) goto L7a
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r2, r1)     // Catch: java.lang.Throwable -> L92
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0     // Catch: java.lang.Throwable -> L92
            if (r0 == 0) goto L76
            java.lang.Object r0 = r0.getOtherParam(r4)     // Catch: java.lang.Throwable -> L92
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch: java.lang.Throwable -> L92
            if (r0 == 0) goto L76
            int r0 = r0.intValue()     // Catch: java.lang.Throwable -> L92
            if (r0 != r3) goto L76
            goto L79
        L76:
            int r1 = r1 + (-1)
            goto L5d
        L79:
            r6 = r1
        L7a:
            int r0 = r2.size()     // Catch: java.lang.Throwable -> L92
            int r0 = r0 - r3
            if (r6 == r0) goto L84
            int r1 = r6 + 1
            goto L8a
        L84:
            r1 = -1
            goto L8a
        L86:
            int r1 = LJ(r7)     // Catch: java.lang.Throwable -> L92
        L8a:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Throwable -> L92
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L92
            goto La5
        L92:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.f.pla1.bu.exp2.seq.ut.fee201"
            java.lang.String r2 = "gunrind"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        La5:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r1)
            if (r0 == 0) goto Laf
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
        Laf:
            java.lang.Number r1 = (java.lang.Number) r1
            int r0 = r1.intValue()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.utils.FeedUnreadIndexHolder.LIZLLL(java.lang.String):int");
    }

    public static void LIZ(Aweme aweme, String str) {
        Set concurrentHashSet;
        Lazy lazy = LIZJ;
        if (((ConcurrentHashMap) lazy.getValue()).get(str) == null) {
            concurrentHashSet = new ConcurrentHashSet();
        } else {
            concurrentHashSet = (Set) ((ConcurrentHashMap) lazy.getValue()).get(str);
        }
        String aid = aweme.getAid();
        if (aid != null && aid.length() != 0) {
            Intrinsics.checkNotNull(aid);
            if (concurrentHashSet != null) {
                concurrentHashSet.add(aid);
                LIZ.getClass();
                ((ConcurrentHashMap) lazy.getValue()).put(str, concurrentHashSet);
            }
        }
    }

    @Override // X.InterfaceC8395039q
    public final void LLJJJJJIL(String tab, Aweme aweme, List feedList) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedList, "feedList");
        LIZJ().put(tab, feedList);
        LIZ(aweme, tab);
        aweme.putOtherParams("has_read_content", 1);
    }

    @Override // X.InterfaceC8395039q
    public final void LLJJJJ(String tab, int i, Aweme aweme, List<? extends Aweme> feedList) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedList, "feedList");
        aweme.putOtherParams("has_read_content", 1);
        LIZ(aweme, tab);
        LIZJ().put(tab, feedList);
    }

    @Override // X.InterfaceC8395039q
    public final void LLJJJIL(final String tab, final int i, final Aweme aweme, final List<? extends Aweme> feedList) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedList, "feedList");
        LIZJ().put(tab, feedList);
        LIZ(aweme, tab);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageSelected ");
        sb.append(i);
        sb.append(' ');
        sb.append(aweme.getDesc());
        Log.i("FeedUnreadIndexHolder", StringBuilderCache.release(sb));
        aweme.putOtherParams("has_read_content", 1);
        AnonymousClass0223.LIZ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.utils.FeedUnreadIndexHolder$onPageSelected$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:51:0x0174  */
            @Override // kotlin.jvm.functions.Function0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                /*
                    Method dump skipped, instructions count: 585
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.utils.FeedUnreadIndexHolder$onPageSelected$1.invoke():java.lang.Object");
            }
        });
    }
}
