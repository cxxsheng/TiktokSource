package com.bytedance.xbridge.cn.gen;

import X.AbstractC1018200cUh;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.setting.ThirdWebUrlAuthConfig;
import com.ss.android.ugc.aweme.setting.ThirdWebUrlAuthModel;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public class xbridge3_Creator_ad_showAutofillPopup {
    public static IDLXBridgeMethod create() {
        return new AbstractC1018200cUh() { // from class: X.0cUf
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, CompletionBlock callback) {
                String string;
                String strLIZLLL;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                ThirdWebUrlAuthModel thirdWebUrlAuthConfig = ThirdWebUrlAuthConfig.getThirdWebUrlAuthConfig();
                if (thirdWebUrlAuthConfig != null) {
                    string = thirdWebUrlAuthConfig.getPopupLink();
                } else {
                    string = null;
                }
                if (StringExtKt.isNotNullOrEmpty(string)) {
                    BaseBridgeCall<?> bridgeCall = bridgeContext.getBridgeCall();
                    if (bridgeCall != null) {
                        strLIZLLL = bridgeCall.LIZLLL();
                    } else {
                        strLIZLLL = null;
                    }
                    if (string != null && string.length() != 0 && strLIZLLL != null && strLIZLLL.length() != 0) {
                        try {
                            Uri.Builder builderBuildUpon = Uri.parse(string).buildUpon();
                            builderBuildUpon.appendQueryParameter("third_web_ad_report_url", strLIZLLL);
                            string = builderBuildUpon.build().toString();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.br.com2.ads18", "apsch7p", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                    SmartRouter.buildRoute(AppMonitor.INSTANCE.getCurrentActivity(), string).open();
                }
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1018190cUg.class), null, 2, null);
            }
        };
    }
}
