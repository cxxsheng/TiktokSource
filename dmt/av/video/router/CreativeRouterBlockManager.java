package dmt.av.video.router;

import com.ss.android.ugc.MonsterSingleTon;
import dmt.av.video.DefaultCreativeRouterFlavorServiceImpl;
import dmt.av.video.ICreativeRouterFlavorService;
import kotlin.jvm.internal.ALambdaS42S2000000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CreativeRouterBlockManager {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(String business, String str) {
        ICreativeRouterFlavorService iCreativeRouterFlavorServiceLIZIZ;
        Intrinsics.checkNotNullParameter(business, "business");
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICreativeRouterFlavorService.class, false);
        if (serviceFromMap != null) {
            iCreativeRouterFlavorServiceLIZIZ = (ICreativeRouterFlavorService) serviceFromMap;
        } else {
            iCreativeRouterFlavorServiceLIZIZ = DefaultCreativeRouterFlavorServiceImpl.LIZIZ();
        }
        return iCreativeRouterFlavorServiceLIZIZ.LIZ(new ALambdaS42S2000000_18(business, str, 2));
    }
}
