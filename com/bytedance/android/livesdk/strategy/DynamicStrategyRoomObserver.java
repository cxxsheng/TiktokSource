package com.bytedance.android.livesdk.strategy;

import X.C1619710s8s;
import X.C1619730s8u;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.core.backend.BackendSwitchConfig;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.chatroom.room.backend.ILiveRoomBackendUtils;
import com.bytedance.android.livesdk.dynamicstrategy.api.IDynamicStrategyContext;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS1015S0100000_30;

/* loaded from: classes25.dex */
public final class DynamicStrategyRoomObserver extends ViewModel {
    public final long a;
    public final IDynamicStrategyContext b;
    public final CompositeDisposable c = new CompositeDisposable();

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.c.dispose();
    }

    public final void Yk1() {
        ILiveRoomBackendUtils liveRoomBackendUtils;
        ILiveRoomBackendUtils liveRoomBackendUtils2;
        IRoomModuleService iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
        if (iRoomModuleService != null && (liveRoomBackendUtils2 = iRoomModuleService.getLiveRoomBackendUtils()) != null) {
            long j = this.a;
            AFLambdaS328S0000000_30 aFLambdaS328S0000000_30 = AFLambdaS328S0000000_30.get$arr$(464);
            ALambdaS1015S0100000_30 aLambdaS1015S0100000_30 = new ALambdaS1015S0100000_30(this, 13);
            CompositeDisposable compositeDisposable = this.c;
            BackendSwitchConfig value = LiveInfraSettingKeys.LIVE_ROOM_BACKEND_BUSINESS_SWITCH.getValue();
            boolean z = false;
            if (value != null && value.getRoomStrategy()) {
                z = true;
            }
            ILiveRoomBackendUtils.DefaultImpls.runBackend$default(liveRoomBackendUtils2, j, this, C1619730s8u.class, aFLambdaS328S0000000_30, null, aLambdaS1015S0100000_30, null, null, compositeDisposable, z, false, false, 3152, null);
        }
        IRoomModuleService iRoomModuleService2 = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
        if (iRoomModuleService2 != null && (liveRoomBackendUtils = iRoomModuleService2.getLiveRoomBackendUtils()) != null) {
            ILiveRoomBackendUtils.DefaultImpls.runBackend$default(liveRoomBackendUtils, this.a, this, C1619710s8s.class, null, null, new ALambdaS1015S0100000_30(this, 14), null, null, this.c, false, false, false, 3664, null);
        }
    }

    public DynamicStrategyRoomObserver(long j, IDynamicStrategyContext iDynamicStrategyContext) {
        this.a = j;
        this.b = iDynamicStrategyContext;
    }
}
