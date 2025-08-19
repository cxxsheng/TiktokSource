package com.bytedance.xbridge.cn.gen;

import X.AbstractC1491800ooZ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.performance.idle.SearchIdleTaskManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge2_Creator_removeSearchIdleTask {
    public static IDLXBridgeMethod create() {
        return new AbstractC1491800ooZ() { // from class: X.0ood
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                Integer numValueOf;
                InterfaceC1491810ooa params = (InterfaceC1491810ooa) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                try {
                    C892520Yt5 c892520Yt5 = (C892520Yt5) C524630Kb4.LIZ(getContextProviderFactory(), C892520Yt5.class);
                    if (c892520Yt5 != null) {
                        numValueOf = Integer.valueOf(c892520Yt5.LIZIZ);
                    } else {
                        numValueOf = null;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(numValueOf);
                    sb.append('_');
                    sb.append(params.getUniqueKey());
                    SearchIdleTaskManager.LIZ(StringBuilderCache.release(sb));
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1491820oob.class), null, 2, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.xb.id.xre12", "h", "java/lang/Exception", ProfileManager.VERSION);
                    C1166420gLl.LIZ(e, "XRemoveSearchIdleTaskMethod");
                    String message = e.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, message, null, 4, null);
                    e.getMessage();
                }
            }
        };
    }
}
