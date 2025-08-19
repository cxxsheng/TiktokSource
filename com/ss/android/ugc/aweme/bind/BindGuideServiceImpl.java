package com.ss.android.ugc.aweme.bind;

import X.C815890Vsm;
import Y.ADListenerS707S0100000_19;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.business.bindmobile.legacy.LegacyBindServiceImpl;
import com.ss.android.ugc.aweme.service.IBindGuideService;

/* loaded from: classes13.dex */
public class BindGuideServiceImpl implements IBindGuideService {
    public static volatile BindGuideServiceImpl LIZ;

    public static BindGuideServiceImpl LJ() {
        if (LIZ == null) {
            synchronized (BindGuideServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new BindGuideServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.service.IBindGuideService
    public final void LJJIL() {
        C815890Vsm.LIZ("personal_home");
    }

    @Override // com.ss.android.ugc.aweme.service.IBindGuideService
    public final boolean LIZJ() {
        return LegacyBindServiceImpl.LJIIJ().LIZJ(false);
    }

    public static IBindGuideService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IBindGuideService.class, false);
        if (serviceFromMap != null) {
            return (IBindGuideService) serviceFromMap;
        }
        return LJ();
    }

    @Override // com.ss.android.ugc.aweme.service.IBindGuideService
    public final boolean LIZIZ(Context context) {
        return C815890Vsm.LIZIZ(context, "log_out", null);
    }

    @Override // com.ss.android.ugc.aweme.service.IBindGuideService
    public final boolean LIZLLL(FragmentActivity fragmentActivity, ADListenerS707S0100000_19 aDListenerS707S0100000_19) {
        if (!LegacyBindServiceImpl.LJIIJ().LIZJ(false)) {
            return false;
        }
        return C815890Vsm.LIZIZ(fragmentActivity, "launch_app", aDListenerS707S0100000_19);
    }
}
