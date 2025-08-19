package com.bytedance.android.livesdk.service;

import X.AbstractC904960ZVj;
import X.C920330Zwq;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.room.api.IRoomEngine;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS435S0000000_22;

/* loaded from: classes16.dex */
public final class RoomReadOnlyHookSet {
    public static final C920330Zwq Companion = new Object() { // from class: X.0Zwq
    };
    public static final Function2<IRoomEngine, AbstractC904960ZVj, Unit> hookLogic = AFLambdaS435S0000000_22.get$arr$(58);

    public static final Function2<IRoomEngine, AbstractC904960ZVj, Unit> getHookLogic() {
        Companion.getClass();
        return hookLogic;
    }

    public RoomReadOnlyHookSet() {
        ((IRoomModuleService) ServiceManager.LJIIJ(IRoomModuleService.class)).getRoomEngineHookService().addReadOnlyHook(hookLogic);
    }
}
