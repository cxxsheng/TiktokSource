package com.ss.android.ugc.aweme;

import android.net.Uri;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.launcher.EmptyTask;
import com.ss.android.ugc.aweme.launcher.ILauncherTaskService;
import com.ss.android.ugc.aweme.legoImp.task.CJUIInitTask;
import com.ss.android.ugc.aweme.legoImp.task.InitBDPoiSdkTask;
import com.ss.android.ugc.aweme.legoImp.task.InitServiceSettingTask;
import com.ss.android.ugc.aweme.legoImp.task.InternalFeedbackSdkInit;
import com.ss.android.ugc.aweme.legoImp.task.LogLaunchModeTask;
import com.ss.android.ugc.aweme.legoImp.task.VEHookTask;

/* loaded from: classes21.dex */
public final class LauncherTaskService implements ILauncherTaskService {
    public static volatile LauncherTaskService LIZ;

    public static LauncherTaskService LJIIIZ() {
        if (LIZ == null) {
            synchronized (LauncherTaskService.class) {
                if (LIZ == null) {
                    LIZ = new LauncherTaskService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.launcher.ILauncherTaskService
    public final EmptyTask LIZIZ() {
        return EmptyTask.a;
    }

    @Override // com.ss.android.ugc.aweme.launcher.ILauncherTaskService
    public final EmptyTask LIZJ() {
        return EmptyTask.a;
    }

    @Override // com.ss.android.ugc.aweme.launcher.ILauncherTaskService
    public final CJUIInitTask LIZ() {
        return new CJUIInitTask(null);
    }

    @Override // com.ss.android.ugc.aweme.launcher.ILauncherTaskService
    public final InitBDPoiSdkTask LIZLLL() {
        return new InitBDPoiSdkTask();
    }

    @Override // com.ss.android.ugc.aweme.launcher.ILauncherTaskService
    public final InternalFeedbackSdkInit LJ() {
        return new InternalFeedbackSdkInit();
    }

    @Override // com.ss.android.ugc.aweme.launcher.ILauncherTaskService
    public final InitServiceSettingTask LJFF() {
        return new InitServiceSettingTask();
    }

    @Override // com.ss.android.ugc.aweme.launcher.ILauncherTaskService
    public final VEHookTask LJII() {
        return new VEHookTask();
    }

    public static ILauncherTaskService LJIIIIZZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILauncherTaskService.class, false);
        if (serviceFromMap != null) {
            return (ILauncherTaskService) serviceFromMap;
        }
        return LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.launcher.ILauncherTaskService
    public final LogLaunchModeTask LJI(Uri uri, String str, String str2) {
        if (str2 == null) {
            return new LogLaunchModeTask(uri, str);
        }
        return new LogLaunchModeTask(uri, str, str2);
    }
}
