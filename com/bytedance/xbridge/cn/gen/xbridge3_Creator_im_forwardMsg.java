package com.bytedance.xbridge.cn.gen;

import X.AbstractC528660KhZ;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.im.bridge.ImForwardMsgMethod$handle$1;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes5.dex */
public final class xbridge3_Creator_im_forwardMsg {
    public static final xbridge3_Creator_im_forwardMsg INSTANCE = new xbridge3_Creator_im_forwardMsg();

    @JvmStatic
    public static final IDLXBridgeMethod create() {
        return new AbstractC528660KhZ() { // from class: X.0Kha
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                InterfaceC528680Khb params = (InterfaceC528680Khb) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                String scene = params.getScene();
                IMModuleTag iMModuleTag = IMModuleTag.SHARE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("im.forwardMsg scene: ");
                sb.append(scene);
                sb.append(", msgId: ");
                sb.append(params.getMsgId());
                sb.append(",conversationId: ");
                sb.append(params.getConversationId());
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new ImForwardMsgMethod$handle$1(params, callback, this, scene, null), 2, null);
            }
        };
    }
}
