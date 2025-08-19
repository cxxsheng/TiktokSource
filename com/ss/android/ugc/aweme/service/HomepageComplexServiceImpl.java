package com.ss.android.ugc.aweme.service;

import X.C440330H8i;
import X.C998703oc;
import X.InterfaceC1277160jEN;
import android.content.Context;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.antiaddic.AppStateReporter;
import com.ss.android.ugc.aweme.api.IHomepageComplexService;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.legoImp.task.UploadInstallEventTask;
import com.ss.android.ugc.aweme.legoImp.task.UploadSysStatusTask;
import com.ss.android.ugc.aweme.main.MFGroupPreloadManager;
import com.ss.android.ugc.aweme.main.MPFGroupPreloadManager;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.tetris.BaseComponentGroup;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class HomepageComplexServiceImpl implements IHomepageComplexService {
    public static volatile HomepageComplexServiceImpl LIZ;

    public static HomepageComplexServiceImpl LJIJI() {
        if (LIZ == null) {
            synchronized (HomepageComplexServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new HomepageComplexServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageComplexService
    public final void LJIIIIZZ() {
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageComplexService
    public final boolean LJIILIIL() {
        return C998703oc.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageComplexService
    public final void LIZIZ() {
        MFGroupPreloadManager.LIZJ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageComplexService
    public final void LIZJ() {
        MPFGroupPreloadManager.LIZJ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageComplexService
    public final void LJ() {
        MFGroupPreloadManager.LIZJ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageComplexService
    public final List<BaseComponentGroup<? extends ViewModel>> LJII() {
        return MPFGroupPreloadManager.LIZJ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageComplexService
    public final void LJIIJ() {
        MPFGroupPreloadManager.LIZJ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageComplexService
    public final List<BaseComponentGroup<? extends ViewModel>> LJIIZILJ() {
        return MFGroupPreloadManager.LIZJ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageComplexService
    public final AppStateReporter LJFF() {
        AppStateReporter appStateReporterLJI = AppStateReporter.LJI();
        Intrinsics.checkNotNullExpressionValue(appStateReporterLJI, "inst(...)");
        return appStateReporterLJI;
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageComplexService
    public final AppStateReporter LJIIJJI() {
        AppStateReporter appStateReporterLJI = AppStateReporter.LJI();
        Intrinsics.checkNotNullExpressionValue(appStateReporterLJI, "inst(...)");
        return appStateReporterLJI;
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageComplexService
    public final void LJIILLIIL() {
        EventBusWrapper.unregister(C998703oc.LIZ);
        C998703oc.LIZIZ = false;
    }

    public static IHomepageComplexService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHomepageComplexService.class, false);
        if (serviceFromMap != null) {
            return (IHomepageComplexService) serviceFromMap;
        }
        return LJIJI();
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageComplexService
    public final boolean LJI() {
        if (ABManager.getInstance().getIntValue(true, "live_push_show_experiment", 31744, 0) == 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageComplexService
    public final void LJIIIZ() {
        Lego.TaskTransaction taskTransaction = Lego.INSTANCE.taskTransaction();
        taskTransaction.addTask((LegoTask) new UploadInstallEventTask());
        taskTransaction.commit();
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageComplexService
    public final void LJIILL() {
        Lego.TaskTransaction taskTransaction = Lego.INSTANCE.taskTransaction();
        taskTransaction.addTask((LegoTask) new UploadSysStatusTask());
        taskTransaction.commit();
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageComplexService
    public final void LJIIL(InterfaceC1277160jEN mAppLifecycleCallback) {
        Intrinsics.checkNotNullParameter(mAppLifecycleCallback, "mAppLifecycleCallback");
        AppStateReporter.LJI().LIZ(mAppLifecycleCallback);
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageComplexService
    public final void LJIILJJIL(InterfaceC1277160jEN mAppLifecycleCallback) {
        Intrinsics.checkNotNullParameter(mAppLifecycleCallback, "mAppLifecycleCallback");
        AppStateReporter.LJI().LIZJ(mAppLifecycleCallback);
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageComplexService
    public final void LJIJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C440330H8i.LIZJ(context);
    }

    @Override // com.ss.android.ugc.aweme.api.IHomepageComplexService
    public final void LIZLLL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C998703oc c998703oc = C998703oc.LIZ;
        DialogShowingManager.Companion.getInstance(context).addOnSwipeUpGuideShowingListener(new DialogShowingManager.OnGuideShowingListener() { // from class: X.03ob
            @Override // com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager.OnGuideShowingListener
            public final void onGuideHide() {
                C998703oc.LIZIZ = false;
            }

            @Override // com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager.OnGuideShowingListener
            public final void onGuideShow() {
                C998703oc.LIZIZ = true;
            }
        });
    }
}
