package com.ss.android.ugc.aweme.services;

import X.C0IHJ;
import X.C1263520isN;
import X.C1892010zE4;
import X.C459400Ht9;
import X.C468200IHn;
import android.app.Application;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.legoImp.task.JsBridge2InitTask;
import com.ss.android.ugc.aweme.minigame_api.merge.services.MiniGameLauncherService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class MiniGameMergeLauncherServiceImpl implements MiniGameLauncherService {
    public static volatile MiniGameMergeLauncherServiceImpl singletonServiceImplInstanceOfSPI;

    public static MiniGameMergeLauncherServiceImpl createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (MiniGameMergeLauncherServiceImpl.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new MiniGameMergeLauncherServiceImpl();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.MiniGameLauncherService
    public void registerException() {
        C0IHJ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.MiniGameLauncherService
    public int getHostAbiBit() {
        return C459400Ht9.LJ();
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.MiniGameLauncherService
    public boolean isOfficalGray() {
        return C1263520isN.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.MiniGameLauncherService
    public String getHostAbi() {
        String strLIZLLL = C459400Ht9.LIZLLL();
        Intrinsics.checkNotNullExpressionValue(strLIZLLL, "getHostAbi(...)");
        return strLIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.MiniGameLauncherService
    public void gmsCrashHandlerInit() {
        Thread.setDefaultUncaughtExceptionHandler(new C468200IHn(Thread.getDefaultUncaughtExceptionHandler()));
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.MiniGameLauncherService
    public void initJsBridge2() {
        Lego.Transaction transaction = Lego.INSTANCE.transaction();
        transaction.addTask(new JsBridge2InitTask(WorkType.BACKGROUND));
        transaction.addTask(new JsBridge2InitTask(WorkType.BOOT_FINISH));
        transaction.commit();
    }

    public static MiniGameLauncherService createMiniGameLauncherServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(MiniGameLauncherService.class, z);
        if (serviceFromMap != null) {
            return (MiniGameLauncherService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.MiniGameLauncherService
    public void initFresco(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        C1892010zE4.LIZ();
    }
}
