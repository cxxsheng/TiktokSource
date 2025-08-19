package com.bytedance.xbridge.cn.gen;

import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.im.streak.StreakDataFinder;
import defpackage.s0;
import kotlin.jvm.internal.ALambdaS109S0400000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge2_Creator_openIMAchievePage {
    public static IDLXBridgeMethod create() {
        return new s0() { // from class: X.0ovC
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC1495900ovB params = (InterfaceC1495900ovB) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                StreakDataFinder streakDataFinder = StreakDataFinder.LIZ;
                String conversationID = params.getConversationID();
                ALambdaS109S0400000_31 aLambdaS109S0400000_31 = new ALambdaS109S0400000_31(this, (C1495910ovC) params, (InterfaceC1495900ovB) callback, (CompletionBlock<InterfaceC1495880ov9>) type, (XBridgePlatformType) 15);
                streakDataFinder.getClass();
                StreakDataFinder.LIZJ(conversationID, aLambdaS109S0400000_31, false);
            }
        };
    }
}
