package com.ss.android.ugc.aweme.payment.insert;

import X.AnonymousClass0373;
import X.C1695730u7U;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.experiment.PlayletInsertAdCacheTimeExp;
import com.ss.android.ugc.aweme.payment.experiment.PlayletInsertAdLiveCacheTimeExp;
import com.ss.android.ugc.aweme.payment.experiment.PlayletInsertAdRefreshProgressExp;
import com.ss.android.ugc.aweme.payment.experiment.PlayletInsertAdRefreshTimeExp;
import com.ss.android.ugc.aweme.playlet.service.IPlayletAdInsertCacheService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AdInsertCacheCenter implements IPlayletAdInsertCacheService {
    public static volatile AdInsertCacheCenter LJI;
    public final String LIZ = "AdInsertCacheCenter";
    public List<Pair<Long, Aweme>> LIZIZ = new ArrayList();
    public List<Pair<Long, Aweme>> LIZJ = new ArrayList();
    public final Map<Integer, Set<AnonymousClass0373>> LIZLLL = new LinkedHashMap();
    public final Map<Integer, Set<String>> LJ = new LinkedHashMap();
    public final Map<Integer, Set<String>> LJFF = new LinkedHashMap();

    public static AdInsertCacheCenter LJIIIIZZ() {
        if (LJI == null) {
            synchronized (AdInsertCacheCenter.class) {
                if (LJI == null) {
                    LJI = new AdInsertCacheCenter();
                }
            }
        }
        return LJI;
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletAdInsertCacheService
    public final int LIZLLL() {
        return ((Number) PlayletInsertAdRefreshProgressExp.LIZ.getValue()).intValue();
    }

    public static boolean LJI() {
        if (((Number) PlayletInsertAdCacheTimeExp.LIZ.getValue()).intValue() <= 0 && ((Number) PlayletInsertAdLiveCacheTimeExp.LIZ.getValue()).intValue() <= 0) {
            return false;
        }
        return true;
    }

    public static boolean LJIIJ() {
        int iIntValue;
        if (((Number) PlayletInsertAdRefreshTimeExp.LIZ.getValue()).intValue() <= 0 || (iIntValue = ((Number) PlayletInsertAdRefreshProgressExp.LIZ.getValue()).intValue()) < 0 || iIntValue >= 101) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletAdInsertCacheService
    public final void close(int i) {
        if (LJI() || LJIIJ()) {
            this.LIZLLL.remove(Integer.valueOf(i));
        }
        if (LJIIJ()) {
            this.LJ.remove(Integer.valueOf(i));
        }
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletAdInsertCacheService
    public final void LIZIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (LJI() && aweme.isAd()) {
            if (aweme.isLive() && ((Number) PlayletInsertAdLiveCacheTimeExp.LIZ.getValue()).intValue() <= 0) {
                return;
            }
            if (C1695730u7U.LJJIJIIJIL(aweme)) {
                ((ArrayList) this.LIZJ).add(0, new Pair(Long.valueOf(System.currentTimeMillis()), aweme));
            } else {
                ((ArrayList) this.LIZIZ).add(0, new Pair(Long.valueOf(System.currentTimeMillis()), aweme));
            }
        }
    }

    public final void LJII(boolean z) {
        ArrayList arrayList = new ArrayList();
        if (z) {
            Iterator<T> it = this.LIZJ.iterator();
            while (it.hasNext()) {
                Pair<Long, ? extends Aweme> pair = (Pair) it.next();
                if (LJIIIZ(0, pair)) {
                    arrayList.add(pair);
                }
            }
            String str = this.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("clearExpiredAd after; blockAds: ");
            sb.append(arrayList);
            ALog.i(str, StringBuilderCache.release(sb));
            this.LIZJ = arrayList;
            return;
        }
        Iterator<T> it2 = this.LIZIZ.iterator();
        while (it2.hasNext()) {
            Pair<Long, ? extends Aweme> pair2 = (Pair) it2.next();
            if (LJIIIZ(0, pair2)) {
                arrayList.add(pair2);
            }
        }
        String str2 = this.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("clearExpiredAd after; unblockAds: ");
        sb2.append(arrayList);
        ALog.i(str2, StringBuilderCache.release(sb2));
        this.LIZIZ = arrayList;
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletAdInsertCacheService
    public final void LJ(int i, Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (!LJI() && !LJIIJ()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        AnonymousClass0373 anonymousClass0373 = new AnonymousClass0373(jCurrentTimeMillis, aid, C1695730u7U.LJJIJIIJIL(aweme) ? 1 : 0);
        if (this.LIZLLL.containsKey(Integer.valueOf(i))) {
            Set set = (Set) ((LinkedHashMap) this.LIZLLL).get(Integer.valueOf(i));
            if (set != null) {
                set.add(anonymousClass0373);
                return;
            }
            return;
        }
        this.LIZLLL.put(Integer.valueOf(i), SetsKt__SetsKt.mutableSetOf(anonymousClass0373));
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletAdInsertCacheService
    public final void LIZJ(int i, Aweme aweme) {
        if (aweme == null) {
            return;
        }
        if (LJI()) {
            ArrayList arrayList = new ArrayList();
            if (C1695730u7U.LJJIJIIJIL(aweme)) {
                Iterator it = ((ArrayList) this.LIZJ).iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    if (!Intrinsics.areEqual(((Aweme) pair.getSecond()).getAid(), aweme.getAid())) {
                        arrayList.add(pair);
                    }
                }
                String str = this.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("removeAd after; blockAds: ");
                sb.append(arrayList);
                ALog.i(str, StringBuilderCache.release(sb));
                this.LIZJ = arrayList;
            } else {
                Iterator it2 = ((ArrayList) this.LIZIZ).iterator();
                while (it2.hasNext()) {
                    Pair pair2 = (Pair) it2.next();
                    if (!Intrinsics.areEqual(((Aweme) pair2.getSecond()).getAid(), aweme.getAid())) {
                        arrayList.add(pair2);
                    }
                }
                String str2 = this.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("removeAd after; unblockAds: ");
                sb2.append(arrayList);
                ALog.i(str2, StringBuilderCache.release(sb2));
                this.LIZIZ = arrayList;
            }
        }
        if (LJIIJ()) {
            String str3 = "";
            if (this.LJFF.containsKey(Integer.valueOf(i))) {
                Set set = (Set) ((LinkedHashMap) this.LJFF).get(Integer.valueOf(i));
                if (set != null) {
                    String aid = aweme.getAid();
                    if (aid != null) {
                        str3 = aid;
                    }
                    set.add(str3);
                    return;
                }
                return;
            }
            Map<Integer, Set<String>> map = this.LJFF;
            Integer numValueOf = Integer.valueOf(i);
            String[] strArr = new String[1];
            String aid2 = aweme.getAid();
            if (aid2 != null) {
                str3 = aid2;
            }
            strArr[0] = str3;
            map.put(numValueOf, SetsKt__SetsKt.mutableSetOf(strArr));
        }
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletAdInsertCacheService
    public final Aweme LJFF(int i, boolean z) {
        Object next;
        Object next2;
        Object second = null;
        if (!LJI()) {
            return null;
        }
        if (z) {
            String str = this.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getAd before; blockAds: ");
            sb.append(this.LIZJ);
            sb.append(", currentTime: ");
            sb.append(System.currentTimeMillis());
            ALog.i(str, StringBuilderCache.release(sb));
            Iterator it = ((ArrayList) this.LIZJ).iterator();
            while (true) {
                if (it.hasNext()) {
                    next2 = it.next();
                    if (LJIIIZ(i, (Pair) next2)) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            Pair pair = (Pair) next2;
            if (pair != null) {
                second = pair.getSecond();
            }
            LJII(true);
        } else {
            String str2 = this.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getAd before; unblockAds: ");
            sb2.append(this.LIZIZ);
            sb2.append(", currentTime: ");
            sb2.append(System.currentTimeMillis());
            ALog.i(str2, StringBuilderCache.release(sb2));
            Iterator it2 = ((ArrayList) this.LIZIZ).iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    if (LJIIIZ(i, (Pair) next)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            Pair pair2 = (Pair) next;
            if (pair2 != null) {
                second = pair2.getSecond();
            }
            LJII(false);
        }
        return (Aweme) second;
    }

    public final boolean LJIIIZ(int i, Pair<Long, ? extends Aweme> pair) {
        long jLongValue = pair.getFirst().longValue();
        Aweme second = pair.getSecond();
        Set set = (Set) ((LinkedHashMap) this.LIZLLL).get(Integer.valueOf(i));
        Object obj = null;
        if (set != null) {
            Iterator it = set.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((AnonymousClass0373) next).LIZIZ, second.getAid())) {
                    obj = next;
                    break;
                }
            }
        }
        if (obj != null) {
            String str = this.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getAd isValid; already inserted, pageInsertCaches: ");
            sb.append(this.LIZLLL);
            ALog.i(str, StringBuilderCache.release(sb));
            return false;
        }
        if (second.isLive()) {
            if (jLongValue <= System.currentTimeMillis() - (((Number) PlayletInsertAdLiveCacheTimeExp.LIZ.getValue()).intValue() * 60000)) {
                return false;
            }
        } else if (jLongValue <= System.currentTimeMillis() - (((Number) PlayletInsertAdCacheTimeExp.LIZ.getValue()).intValue() * 60000)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletAdInsertCacheService
    public final boolean LIZ(int i, Aweme currentAweme, Aweme insertAd) {
        Object next;
        Intrinsics.checkNotNullParameter(currentAweme, "currentAweme");
        Intrinsics.checkNotNullParameter(insertAd, "insertAd");
        boolean z = false;
        if (!LJIIJ()) {
            return false;
        }
        if (this.LJ.containsKey(Integer.valueOf(i))) {
            Set set = (Set) ((LinkedHashMap) this.LJ).get(Integer.valueOf(i));
            if (set != null && CollectionsKt___CollectionsKt.contains(set, currentAweme.getAid())) {
                String str = this.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("checkNextAdExpired; already replaced, pageReplaceCaches: ");
                sb.append(this.LJ);
                ALog.i(str, StringBuilderCache.release(sb));
                return false;
            }
        }
        if (this.LJFF.containsKey(Integer.valueOf(i))) {
            Set set2 = (Set) ((LinkedHashMap) this.LJFF).get(Integer.valueOf(i));
            if (set2 != null && CollectionsKt___CollectionsKt.contains(set2, insertAd.getAid())) {
                String str2 = this.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("checkNextAdExpired; already shown, pageShownAds: ");
                sb2.append(this.LJFF);
                ALog.i(str2, StringBuilderCache.release(sb2));
                return false;
            }
        }
        Set set3 = (Set) ((LinkedHashMap) this.LIZLLL).get(Integer.valueOf(i));
        if (set3 != null) {
            Iterator it = set3.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    AnonymousClass0373 anonymousClass0373 = (AnonymousClass0373) next;
                    if (Intrinsics.areEqual(anonymousClass0373.LIZIZ, insertAd.getAid()) && anonymousClass0373.LIZJ == C1695730u7U.LJJIJIIJIL(insertAd)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            AnonymousClass0373 anonymousClass03732 = (AnonymousClass0373) next;
            if (anonymousClass03732 != null) {
                if (System.currentTimeMillis() - anonymousClass03732.LIZ > ((Number) PlayletInsertAdRefreshTimeExp.LIZ.getValue()).intValue() * 60000) {
                    z = true;
                    Set set4 = (Set) ((LinkedHashMap) this.LJ).get(Integer.valueOf(i));
                    if (set4 != null) {
                        String aid = currentAweme.getAid();
                        if (aid == null) {
                            aid = "";
                        }
                        set4.add(aid);
                    }
                }
                String str3 = this.LIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("checkNextAdExpired; expired: ");
                sb3.append(z);
                ALog.i(str3, StringBuilderCache.release(sb3));
            }
        }
        return z;
    }
}
