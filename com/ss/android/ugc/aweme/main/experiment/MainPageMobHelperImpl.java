package com.ss.android.ugc.aweme.main.experiment;

import X.C2208691BPs;
import X.C2208721BPv;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.main.IMainPageMobHelper;

/* loaded from: classes42.dex */
public class MainPageMobHelperImpl implements IMainPageMobHelper {
    public static volatile MainPageMobHelperImpl LIZ;

    public static MainPageMobHelperImpl LIZJ() {
        if (LIZ == null) {
            synchronized (MainPageMobHelperImpl.class) {
                if (LIZ == null) {
                    LIZ = new MainPageMobHelperImpl();
                }
            }
        }
        return LIZ;
    }

    public static IMainPageMobHelper LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMainPageMobHelper.class, false);
        if (serviceFromMap != null) {
            return (IMainPageMobHelper) serviceFromMap;
        }
        return LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.main.IMainPageMobHelper
    public final void LIZ(Aweme aweme, int i) {
        C2208691BPs.LIZ.getClass();
        C2208721BPv.LJII(aweme, "pull_down", C2208691BPs.LIZJ(i), "slide");
    }
}
