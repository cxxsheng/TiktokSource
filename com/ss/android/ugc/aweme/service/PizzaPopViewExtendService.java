package com.ss.android.ugc.aweme.service;

import X.C856320Xbn;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.popview.pizza.IPizzaPopViewExtendService;
import com.ss.android.ugc.aweme.popview.pizza.PopViewClickType;
import com.ss.android.ugc.aweme.popview.pizza.PopViewCloseType;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class PizzaPopViewExtendService implements IPizzaPopViewExtendService {
    public static volatile PizzaPopViewExtendService LIZIZ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(563));

    public static PizzaPopViewExtendService LJII() {
        if (LIZIZ == null) {
            synchronized (PizzaPopViewExtendService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new PizzaPopViewExtendService();
                }
            }
        }
        return LIZIZ;
    }

    public static IPizzaPopViewExtendService LJI() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPizzaPopViewExtendService.class, false);
        if (serviceFromMap != null) {
            return (IPizzaPopViewExtendService) serviceFromMap;
        }
        return LJII();
    }

    @Override // com.ss.android.ugc.aweme.popview.pizza.IPizzaPopViewExtendService
    public final void LIZJ(String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        IPizzaPopViewExtendService iPizzaPopViewExtendService = (IPizzaPopViewExtendService) this.LIZ.getValue();
        if (iPizzaPopViewExtendService != null) {
            iPizzaPopViewExtendService.LIZJ(taskId);
        }
    }

    @Override // com.ss.android.ugc.aweme.popview.pizza.IPizzaPopViewExtendService
    public final Pair<Boolean, String> LJ(String componentId) {
        Pair<Boolean, String> pairLJ;
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        IPizzaPopViewExtendService iPizzaPopViewExtendService = (IPizzaPopViewExtendService) this.LIZ.getValue();
        if (iPizzaPopViewExtendService == null || (pairLJ = iPizzaPopViewExtendService.LJ(componentId)) == null) {
            return new Pair<>(Boolean.FALSE, "extendService null");
        }
        return pairLJ;
    }

    @Override // com.ss.android.ugc.aweme.popview.pizza.IPizzaPopViewExtendService
    public final Map<String, Integer> LJFF(String componentId) {
        Map<String, Integer> mapLJFF;
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        IPizzaPopViewExtendService iPizzaPopViewExtendService = (IPizzaPopViewExtendService) this.LIZ.getValue();
        if (iPizzaPopViewExtendService == null || (mapLJFF = iPizzaPopViewExtendService.LJFF(componentId)) == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        return mapLJFF;
    }

    @Override // com.ss.android.ugc.aweme.popview.pizza.IPizzaPopViewExtendService
    public final void LIZLLL(String taskId, String triggerId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(triggerId, "triggerId");
        C856320Xbn.LIZ.LIZLLL(taskId, triggerId);
    }

    @Override // com.ss.android.ugc.aweme.popview.pizza.IPizzaPopViewExtendService
    public final boolean LIZ(String taskId, PopViewCloseType closeType) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(closeType, "closeType");
        IPizzaPopViewExtendService iPizzaPopViewExtendService = (IPizzaPopViewExtendService) this.LIZ.getValue();
        if (iPizzaPopViewExtendService != null) {
            return iPizzaPopViewExtendService.LIZ(taskId, closeType);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.popview.pizza.IPizzaPopViewExtendService
    public final void LIZIZ(String taskId, PopViewClickType clickType) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        IPizzaPopViewExtendService iPizzaPopViewExtendService = (IPizzaPopViewExtendService) this.LIZ.getValue();
        if (iPizzaPopViewExtendService != null) {
            iPizzaPopViewExtendService.LIZIZ(taskId, clickType);
        }
    }
}
