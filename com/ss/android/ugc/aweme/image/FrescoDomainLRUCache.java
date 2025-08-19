package com.ss.android.ugc.aweme.image;

import X.C1891520zDH;
import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoRequestUrlSortOpt;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;

/* loaded from: classes32.dex */
public final class FrescoDomainLRUCache {
    public static boolean LIZIZ;
    public static int LIZJ;
    public static int LIZLLL;
    public static final C1891520zDH LJFF;
    public static final AtomicInteger LJI;
    public static final Regex LJII;
    public static final Map<String, Integer> LJIIIIZZ;
    public static final Lazy LJIIIZ;
    public static final FrescoDomainLRUCache LIZ = new FrescoDomainLRUCache();
    public static final ConcurrentHashMap<String, C1891520zDH> LJ = new ConcurrentHashMap<>();

    public static boolean LIZ() {
        if (ABFrescoRequestUrlSortOpt.LIZ() && Build.VERSION.SDK_INT >= 24) {
            return true;
        }
        return false;
    }

    static {
        C1891520zDH c1891520zDH = new C1891520zDH("HEAD");
        C1891520zDH c1891520zDH2 = new C1891520zDH("TAIL");
        c1891520zDH2.LIZIZ = c1891520zDH;
        c1891520zDH.LIZJ = c1891520zDH2;
        LJFF = c1891520zDH;
        LJI = new AtomicInteger(0);
        LJII = new Regex("(?<=[A-Za-z])\\d+");
        Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("0", 0), TuplesKt.to(ProfileManager.VERSION, 0), TuplesKt.to("2", 0), TuplesKt.to("3", 0), TuplesKt.to("5", 0), TuplesKt.to("6", 0), TuplesKt.to("8", 0), TuplesKt.to(GeckoXAdapter.DEFAULT_BUCKET_ID, 0), TuplesKt.to("11", 0), TuplesKt.to("15", 0), TuplesKt.to("16", 0), TuplesKt.to("17", 0), TuplesKt.to("18", 0), TuplesKt.to("19", 0), TuplesKt.to("21", 0), TuplesKt.to("22", 0), TuplesKt.to("26", 0), TuplesKt.to("27", 0), TuplesKt.to("28", 0), TuplesKt.to("29", 0), TuplesKt.to("95", 0), TuplesKt.to("100", 0));
        Intrinsics.checkNotNull(mapMapOf, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Int>");
        LJIIIIZZ = TypeIntrinsics.asMutableMap(mapMapOf);
        LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(494));
    }

    public static int LIZIZ(String str) {
        String value;
        Integer num;
        MatchResult matchResultFind$default = Regex.find$default(LJII, str, 0, 2, null);
        if (matchResultFind$default == null || (value = matchResultFind$default.getValue()) == null || (num = LJIIIIZZ.get(value)) == null) {
            return 0;
        }
        return num.intValue();
    }

    public static void LIZJ(boolean z) {
        if (!LIZ() || !ABFrescoRequestUrlSortOpt.LIZ() || !LIZIZ) {
            return;
        }
        int i = LIZLLL;
        if ((i == 0 || i / 100 != 0) && !z) {
            return;
        }
        Lazy lazy = LJIIIZ;
        Keva keva = (Keva) lazy.getValue();
        if (keva != null) {
            keva.storeInt("sort_url_count", LIZJ);
        }
        Keva keva2 = (Keva) lazy.getValue();
        if (keva2 != null) {
            keva2.storeInt("try_sort_url_count", LIZLLL);
        }
    }
}
