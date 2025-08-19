package com.bytedance.xbridge.cn.gen;

import X.AbstractC1122150fCM;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import com.ss.android.ugc.aweme.playlet.videodetail.PlayletVideoPlayActivity;
import java.util.HashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes19.dex */
public class xbridge3_Creator_openSeriesPocketDialog {
    public static IDLXBridgeMethod create() {
        return new AbstractC1122150fCM() { // from class: X.0fCQ
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                FragmentActivity fragmentActivity;
                InterfaceC1122160fCN params = (InterfaceC1122160fCN) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                boolean z = ownerActivity instanceof PlayletVideoPlayActivity;
                if (!z) {
                    InterfaceC1122180fCP interfaceC1122180fCP = (InterfaceC1122180fCP) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1122180fCP.class));
                    interfaceC1122180fCP.setCode(1);
                    interfaceC1122180fCP.setMsg("当前不在短剧内流页面");
                    callback.onFailure(1, "当前不在短剧内流页面", interfaceC1122180fCP);
                }
                HashMap<String, String> mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_source", params.getEnterSource()));
                if (z && (fragmentActivity = (FragmentActivity) ownerActivity) != null) {
                    PlayletServiceProvider.INSTANCE.getPlayletHelper().LJIILJJIL(fragmentActivity, mapHashMapOf);
                    InterfaceC1122180fCP interfaceC1122180fCP2 = (InterfaceC1122180fCP) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1122180fCP.class));
                    interfaceC1122180fCP2.setCode(0);
                    interfaceC1122180fCP2.setMsg("");
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, interfaceC1122180fCP2, null, 2, null);
                    return;
                }
                InterfaceC1122180fCP interfaceC1122180fCP3 = (InterfaceC1122180fCP) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1122180fCP.class));
                interfaceC1122180fCP3.setCode(1);
                interfaceC1122180fCP3.setMsg("params error");
                callback.onFailure(1, "params error", interfaceC1122180fCP3);
            }
        };
    }
}
