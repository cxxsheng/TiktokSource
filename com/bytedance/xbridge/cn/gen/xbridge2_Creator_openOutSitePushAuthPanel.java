package com.bytedance.xbridge.cn.gen;

import X.AbstractC1192130h1E;
import android.content.Context;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class xbridge2_Creator_openOutSitePushAuthPanel {
    public static IDLXBridgeMethod create() {
        return new AbstractC1192130h1E() { // from class: X.0h1D
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                Context context;
                InterfaceC1192140h1F params = (InterfaceC1192140h1F) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                XContextProviderFactory contextProviderFactory = getContextProviderFactory();
                if (contextProviderFactory != null && (context = (Context) contextProviderFactory.provideInstance(Context.class)) != null) {
                    String pushGuideShareScene = params.getPushGuideShareScene();
                    IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
                    if (iHostBusiness != null) {
                        iHostBusiness.openDefaultPermissionGuideDialog(context, pushGuideShareScene);
                    }
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1192150h1G.class), null, 2, null);
                }
            }
        };
    }
}
