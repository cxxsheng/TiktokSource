package com.ss.android.ugc.aweme.poi.settings;

import X.C01Y1;
import X.C1903730zWy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.model.PoiBackendType;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;

@ABKey("poi_anchor_preload_config")
/* loaded from: classes32.dex */
public final class PoiAnchorPreloadAb {

    @Group(english = "default", isDefault = true, value = "default")
    public static final C1903730zWy LIZ = new C1903730zWy(false, false, false, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), false, 0, 0, null, "");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(577));

    @JvmStatic
    public static final boolean LIZIZ() {
        if (LIZLLL().LJIIIIZZ() != null) {
            return true;
        }
        return false;
    }

    public static C1903730zWy LIZLLL() {
        return (C1903730zWy) LIZIZ.getValue();
    }

    @JvmStatic
    public static final boolean LIZJ() {
        if (LIZIZ()) {
            C01Y1 c01y1LJIIIIZZ = LIZLLL().LJIIIIZZ();
            if (c01y1LJIIIIZZ != null && c01y1LJIIIIZZ.LIZ() != null) {
                return true;
            }
            return false;
        }
        return LIZLLL().LJII();
    }

    @JvmStatic
    public static final boolean LIZ(Aweme aweme, String str) {
        PoiStruct poiStruct;
        PoiBackendType poiBackendType;
        String code;
        Object objCreateFailure;
        Map<String, List<String>> mapLIZJ;
        C01Y1 c01y1LJIIIIZZ = LIZLLL().LJIIIIZZ();
        List<String> list = null;
        if (c01y1LJIIIIZZ != null && (mapLIZJ = c01y1LJIIIIZZ.LIZJ()) != null) {
            list = mapLIZJ.get(str);
        }
        if (list == null || aweme == null || (poiStruct = aweme.getPoiStruct()) == null || (poiBackendType = poiStruct.poiBackendType) == null || (code = poiBackendType.getCode()) == null) {
            return false;
        }
        try {
            objCreateFailure = code.subSequence(0, 2);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.set1.poi47", "enaloclifcom56", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            objCreateFailure = "";
        }
        return CollectionsKt___CollectionsKt.contains(list, objCreateFailure);
    }

    @JvmStatic
    public static final boolean LJ(Aweme aweme, String str) {
        PoiStruct poiStruct;
        PoiBackendType poiBackendType;
        String code;
        Object objCreateFailure;
        Map<String, List<String>> mapLIZ;
        if (LIZIZ()) {
            C01Y1 c01y1LJIIIIZZ = LIZLLL().LJIIIIZZ();
            List<String> list = null;
            if (c01y1LJIIIIZZ != null && (mapLIZ = c01y1LJIIIIZZ.LIZ()) != null) {
                list = mapLIZ.get(str);
            }
            if (list == null || aweme == null || (poiStruct = aweme.getPoiStruct()) == null || (poiBackendType = poiStruct.poiBackendType) == null || (code = poiBackendType.getCode()) == null) {
                return false;
            }
            try {
                objCreateFailure = code.subSequence(0, 2);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.set1.poi47", "matpicon", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                objCreateFailure = "";
            }
            return CollectionsKt___CollectionsKt.contains(list, objCreateFailure);
        }
        return LIZLLL().LJII();
    }
}
