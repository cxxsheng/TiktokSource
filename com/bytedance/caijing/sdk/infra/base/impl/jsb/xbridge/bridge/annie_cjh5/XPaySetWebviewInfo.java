package com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.annie_cjh5;

import android.content.Context;
import com.bytedance.caijing.sdk.infra.base.api.container.IBulletHelper;
import com.bytedance.caijing.sdk.infra.base.api.container.annie.IBulletView;
import com.bytedance.caijing.sdk.infra.base.api.plugin.container.IPluginH5StackHelper;
import com.bytedance.caijing.sdk.infra.base.api.plugin.container.PlugInContainerService;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.base.IXPayBaseMethod;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class XPaySetWebviewInfo extends IXPayBaseMethod {
    public final String h = "ttcjpay.setWebviewInfo";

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
            String strOptString = params.optString("id");
            if (strOptString == null) {
                strOptString = "";
            }
            if (StringsKt__StringsKt.isBlank(strOptString)) {
                callback.fail(new HashMap());
            } else {
                PlugInContainerService plugInContainerService = (PlugInContainerService) CJServiceManager.INSTANCE.getService(PlugInContainerService.class);
                if (plugInContainerService != null && (h5ActivityStackHelper = plugInContainerService.getH5ActivityStackHelper()) != null) {
                    h5ActivityStackHelper.addBulletActivity(strOptString, new IBulletView() { // from class: com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.annie_cjh5.XPaySetWebviewInfo$callNative$1$2
                        @Override // com.bytedance.caijing.sdk.infra.base.api.container.annie.IBulletView
                        public final void close() {
                            IBulletHelper iBulletHelperLIZIZ = this.LIZ.LIZIZ();
                            if (iBulletHelperLIZIZ != null) {
                                iBulletHelperLIZIZ.finishActivity(false);
                            }
                        }
                    });
                }
                callback.success(new HashMap());
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cai.sd.inf1.ba.im.js.xb.br.ann16.xpa5", "calnat", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
