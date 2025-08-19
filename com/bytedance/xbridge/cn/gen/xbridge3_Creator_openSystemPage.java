package com.bytedance.xbridge.cn.gen;

import X.AbstractC1499690p1I;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge3_Creator_openSystemPage {
    public static IDLXBridgeMethod create() {
        return new AbstractC1499690p1I() { // from class: X.0p1M
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                InterfaceC1499720p1L params = (InterfaceC1499720p1L) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                if (ownerActivity == null) {
                    callback.onFailure(0, "context not provided in host", (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1499700p1J.class));
                    return;
                }
                Intent intent = new Intent();
                intent.addFlags(268435456);
                if (!TextUtils.isEmpty(params.getAction())) {
                    intent.setAction(params.getAction());
                }
                if (!TextUtils.isEmpty(params.getSchema())) {
                    intent.setData(Uri.parse(params.getSchema()));
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("package:");
                    sb.append(ownerActivity.getPackageName());
                    intent.setData(Uri.parse(StringBuilderCache.release(sb)));
                }
                if (intent.resolveActivity(ownerActivity.getPackageManager()) == null) {
                    callback.onFailure(0, "target intent not exit", (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1499700p1J.class));
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(ownerActivity, intent);
                    callback.onSuccess((XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1499700p1J.class), "success");
                }
            }
        };
    }
}
