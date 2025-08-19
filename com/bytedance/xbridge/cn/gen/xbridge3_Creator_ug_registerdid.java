package com.bytedance.xbridge.cn.gen;

import X.AbstractC519350KIg;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.common.applog.AppLog;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class xbridge3_Creator_ug_registerdid {
    public static IDLXBridgeMethod create() {
        return new AbstractC519350KIg() { // from class: X.0KIk
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, CompletionBlock callback) {
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                try {
                    CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                    campaignLogger.d("ug.registerdid", "UgRegisterdidMethodIDL#handle start");
                    if (AppLog.getSwitchToBdtracker()) {
                        com.bytedance.applog.AppLog.resetAndReInstall(30000L, null);
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC519370KIi.class), null, 2, null);
                        campaignLogger.d("ug.registerdid", "UgRegisterdidMethodIDL#handle succeed by new applog version");
                    } else {
                        DeviceRegisterManager.updateDidAndIid();
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC519370KIi.class), null, 2, null);
                        campaignLogger.d("ug.registerdid", "UgRegisterdidMethodIDL#handle succeed by old applog version");
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cam2.bri.ugr", "h", "java/lang/Throwable", ProfileManager.VERSION);
                    String message = th.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, message, null, 4, null);
                    CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("UgRegisterdidMethodIDL#handle failed by exception, msg: ");
                    sb.append(th.getMessage());
                    campaignLogger2.w("ug.registerdid", StringBuilderCache.release(sb));
                }
            }
        };
    }
}
