package com.ss.android.ugc.aweme.socialnotice.utils;

import X.C205133158m;
import X.C205139158s;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.socialnotice.expriment.HighFansOtherTabOpt;
import com.ss.android.ugc.aweme.socialnotice.expriment.HighFansReceiveRecommendNoticeExp;
import com.ss.android.ugc.aweme.socialnotice.group.InteractiveGroupValueStore;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

/* loaded from: classes37.dex */
public final class NoticeConstantsHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(933));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(932));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(931));

    @JvmStatic
    public static final int LIZIZ() {
        return ((Number) LIZIZ.getValue()).intValue();
    }

    @JvmStatic
    public static final int LJ() {
        InteractiveGroupValueStore.LIZ.getClass();
        return InteractiveGroupValueStore.LIZ("3");
    }

    @JvmStatic
    public static final int LJFF() {
        InteractiveGroupValueStore.LIZ.getClass();
        return InteractiveGroupValueStore.LIZ("2");
    }

    @JvmStatic
    public static final int LJI() {
        InteractiveGroupValueStore.LIZ.getClass();
        return InteractiveGroupValueStore.LIZ("4");
    }

    @JvmStatic
    public static final int LJIIIIZZ() {
        InteractiveGroupValueStore.LIZ.getClass();
        return InteractiveGroupValueStore.LIZ(ProfileManager.VERSION);
    }

    @JvmStatic
    public static final int LJIIJJI() {
        return ((Number) LIZ.getValue()).intValue();
    }

    @JvmStatic
    public static final int LJIIIZ() {
        if (HighFansOtherTabOpt.LIZ()) {
            InteractiveGroupValueStore.LIZ.getClass();
            return InteractiveGroupValueStore.LIZ("21");
        }
        return -1;
    }

    @JvmStatic
    public static final int LJIIJ() {
        if (HighFansReceiveRecommendNoticeExp.LIZ()) {
            InteractiveGroupValueStore.LIZ.getClass();
            return InteractiveGroupValueStore.LIZ("19");
        }
        return -1;
    }

    @JvmStatic
    public static final int LJII() {
        String str;
        C205139158s c205139158s = C205139158s.LIZIZ;
        if (c205139158s.LIZIZ().LIZIZ()) {
            str = "23";
        } else if (!C205133158m.LIZ() && !c205139158s.isBlockIncentiveSendEntrance()) {
            str = "5";
        } else {
            str = "18";
        }
        InteractiveGroupValueStore.LIZ.getClass();
        return InteractiveGroupValueStore.LIZ(str);
    }

    public static List LIZJ() {
        ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(Integer.valueOf(LJII()), Integer.valueOf(LJ()), Integer.valueOf(LJFF()), Integer.valueOf(LJIIIIZZ()), Integer.valueOf(LJI()), 520, Integer.valueOf(LJIIJ()), Integer.valueOf(LJIIIZ()));
        int iLJIIJJI = LJIIJJI();
        if (iLJIIJJI != -1) {
            arrayListArrayListOf.add(Integer.valueOf(iLJIIJJI));
        }
        return arrayListArrayListOf;
    }

    public static List LIZLLL() {
        ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(Integer.valueOf(LJII()), Integer.valueOf(LJ()), Integer.valueOf(LJFF()), Integer.valueOf(LJIIIIZZ()), 520);
        int iLJIIJJI = LJIIJJI();
        if (iLJIIJJI != -1) {
            arrayListArrayListOf.add(Integer.valueOf(iLJIIJJI));
        }
        return arrayListArrayListOf;
    }

    public static boolean LJIIL(int i) {
        return ((Set) LIZJ.getValue()).contains(Integer.valueOf(i));
    }

    public static int LIZ(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 5) {
                            if (i != 6) {
                                if (i != 7) {
                                    if (i != 8) {
                                        if (i != 14) {
                                            if (i != 15) {
                                                if (i == 662) {
                                                    return 662;
                                                }
                                                switch (i) {
                                                    case 64:
                                                        return LJII();
                                                    case 65:
                                                        InteractiveGroupValueStore.LIZ.getClass();
                                                        return InteractiveGroupValueStore.LIZ("22");
                                                    case 66:
                                                        return -3;
                                                    default:
                                                        return -1;
                                                }
                                            }
                                            return -102;
                                        }
                                        return -101;
                                    }
                                    if (HighFansOtherTabOpt.LIZ()) {
                                        return LJIIIZ();
                                    }
                                    return LJIIJ();
                                }
                                return LIZIZ();
                            }
                            return 520;
                        }
                        return LJIIJJI();
                    }
                    return LJFF();
                }
                return LJ();
            }
            return LJIIIIZZ();
        }
        return LJI();
    }
}
