package com.bytedance.xbridge.cn.gen;

import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.payment.popup.PopupInfoManager;
import com.ss.android.ugc.aweme.payment.popup.model.ThemeConfigResponse;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import defpackage.r;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class xbridge3_Creator_getThemeConfigStore {
    public static IDLXBridgeMethod create() {
        return new r() { // from class: X.01ul
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, CompletionBlock callback) {
                Map<String, ? extends Object> mapEmptyMap;
                JSONObject jSONObject;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                ThemeConfigResponse themeConfigResponse = PopupInfoManager.LIZJ;
                if (themeConfigResponse == null) {
                    ALog.i(PopupInfoManager.LIZLLL, "mThemeConfigResponse is null");
                    themeConfigResponse = null;
                }
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC526901ui.class);
                InterfaceC526901ui interfaceC526901ui = (InterfaceC526901ui) xBaseModelCreateXModel;
                if (themeConfigResponse != null && (jSONObject = FormatExtensionKtKt.toJSONObject(themeConfigResponse)) != null) {
                    mapEmptyMap = C01ZO.LIZIZ(jSONObject);
                } else {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                interfaceC526901ui.setResult(mapEmptyMap);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            }
        };
    }
}
