package com.bytedance.xbridge.cn.gen;

import X.AbstractC19793012Pl;
import android.content.Context;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeResultModelArguments;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.download.component_api.utils.SicilyNewUserGreyManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public class xbridge3_Creator_beautyme_getDownloadCache {
    public static IDLXBridgeMethod create() {
        return new AbstractC19793012Pl() { // from class: X.12Pk
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                InterfaceC19793212Pn params = (InterfaceC19793212Pn) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (ABManager.getInstance().getBooleanValue(true, "sicily_new_user_gray_key", 31744, true)) {
                    SicilyNewUserGreyManager sicilyNewUserGreyManager = SicilyNewUserGreyManager.LIZ;
                    Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                    sicilyNewUserGreyManager.getClass();
                    SicilyNewUserGreyManager.LIZLLL(applicationContext);
                }
                DownloadInfo downloadInfoLIZJ = C19763712Ee.LIZJ(AppContextManager.INSTANCE.getApplicationContext(), params.getPkgName(), false);
                InterfaceC19793112Pm interfaceC19793112Pm = (InterfaceC19793112Pm) XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC19793112Pm.class);
                if (downloadInfoLIZJ != null) {
                    interfaceC19793112Pm.setId(String.valueOf(downloadInfoLIZJ.getId()));
                    interfaceC19793112Pm.setStatus(Integer.valueOf(downloadInfoLIZJ.getStatus()));
                    interfaceC19793112Pm.setCurrentBytes(Long.valueOf(downloadInfoLIZJ.getCurBytes()));
                    interfaceC19793112Pm.setTotalBytes(Long.valueOf(downloadInfoLIZJ.getTotalBytes()));
                    interfaceC19793112Pm.setProgress(Integer.valueOf(downloadInfoLIZJ.getDownloadProcess()));
                }
                interfaceC19793112Pm.setCode(1);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, interfaceC19793112Pm, null, 2, null);
            }
        };
    }
}
