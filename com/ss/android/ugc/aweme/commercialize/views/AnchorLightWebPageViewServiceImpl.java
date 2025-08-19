package com.ss.android.ugc.aweme.commercialize.views;

import X.C1329330kaW;
import X.C1556000qU7;
import X.C1556240qUV;
import android.app.Activity;
import android.text.TextUtils;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.experiment.AdH5OptNoPreloadAB;
import java.lang.ref.Reference;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class AnchorLightWebPageViewServiceImpl implements IAnchorLightWebPageViewService {
    public static volatile AnchorLightWebPageViewServiceImpl LIZ;

    public static AnchorLightWebPageViewServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (AnchorLightWebPageViewServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new AnchorLightWebPageViewServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static IAnchorLightWebPageViewService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAnchorLightWebPageViewService.class, false);
        if (serviceFromMap != null) {
            return (IAnchorLightWebPageViewService) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.views.IAnchorLightWebPageViewService
    public final void LIZJ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C1329330kaW.LIZLLL(activity);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.views.IAnchorLightWebPageViewService
    public final C1556000qU7 LIZLLL(Activity activity, C1556240qUV params) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        return C1329330kaW.LIZJ(activity, params);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.views.IAnchorLightWebPageViewService
    public final boolean LJ(Activity activity, C1556240qUV params) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        C1556000qU7 c1556000qU7LIZ = C1329330kaW.LIZ(activity);
        if (c1556000qU7LIZ != null) {
            c1556000qU7LIZ.setParams(params);
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.views.IAnchorLightWebPageViewService
    public final C1556000qU7 LJFF(Activity activity, C1556240qUV params) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        C1556000qU7 c1556000qU7LIZ = C1329330kaW.LIZ(activity);
        if (c1556000qU7LIZ == null) {
            return C1329330kaW.LIZJ(activity, params);
        }
        return c1556000qU7LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.views.IAnchorLightWebPageViewService
    public final boolean show(Activity activity, String str) {
        Runnable runnable;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (((Boolean) AdH5OptNoPreloadAB.LIZ.getValue()).booleanValue() && !TextUtils.isEmpty(C1556000qU7.x)) {
            HashMap map = (HashMap) C1556000qU7.y;
            Reference reference = (Reference) map.get(C1556000qU7.x);
            if (reference != null && (runnable = (Runnable) reference.get()) != null) {
                runnable.run();
            }
            map.remove(C1556000qU7.x);
            C1556000qU7.x = "";
        }
        C1556000qU7 c1556000qU7LIZ = C1329330kaW.LIZ(activity);
        if (c1556000qU7LIZ != null) {
            if (!c1556000qU7LIZ.s) {
                c1556000qU7LIZ.LIZLLL();
                c1556000qU7LIZ.s = true;
            }
            if (!c1556000qU7LIZ.LIZJ()) {
                c1556000qU7LIZ.LJ(str);
                return true;
            }
            return false;
        }
        return false;
    }
}
