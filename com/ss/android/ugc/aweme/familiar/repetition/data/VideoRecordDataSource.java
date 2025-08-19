package com.ss.android.ugc.aweme.familiar.repetition.data;

import X.C087800En;
import X.C0UIK;
import X.C1745370vPY;
import X.C1D9S;
import X.C1D9T;
import X.C1D9U;
import X.C21629519e6;
import Y.AComparatorS78S0000000_25;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.familiar.repetition.data.db.VideoRecordDatabaseHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.net.monitor.FixSizeLinkedList;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes44.dex */
public final class VideoRecordDataSource {
    public static final HashSet<C1D9T> LIZ = new HashSet<>();
    public static final CopyOnWriteArraySet<C1D9S> LIZIZ = new CopyOnWriteArraySet<>();
    public static final CopyOnWriteArraySet<C1D9S> LIZJ = new CopyOnWriteArraySet<>();
    public static final CopyOnWriteArraySet<C1D9S> LIZLLL = new CopyOnWriteArraySet<>();
    public static final CopyOnWriteArraySet<C1D9S> LJ = new CopyOnWriteArraySet<>();
    public static final HashSet<String> LJFF = new HashSet<>();
    public static final FixSizeLinkedList<String> LJI = new FixSizeLinkedList<>(LivePhotoEditExperiments.DEFAULT);
    public static boolean LJII;

    public static String LJFF(int i) {
        String strLIZJ = LIZJ(i, AFLambdaS407S0000000_48.get$arr$(34));
        if (strLIZJ.length() == 0) {
            return null;
        }
        return strLIZJ;
    }

    public static String LJII(int i) {
        String strLIZJ = LIZJ(i, AFLambdaS407S0000000_48.get$arr$(37));
        if (strLIZJ.length() == 0) {
            return null;
        }
        return strLIZJ;
    }

    public static List LIZIZ(boolean z) {
        if (!LJII && z) {
            C1D9U c1d9u = VideoRecordDatabaseHelper.b;
            String curUserId = AccountProxyService.userService().getCurUserId();
            Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
            return CollectionsKt___CollectionsKt.toList(c1d9u.LIZ(curUserId).LIZ());
        }
        return CollectionsKt___CollectionsKt.toList(SetsKt___SetsKt.plus((Set) LIZJ, (Iterable) LJ));
    }

    public static void LJIIIZ(CopyOnWriteArraySet copyOnWriteArraySet, C1D9S c1d9s) {
        if (copyOnWriteArraySet.contains(c1d9s)) {
            copyOnWriteArraySet.remove(c1d9s);
        }
        copyOnWriteArraySet.add(c1d9s);
        LJFF.add(c1d9s.LIZ);
        C1D9U c1d9u = VideoRecordDatabaseHelper.b;
        String curUserId = AccountProxyService.userService().getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
        c1d9u.LIZ(curUserId).LIZJ(c1d9s);
        try {
            Iterator<C1D9T> it = LIZ.iterator();
            while (it.hasNext()) {
                it.next().LIZ();
            }
        } catch (ClassCastException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.rep8.dat.vid54", "nolis3", "java/lang/ClassCastException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "VideoRecordDataSource: listenerSet = " + LIZ);
        }
    }

    public static String LIZJ(int i, Function1 function1) {
        Set setPlus = SetsKt___SetsKt.plus((Set) LIZIZ, (Iterable) LIZLLL);
        CollectionsKt___CollectionsKt.sortedWith(setPlus, new AComparatorS78S0000000_25(52));
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setPlus) {
            if (hashSet.add(((C1D9S) obj).LIZ)) {
                arrayList.add(obj);
            }
        }
        List list = SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.map(SequencesKt___SequencesKt.distinctBy(SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(setPlus), new ALambdaS932S0100000_48(function1, (Function1<? super C1745370vPY, Unit>) 101)), AFLambdaS407S0000000_48.get$arr$(32)), AFLambdaS407S0000000_48.get$arr$(33)));
        Sequence sequenceFilter = SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(LIZIZ(true)), new ALambdaS932S0100000_48(function1, (Function1<? super C1745370vPY, Unit>) 100));
        SequencesKt___SequencesKt.distinctBy(sequenceFilter, AFLambdaS407S0000000_48.get$arr$(30));
        return CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt___CollectionsKt.take(CollectionsKt___CollectionsKt.distinct(CollectionsKt___CollectionsKt.plus((Collection) list, (Iterable) SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.map(sequenceFilter, AFLambdaS407S0000000_48.get$arr$(31))))), i), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
    }

    public static List LJI(boolean z, boolean z2) {
        int i;
        List listEmptyList;
        if (z) {
            i = C087800En.LIZ;
            if (i == 0) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
        } else {
            i = UserPublishActiveness.INVALID_VALUE;
        }
        List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(SetsKt___SetsKt.plus((Set) LIZIZ, (Iterable) LIZLLL), new AComparatorS78S0000000_25(53));
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSortedWith) {
            if (hashSet.add(((C1D9S) obj).LIZ)) {
                arrayList.add(obj);
            }
        }
        List listTake = CollectionsKt___CollectionsKt.take(listSortedWith, i);
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listTake, 10));
        Iterator it = listTake.iterator();
        while (it.hasNext()) {
            arrayList2.add(((C1D9S) it.next()).LIZ);
        }
        List list = CollectionsKt___CollectionsKt.toList(arrayList2);
        int size = i - list.size();
        if (size != 0) {
            listEmptyList = SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.map(SequencesKt___SequencesKt.take(SequencesKt___SequencesKt.distinctBy(SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(LIZIZ(z2)), new ALambdaS932S0100000_48(list, (List<String>) 102)), AFLambdaS407S0000000_48.get$arr$(35)), size), AFLambdaS407S0000000_48.get$arr$(36)));
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("forceGet = ");
        sb.append(z2);
        sb.append(", hasQueryFromDB = ");
        sb.append(LJII);
        sb.append(", diskList = ");
        sb.append(listEmptyList);
        CrashlyticsWrapper.log("FamiliarFeedDistinct: VideoRecordDataSource ", StringBuilderCache.release(sb));
        return CollectionsKt___CollectionsKt.distinct(CollectionsKt___CollectionsKt.plus((Collection) list, (Iterable) listEmptyList));
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Collection LJ(com.ss.android.ugc.aweme.feed.model.Aweme r11, java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.familiar.repetition.data.VideoRecordDataSource.LJ(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):java.util.Collection");
    }

    public static boolean LIZ(List list, List list2, Function2 function2) {
        if (list.isEmpty() || list2.isEmpty()) {
            return false;
        }
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (Object obj : list) {
                if ((list2 instanceof Collection) && list2.isEmpty()) {
                    return false;
                }
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    Set set = (Set) it.next();
                    if (!(set instanceof Collection) || !set.isEmpty()) {
                        Iterator it2 = set.iterator();
                        while (it2.hasNext()) {
                            if (((Boolean) function2.invoke(it2.next(), obj)).booleanValue()) {
                                break;
                            }
                        }
                    }
                }
                return false;
            }
        }
        return true;
    }

    public static Collection LIZLLL(Aweme aweme, String str, FTCacheLevel cacheLevel) {
        CopyOnWriteArraySet<C1D9S> copyOnWriteArraySet;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(cacheLevel, "cacheLevel");
        if (C0UIK.LIZ[cacheLevel.ordinal()] == 1) {
            return LJ(aweme, str);
        }
        Collection collectionLJ = LJ(aweme, str);
        if (collectionLJ != null) {
            return collectionLJ;
        }
        if (C21629519e6.LJJLIIIJLJLI(aweme) && !aweme.isFamiliarGroup()) {
            return null;
        }
        if (Intrinsics.areEqual(str, "homepage_familiar")) {
            copyOnWriteArraySet = LIZJ;
        } else {
            copyOnWriteArraySet = LJ;
        }
        Iterator<C1D9S> it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            C1D9S next = it.next();
            if (Intrinsics.areEqual(aweme.getAid(), next.LIZ)) {
                if (next == null) {
                    return null;
                }
                return SetsKt__SetsJVMKt.setOf(next);
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0074, code lost:
    
        if (r2 == 0) goto L34;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJIIIIZZ(com.ss.android.ugc.aweme.feed.model.Aweme r6, final java.lang.String r7, com.ss.android.ugc.aweme.familiar.repetition.data.FTCacheLevel r8) {
        /*
            java.lang.String r0 = "cacheLevel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r5 = 0
            if (r6 == 0) goto Lde
            java.lang.String r1 = r6.getAid()
            if (r1 == 0) goto Lde
            boolean r0 = X.C21629519e6.LJJLIIIJLJLI(r6)
            if (r0 == 0) goto L45
            boolean r0 = r6.isFamiliarGroup()
            if (r0 != 0) goto L45
            com.ss.android.ugc.aweme.feed.model.StoryGroupStruct r0 = r6.getStoryGroup()
            if (r0 == 0) goto Ldd
            java.util.List r0 = r0.getStoryIdList()
            if (r0 == 0) goto Ldd
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r1 = r0.iterator()
        L2f:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L77
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.feed.model.StoryIdStruct r0 = (com.ss.android.ugc.aweme.feed.model.StoryIdStruct) r0
            java.lang.String r0 = r0.getStoryId()
            if (r0 == 0) goto L2f
            r2.add(r0)
            goto L2f
        L45:
            boolean r0 = X.C21629519e6.LJIJI(r6)
            if (r0 == 0) goto L70
            com.ss.ugc.aweme.CFGroupStruct r0 = r6.cfGroup
            if (r0 == 0) goto L76
            java.util.List<com.ss.ugc.aweme.CFIdStruct> r0 = r0.cfIdList
            if (r0 == 0) goto L76
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r1 = r0.iterator()
        L5c:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L77
            java.lang.Object r0 = r1.next()
            com.ss.ugc.aweme.CFIdStruct r0 = (com.ss.ugc.aweme.CFIdStruct) r0
            java.lang.String r0 = r0.id
            if (r0 == 0) goto L5c
            r2.add(r0)
            goto L5c
        L70:
            java.util.List r2 = kotlin.collections.CollectionsKt.listOf(r1)
            if (r2 != 0) goto L77
        L76:
            return r5
        L77:
            r3 = 1
            if (r2 == 0) goto Ldd
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto Ldd
            java.lang.String r0 = "homepage_familiar"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r0)
            r4 = 2
            if (r0 == 0) goto Lb4
            int[] r1 = X.C0UIK.LIZ
            int r0 = r8.ordinal()
            r0 = r1[r0]
            if (r0 != r3) goto La5
            java.util.concurrent.CopyOnWriteArraySet<X.1D9S> r0 = com.ss.android.ugc.aweme.familiar.repetition.data.VideoRecordDataSource.LIZIZ
            java.util.List r1 = kotlin.collections.CollectionsKt.listOf(r0)
        L99:
            r0 = 3
            kotlin.jvm.internal.AFLambdaS462S0000000_48 r0 = kotlin.jvm.internal.AFLambdaS462S0000000_48.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS462S0000000_48 r0 = (kotlin.jvm.internal.AFLambdaS462S0000000_48) r0
            boolean r0 = LIZ(r2, r1, r0)
            return r0
        La5:
            java.util.concurrent.CopyOnWriteArraySet[] r1 = new java.util.concurrent.CopyOnWriteArraySet[r4]
            java.util.concurrent.CopyOnWriteArraySet<X.1D9S> r0 = com.ss.android.ugc.aweme.familiar.repetition.data.VideoRecordDataSource.LIZIZ
            r1[r5] = r0
            java.util.concurrent.CopyOnWriteArraySet<X.1D9S> r0 = com.ss.android.ugc.aweme.familiar.repetition.data.VideoRecordDataSource.LIZJ
            r1[r3] = r0
            java.util.List r1 = kotlin.collections.CollectionsKt.listOf(r1)
            goto L99
        Lb4:
            int[] r1 = X.C0UIK.LIZ
            int r0 = r8.ordinal()
            r0 = r1[r0]
            if (r0 != r3) goto Lce
            java.util.concurrent.CopyOnWriteArraySet<X.1D9S> r0 = com.ss.android.ugc.aweme.familiar.repetition.data.VideoRecordDataSource.LIZLLL
            java.util.List r1 = kotlin.collections.CollectionsKt.listOf(r0)
        Lc4:
            com.ss.android.ugc.aweme.familiar.repetition.data.VideoRecordDataSource$hasAllRead$allRead$2 r0 = new com.ss.android.ugc.aweme.familiar.repetition.data.VideoRecordDataSource$hasAllRead$allRead$2
            r0.<init>()
            boolean r0 = LIZ(r2, r1, r0)
            return r0
        Lce:
            java.util.concurrent.CopyOnWriteArraySet[] r1 = new java.util.concurrent.CopyOnWriteArraySet[r4]
            java.util.concurrent.CopyOnWriteArraySet<X.1D9S> r0 = com.ss.android.ugc.aweme.familiar.repetition.data.VideoRecordDataSource.LIZLLL
            r1[r5] = r0
            java.util.concurrent.CopyOnWriteArraySet<X.1D9S> r0 = com.ss.android.ugc.aweme.familiar.repetition.data.VideoRecordDataSource.LJ
            r1[r3] = r0
            java.util.List r1 = kotlin.collections.CollectionsKt.listOf(r1)
            goto Lc4
        Ldd:
            return r5
        Lde:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.familiar.repetition.data.VideoRecordDataSource.LJIIIIZZ(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, com.ss.android.ugc.aweme.familiar.repetition.data.FTCacheLevel):boolean");
    }
}
