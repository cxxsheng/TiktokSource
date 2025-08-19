package com.ss.android.ugc.aweme.c2recommend.experiment;

import X.C1BTA;
import X.C704402iF;
import X.C789102vu;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.service.HomeGuideDataStoreServiceImpl;
import com.ss.android.ugc.aweme.service.IHomeGuideDataStoreService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

@ABKey("double_column_recommend_simple")
/* loaded from: classes36.dex */
public final class C2RecommendPreRenderAb {
    public static final C2RecommendPreRenderAb LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final Lazy LIZJ;
    public static final Lazy LIZLLL;
    public static final Lazy LJ;
    public static final Lazy LJFF;
    public static final C704402iF LJI;
    public static final Lazy LJII;

    public static int LIZIZ() {
        if (!LIZ()) {
            return 0;
        }
        return LIZJ();
    }

    public static int LIZJ() {
        return ((Number) LIZJ.getValue()).intValue();
    }

    public static boolean LIZ() {
        return ((Boolean) LJI.LIZ(LIZIZ[0])).booleanValue();
    }

    public static boolean LJ() {
        if (LIZIZ() != 2 && LIZIZ() != 4) {
            return false;
        }
        return true;
    }

    public static boolean LJFF() {
        if (LIZIZ() > 0 && LIZIZ() != 5) {
            return true;
        }
        return false;
    }

    public static boolean LJI() {
        IHomeGuideDataStoreService iHomeGuideDataStoreServiceLJFF;
        C789102vu c789102vu = (C789102vu) C2FeedTopRecEntryReversedExp.LIZ.getValue();
        if (c789102vu != null && c789102vu.LIZIZ()) {
            if (LIZIZ() != 1) {
                return false;
            }
            Keva keva = HomeGuideDataStoreServiceImpl.LIZ;
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHomeGuideDataStoreService.class, false);
            if (serviceFromMap != null) {
                iHomeGuideDataStoreServiceLJFF = (IHomeGuideDataStoreService) serviceFromMap;
            } else {
                iHomeGuideDataStoreServiceLJFF = HomeGuideDataStoreServiceImpl.LJFF();
            }
            if (iHomeGuideDataStoreServiceLJFF.LIZ()) {
                return false;
            }
        } else if (LIZIZ() != 1) {
            return false;
        }
        return true;
    }

    public final void LIZLLL() {
        boolean z;
        if (((Boolean) LJ.getValue()).booleanValue() && C1BTA.LIZIZ.LJIIJ("homepage_square", "homepage_hot_container")) {
            z = true;
        } else {
            z = false;
        }
        LJI.LIZIZ(this, LIZIZ[0], Boolean.valueOf(z));
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C2RecommendPreRenderAb.class, "enable", "getEnable()Z", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        LIZIZ = new KProperty[]{mutablePropertyReference1Impl};
        LIZ = new C2RecommendPreRenderAb();
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(175));
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(169));
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(173));
        LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(170));
        LJI = new C704402iF(AFLambdaS338S0000000_40.get$arr$(172));
        LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(174));
    }
}
