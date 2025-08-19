package com.ss.android.ugc.aweme.ug.guide;

import X.C1D8T;
import X.InterfaceC1965107g6;
import android.view.ViewGroup;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.lego.inflate.SwipUpGuideInflate;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class SwipeUpGuideServiceImpl implements ISwipeUpGuideService {
    public static volatile SwipeUpGuideServiceImpl LIZ;

    public static SwipeUpGuideServiceImpl LJFF() {
        if (LIZ == null) {
            synchronized (SwipeUpGuideServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new SwipeUpGuideServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.ug.guide.ISwipeUpGuideService
    public final Class<? extends X2CBaseInflate> LIZJ() {
        return SwipUpGuideInflate.class;
    }

    @Override // com.ss.android.ugc.aweme.ug.guide.ISwipeUpGuideService
    public final SwipUpGuideInflate LIZLLL() {
        return new SwipUpGuideInflate();
    }

    public static ISwipeUpGuideService LJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISwipeUpGuideService.class, false);
        if (serviceFromMap != null) {
            return (ISwipeUpGuideService) serviceFromMap;
        }
        return LJFF();
    }

    @Override // com.ss.android.ugc.aweme.ug.guide.ISwipeUpGuideService
    public final C1D8T LIZ(BaseListFragmentPanel panel, DialogShowingManager dialogShowingManager) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(dialogShowingManager, "dialogShowingManager");
        return new C1D8T(panel, dialogShowingManager);
    }

    @Override // com.ss.android.ugc.aweme.ug.guide.ISwipeUpGuideService
    public final LottieGuide LIZIZ(ViewGroup viewContainer, InterfaceC1965107g6 interfaceC1965107g6, String source, boolean z, boolean z2, int i, String str, String str2) {
        Intrinsics.checkNotNullParameter(viewContainer, "viewContainer");
        Intrinsics.checkNotNullParameter(source, "source");
        return new LottieGuide(viewContainer, interfaceC1965107g6, source, z, z2, i, str, str2);
    }
}
