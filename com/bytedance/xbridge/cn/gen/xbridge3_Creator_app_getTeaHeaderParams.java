package com.bytedance.xbridge.cn.gen;

import X.AbstractC530201vF;
import android.os.Build;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeResultModelArguments;
import com.ss.android.common.applog.TeaAgent;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class xbridge3_Creator_app_getTeaHeaderParams {
    public static IDLXBridgeMethod create() {
        return new AbstractC530201vF() { // from class: X.02Y6
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, CompletionBlock callback) {
                Object obj;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                JSONObject deviceInfoJson = DeviceidManager.INSTANCE.getDeviceInfoJson();
                if (deviceInfoJson == null || (obj = deviceInfoJson.get("platform")) == null) {
                    obj = "";
                }
                AppContextManager appContextManager = AppContextManager.INSTANCE;
                Map<String, ? extends Object> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to(Constants.EXTRA_KEY_APP_VERSION, appContextManager.getBussinessVersionName()), TuplesKt.to("app_version_minor", String.valueOf(appContextManager.getBussinessVersionCode())), TuplesKt.to("os_name", "android"), TuplesKt.to("os_version", Build.VERSION.RELEASE), TuplesKt.to("app_channel", appContextManager.getChannel()), TuplesKt.to("platform", obj), TuplesKt.to("ab_version", TeaAgent.getAbSDKVersion()));
                XBaseModel xBaseModelCreateModel = XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC530101vE.class);
                ((InterfaceC530101vE) xBaseModelCreateModel).setParams(mapMapOf);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateModel, null, 2, null);
            }
        };
    }
}
