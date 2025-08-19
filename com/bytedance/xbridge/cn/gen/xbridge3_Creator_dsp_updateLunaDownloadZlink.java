package com.bytedance.xbridge.cn.gen;

import X.AbstractC20035013Kn;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeResultModelArguments;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.download.LunaDownloadUtils;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class xbridge3_Creator_dsp_updateLunaDownloadZlink {
    public static IDLXBridgeMethod create() {
        return new AbstractC20035013Kn() { // from class: X.13Kq
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                final InterfaceC20035113Ko params = (InterfaceC20035113Ko) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                LunaDownloadUtils lunaDownloadUtils = LunaDownloadUtils.LIZ;
                LunaDownloadUtils.LJIIZILJ(new C12PS() { // from class: X.13Kp
                    @Override // X.C12PS
                    public final void LIZ() {
                        JSONObject jSONObject;
                        InterfaceC20034713Kk installEvent = params.getInstallEvent();
                        if (installEvent != null) {
                            String eventName = installEvent.getEventName();
                            Map<String, Object> params2 = installEvent.getParams();
                            if (params2 != null) {
                                jSONObject = FormatExtensionKtKt.toJSONObject(params2);
                            } else {
                                jSONObject = null;
                            }
                            TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, jSONObject, "com.ss.android.ugc.aweme.dsp.bridge.download.DspUpdateLunaDownloadZlinkMethod", "com.ss.android.ugc.aweme.dsp.bridge.download.DspUpdateLunaDownloadZlinkMethod$handle$1", "onInstall", "()V", "0");
                        }
                        GuideUseLunaUtils.LJIIJJI(params.getZlinkUrl(), params.getZlinkExtra());
                    }
                });
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC20034813Kl.class), null, 2, null);
            }
        };
    }
}
