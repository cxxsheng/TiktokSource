package com.ss.android.ugc.aweme.main;

import X.C501150JeI;
import X.C858760Xfj;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.services.MainServiceImpl;

/* loaded from: classes40.dex */
public class MainPageServiceImpl implements IMainPageService {
    public static volatile MainPageServiceImpl LIZ;

    public static MainPageServiceImpl LIZLLL() {
        if (LIZ == null) {
            synchronized (MainPageServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new MainPageServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.main.IMainPageService
    public final MPFOnNewIntentComponent LIZ() {
        return new MPFOnNewIntentComponent();
    }

    @Override // com.ss.android.ugc.aweme.main.IMainPageService
    public final Class<? extends Activity> getMainActivityClass() {
        return MainServiceImpl.createIMainServicebyMonsterPlugin(false).getMainActivityClass();
    }

    public static IMainPageService LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMainPageService.class, false);
        if (serviceFromMap != null) {
            return (IMainPageService) serviceFromMap;
        }
        return LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.main.IMainPageService
    public final C858760Xfj LIZIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return null;
        }
        return C501150JeI.LIZ(fragmentActivity).LIZJ;
    }
}
