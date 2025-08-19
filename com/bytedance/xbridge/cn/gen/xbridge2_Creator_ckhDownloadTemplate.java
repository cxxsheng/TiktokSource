package com.bytedance.xbridge.cn.gen;

import X.AbstractC1389120m8x;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public class xbridge2_Creator_ckhDownloadTemplate {
    public static IDLXBridgeMethod create() {
        return new AbstractC1389120m8x() { // from class: X.0m8w
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                final InterfaceC1389140m8z params = (InterfaceC1389140m8z) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                ContextProviderFactory contextProviderFactory = (ContextProviderFactory) provideContext(ContextProviderFactory.class);
                if (contextProviderFactory == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "ContextProviderFactory not found", null, 4, null);
                    return;
                }
                Context context = (Context) contextProviderFactory.provideInstance(FragmentActivity.class);
                if (context == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "Activity not found", null, 4, null);
                    return;
                }
                final C706280RgN c706280RgN = (C706280RgN) contextProviderFactory.provideInstance(C706280RgN.class);
                if (c706280RgN == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "BulletViewProvider not found", null, 4, null);
                    return;
                }
                C1388880m8Z.LIZIZ(c706280RgN, params.getCallID(), 1, 0, "start", 0.0f);
                C1389820mA5.LIZ(params.getTemplateID(), true, context, new InterfaceC1389850mA8() { // from class: X.0m8y
                    @Override // X.InterfaceC1389850mA8
                    public final void onCancel() {
                        C1388880m8Z.LIZIZ(c706280RgN, params.getCallID(), 3, -2, "canceled", 0.0f);
                    }

                    @Override // X.InterfaceC1389850mA8
                    public final void onProgress(float f) {
                        C1388880m8Z.LIZIZ(c706280RgN, params.getCallID(), 2, 0, "onProgress", f);
                    }

                    @Override // X.InterfaceC1389850mA8
                    public final void onError(int i, String message) {
                        Intrinsics.checkNotNullParameter(message, "message");
                        C1388880m8Z.LIZIZ(c706280RgN, params.getCallID(), 3, -1, message, 0.0f);
                    }

                    @Override // X.InterfaceC1389850mA8
                    public final void LIZ(C1388330m7g model, boolean z) {
                        Intrinsics.checkNotNullParameter(model, "model");
                        C706280RgN c706280RgN2 = c706280RgN;
                        InterfaceC1389140m8z interfaceC1389140m8z = params;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("success, hitCache:");
                        sb.append(z);
                        C1388880m8Z.LIZIZ(c706280RgN2, interfaceC1389140m8z.getCallID(), 3, 0, StringBuilderCache.release(sb), 0.0f);
                    }
                });
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1389150m90.class), null, 2, null);
            }
        };
    }
}
