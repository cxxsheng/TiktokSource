package com.ss.android.ugc.aweme.discover.ui.search.jsbridge.xbridge.idl_bridges;

import X.AbstractC893750Yv4;
import X.C1166420gLl;
import X.InterfaceC893040Ytv;
import X.InterfaceC893760Yv5;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class XGetCardLocationMethod extends AbstractC893750Yv4 implements StatefulMethod {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 746));

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel params, CompletionBlock callback, XBridgePlatformType type) {
        JSONObject jSONObjectLJJII;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        try {
            InterfaceC893040Ytv interfaceC893040Ytv = (InterfaceC893040Ytv) this.d.getValue();
            if (interfaceC893040Ytv != null && (jSONObjectLJJII = interfaceC893040Ytv.LJJII(XGetCardLocationMethod.class, new JSONObject())) != null) {
                int i = JSONObjectProtectorUtils.getInt(jSONObjectLJJII, "card_top_offset");
                int i2 = JSONObjectProtectorUtils.getInt(jSONObjectLJJII, "card_bottom_offset");
                int i3 = JSONObjectProtectorUtils.getInt(jSONObjectLJJII, "container_height");
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC893760Yv5.class);
                InterfaceC893760Yv5 interfaceC893760Yv5 = (InterfaceC893760Yv5) xBaseModelCreateXModel;
                interfaceC893760Yv5.setCardTopOffset(Integer.valueOf(i));
                interfaceC893760Yv5.setCardBottomOffset(Integer.valueOf(i2));
                interfaceC893760Yv5.setContainerHeight(Integer.valueOf(i3));
                callback.onSuccess((XBaseResultModel) xBaseModelCreateXModel, "success");
                return;
            }
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "result is null", null, 4, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.xb.id.xge10", "h", "java/lang/Exception", ProfileManager.VERSION);
            C1166420gLl.LIZ(e, "XGetCardLocationMethod");
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, message, null, 4, null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
