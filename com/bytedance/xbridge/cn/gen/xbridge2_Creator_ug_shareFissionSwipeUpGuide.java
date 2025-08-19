package com.bytedance.xbridge.cn.gen;

import X.AbstractC521350KPy;
import android.app.Activity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.share_fission.view_model.ShareFissionFeedVM;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class xbridge2_Creator_ug_shareFissionSwipeUpGuide {
    public static IDLXBridgeMethod create() {
        return new AbstractC521350KPy() { // from class: X.0KQ1
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel params, CompletionBlock callback, XBridgePlatformType type) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                ALog.i("ug.shareFissionSwipeUpGuide", "handle");
                C537801wT.LIZIZ(new Runnable() { // from class: X.03nk
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        QLiveData<Boolean> qLiveData;
                        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                        if (currentActivity == null) {
                            currentActivity = ActivityStack.getTopActivity();
                        }
                        C992703ne c992703ne = ShareFissionFeedVM.s;
                        ShareFissionFeedVM shareFissionFeedVMLIZ = C992203nZ.LIZ(currentActivity);
                        if (shareFissionFeedVMLIZ != null && (qLiveData = shareFissionFeedVMLIZ.b) != null) {
                            qLiveData.setValue(Boolean.TRUE);
                        }
                    }
                });
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC521340KPx.class), null, 2, null);
            }
        };
    }
}
