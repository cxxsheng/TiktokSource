package com.bytedance.android.livesdk.revenue.service.gift;

import X.C07VH;
import X.C1647850ssG;
import X.InterfaceC1636390sZm;
import X.InterfaceC1641440shv;
import X.InterfaceC1644990sne;
import X.InterfaceC20896116j6;
import com.bytedance.android.live.gift.IRoomStateService;
import com.bytedance.android.live.revlink.impl.mergepk.pkdouble.PkDoubleDataContext;
import com.bytedance.android.live.utility.ServiceManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public final class GiftCompactServiceImpl implements InterfaceC20896116j6, C07VH {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(421));

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC20896116j6
    public final void clearBattlePropCardMessageQueue() {
        LIZ().clearBattlePropCardMessageQueue();
    }

    @Override // X.InterfaceC20896116j6
    public final void syncMultiAnchorList() {
        LIZ().syncMultiAnchorList();
    }

    public final InterfaceC1636390sZm LIZ() {
        return (InterfaceC1636390sZm) this.a.getValue();
    }

    @Override // X.InterfaceC20896116j6
    public final void S31() {
        LIZ().syncGiftList(10);
    }

    @Override // X.InterfaceC20896116j6
    public final boolean hasPKPropCard() {
        return LIZ().hasPKPropCard();
    }

    @Override // X.InterfaceC20896116j6
    public final void addGiftSendResultListener(InterfaceC1644990sne interfaceC1644990sne) {
        LIZ().addGiftSendResultListener(interfaceC1644990sne);
    }

    @Override // X.InterfaceC20896116j6
    public final void removeGiftSendResultListener(InterfaceC1644990sne interfaceC1644990sne) {
        LIZ().removeGiftSendResultListener(interfaceC1644990sne);
    }

    @Override // X.InterfaceC20896116j6
    public final void updateGiftTrayPosition(C1647850ssG c1647850ssG) {
        LIZ().updateGiftTrayPosition(c1647850ssG);
    }

    @Override // X.InterfaceC20896116j6
    public final void setNeedShowGiftEffectSwitch(boolean z) {
        LIZ().setNeedShowGiftEffectSwitch(true);
    }

    @Override // X.InterfaceC20896116j6
    public final void triggerGiftAsyncSort(JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LIZ().triggerGiftAsyncSort(params);
    }

    @Override // X.InterfaceC20896116j6
    public final void Av(InterfaceC1641440shv listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        IRoomStateService iRoomStateService = (IRoomStateService) ServiceManager.getService(IRoomStateService.class);
        if (iRoomStateService != null) {
            iRoomStateService.registRoomStateListner(listener);
        }
    }

    @Override // X.InterfaceC20896116j6
    public final void eG(PkDoubleDataContext listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        IRoomStateService iRoomStateService = (IRoomStateService) ServiceManager.getService(IRoomStateService.class);
        if (iRoomStateService != null) {
            iRoomStateService.unregistRoomStateListner(listener);
        }
    }
}
