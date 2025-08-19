package com.bytedance.xbridge.cn.gen;

import X.AbstractC1388910m8c;
import android.os.CancellationSignal;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.ss.android.ugc.dynamic.cklynx.nle.TemplateVideoSynthesizer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public class xbridge2_Creator_cancelSynthesizeTemplateVideo {
    public static IDLXBridgeMethod create() {
        return new AbstractC1388910m8c() { // from class: X.0m8b
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC1388920m8d params = (InterfaceC1388920m8d) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                TemplateVideoSynthesizer templateVideoSynthesizer = TemplateVideoSynthesizer.LIZ;
                String taskId = params.getTaskID();
                templateVideoSynthesizer.getClass();
                Intrinsics.checkNotNullParameter(taskId, "taskId");
                CancellationSignal cancellationSignalRemove = TemplateVideoSynthesizer.LIZIZ.remove(taskId);
                if (cancellationSignalRemove != null) {
                    cancellationSignalRemove.cancel();
                }
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1388930m8e.class), null, 2, null);
            }
        };
    }
}
