package dmt.av.video;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class DefaultCreativeRouterFlavorServiceImpl implements ICreativeRouterFlavorService {
    public static volatile DefaultCreativeRouterFlavorServiceImpl LIZ;

    public static DefaultCreativeRouterFlavorServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (DefaultCreativeRouterFlavorServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new DefaultCreativeRouterFlavorServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // dmt.av.video.ICreativeRouterFlavorService
    public final boolean LIZ(Function0 function0) {
        Intrinsics.checkNotNullParameter(function0, "default");
        return ((Boolean) function0.invoke()).booleanValue();
    }
}
