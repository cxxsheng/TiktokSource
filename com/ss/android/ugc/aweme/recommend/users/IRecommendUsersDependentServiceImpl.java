package com.ss.android.ugc.aweme.recommend.users;

import X.C01Z8;
import X.C15IU;
import X.C1700730uFY;
import X.C19343610fH;
import X.C19512111Fk;
import X.C2375009Cf;
import X.C818910Vxe;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.base.apt.sharedpref.HomeSpManager;
import com.ss.android.ugc.aweme.bind.BindGuideServiceImpl;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.main.MainTabPreferences;
import com.ss.android.ugc.aweme.recuserdialog.IRecommendUsersDependentService;
import com.ss.android.ugc.aweme.service.IBindGuideService;

/* loaded from: classes44.dex */
public final class IRecommendUsersDependentServiceImpl implements IRecommendUsersDependentService {
    public static IRecommendUsersDependentServiceImpl LIZIZ() {
        return new IRecommendUsersDependentServiceImpl();
    }

    @Override // com.ss.android.ugc.aweme.recuserdialog.IRecommendUsersDependentService
    public final boolean LIZ() {
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        if (((MainTabPreferences) HomeSpManager.getSP(appContextManager.getApplicationContext(), MainTabPreferences.class)).getShouldShowPrivacyPolicyDialog(true)) {
            return false;
        }
        if (!C2375009Cf.LIZ().getBoolean("hasSwipedUp", false) && C1700730uFY.LIZJ()) {
            return false;
        }
        IBindGuideService iBindGuideServiceLIZ = BindGuideServiceImpl.LIZ();
        appContextManager.getApplicationContext();
        if (iBindGuideServiceLIZ.LIZJ() || C19343610fH.LIZIZ.LIZ().LJII() || C15IU.LJIIIIZZ(appContextManager.getApplicationContext(), false)) {
            return false;
        }
        if (C1700730uFY.LIZJ()) {
            C1700730uFY.LIZ.getClass();
            if (!C1700730uFY.LIZ().getBoolean("hasShowedSwipeUpGuideAfterVideoPlay", false)) {
                return false;
            }
        }
        Integer cache = SharePrefCache.inst().getScrollToProfileGuideState().getCache();
        if ((cache != null && cache.intValue() == 1) || C19512111Fk.LIZIZ.isShowUpdateUserInfoDialog(false) || C2375009Cf.LIZ().getInt("liveSquareGuideShowCount", 0) < C01Z8.LIZIZ.LIZ.getLiveSquareGuideShowCount().intValue()) {
            return false;
        }
        if (!ComplianceServiceProvider.teenModeService().isContentFilterOn() || !C818910Vxe.LIZ.LJII().getCache().booleanValue()) {
            return true;
        }
        return false;
    }
}
