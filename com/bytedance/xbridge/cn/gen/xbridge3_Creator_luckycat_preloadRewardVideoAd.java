package com.bytedance.xbridge.cn.gen;

import X.AbstractC21317918Ny;
import android.app.Activity;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.excitingvideo.ExcitingVideoAd;
import com.ss.android.excitingvideo.model.ExcitingAdParamsModel;
import com.ss.android.ugc.aweme.rewarded_ad.RewardedAdSdkService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public class xbridge3_Creator_luckycat_preloadRewardVideoAd {
    public static IDLXBridgeMethod create() {
        return new AbstractC21317918Ny() { // from class: X.18O3
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
                int iIntValue;
                C18O0 params = (C18O0) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                if (ownerActivity == null) {
                    ownerActivity = ActivityStack.getTopActivity();
                }
                RewardedAdSdkService.LIZ().ensureInitialized(ownerActivity);
                ExcitingAdParamsModel.Builder builder = new ExcitingAdParamsModel.Builder();
                builder.setAdFrom(params.getAdAliasPosition());
                builder.setCreatorId(params.getAdRit().toString());
                builder.setTaskKey(params.getTaskKey());
                ExcitingAdParamsModel excitingAdParamsModelBuild = builder.build();
                Number needOneStageAmount = params.getNeedOneStageAmount();
                if (needOneStageAmount != null) {
                    iIntValue = needOneStageAmount.intValue();
                } else {
                    iIntValue = -1;
                }
                ExcitingVideoAd.preloadRewardVideoNG(excitingAdParamsModelBuild, new InterfaceC547880LTz() { // from class: X.18O2
                    @Override // X.InterfaceC547880LTz
                    public final void LIZ(C18O6 c18o6) {
                        C1758450vke c1758450vke;
                        InterfaceC21318018Nz interfaceC21318018Nz = (InterfaceC21318018Nz) XBridgeKTXKt.createXModel(InterfaceC21318018Nz.class);
                        if (c18o6 != null && (c1758450vke = c18o6.LIZIZ) != null) {
                            interfaceC21318018Nz.setOneStageAmount(String.valueOf(c1758450vke.LIZ));
                        }
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, interfaceC21318018Nz, null, 2, null);
                    }

                    @Override // X.InterfaceC547880LTz
                    public final void onError(int i, String str) {
                        String str2 = str;
                        CompletionBlock<InterfaceC21318018Nz> completionBlock = callback;
                        if (str2 == null) {
                            str2 = "";
                        }
                        CompletionBlock.DefaultImpls.onFailure$default(completionBlock, i, str2, null, 4, null);
                    }
                }, new C18O4(null, null, iIntValue, 3));
            }
        };
    }
}
