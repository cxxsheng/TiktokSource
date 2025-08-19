package com.bytedance.xbridge.cn.gen;

import X.AbstractC528570KhQ;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeResultModelArguments;
import com.ss.android.ugc.aweme.im.streak.pet.util.track.PetElfReportManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class xbridge2_Creator_im_notifyFlameLynxLoadOver {
    public static IDLXBridgeMethod create() {
        return new AbstractC528570KhQ() { // from class: X.0KhT
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC528610KhU params = (InterfaceC528610KhU) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                PetElfReportManager.LJIIIIZZ(params.getSuccess().intValue(), params.getEnterFrom(), params.getConvId(), params.getStage());
                XBaseModel xBaseModelCreateModel = XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC528580KhR.class);
                ((InterfaceC528580KhR) xBaseModelCreateModel).setCode(1);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateModel, null, 2, null);
            }
        };
    }
}
