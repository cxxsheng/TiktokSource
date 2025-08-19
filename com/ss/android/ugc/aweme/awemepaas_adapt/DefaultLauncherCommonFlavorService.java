package com.ss.android.ugc.aweme.awemepaas_adapt;

import android.content.Context;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.sysoptimizer.MaliMemOptimizer;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.lego.WorkType;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class DefaultLauncherCommonFlavorService implements ILauncherCommonFlavorService {
    public static volatile DefaultLauncherCommonFlavorService LIZ;

    public static DefaultLauncherCommonFlavorService LJFF() {
        if (LIZ == null) {
            synchronized (DefaultLauncherCommonFlavorService.class) {
                if (LIZ == null) {
                    LIZ = new DefaultLauncherCommonFlavorService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.ILauncherCommonFlavorService
    public final void LIZ() {
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.ILauncherCommonFlavorService
    public final WorkType LIZIZ() {
        return WorkType.BACKGROUND;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.ILauncherCommonFlavorService
    public final WorkType LIZLLL() {
        return WorkType.BACKGROUND;
    }

    public static ILauncherCommonFlavorService LJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILauncherCommonFlavorService.class, false);
        if (serviceFromMap != null) {
            return (ILauncherCommonFlavorService) serviceFromMap;
        }
        return LJFF();
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.ILauncherCommonFlavorService
    public final void LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (ABManager.getInstance().getIntValue(true, "mali_mem_optimizer", 31744, 0) == 1) {
            MaliMemOptimizer.enableMaliGLErrorSkip(context, false);
        }
    }
}
