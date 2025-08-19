package com.bytedance.xbridge.cn.gen;

import X.AbstractC1492380opV;
import android.app.Activity;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.services.external.ISyntheticService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge2_Creator_studio_silent_synthetic {
    public static IDLXBridgeMethod create() {
        return new AbstractC1492380opV() { // from class: X.0opY
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC1492400opX params = (InterfaceC1492400opX) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                ISyntheticService iSyntheticServiceSyntheticService = AVExternalServiceImpl.LIZ().syntheticService();
                Activity validTopActivity = ActivityStack.getValidTopActivity();
                Intrinsics.checkNotNullExpressionValue(validTopActivity, "getValidTopActivity(...)");
                iSyntheticServiceSyntheticService.silentSynthetic(validTopActivity, params.getVideoPath(), params.getImagePath(), new ALambdaS915S0100000_31(callback, (CompletionBlock<InterfaceC1492720oq3>) 176));
            }
        };
    }
}
