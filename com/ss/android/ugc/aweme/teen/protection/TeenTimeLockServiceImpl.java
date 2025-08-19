package com.ss.android.ugc.aweme.teen.protection;

import X.InterfaceC1277160jEN;
import X.InterfaceC1314900kDF;
import com.bytedance.scene.Scene;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.TeenModeServiceProxy;
import com.ss.android.ugc.aweme.teen.api.protection.ITeenTimeLockService;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenTimeLockServiceImpl implements ITeenTimeLockService {
    public static volatile TeenTimeLockServiceImpl LIZ;

    public static TeenTimeLockServiceImpl LJIIIIZZ() {
        if (LIZ == null) {
            synchronized (TeenTimeLockServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new TeenTimeLockServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.teen.api.protection.ITeenTimeLockService
    public final InterfaceC1277160jEN LIZIZ() {
        return TeenTimeLockTimer.a;
    }

    @Override // com.ss.android.ugc.aweme.teen.api.protection.ITeenTimeLockService
    public final boolean LJI() {
        return TeenTimeManager.LJIIIIZZ;
    }

    @Override // com.ss.android.ugc.aweme.teen.api.protection.ITeenTimeLockService
    public final boolean isExemptionPayTimeLock() {
        return TeenTimeManager.LJIIIZ;
    }

    @Override // com.ss.android.ugc.aweme.teen.api.protection.ITeenTimeLockService
    public final boolean LJ() {
        return TeenTimeManager.LJIILIIL();
    }

    public static ITeenTimeLockService LJII() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ITeenTimeLockService.class, false);
        if (serviceFromMap != null) {
            return (ITeenTimeLockService) serviceFromMap;
        }
        return LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.aweme.teen.api.protection.ITeenTimeLockService
    public final void LIZ(InterfaceC1314900kDF listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) TeenTimeManager.LJI).remove(listener);
    }

    @Override // com.ss.android.ugc.aweme.teen.api.protection.ITeenTimeLockService
    public final void LIZJ(InterfaceC1277160jEN listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        TeenTimeLockTimer teenTimeLockTimer = TeenTimeLockTimer.a;
        TeenTimeLockTimer.f.add(listener);
    }

    @Override // com.ss.android.ugc.aweme.teen.api.protection.ITeenTimeLockService
    public final void LIZLLL(InterfaceC1277160jEN listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        TeenTimeLockTimer teenTimeLockTimer = TeenTimeLockTimer.a;
        TeenTimeLockTimer.f.remove(listener);
    }

    @Override // com.ss.android.ugc.aweme.teen.api.protection.ITeenTimeLockService
    public final void LJFF(InterfaceC1314900kDF listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) TeenTimeManager.LJI).add(listener);
    }

    @Override // com.ss.android.ugc.aweme.teen.api.protection.ITeenTimeLockService
    public final void setBlockTimeLockPageShow(boolean z) {
        if (TeenModeServiceProxy.INSTANCE.isTeenModeON()) {
            TeenTimeManager.LJIIIIZZ = z;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, "cjpay");
            eventMapBuilderNewBuilder.appendParam("pause", z ? 1 : 0);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_time_lock_pause", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.teen.protection.TeenTimeManager", "com.ss.android.ugc.aweme.teen.protection.TeenTimeManager", "setBlockTimeLockPageShow", "(Z)V", "0");
            TeenTimeManager.LJFF = 0;
            ALog.i("TeenTimeLock", "isBlockTimeLockPageShow=" + TeenTimeManager.LJIIIIZZ);
        }
    }
}
