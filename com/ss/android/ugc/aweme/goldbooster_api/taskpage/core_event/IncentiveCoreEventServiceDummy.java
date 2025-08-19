package com.ss.android.ugc.aweme.goldbooster_api.taskpage.core_event;

import X.C296760BdP;
import com.ss.android.ugc.MonsterSingleTon;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class IncentiveCoreEventServiceDummy implements IIncentiveCoreEventService {
    public static volatile IncentiveCoreEventServiceDummy LIZ;

    public static IncentiveCoreEventServiceDummy LIZIZ() {
        if (LIZ == null) {
            synchronized (IncentiveCoreEventServiceDummy.class) {
                if (LIZ == null) {
                    LIZ = new IncentiveCoreEventServiceDummy();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.taskpage.core_event.IIncentiveCoreEventService
    public final void notifyBehaviorChange(String behavior) {
        Intrinsics.checkNotNullParameter(behavior, "behavior");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.taskpage.core_event.IIncentiveCoreEventService
    public final void notifyEventChange(C296760BdP model) {
        Intrinsics.checkNotNullParameter(model, "model");
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.taskpage.core_event.IIncentiveCoreEventService
    public final BehaviorSubject<String> observeBehaviorChange() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.taskpage.core_event.IIncentiveCoreEventService
    public final BehaviorSubject<C296760BdP> observeEventChange() {
        return null;
    }

    public static IIncentiveCoreEventService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IIncentiveCoreEventService.class, false);
        if (serviceFromMap != null) {
            return (IIncentiveCoreEventService) serviceFromMap;
        }
        return LIZIZ();
    }
}
