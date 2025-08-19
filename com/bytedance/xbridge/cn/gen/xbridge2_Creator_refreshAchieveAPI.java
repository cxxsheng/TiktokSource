package com.bytedance.xbridge.cn.gen;

import X.AbstractC1495920ovD;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.im.streak.StreakDataFinder;
import kotlin.jvm.internal.ALambdaS109S0400000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge2_Creator_refreshAchieveAPI {
    public static IDLXBridgeMethod create() {
        return new AbstractC1495920ovD() { // from class: X.0ovH
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC1495950ovG params = (InterfaceC1495950ovG) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                StreakDataFinder streakDataFinder = StreakDataFinder.LIZ;
                String conversationID = params.getConversationID();
                ALambdaS109S0400000_31 aLambdaS109S0400000_31 = new ALambdaS109S0400000_31(this, (C1495960ovH) params, (InterfaceC1495950ovG) callback, (CompletionBlock<InterfaceC1495930ovE>) type, (XBridgePlatformType) 16);
                streakDataFinder.getClass();
                StreakDataFinder.LIZJ(conversationID, aLambdaS109S0400000_31, false);
            }
        };
    }
}
