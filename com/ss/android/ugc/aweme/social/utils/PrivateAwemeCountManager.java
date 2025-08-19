package com.ss.android.ugc.aweme.social.utils;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.memories.cloudAlbum.CloudAlbumManager;
import com.ss.android.ugc.aweme.social.PrivateAdapter;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes24.dex */
public final class PrivateAwemeCountManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(543));
    public static final ConcurrentHashMap<String, Integer> LIZIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, Integer> LIZJ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, Boolean> LIZLLL = new ConcurrentHashMap<>();
    public static final ConcurrentHashSet<String> LJ = new ConcurrentHashSet<>();
    public static final ConcurrentHashSet<String> LJFF = new ConcurrentHashSet<>();
    public static long LJI = -1;
    public static boolean LJII;
    public static boolean LJIIIIZZ;

    public static int LIZJ() {
        String curUserId = AccountProxyService.userService().getCurUserId();
        int iIntValue = 0;
        if (curUserId == null) {
            return 0;
        }
        int iLIZIZ = LIZIZ(curUserId);
        Integer num = LIZJ.get(curUserId);
        if (num != null) {
            iIntValue = num.intValue();
        }
        return iLIZIZ + iIntValue;
    }

    public static void LJII(boolean z) {
        if (z) {
            LJI = System.currentTimeMillis();
        }
        LJII = z;
    }

    public static void LIZ(String awemeId) {
        Integer num;
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (curUserId == null) {
            return;
        }
        ConcurrentHashMap<String, Integer> concurrentHashMap = LIZJ;
        if (concurrentHashMap.containsKey(curUserId) && (num = concurrentHashMap.get(curUserId)) != null) {
            int iIntValue = num.intValue();
            ConcurrentHashSet<String> concurrentHashSet = LJFF;
            if (!concurrentHashSet.contains(awemeId)) {
                int i = iIntValue - 1;
                if (i < 0) {
                    i = 0;
                }
                concurrentHashMap.put(curUserId, Integer.valueOf(i));
                concurrentHashSet.add(awemeId);
            }
        }
    }

    public static int LIZIZ(String uid) {
        Integer num;
        Intrinsics.checkNotNullParameter(uid, "uid");
        CloudAlbumManager.LIZ.getClass();
        if (CloudAlbumManager.LIZJ()) {
            ConcurrentHashMap<String, Integer> concurrentHashMap = LIZIZ;
            if (concurrentHashMap.containsKey(uid) && (num = concurrentHashMap.get(uid)) != null) {
                return num.intValue();
            }
            return 0;
        }
        return 0;
    }

    public static void LIZLLL(String awemeId) {
        Integer num;
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (curUserId == null) {
            return;
        }
        ConcurrentHashMap<String, Integer> concurrentHashMap = LIZJ;
        if (concurrentHashMap.containsKey(curUserId) && (num = concurrentHashMap.get(curUserId)) != null) {
            int iIntValue = num.intValue();
            ConcurrentHashSet<String> concurrentHashSet = LJ;
            if (!concurrentHashSet.contains(awemeId)) {
                concurrentHashMap.put(curUserId, Integer.valueOf(iIntValue + 1));
                concurrentHashSet.add(awemeId);
            }
        }
    }

    public static void LJ(String uid, PrivateAdapter privateAdapter) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        if (privateAdapter == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new PrivateAwemeCountManager$recordCountToServer$1(privateAdapter, uid, null), 3, null);
    }

    public static void LJI(int i, String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        LIZJ.put(uid, Integer.valueOf(i));
        LJ.clear();
        LJFF.clear();
    }

    public static void LJFF(int i, String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        LIZIZ.put(uid, Integer.valueOf(i));
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new PrivateAwemeCountManager$saveCloudAlbumCount$1(uid, i, null), 3, null);
    }
}
