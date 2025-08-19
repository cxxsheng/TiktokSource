package com.bytedance.xbridge.cn.gen;

import X.AbstractC516160K5z;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class xbridge3_Creator_im_Go2TargetEmojiPanel {
    public static final xbridge3_Creator_im_Go2TargetEmojiPanel INSTANCE = new xbridge3_Creator_im_Go2TargetEmojiPanel();

    @JvmStatic
    public static final IDLXBridgeMethod create() {
        return new AbstractC516160K5z() { // from class: X.0K62
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                C0K60 params = (C0K60) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                String conversationShortId = params.getConversationShortId();
                String resourceId = params.getResourceId();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("jump2targetPanel, cid = ");
                sb.append(conversationShortId);
                IMLog.LIZIZ("Jump2TargetEmojiPanel", StringBuilderCache.release(sb));
                EventBusWrapper.post(new C535780Kt3(0, null, false, C0K63.LIZ(10, Long.valueOf(Long.parseLong(resourceId))), Long.valueOf(Long.parseLong(conversationShortId)), new ALambdaS896S0100000_12(callback, (CompletionBlock<Object>) 413), 7));
            }
        };
    }
}
