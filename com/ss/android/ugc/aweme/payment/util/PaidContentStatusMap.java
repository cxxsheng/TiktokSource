package com.ss.android.ugc.aweme.payment.util;

import X.C1693640u47;
import X.C1693650u48;
import X.C1693890u4W;
import android.text.TextUtils;
import android.util.LruCache;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.OrderType;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes28.dex */
public final class PaidContentStatusMap {
    public static boolean LJFF;
    public static boolean LJI;
    public static boolean LJIIL;
    public static final PaidContentStatusMap INSTANCE = new PaidContentStatusMap();
    public static String LIZ = "";
    public static final HashSet<String> LIZIZ = new HashSet<>();
    public static final HashMap<String, Set<Integer>> LIZJ = new HashMap<>();
    public static final HashSet<String> LIZLLL = new HashSet<>();
    public static final HashSet<String> LJ = new HashSet<>();
    public static final Map<String, C1693650u48> LJII = new LinkedHashMap();
    public static final Map<String, C1693650u48> LJIIIIZZ = new LinkedHashMap();
    public static final LruCache<String, Boolean> LJIIIZ = new LruCache<>(1000);
    public static final LruCache<String, Boolean> LJIIJ = new LruCache<>(100);
    public static final LruCache<String, Boolean> LJIIJJI = new LruCache<>(100);

    public final boolean getPaidVip() {
        return LJFF;
    }

    public static void LJII() {
        if (!AccountProxyService.get().userService().isLogin()) {
            LIZIZ("");
            return;
        }
        String curUserId = AccountProxyService.get().userService().getCurUserId();
        if (curUserId != null && !TextUtils.equals(curUserId, LIZ)) {
            LIZIZ(curUserId);
        }
    }

    public static C1693650u48 LJ(String str) {
        if (str == null || TextUtils.isEmpty(str)) {
            return null;
        }
        return (C1693650u48) ((LinkedHashMap) LJII).get(str);
    }

    public final boolean containInPaidAllContent(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        LJII();
        return LIZLLL.contains(str);
    }

    public final boolean containInPaidSingleVideo(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        LJII();
        return LIZIZ.contains(str);
    }

    public static void LIZIZ(String str) {
        LIZIZ.clear();
        LIZJ.clear();
        LIZLLL.clear();
        LJ.clear();
        ((LinkedHashMap) LJII).clear();
        LIZ = str;
        LJFF = false;
        LJI = false;
    }

    public static String LIZJ(C1693640u47 c1693640u47) {
        String strLIZ = c1693640u47.LIZ();
        if (!(c1693640u47 instanceof C1693890u4W)) {
            Iterator<T> it = c1693640u47.LJFF.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strLIZ);
                sb.append('_');
                sb.append(iIntValue);
                strLIZ = StringBuilderCache.release(sb);
            }
        }
        return strLIZ;
    }

    public static C1693650u48 LJFF(String str) {
        if (str == null || TextUtils.isEmpty(str)) {
            return null;
        }
        for (Map.Entry entry : ((LinkedHashMap) LJII).entrySet()) {
            if (StringsKt__StringsKt.contains$default((CharSequence) entry.getKey(), (CharSequence) str, false, 2, (Object) null)) {
                return (C1693650u48) entry.getValue();
            }
        }
        return null;
    }

    public static C1693650u48 LJI(C1693640u47 c1693640u47) {
        if (c1693640u47 == null) {
            return null;
        }
        if (LJ(c1693640u47.LIZIZ) != null) {
            return LJ(c1693640u47.LIZIZ);
        }
        String strLIZJ = LIZJ(c1693640u47);
        if (TextUtils.isEmpty(strLIZJ)) {
            return null;
        }
        return (C1693650u48) ((LinkedHashMap) LJII).get(strLIZJ);
    }

    public static void LJIIIIZZ(C1693640u47 c1693640u47) {
        if (c1693640u47 == null) {
            return;
        }
        if (!TextUtils.isEmpty(c1693640u47.LIZIZ)) {
            Map<String, C1693650u48> map = LJII;
            String str = c1693640u47.LIZIZ;
            if (str == null) {
                str = "";
            }
            map.remove(str);
        }
        String strLIZJ = LIZJ(c1693640u47);
        if (!TextUtils.isEmpty(strLIZJ)) {
            LJII.remove(strLIZJ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean containInPaidMultipleVideo(com.ss.android.ugc.aweme.feed.model.Aweme r7) {
        /*
            r6 = this;
            java.lang.String r0 = "aweme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.ss.android.ugc.aweme.payment.util.AwemePermissionCtrlUtils r0 = com.ss.android.ugc.aweme.payment.util.AwemePermissionCtrlUtils.INSTANCE
            r0.getClass()
            boolean r0 = com.ss.android.ugc.aweme.payment.util.AwemePermissionCtrlUtils.LIZ(r7)
            r5 = 0
            if (r0 != 0) goto L12
            return r5
        L12:
            com.ss.android.ugc.aweme.feed.model.MixStruct r4 = r7.getMixInfo()
            if (r4 == 0) goto L50
            com.ss.android.ugc.aweme.payment.util.PaidContentStatusMap r3 = com.ss.android.ugc.aweme.payment.util.PaidContentStatusMap.INSTANCE
            java.lang.String r2 = r4.mixId
            com.ss.android.ugc.aweme.feed.model.MixStatisStruct r0 = r4.statis
            if (r0 == 0) goto L4d
            long r0 = r0.currentEpisode
        L22:
            boolean r0 = r3.containInPaidMultipleVideo(r2, r0)
            if (r0 != 0) goto L30
            java.lang.String r0 = r4.mixId
            boolean r0 = r3.containInPaidAllContent(r0)
            if (r0 == 0) goto L50
        L30:
            r0 = 1
        L31:
            com.ss.ugc.aweme.SeriesStructV2 r4 = r7.seriesInfo
            if (r4 == 0) goto L52
            com.ss.android.ugc.aweme.payment.util.PaidContentStatusMap r3 = com.ss.android.ugc.aweme.payment.util.PaidContentStatusMap.INSTANCE
            java.lang.String r2 = r4.seriesId
            long r0 = r7.getSeriesCurrentEpisode()
            boolean r0 = r3.containInPaidMultipleVideo(r2, r0)
            if (r0 != 0) goto L4b
            java.lang.String r0 = r4.seriesId
            boolean r0 = r3.containInPaidAllContent(r0)
            if (r0 == 0) goto L4c
        L4b:
            r5 = 1
        L4c:
            return r5
        L4d:
            r0 = -1
            goto L22
        L50:
            r0 = 0
            goto L31
        L52:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.util.PaidContentStatusMap.containInPaidMultipleVideo(com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }

    public final boolean containInPaidMultipleVideo(String str, long j) {
        if (str == null || str.length() == 0 || j <= 0) {
            return false;
        }
        LJII();
        Set<Integer> set = LIZJ.get(str);
        if (set != null && set.contains(Integer.valueOf((int) j))) {
            return true;
        }
        return false;
    }

    public static C1693650u48 LIZLLL(String str, String str2) {
        String str3;
        if (LJ(str) != null) {
            return (C1693650u48) ((LinkedHashMap) LJII).get(str);
        }
        if (!TextUtils.isEmpty(str2)) {
            for (Map.Entry entry : ((LinkedHashMap) LJII).entrySet()) {
                CharSequence charSequence = (CharSequence) entry.getKey();
                if (str2 == null) {
                    str3 = "";
                } else {
                    str3 = str2;
                }
                if (StringsKt__StringsKt.contains$default(charSequence, (CharSequence) str3, false, 2, (Object) null)) {
                    return (C1693650u48) entry.getValue();
                }
            }
        }
        return null;
    }

    public static void LJIIIZ(String str, String str2) {
        String str3;
        if (!TextUtils.isEmpty(str)) {
            Map<String, C1693650u48> map = LJII;
            if (str == null) {
                str = "";
            }
            map.remove(str);
        }
        if (!TextUtils.isEmpty(str2)) {
            Object key = "";
            for (Map.Entry entry : ((LinkedHashMap) LJII).entrySet()) {
                CharSequence charSequence = (CharSequence) entry.getKey();
                if (str2 == null) {
                    str3 = "";
                } else {
                    str3 = str2;
                }
                if (StringsKt__StringsKt.contains$default(charSequence, (CharSequence) str3, false, 2, (Object) null)) {
                    key = entry.getKey();
                }
            }
            LJII.remove(key);
        }
    }

    public static void LIZ(long j, String str, String str2, String loadType) {
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        C1693650u48 c1693650u48LIZLLL = LIZLLL(str, str2);
        if (c1693650u48LIZLLL == null) {
            return;
        }
        c1693650u48LIZLLL.LJ = Long.valueOf(j);
        c1693650u48LIZLLL.LJFF = loadType;
    }

    public static void LJIIJ(int i, String str, String str2, String str3, List list) {
        if (i != OrderType.SINGLE_VIDEO.getType() && i != OrderType.OPEN_VIP.getType()) {
            if (i != OrderType.SINGLE_CONTENT.getType() && i != OrderType.MULTIPLE_CONTENT.getType() && i != OrderType.PLAY_AHEAD.getType() && i != OrderType.PUBLIC_SHARE_TICKET.getType() && i != OrderType.SHARE_TICKET.getType()) {
                if (i != OrderType.ALL_CONTENT.getType() && i != OrderType.OPEN_SERIES_VIP.getType()) {
                    if (i == OrderType.LONG_VIDEO_VIP.getType() && str3 != null && str3.length() != 0) {
                        LJII();
                        HashSet<String> hashSet = LJ;
                        if (!hashSet.contains(str3)) {
                            hashSet.add(str3);
                        }
                    }
                } else if (str2 != null && str2.length() != 0) {
                    LJII();
                    HashSet<String> hashSet2 = LIZLLL;
                    if (!hashSet2.contains(str2)) {
                        hashSet2.add(str2);
                    }
                }
            } else if (str2 != null && str2.length() != 0 && list != null) {
                LJII();
                HashMap<String, Set<Integer>> map = LIZJ;
                if (!map.containsKey(str2)) {
                    map.put(str2, new LinkedHashSet());
                }
                Set<Integer> set = map.get(str2);
                if (set != null) {
                    set.addAll(list);
                }
            }
        } else if (str != null && str.length() != 0) {
            LJII();
            HashSet<String> hashSet3 = LIZIZ;
            if (!hashSet3.contains(str)) {
                hashSet3.add(str);
            }
        }
        if (i == OrderType.OPEN_SERIES_VIP.getType()) {
            LJII();
            LJI = true;
        }
    }
}
