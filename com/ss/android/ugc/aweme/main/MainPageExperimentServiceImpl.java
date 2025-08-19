package com.ss.android.ugc.aweme.main;

import X.C1007600cDb;
import X.C14HE;
import X.C14HH;
import X.C920003bv;
import android.content.Context;
import android.view.MotionEvent;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import kotlin.Triple;

/* loaded from: classes36.dex */
public class MainPageExperimentServiceImpl implements IMainPageExperimentService {
    public static volatile MainPageExperimentServiceImpl LIZ;

    public static MainPageExperimentServiceImpl LJFF() {
        if (LIZ == null) {
            synchronized (MainPageExperimentServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new MainPageExperimentServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static IMainPageExperimentService LJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMainPageExperimentService.class, false);
        if (serviceFromMap != null) {
            return (IMainPageExperimentService) serviceFromMap;
        }
        return LJFF();
    }

    @Override // com.ss.android.ugc.aweme.main.IMainPageExperimentService
    public final String LIZJ() {
        int iLJFF = C1007600cDb.LJFF();
        if (iLJFF == 3) {
            return "FAMILIAR";
        }
        if (iLJFF == 12) {
            return "MALL";
        }
        if (iLJFF == 1) {
            return "NEARBY";
        }
        if (iLJFF == 11) {
            return "FRIENDS";
        }
        return "FOLLOW";
    }

    @Override // com.ss.android.ugc.aweme.main.IMainPageExperimentService
    public final int LIZIZ(Context context) {
        return C14HE.LJIILLIIL(context);
    }

    @Override // com.ss.android.ugc.aweme.main.IMainPageExperimentService
    public final Triple<Integer, Integer, Integer> LIZ(Context context) {
        int i;
        int iLIZ;
        int screenHeight;
        int i2 = C14HE.LJIILJJIL;
        C920003bv.LIZ.getClass();
        if (C14HE.LJIILIIL) {
            i = 58;
        } else {
            i = 47;
        }
        if (i2 < 0) {
            screenHeight = ScreenUtils.getScreenHeight(context);
            iLIZ = C14HH.LIZ(context);
            i2 = screenHeight - iLIZ;
        } else {
            iLIZ = -1;
            screenHeight = -1;
        }
        return new Triple<>(Integer.valueOf(i2 - UnitUtils.dp2px(i + 28)), Integer.valueOf(screenHeight), Integer.valueOf(iLIZ));
    }

    @Override // com.ss.android.ugc.aweme.main.IMainPageExperimentService
    public final boolean LIZLLL(Context context, MotionEvent motionEvent) {
        return C14HE.LJIJJ(context, motionEvent);
    }
}
