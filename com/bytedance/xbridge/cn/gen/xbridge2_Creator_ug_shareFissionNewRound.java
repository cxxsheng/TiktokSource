package com.bytedance.xbridge.cn.gen;

import X.AbstractC1141480fhX;
import X.C992203nZ;
import X.C992703ne;
import X.InterfaceC1142120fiZ;
import android.app.Activity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.share_fission.view_model.ShareFissionFeedVM;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS498S0200000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class xbridge2_Creator_ug_shareFissionNewRound {
    public static IDLXBridgeMethod create() {
        return new AbstractC1141480fhX() { // from class: X.0fhY
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel params, final CompletionBlock callback, XBridgePlatformType type) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                ALog.i("ug.shareFissionNewRound", "handle");
                C537801wT.LIZIZ(new Runnable() { // from class: com.ss.android.ugc.aweme.share_fission.jsb.new_round.UgShareFissionNewRoundMethod$handle$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                        if (currentActivity == null) {
                            currentActivity = ActivityStack.getTopActivity();
                        }
                        C992703ne c992703ne = ShareFissionFeedVM.s;
                        ShareFissionFeedVM shareFissionFeedVMLIZ = C992203nZ.LIZ(currentActivity);
                        ALambdaS856S0100000_25 aLambdaS856S0100000_25 = new ALambdaS856S0100000_25(callback, (CompletionBlock<InterfaceC1142120fiZ>) 316);
                        ALambdaS856S0100000_25 aLambdaS856S0100000_252 = new ALambdaS856S0100000_25(callback, (CompletionBlock<InterfaceC1142120fiZ>) 315);
                        if (shareFissionFeedVMLIZ == null) {
                            ALog.i("ug.shareFissionNewRound", "vm=null");
                            aLambdaS856S0100000_252.invoke();
                        } else {
                            shareFissionFeedVMLIZ.al1(new ALambdaS498S0200000_25(aLambdaS856S0100000_25, (Function0<Unit>) aLambdaS856S0100000_252, (Function0<Unit>) 48));
                        }
                    }
                });
            }
        };
    }
}
