package com.bytedance.xbridge.cn.gen;

import X.AbstractC1125440fHf;
import android.net.Uri;
import com.bytedance.ies.bullet.prefetchv2.PrefetchV2;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes19.dex */
public class xbridge3_Creator_bullet_prefetchV2 {
    public static IDLXBridgeMethod create() {
        return new AbstractC1125440fHf() { // from class: X.0fHj
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                final InterfaceC1125470fHi params = (InterfaceC1125470fHi) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                PrefetchV2.INSTANCE.executeInWorker$anniex_release(new Runnable() { // from class: X.0fHk
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String schema = params.getSchema();
                        String bid = params.getBid();
                        Uri uri = Uri.parse(schema);
                        if (bid != null) {
                            PrefetchV2 prefetchV2 = PrefetchV2.INSTANCE;
                            Intrinsics.checkNotNullExpressionValue(uri, "uri");
                            prefetchV2.prefetchBySchemaUri(uri, null, bid);
                            if (Unit.INSTANCE != null) {
                                return;
                            }
                        }
                        PrefetchV2 prefetchV22 = PrefetchV2.INSTANCE;
                        Intrinsics.checkNotNullExpressionValue(uri, "uri");
                        prefetchV22.prefetchBySchemaUri(uri, null, "default_bid");
                    }
                });
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1125450fHg.class)), null, 2, null);
            }
        };
    }
}
