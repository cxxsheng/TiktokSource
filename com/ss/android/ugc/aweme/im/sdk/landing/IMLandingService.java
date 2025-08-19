package com.ss.android.ugc.aweme.im.sdk.landing;

import X.C1863690yUO;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultIMDouyinOnlyFlavorService;
import com.ss.android.ugc.aweme.im.component.MPFMessageTabComponent;
import com.ss.android.ugc.aweme.im.service.IExternalLandingService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class IMLandingService implements IExternalLandingService {
    public static volatile IMLandingService LIZ;

    public static IMLandingService LJ() {
        if (LIZ == null) {
            synchronized (IMLandingService.class) {
                if (LIZ == null) {
                    LIZ = new IMLandingService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMLandingService
    public final void LIZ() {
        DefaultIMDouyinOnlyFlavorService.LJI().LIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMLandingService
    public final void LIZIZ() {
        DefaultIMDouyinOnlyFlavorService.LJI().LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.IExternalLandingService
    public final MPFMessageTabComponent LIZJ() {
        return new MPFMessageTabComponent();
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMLandingService
    public final void LIZLLL(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C1863690yUO c1863690yUO = C1863690yUO.LIZ;
        c1863690yUO.getClass();
        if (!C1863690yUO.LIZJ) {
            C1863690yUO.LIZJ = true;
            ActivityStack.addAppBackGroundListener(C1863690yUO.LIZIZ);
            EventBusWrapper.register(c1863690yUO);
        }
    }
}
