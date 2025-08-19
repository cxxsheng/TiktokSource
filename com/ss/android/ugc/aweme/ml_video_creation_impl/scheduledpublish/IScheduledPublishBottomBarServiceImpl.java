package com.ss.android.ugc.aweme.ml_video_creation_impl.scheduledpublish;

import X.C547920LUd;
import X.InterfaceC550250LbI;
import android.view.View;
import com.ss.android.ugc.aweme.ml_video_creation_api.service.IScheduledPublishBottomBarService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class IScheduledPublishBottomBarServiceImpl implements IScheduledPublishBottomBarService {
    public static volatile IScheduledPublishBottomBarServiceImpl LIZ;

    public static IScheduledPublishBottomBarServiceImpl LIZJ() {
        if (LIZ == null) {
            synchronized (IScheduledPublishBottomBarServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new IScheduledPublishBottomBarServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.ml_video_creation_api.service.IScheduledPublishBottomBarService
    public final void LIZ() {
    }

    @Override // com.ss.android.ugc.aweme.ml_video_creation_api.service.IScheduledPublishBottomBarService
    public final ScheduledPublishBottomView LIZIZ(View view, InterfaceC550250LbI manager) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(manager, "manager");
        if (manager instanceof InterfaceC550250LbI) {
            return new ScheduledPublishBottomView(view, manager);
        }
        InterfaceC550250LbI.u0.getClass();
        return new ScheduledPublishBottomView(view, new C547920LUd());
    }
}
