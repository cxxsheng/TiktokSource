package com.bytedance.xbridge.cn.gen;

import X.AbstractC1831320xeB;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.List;
import kotlin.jvm.internal.ALambdaS509S0200000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class xbridge3_Creator_im_GetPetElfWidgetState {
    public static IDLXBridgeMethod create() {
        return new AbstractC1831320xeB() { // from class: X.0xeE
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                boolean zBooleanValue;
                InterfaceC1831330xeC params = (InterfaceC1831330xeC) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Boolean needConversationInfo = params.getNeedConversationInfo();
                if (needConversationInfo != null) {
                    zBooleanValue = needConversationInfo.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                InterfaceC1831310xeA interfaceC1831310xeA = (InterfaceC1831310xeA) XBridgeKTXKt.createXModel(InterfaceC1831310xeA.class);
                interfaceC1831310xeA.setWidgetInstalled(Boolean.valueOf(C1748690vUu.LIZIZ(C552550Lf0.LIZ())));
                if (zBooleanValue) {
                    List<String> listLIZ = C552550Lf0.LIZ();
                    C0FF8 c0ff8 = new C0FF8();
                    c0ff8.LIZ.LJ = "GroupCreateFragment-handleInjectUser";
                    c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
                    UserRequestParam userRequestParam = c0ff8.LIZ;
                    userRequestParam.LIZLLL = listLIZ;
                    IMUserRepository.LJIILLIIL(userRequestParam, new ALambdaS509S0200000_36(interfaceC1831310xeA, (InterfaceC1831310xeA) callback, (CompletionBlock<InterfaceC1831310xeA>) 81));
                    return;
                }
                IMModuleTag iMModuleTag = IMModuleTag.IM_WIDGET;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("im.GetPetElfWidgetState installed:");
                sb.append(interfaceC1831310xeA.isWidgetInstalled());
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, interfaceC1831310xeA, null, 2, null);
            }
        };
    }
}
