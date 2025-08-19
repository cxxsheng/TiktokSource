package com.ss.android.ugc.aweme.awemeservice;

import X.C15C6;
import X.C1EIG;
import X.C206800kB;
import X.C21560919Jk;
import X.C2333821GGz;
import Y.ACallableS141S0200000_50;
import Y.ACallableS436S0100000_50;
import Y.AContinuationS694S0100000_50;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeCollectEventDispatcher;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public class AwemeService implements IAwemeService {
    public static volatile AwemeService LIZ;

    public static AwemeService LJIJJ() {
        if (LIZ == null) {
            synchronized (AwemeService.class) {
                if (LIZ == null) {
                    LIZ = new AwemeService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.awemeservice.api.IAwemeService
    public final void LJIIL() {
        C2333821GGz.LJ();
    }

    public static IAwemeService LJIJI() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAwemeService.class, false);
        if (serviceFromMap != null) {
            return (IAwemeService) serviceFromMap;
        }
        return LJIJJ();
    }

    @Override // com.ss.android.ugc.aweme.awemeservice.api.IAwemeService
    public final void clearCache() {
        C2333821GGz c2333821GGzLJ = C2333821GGz.LJ();
        c2333821GGzLJ.getClass();
        Task.callInBackground(new ACallableS436S0100000_50(c2333821GGzLJ, 4));
    }

    @Override // com.ss.android.ugc.aweme.awemeservice.api.IAwemeService
    public final void LIZLLL() {
        Iterator<Aweme> it = C2333821GGz.LJ().LIZ.values().iterator();
        while (it.hasNext()) {
            it.next().setFeedCount(0L);
        }
    }

    @Override // com.ss.android.ugc.aweme.awemeservice.api.IAwemeService
    public final boolean LJ(Aweme aweme) {
        C2333821GGz.LJ().getClass();
        return C2333821GGz.LJFF(aweme);
    }

    @Override // com.ss.android.ugc.aweme.awemeservice.api.IAwemeService
    public final Aweme LJI(String str) {
        return C21560919Jk.LIZJ().LIZ(str);
    }

    @Override // com.ss.android.ugc.aweme.awemeservice.api.IAwemeService
    public final void LJIILIIL(Aweme aweme) {
        C2333821GGz.LJ().LJIIJJI(0, aweme);
    }

    @Override // com.ss.android.ugc.aweme.awemeservice.api.IAwemeService
    public final Aweme LLIIIZ(Aweme aweme) {
        return C2333821GGz.LJ().LJIIIIZZ(aweme, 0);
    }

    @Override // com.ss.android.ugc.aweme.awemeservice.api.IAwemeService
    public final Aweme getAwemeById(String str) {
        return C2333821GGz.LJ().LIZIZ(str);
    }

    @Override // com.ss.android.ugc.aweme.awemeservice.api.IAwemeService
    public final Aweme LJIIJJI(String str) {
        C21560919Jk c21560919JkLIZJ = C21560919Jk.LIZJ();
        if (str != null) {
            String str2 = (String) ((ConcurrentHashMap) c21560919JkLIZJ.LIZ).get(str);
            if (str2 != null) {
                return c21560919JkLIZJ.LIZ(str2);
            }
            return null;
        }
        c21560919JkLIZJ.getClass();
        return null;
    }

    @Override // com.ss.android.ugc.aweme.awemeservice.api.IAwemeService
    public final void LIZ(List<Aweme> list) {
        C2333821GGz c2333821GGzLJ = C2333821GGz.LJ();
        c2333821GGzLJ.getClass();
        if (((C15C6) AwemeManagerABV2.LIZIZ.getValue()).LIZJ()) {
            Task.callInBackground(new ACallableS141S0200000_50(c2333821GGzLJ, new ArrayList(list), 0)).continueWith(new AContinuationS694S0100000_50(c2333821GGzLJ, 0));
        }
    }

    @Override // com.ss.android.ugc.aweme.awemeservice.api.IAwemeService
    public final void LJII(String str) {
        C2333821GGz c2333821GGzLJ = C2333821GGz.LJ();
        c2333821GGzLJ.getClass();
        AwemeStatistics awemeStatisticsLIZIZ = C21560919Jk.LIZJ().LIZIZ(str);
        if (awemeStatisticsLIZIZ != null) {
            awemeStatisticsLIZIZ.setCommentCount(awemeStatisticsLIZIZ.getCommentCount() + 1);
        }
        Aweme awemeLIZJ = c2333821GGzLJ.LIZJ(str);
        if (awemeLIZJ != null) {
            AwemeStatistics statistics = awemeLIZJ.getStatistics();
            if (statistics == null) {
                statistics = new AwemeStatistics();
                awemeLIZJ.setStatistics(statistics);
            }
            statistics.setCommentCount(statistics.getCommentCount() + 1);
            c2333821GGzLJ.LIZ.LIZIZ(awemeLIZJ, awemeLIZJ.getAid());
        }
    }

    @Override // com.ss.android.ugc.aweme.awemeservice.api.IAwemeService
    public final Aweme LLIIJI(String str) {
        C2333821GGz c2333821GGzLJ = C2333821GGz.LJ();
        c2333821GGzLJ.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("type");
        String strRelease = StringBuilderCache.release(sb);
        int[] iArr = {0, 2, 10};
        int i = 0;
        do {
            int i2 = iArr[i];
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(i2);
            String strRelease2 = StringBuilderCache.release(sb2);
            if (c2333821GGzLJ.LIZ.containsKey(strRelease2)) {
                return c2333821GGzLJ.LIZ.get(strRelease2);
            }
            i++;
        } while (i < 3);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.awemeservice.api.IAwemeService
    public final void LJIIJ(int i, Aweme aweme) {
        LJIILL(aweme, i, null);
    }

    @Override // com.ss.android.ugc.aweme.awemeservice.api.IAwemeService
    public final Aweme LJIILJJIL(Aweme aweme, String str) {
        C2333821GGz.LJ().LJII(aweme, str);
        return aweme;
    }

    @Override // com.ss.android.ugc.aweme.awemeservice.api.IAwemeService
    public final void LIZIZ(int i, Aweme aweme) {
        C2333821GGz.LJ().getClass();
        if (aweme != null) {
            aweme.setCommentSetting(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.awemeservice.api.IAwemeService
    public final Aweme LJIIIIZZ(int i, String str) {
        return C2333821GGz.LJ().LIZLLL(i, str);
    }

    @Override // com.ss.android.ugc.aweme.awemeservice.api.IAwemeService
    public final Aweme updateAweme(Aweme aweme, int i) {
        return C2333821GGz.LJ().LJIIIIZZ(aweme, i);
    }

    @Override // com.ss.android.ugc.aweme.awemeservice.api.IAwemeService
    public final Aweme LJFF(String str, Aweme aweme) {
        C2333821GGz c2333821GGzLJ = C2333821GGz.LJ();
        c2333821GGzLJ.getClass();
        if (!TextUtils.isEmpty(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("type");
            sb.append(0);
            c2333821GGzLJ.LJII(aweme, StringBuilderCache.release(sb));
        }
        return aweme;
    }

    @Override // com.ss.android.ugc.aweme.awemeservice.api.IAwemeService
    public final void LJIILLIIL(long j, String str) {
        C2333821GGz c2333821GGzLJ = C2333821GGz.LJ();
        c2333821GGzLJ.getClass();
        AwemeStatistics awemeStatisticsLIZIZ = C21560919Jk.LIZJ().LIZIZ(str);
        if (awemeStatisticsLIZIZ != null) {
            awemeStatisticsLIZIZ.setCommentCount(j);
        }
        Aweme awemeLIZJ = c2333821GGzLJ.LIZJ(str);
        if (awemeLIZJ != null) {
            AwemeStatistics statistics = awemeLIZJ.getStatistics();
            if (statistics == null) {
                statistics = new AwemeStatistics();
                awemeLIZJ.setStatistics(statistics);
            }
            statistics.setCommentCount(j);
            c2333821GGzLJ.LIZ.LIZIZ(awemeLIZJ, awemeLIZJ.getAid());
        }
    }

    @Override // com.ss.android.ugc.aweme.awemeservice.api.IAwemeService
    public final void LJIIZILJ(final int i, List list) {
        final C2333821GGz c2333821GGzLJ = C2333821GGz.LJ();
        c2333821GGzLJ.getClass();
        if (((C15C6) AwemeManagerABV2.LIZIZ.getValue()).LIZJ()) {
            final ArrayList arrayList = new ArrayList(list);
            Task.callInBackground(new Callable() { // from class: X.1GH0
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    C2333821GGz c2333821GGz = c2333821GGzLJ;
                    ArrayList arrayList2 = arrayList;
                    int i2 = i;
                    c2333821GGz.getClass();
                    ArrayList arrayList3 = new ArrayList(arrayList2.size());
                    int size = arrayList2.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        Aweme aweme = (Aweme) arrayList2.get(i3);
                        if (aweme == null || C2333821GGz.LJI(aweme) || aweme.isAd() || aweme.getActivityPendant() != null) {
                            break;
                        }
                        if (!aweme.isSelfSee() && !aweme.isProhibited()) {
                            arrayList3.add(aweme.getAid());
                        } else {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(aweme.getAid());
                            sb.append("type");
                            sb.append(i2);
                            arrayList3.add(StringBuilderCache.release(sb));
                        }
                        Object objMoveWeakAwemeManagerReference = aweme.moveWeakAwemeManagerReference();
                        if (objMoveWeakAwemeManagerReference instanceof C2333761GGt) {
                            C2333761GGt c2333761GGt = (C2333761GGt) objMoveWeakAwemeManagerReference;
                            c2333761GGt.LIZ = null;
                            c2333761GGt.LIZIZ = null;
                            c2333761GGt.LIZJ = null;
                        }
                    }
                    return arrayList3;
                }
            }).continueWith(new AContinuationS694S0100000_50(c2333821GGzLJ, 1));
        }
    }

    @Override // com.ss.android.ugc.aweme.awemeservice.api.IAwemeService
    public final void LIZJ(int i, String str) {
        Aweme awemeLIZ;
        C2333821GGz c2333821GGzLJ = C2333821GGz.LJ();
        c2333821GGzLJ.getClass();
        if (!TextUtils.isEmpty(str)) {
            C21560919Jk c21560919JkLIZJ = C21560919Jk.LIZJ();
            c21560919JkLIZJ.getClass();
            if (!TextUtils.isEmpty(str) && (awemeLIZ = c21560919JkLIZJ.LIZ(str)) != null) {
                awemeLIZ.setUserDigg(i);
                if (i == 0) {
                    AwemeStatistics awemeStatisticsLIZIZ = c21560919JkLIZJ.LIZIZ(str);
                    if (awemeStatisticsLIZIZ != null) {
                        awemeStatisticsLIZIZ.setDiggCount(awemeStatisticsLIZIZ.getDiggCount() - 1);
                    }
                } else {
                    AwemeStatistics awemeStatisticsLIZIZ2 = c21560919JkLIZJ.LIZIZ(str);
                    if (awemeStatisticsLIZIZ2 != null) {
                        awemeStatisticsLIZIZ2.setDiggCount(awemeStatisticsLIZIZ2.getDiggCount() + 1);
                    }
                }
            }
            Aweme awemeLIZJ = c2333821GGzLJ.LIZJ(str);
            if (awemeLIZJ == null) {
                Aweme awemeLIZLLL = c2333821GGzLJ.LIZLLL(0, str);
                if (awemeLIZLLL != null) {
                    c2333821GGzLJ.LJIIL(i, awemeLIZLLL);
                }
                Aweme awemeLIZLLL2 = c2333821GGzLJ.LIZLLL(2, str);
                if (awemeLIZLLL2 != null) {
                    c2333821GGzLJ.LJIIL(i, awemeLIZLLL2);
                    return;
                }
                return;
            }
            c2333821GGzLJ.LJIIL(i, awemeLIZJ);
        }
    }

    @Override // com.ss.android.ugc.aweme.awemeservice.api.IAwemeService
    public final Aweme LJIJ(int i, Aweme aweme) {
        C2333821GGz c2333821GGzLJ = C2333821GGz.LJ();
        c2333821GGzLJ.getClass();
        if (aweme != null && !TextUtils.isEmpty(aweme.getAid()) && !C2333821GGz.LJI(aweme)) {
            if (!aweme.isAd() && aweme.getActivityPendant() == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(aweme.getAid());
                sb.append("type");
                sb.append(i);
                String strRelease = StringBuilderCache.release(sb);
                if (C206800kB.LIZ()) {
                    return C2333821GGz.LJIIIZ(strRelease, aweme, c2333821GGzLJ.LIZ);
                }
                if (c2333821GGzLJ.LIZ.containsKey(strRelease)) {
                    Aweme aweme2 = c2333821GGzLJ.LIZ.get(strRelease);
                    if (aweme2 != null) {
                        aweme2.update(aweme, C2333821GGz.LIZ(aweme2, aweme));
                        return aweme2;
                    }
                    c2333821GGzLJ.LIZ.LIZIZ(aweme, strRelease);
                    return aweme;
                }
                c2333821GGzLJ.LIZ.LIZIZ(aweme, strRelease);
                return aweme;
            }
            return C21560919Jk.LIZJ().LJ(0, aweme);
        }
        return aweme;
    }

    @Override // com.ss.android.ugc.aweme.awemeservice.api.IAwemeService
    public final void LJIILL(Aweme aweme, int i, IAwemeCollectEventDispatcher.CollectEventReason collectEventReason) {
        C2333821GGz.LJ().LJIIJJI(i, aweme);
        AwemeCollectEventDispatcher awemeCollectEventDispatcher = AwemeCollectEventDispatcher.LIZ;
        boolean z = true;
        if (i != 1) {
            z = false;
        }
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        AwemeCollectEventDispatcher.LIZIZ.postValue(new C1EIG(collectEventReason, aweme, z));
    }

    @Override // com.ss.android.ugc.aweme.awemeservice.api.IAwemeService
    public final Aweme LJIIIZ(Aweme aweme, String str, String str2) {
        Aweme aweme2;
        C2333821GGz c2333821GGzLJ = C2333821GGz.LJ();
        c2333821GGzLJ.getClass();
        if (aweme != null && !TextUtils.isEmpty(aweme.getAid())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(aweme.getAid());
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            if (!TextUtils.isEmpty(str2)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append(str2);
                strRelease = StringBuilderCache.release(sb2);
            }
            if (C206800kB.LIZ()) {
                return C2333821GGz.LJIIIZ(strRelease, aweme, c2333821GGzLJ.LIZ);
            }
            if (c2333821GGzLJ.LIZ.containsKey(strRelease) && (aweme2 = c2333821GGzLJ.LIZ.get(strRelease)) != null) {
                aweme2.update(aweme, C2333821GGz.LIZ(aweme2, aweme));
                return aweme2;
            }
            c2333821GGzLJ.LIZ.LIZIZ(aweme, strRelease);
            if (c2333821GGzLJ.LIZ.containsKey(aweme.getAid())) {
                return aweme;
            }
            c2333821GGzLJ.LIZ.LIZIZ(aweme, aweme.getAid());
            return aweme;
        }
        return aweme;
    }
}
