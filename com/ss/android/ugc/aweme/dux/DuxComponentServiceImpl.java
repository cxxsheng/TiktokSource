package com.ss.android.ugc.aweme.dux;

import X.C14HE;
import X.C1532150pre;
import X.C2004907mW;
import X.C2005007mX;
import X.C920003bv;
import android.app.Activity;
import android.content.Context;
import com.bytedance.dux.api.IDuxComponentService;
import com.bytedance.dux.token.FontModeToken;
import com.google.gson.JsonObject;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.dux.experiment.DuxAdaptLargeFontExperiment;
import com.ss.android.ugc.aweme.dux.experiment.DuxComponentRefinedExperiment;
import com.ss.android.ugc.aweme.dux.experiment.DuxOptimizeExperiment;
import com.ss.android.ugc.aweme.experiment.DuxRobustnessConfig;
import com.ss.android.ugc.aweme.experiment.DuxRobustnessExperiment;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class DuxComponentServiceImpl implements IDuxComponentService {
    public static volatile DuxComponentServiceImpl LIZ;

    public static DuxComponentServiceImpl LJIIIIZZ() {
        if (LIZ == null) {
            synchronized (DuxComponentServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new DuxComponentServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.dux.api.IDuxComponentService
    public final boolean LIZJ() {
        return false;
    }

    @Override // com.bytedance.dux.api.IDuxComponentService
    public final boolean isDebugMode() {
        return false;
    }

    @Override // com.bytedance.dux.api.IDuxComponentService
    public final Activity getActivity() {
        return ActivityStack.getTopActivity();
    }

    @Override // com.bytedance.dux.api.IDuxComponentService
    public final boolean isPad() {
        return IPadCommonServiceDelegate.INSTANCE.isPad();
    }

    @Override // com.bytedance.dux.api.IDuxComponentService
    public final boolean LJFF() {
        DuxRobustnessConfig duxRobustnessConfig = DuxRobustnessExperiment.LIZ;
        return ((DuxRobustnessConfig) DuxRobustnessExperiment.LIZIZ.getValue()).isForceLTR();
    }

    @Override // com.bytedance.dux.api.IDuxComponentService
    public final String getHostGeckoAccessKey() {
        String strLIZ = C1532150pre.LJ.LIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZ, "getGeckoAccessKey(...)");
        return strLIZ;
    }

    public static IDuxComponentService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDuxComponentService.class, false);
        if (serviceFromMap != null) {
            return (IDuxComponentService) serviceFromMap;
        }
        return LJIIIIZZ();
    }

    @Override // com.bytedance.dux.api.IDuxComponentService
    public final FontModeToken getFontMode() {
        float currentFontScale = LargeFontModeService.LIZ().getCurrentFontScale();
        if (currentFontScale == 1.0f) {
            return FontModeToken.NORMAL;
        }
        if (currentFontScale == 1.15f) {
            return FontModeToken.MIDDLE;
        }
        if (currentFontScale == 1.3f) {
            return FontModeToken.LARGE;
        }
        return FontModeToken.SMALL;
    }

    @Override // com.bytedance.dux.api.IDuxComponentService
    public final int LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return IFoldCommonServiceDelegate.INSTANCE.LIZIZ(context);
    }

    @Override // com.bytedance.dux.api.IDuxComponentService
    public final int LIZLLL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int i = C14HE.LJIIL;
        C920003bv.LIZ.getClass();
        return C14HE.LJFF(context);
    }

    @Override // com.bytedance.dux.api.IDuxComponentService
    public final boolean LJI(String componentId) {
        List<String> listLIZ;
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        DuxOptimizeExperiment.LIZ.getClass();
        Lazy lazy = DuxOptimizeExperiment.LIZJ;
        int iLIZIZ = ((C2004907mW) lazy.getValue()).LIZIZ();
        if (iLIZIZ == 0) {
            return false;
        }
        if (iLIZIZ == 1 && (listLIZ = ((C2004907mW) lazy.getValue()).LIZ()) != null && listLIZ.contains(componentId)) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.dux.api.IDuxComponentService
    public final Pair<Boolean, JsonObject> LJII(String componentId) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        DuxAdaptLargeFontExperiment duxAdaptLargeFontExperiment = DuxAdaptLargeFontExperiment.LIZ;
        duxAdaptLargeFontExperiment.getClass();
        DuxComponentRefinedExperiment.LIZ.getClass();
        Boolean boolValueOf = Boolean.valueOf(((List) DuxComponentRefinedExperiment.LIZJ.getValue()).contains(componentId));
        duxAdaptLargeFontExperiment.getClass();
        return TuplesKt.to(boolValueOf, null);
    }

    @Override // com.bytedance.dux.api.IDuxComponentService
    public final Pair<Boolean, Boolean> LJ(String componentId) {
        boolean zContains;
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        DuxAdaptLargeFontExperiment.LIZ.getClass();
        C2005007mX c2005007mX = (C2005007mX) DuxAdaptLargeFontExperiment.LIZJ.getValue();
        int iLIZ = c2005007mX.LIZ();
        boolean zContains2 = true;
        if (iLIZ != 1) {
            if (iLIZ != 2) {
                if (iLIZ != 3) {
                    Boolean bool = Boolean.TRUE;
                    return TuplesKt.to(bool, bool);
                }
                Boolean bool2 = Boolean.FALSE;
                return TuplesKt.to(bool2, bool2);
            }
            List<String> listLIZJ = c2005007mX.LIZJ();
            if (listLIZJ != null) {
                zContains = listLIZJ.contains(componentId);
            } else {
                zContains = false;
            }
            List<String> listLIZIZ = c2005007mX.LIZIZ();
            if (listLIZIZ != null) {
                zContains2 = listLIZIZ.contains(componentId);
            }
            return TuplesKt.to(Boolean.valueOf(zContains), Boolean.valueOf(zContains2));
        }
        return TuplesKt.to(Boolean.TRUE, Boolean.FALSE);
    }
}
