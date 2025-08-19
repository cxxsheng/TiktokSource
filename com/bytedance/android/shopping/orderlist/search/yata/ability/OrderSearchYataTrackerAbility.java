package com.bytedance.android.shopping.orderlist.search.yata.ability;

import X.InterfaceC357660DtR;
import com.bytedance.android.bcm.api.BcmSDK;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.yata.common.biz.ability.YataBtmChain;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import com.bytedance.android.shopping.orderlist.search.viewmodel.OrderSearchResultViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS183S1100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class OrderSearchYataTrackerAbility implements InterfaceC357660DtR {
    public final OrderSearchResultViewModel LIZ;

    public OrderSearchYataTrackerAbility(OrderSearchResultViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.LIZ = viewModel;
    }

    @Override // X.InterfaceC357660DtR
    public final void LIZIZ(Map<String, ? extends Object> map) {
        PageFinder pageFinder = this.LIZ.a;
        if (pageFinder != null) {
            BcmSDK.setUnitParams(pageFinder, map);
        }
    }

    @Override // X.InterfaceC357660DtR
    public final void LIZJ(YataBtmChain btmChain) {
        Intrinsics.checkNotNullParameter(btmChain, "btmChain");
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder(btmChain.getBtm(), Boolean.TRUE);
        btmItemBuilder.withPageFinder(this.LIZ.a);
        btmSDK.createBtmChain(btmItemBuilder.build());
    }

    @Override // X.InterfaceC357660DtR
    public final void LIZ(String eventName, Map<String, Object> params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        try {
            if (ECAppInfoService.INSTANCE.isDebugOrLocalTest()) {
                Lazy lazy = OrderCommonLog.LIZ;
                OrderCommonLog.LIZ("OrderSearchYataTrackerAbility", new ALambdaS183S1100000_7(eventName, (String) params, (Map<String, Object>) 29));
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ord1.sea.y.abi.ord31", "tra", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        this.LIZ.d.LIZ(eventName, params);
    }
}
