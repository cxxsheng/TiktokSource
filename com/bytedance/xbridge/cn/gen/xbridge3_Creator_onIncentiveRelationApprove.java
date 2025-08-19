package com.bytedance.xbridge.cn.gen;

import X.AbstractC517080K9n;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeResultModelArguments;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.ChatRelation;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class xbridge3_Creator_onIncentiveRelationApprove {
    public static final xbridge3_Creator_onIncentiveRelationApprove INSTANCE = new xbridge3_Creator_onIncentiveRelationApprove();

    @JvmStatic
    public static final IDLXBridgeMethod create() {
        return new AbstractC517080K9n() { // from class: X.0K9w
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                boolean z;
                ChatRelation chatRelationLIZ;
                C1855180yGf c1855180yGfLJ;
                C1855180yGf c1855180yGfLIZIZ;
                C1855750yHa c1855750yHaLIZJ;
                C1855750yHa c1855750yHaLIZLLL;
                InterfaceC517090K9o params = (InterfaceC517090K9o) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                C517200K9z c517200K9z = (C517200K9z) GsonUtil.LJII(C517200K9z.class, params.getResult());
                Conversation conversationLJI = C1723450uqC.LIZ().LJI(Long.valueOf(C522410KUa.LJ(params.getConvShortID())));
                IMModuleTag iMModuleTag = IMModuleTag.MANGO_INCENTIVE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("OnIncentiveRelationApprove handle, result: ");
                sb.append(params.getResult());
                sb.append(", conversation: ");
                sb.append(params.getConvShortID());
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                InterfaceC1743910vNC interfaceC1743910vNCLJIIIIZZ = C1855070yGU.LIZIZ.LJIIIIZZ();
                if (conversationLJI != null && conversationLJI.isGroupChat()) {
                    z = true;
                } else {
                    z = false;
                }
                if (c517200K9z != null) {
                    chatRelationLIZ = c517200K9z.LIZ();
                    c1855180yGfLJ = c517200K9z.LJ();
                    c1855180yGfLIZIZ = c517200K9z.LIZIZ();
                    c1855750yHaLIZJ = c517200K9z.LIZJ();
                    c1855750yHaLIZLLL = c517200K9z.LIZLLL();
                } else {
                    chatRelationLIZ = null;
                    c1855180yGfLJ = null;
                    c1855180yGfLIZIZ = null;
                    c1855750yHaLIZJ = null;
                    c1855750yHaLIZLLL = null;
                }
                interfaceC1743910vNCLJIIIIZZ.LJJIIZ(z, chatRelationLIZ, c1855180yGfLJ, c1855180yGfLIZIZ, c1855750yHaLIZJ, c1855750yHaLIZLLL);
                InterfaceC517070K9m interfaceC517070K9m = (InterfaceC517070K9m) XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC517070K9m.class);
                interfaceC517070K9m.setCode(1);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, interfaceC517070K9m, null, 2, null);
            }
        };
    }
}
