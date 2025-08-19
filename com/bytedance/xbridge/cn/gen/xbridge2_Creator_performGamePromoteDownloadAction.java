package com.bytedance.xbridge.cn.gen;

import X.AbstractC1192320h1X;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostGameCP;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes20.dex */
public class xbridge2_Creator_performGamePromoteDownloadAction {
    public static IDLXBridgeMethod create() {
        return new AbstractC1192320h1X() { // from class: X.0h1W
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC1192330h1Y params = (InterfaceC1192330h1Y) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                Map<String, Object> downloadInfo = params.getDownloadInfo();
                if (downloadInfo.isEmpty()) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, null, null, 6, null);
                    return;
                }
                try {
                    JsonObject asJsonObject = GsonProtectorUtils.parse(new JsonParser(), GsonProtectorUtils.toJson(GsonUtil.getGson(), downloadInfo)).getAsJsonObject();
                    Intrinsics.checkNotNullExpressionValue(asJsonObject, "getAsJsonObject(...)");
                    IHostGameCP iHostGameCP = (IHostGameCP) ServiceManager.getService(IHostGameCP.class);
                    if (iHostGameCP != null) {
                        iHostGameCP.l(C1185370gqK.LIZ(getContextProviderFactory()), asJsonObject);
                    }
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1192340h1Z.class)), null, 2, null);
                } catch (RuntimeException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.xb.id.xpe", "h", "java/lang/RuntimeException", ProfileManager.VERSION);
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, null, null, 6, null);
                }
            }
        };
    }
}
