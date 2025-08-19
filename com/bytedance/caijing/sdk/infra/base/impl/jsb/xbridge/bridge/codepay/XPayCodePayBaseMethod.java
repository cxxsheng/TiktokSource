package com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.codepay;

import android.content.Context;
import com.bytedance.caijing.sdk.infra.base.api.container.IJSBMethod;
import com.bytedance.caijing.sdk.infra.base.api.plugin.container.IPluginJSBHelper;
import com.bytedance.caijing.sdk.infra.base.api.plugin.container.PlugInContainerService;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.base.IXPayBaseMethod;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.base.IXPayBaseMethod$getIJSBCallback$1;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.codepay.skm.XPaySkmGetPayeeCodeInfoMethod;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public abstract class XPayCodePayBaseMethod extends IXPayBaseMethod {
    public boolean LIZLLL() {
        return this instanceof XPaySkmGetPayeeCodeInfoMethod;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.base.IXPayBaseMethod
    public final void LIZ(Context context, JSONObject params, IXPayBaseMethod.AnonymousClass2 callback) {
        IPluginJSBHelper jSBHelper;
        IJSBMethod xjsb;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IXPayBaseMethod$getIJSBCallback$1 iXPayBaseMethod$getIJSBCallback$1LIZJ = LIZJ(callback, LIZLLL());
        PlugInContainerService plugInContainerService = (PlugInContainerService) CJServiceManager.INSTANCE.getService(PlugInContainerService.class);
        if (plugInContainerService != null && (jSBHelper = plugInContainerService.getJSBHelper()) != null && (xjsb = jSBHelper.getXJSB(getName())) != null) {
            xjsb.handle(context, params, iXPayBaseMethod$getIJSBCallback$1LIZJ);
        } else {
            iXPayBaseMethod$getIJSBCallback$1LIZJ.onFailed("jsb not found", new JSONObject());
        }
    }
}
