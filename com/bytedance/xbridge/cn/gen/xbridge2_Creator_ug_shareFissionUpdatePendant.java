package com.bytedance.xbridge.cn.gen;

import X.AbstractC1504390p8s;
import android.app.Activity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.share_fission.view_model.ShareFissionFeedVM;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge2_Creator_ug_shareFissionUpdatePendant {
    public static IDLXBridgeMethod create() {
        return new AbstractC1504390p8s() { // from class: X.0p8q
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel params, CompletionBlock callback, XBridgePlatformType type) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                ALog.i("ug.shareFissionUpdatePendant", "handle");
                C537801wT.LIZIZ(new Runnable() { // from class: X.03nr
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                        if (currentActivity == null) {
                            currentActivity = ActivityStack.getTopActivity();
                        }
                        C992703ne c992703ne = ShareFissionFeedVM.s;
                        ShareFissionFeedVM shareFissionFeedVMLIZ = C992203nZ.LIZ(currentActivity);
                        if (shareFissionFeedVMLIZ != null) {
                            shareFissionFeedVMLIZ.al1(null);
                        }
                    }
                });
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1504380p8r.class), null, 2, null);
            }
        };
    }
}
