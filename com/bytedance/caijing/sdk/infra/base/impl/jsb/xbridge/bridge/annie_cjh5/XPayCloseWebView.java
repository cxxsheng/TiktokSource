package com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.annie_cjh5;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.caijing.sdk.infra.base.api.plugin.container.IPluginH5StackHelper;
import com.bytedance.caijing.sdk.infra.base.api.plugin.container.PlugInContainerService;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.base.IXPayBaseMethod;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class XPayCloseWebView extends IXPayBaseMethod {
    public final String h = "ttcjpay.closeWebview";

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return this.h;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.base.IXPayBaseMethod
    public final void LIZ(Context context, JSONObject params, IXPayBaseMethod.AnonymousClass2 callback) {
        IPluginH5StackHelper h5ActivityStackHelper;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArray = new JSONArray(params.get("id").toString());
            try {
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    arrayList.add(jSONArray.optString(i));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.xb.br.ann16.xpa4", "tstrli", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                PlugInContainerService plugInContainerService = (PlugInContainerService) CJServiceManager.INSTANCE.getService(PlugInContainerService.class);
                if (plugInContainerService != null && (h5ActivityStackHelper = plugInContainerService.getH5ActivityStackHelper()) != null) {
                    h5ActivityStackHelper.removeActivity(str);
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cai.sd.inf1.ba.im.js.xb.br.ann16.xpa4", "calnat", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
