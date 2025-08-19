package com.bytedance.xbridge.cn.gen;

import X.AbstractC1123650fEm;
import android.content.Context;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class xbridge2_Creator_shareTicket {
    public static IDLXBridgeMethod create() {
        return new AbstractC1123650fEm() { // from class: X.0fEp
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                ServiceManager serviceManager;
                ILiveOuterService iLiveOuterService;
                InterfaceC1123670fEo params = (InterfaceC1123670fEo) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                Context context = (Context) C524630Kb4.LIZ(getContextProviderFactory(), Context.class);
                if (context != null && (serviceManager = ServiceManager.get()) != null && (iLiveOuterService = (ILiveOuterService) serviceManager.getService(ILiveOuterService.class)) != null) {
                    iLiveOuterService.LJJJJJL(context, Boolean.valueOf(params.getShowOutsitePushAuthPanel()), params.getEnterFrom(), params.getTicketGenerate(), params.getExtraParams());
                }
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1123640fEl.class);
                ((InterfaceC1123640fEl) xBaseModelCreateXModel).setCode(1);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            }
        };
    }
}
