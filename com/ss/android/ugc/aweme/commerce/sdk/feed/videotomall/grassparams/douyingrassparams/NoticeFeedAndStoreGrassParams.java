package com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.grassparams.douyingrassparams;

import X.C1026570ciC;
import X.C1026620ciH;
import X.C1027390cjW;
import X.C189600hP;
import X.C189700hQ;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class NoticeFeedAndStoreGrassParams {
    public static Aweme LIZ;
    public static C1026570ciC LIZIZ;
    public static String LIZJ;
    public static boolean LIZLLL;
    public static boolean LJ;
    public static C1026620ciH LJFF;
    public static C1026620ciH LJI;
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy((NoticeFeedAndStoreGrassParams$videoToMallNMinGrassType$2) new Function0<List<? extends String>>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.grassparams.douyingrassparams.NoticeFeedAndStoreGrassParams$videoToMallNMinGrassType$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends String> invoke() {
            return C189700hQ.LIZ;
        }
    });
    public static final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(247));
    public static final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy((NoticeFeedAndStoreGrassParams$canToMallFeed$2) new Function0<List<? extends String>>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.grassparams.douyingrassparams.NoticeFeedAndStoreGrassParams$canToMallFeed$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends String> invoke() {
            return C189600hP.LIZ;
        }
    });
    public static final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(168));
    public static String LJIIJJI = "";
    public static final HashSet<String> LJIIL = new HashSet<>();
    public static final HashSet<String> LJIILIIL = new HashSet<>();
    public static final HashMap<String, LinkedHashMap<String, Integer>> LJIILJJIL = new HashMap<>();
    public static final Lazy LJIILL = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(412));

    public static boolean LIZ() {
        String aid;
        String aid2;
        Aweme aweme;
        Aweme aweme2;
        Aweme aweme3;
        C1026620ciH c1026620ciH = LJFF;
        String aid3 = null;
        if (c1026620ciH != null && (aweme3 = c1026620ciH.LIZ) != null) {
            aid = aweme3.getAid();
        } else {
            aid = null;
        }
        if (C1027390cjW.LIZ(aid)) {
            C1026620ciH c1026620ciH2 = LJFF;
            if (c1026620ciH2 != null && (aweme2 = c1026620ciH2.LIZ) != null) {
                aid2 = aweme2.getAid();
            } else {
                aid2 = null;
            }
            C1026620ciH c1026620ciH3 = LJFF;
            if (c1026620ciH3 != null && (aweme = c1026620ciH3.LIZIZ) != null) {
                aid3 = aweme.getAid();
            }
            if (Intrinsics.areEqual(aid2, aid3)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void LIZIZ(Aweme aweme, C1026570ciC c1026570ciC, String str) {
        LIZ = aweme;
        LIZIZ = c1026570ciC;
        LIZJ = str;
        C1026620ciH c1026620ciH = LJFF;
        if (c1026620ciH != null) {
            c1026620ciH.LIZIZ = aweme;
            c1026620ciH.LJFF = str;
            c1026620ciH.LIZLLL = c1026570ciC;
        }
        C1026620ciH c1026620ciH2 = LJI;
        if (c1026620ciH2 != null) {
            c1026620ciH2.LIZIZ = aweme;
            c1026620ciH2.LJFF = str;
            c1026620ciH2.LIZLLL = c1026570ciC;
        }
    }
}
