package com.bytedance.xbridge.cn.gen;

import X.AbstractC1119220f7d;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.task.core.api.ITask;
import com.ss.android.ugc.aweme.task.core.impl.TaskServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class xbridge3_Creator_getActivityWatchVideoTaskCountDownTime {
    public static IDLXBridgeMethod create() {
        return new AbstractC1119220f7d() { // from class: X.0f7b
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                InterfaceC1103810eim interfaceC1103810eim;
                InterfaceC1119210f7c params = (InterfaceC1119210f7c) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                String campaignTaskId = params.getCampaignTaskId();
                String activityID = params.getActivityID();
                ITask.LIZ.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(activityID);
                sb.append('_');
                sb.append(campaignTaskId);
                ITask iTaskLJIIZILJ = TaskServiceImpl.LJJII().LJIIZILJ(StringBuilderCache.release(sb));
                if (iTaskLJIIZILJ instanceof InterfaceC1102410egW) {
                    interfaceC1103810eim = (InterfaceC1103810eim) iTaskLJIIZILJ;
                } else {
                    interfaceC1103810eim = null;
                }
                if (interfaceC1103810eim != null) {
                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1119230f7e.class);
                    ((InterfaceC1119230f7e) xBaseModelCreateXModel).setCountDownTime(Long.valueOf(interfaceC1103810eim.LJIIIIZZ() / 1000));
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                } else {
                    XBaseModel xBaseModelCreateXModel2 = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1119230f7e.class);
                    ((InterfaceC1119230f7e) xBaseModelCreateXModel2).setCountDownTime(-1);
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel2, null, 2, null);
                }
            }
        };
    }
}
