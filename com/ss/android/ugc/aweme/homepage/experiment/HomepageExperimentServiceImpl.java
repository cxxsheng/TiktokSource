package com.ss.android.ugc.aweme.homepage.experiment;

import android.content.Context;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.homepage.ui.inflate.X2CActivityMain;
import com.ss.android.ugc.aweme.homepage.ui.inflate.X2CFragmentMain;
import com.ss.android.ugc.aweme.homepage.ui.inflate.X2CFragmentMainPage;
import com.ss.android.ugc.aweme.inflate.LegoInflaterRazorOpt;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoInflate;
import com.ss.android.ugc.aweme.legoImp.inflate.PreDrawableInflate;
import com.ss.android.ugc.aweme.main.experiment.IHomepageExperimentService;
import com.ss.android.ugc.aweme.tools.external.ToolsExternalBusinessServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class HomepageExperimentServiceImpl implements IHomepageExperimentService {
    public static HomepageExperimentServiceImpl LIZJ() {
        return new HomepageExperimentServiceImpl();
    }

    @Override // com.ss.android.ugc.aweme.main.experiment.IHomepageExperimentService
    public final boolean LJII() {
        if (FamiliarTabService.INSTANCE.baseService().LLILZLL() == 1) {
            return true;
        }
        return false;
    }

    public static IHomepageExperimentService LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHomepageExperimentService.class, false);
        if (serviceFromMap != null) {
            return (IHomepageExperimentService) serviceFromMap;
        }
        return new HomepageExperimentServiceImpl();
    }

    @Override // com.ss.android.ugc.aweme.main.experiment.IHomepageExperimentService
    public final boolean LIZ() {
        if (FamiliarTabService.INSTANCE.baseService().LLILZLL() == 2) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.main.experiment.IHomepageExperimentService
    public final void initLegoInflate() throws IllegalAccessException, InstantiationException {
        Lego lego = Lego.INSTANCE;
        lego.addProvider(X2CActivityMain.class, new X2CActivityMain());
        lego.addProvider(X2CFragmentMainPage.class, new X2CFragmentMainPage());
        lego.addProvider(X2CFragmentMain.class, new X2CFragmentMain());
        if (!LegoInflaterRazorOpt.LIZ()) {
            lego.addProvider(PreDrawableInflate.class, new PreDrawableInflate());
        }
        if (ComplianceServiceProvider.teenModeService().provideTeenDialogInflateClass() != null && ComplianceServiceProvider.teenModeService().provideTeenDialogInflate() != null) {
            Class<? extends LegoInflate> clsProvideTeenDialogInflateClass = ComplianceServiceProvider.teenModeService().provideTeenDialogInflateClass();
            Intrinsics.checkNotNull(clsProvideTeenDialogInflateClass);
            LegoInflate legoInflateProvideTeenDialogInflate = ComplianceServiceProvider.teenModeService().provideTeenDialogInflate();
            Intrinsics.checkNotNull(legoInflateProvideTeenDialogInflate);
            lego.addProvider(clsProvideTeenDialogInflateClass, legoInflateProvideTeenDialogInflate);
        }
        if (!LegoInflaterRazorOpt.LIZ()) {
            Lego.InflateTransaction inflateTransaction = lego.inflateTransaction();
            inflateTransaction.addInflate(PreDrawableInflate.class);
            inflateTransaction.commit();
        }
    }

    @Override // com.ss.android.ugc.aweme.main.experiment.IHomepageExperimentService
    public final void LJI(Context context) {
        ToolsExternalBusinessServiceImpl.LJJJJZI().LJI(context);
    }
}
