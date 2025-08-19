package com.bytedance.xbridge.cn.gen;

import X.AbstractC875050YEi;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes15.dex */
public class xbridge2_Creator_openSearchLiveCard {
    public static IDLXBridgeMethod create() {
        return new AbstractC875050YEi() { // from class: X.0YEh
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC875060YEj params = (InterfaceC875060YEj) xBaseParamModel;
                String str = "";
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                try {
                    String aweme_id = params.getAweme_id();
                    if (aweme_id == null) {
                        aweme_id = "";
                    }
                    String type2 = params.getType();
                    if (type2 == null) {
                        type2 = "";
                    }
                    Map<String, Object> pageParams = params.getPageParams();
                    if (pageParams == null) {
                        pageParams = new LinkedHashMap<>();
                    }
                    Map<String, Object> log = params.getLog();
                    if (log == null) {
                        log = new LinkedHashMap<>();
                    }
                    EventBusWrapper.post(new C0Y8A(aweme_id, type2, C600602Ft.LIZIZ(pageParams), C600602Ft.LIZIZ(log)));
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC875070YEk.class)), null, 2, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.xb.id.xop2", "h", "java/lang/Exception", ProfileManager.VERSION);
                    C1166420gLl.LIZ(e, "OpenSearchLiveCardMethod");
                    String message = e.getMessage();
                    if (message != null) {
                        str = message;
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, str, null, 4, null);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        };
    }
}
