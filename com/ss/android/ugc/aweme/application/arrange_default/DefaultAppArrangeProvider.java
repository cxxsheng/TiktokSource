package com.ss.android.ugc.aweme.application.arrange_default;

import X.C1256890ihg;
import com.ss.android.ugc.aweme.application.AppArrangeProvider;
import com.ss.android.ugc.aweme.application.AppTask;
import com.ss.android.ugc.aweme.experiment.MainPreloadAdvanceOpt;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.service.HomepageDetailService;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class DefaultAppArrangeProvider implements AppArrangeProvider {
    public static volatile DefaultAppArrangeProvider LIZ;

    public static DefaultAppArrangeProvider LIZJ() {
        if (LIZ == null) {
            synchronized (DefaultAppArrangeProvider.class) {
                if (LIZ == null) {
                    LIZ = new DefaultAppArrangeProvider();
                }
            }
        }
        return LIZ;
    }

    @Override // X.InterfaceC1239720iFz
    public final void LIZ() {
    }

    @Override // X.InterfaceC1239690iFw
    public final List<LegoComponent> attachBaseContextTasks() {
        return null;
    }

    @Override // X.InterfaceC1239690iFw
    public final List<LegoComponent> onCreateAfterTasks() {
        return null;
    }

    @Override // X.InterfaceC1239690iFw
    public final List<LegoComponent> onCreateBeforeTasks() {
        return null;
    }

    @Override // X.InterfaceC1239690iFw
    public final List<LegoComponent> onCreateEndTasks() {
        return null;
    }

    @Override // X.InterfaceC1239690iFw
    public final List<LegoComponent> onCreateTasks() {
        return null;
    }

    @Override // X.InterfaceC1239690iFw
    public final List<LegoComponent> attachBaseContextAfterTasks() {
        ArrayList arrayList = new ArrayList();
        Lazy lazy = MainPreloadAdvanceOpt.LIZ;
        if (((Number) lazy.getValue()).intValue() == 1) {
            LegoTask mainGroupPreloadTask = MainServiceImpl.createIMainServicebyMonsterPlugin(false).getMainGroupPreloadTask();
            Intrinsics.checkNotNullExpressionValue(mainGroupPreloadTask, "getMainGroupPreloadTask(...)");
            arrayList.add(mainGroupPreloadTask);
        } else if (((Number) lazy.getValue()).intValue() == 2) {
            LegoTask mainActivityPreloadTask = MainServiceImpl.createIMainServicebyMonsterPlugin(false).getMainActivityPreloadTask();
            Intrinsics.checkNotNullExpressionValue(mainActivityPreloadTask, "getMainActivityPreloadTask(...)");
            arrayList.add(mainActivityPreloadTask);
            return arrayList;
        }
        return arrayList;
    }

    @Override // X.InterfaceC1239730iG0
    public final boolean LIZIZ(AppTask task, List<LegoComponent> tasks) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        if (C1256890ihg.LIZ[task.ordinal()] != 1) {
            return false;
        }
        Lazy lazy = MainPreloadAdvanceOpt.LIZ;
        if (((Number) lazy.getValue()).intValue() == 1 || ((Number) lazy.getValue()).intValue() == 0) {
            LegoTask mainActivityPreloadTask = MainServiceImpl.createIMainServicebyMonsterPlugin(false).getMainActivityPreloadTask();
            Intrinsics.checkNotNullExpressionValue(mainActivityPreloadTask, "getMainActivityPreloadTask(...)");
            tasks.add(mainActivityPreloadTask);
        }
        tasks.add(HomepageDetailService.LIZ().LJII());
        return true;
    }
}
