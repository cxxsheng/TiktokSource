package com.bytedance.xbridge.cn.gen;

import X.AbstractC1135070fXC;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.pendant.ability.GoldPendantService;
import com.ss.android.ugc.pendant_base.enhance_pendant.VideoPendantAwardManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class xbridge3_Creator_ug_updateVideoPendantGoldCoinNums {
    public static IDLXBridgeMethod create() {
        return new AbstractC1135070fXC() { // from class: X.0fX8
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                int iLLLZL;
                InterfaceC1132230fSc interfaceC1132230fSc;
                InterfaceC1135190fXO params = (InterfaceC1135190fXO) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                int iIntValue = params.getRemainingGoldCoinNum().intValue();
                if (iIntValue >= 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("remainingGoldCoinNum = ");
                    sb.append(iIntValue);
                    C1160410gC4.LIZJ("luckyUpdateVideoPendantGoldCoinNums", StringBuilderCache.release(sb));
                    if (Intrinsics.areEqual(params.getTaskScene(), "video_task_new_user_v2")) {
                        InterfaceC1132130fSS interfaceC1132130fSS = (InterfaceC1132130fSS) GoldPendantService.INSTANCE.query(InterfaceC1132130fSS.class);
                        if (interfaceC1132130fSS != null) {
                            iLLLZL = interfaceC1132130fSS.LLLZL();
                        }
                        VideoPendantAwardManager.LIZ(iLLLZL + iIntValue, false);
                        ((Keva) VideoPendantAwardManager.LIZ.getValue()).storeInt("enhance_hand_award_num", iIntValue);
                        if (Intrinsics.areEqual(params.getTaskScene(), "video_task_new_user_v2") && (interfaceC1132230fSc = (InterfaceC1132230fSc) GoldPendantService.INSTANCE.query(InterfaceC1132230fSc.class)) != null) {
                            interfaceC1132230fSc.LLLIIIIL();
                        }
                        callback.onSuccess((XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1135440fXn.class), "success");
                        return;
                    }
                    Intrinsics.areEqual(params.getTaskScene(), "video_task_v2");
                    iLLLZL = 0;
                    VideoPendantAwardManager.LIZ(iLLLZL + iIntValue, false);
                    ((Keva) VideoPendantAwardManager.LIZ.getValue()).storeInt("enhance_hand_award_num", iIntValue);
                    if (Intrinsics.areEqual(params.getTaskScene(), "video_task_new_user_v2")) {
                        interfaceC1132230fSc.LLLIIIIL();
                    }
                    callback.onSuccess((XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1135440fXn.class), "success");
                    return;
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "remainingGoldCoinNum < 0, is invaild", null, 4, null);
            }
        };
    }
}
