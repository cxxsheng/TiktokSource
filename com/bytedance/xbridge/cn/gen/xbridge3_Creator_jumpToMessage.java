package com.bytedance.xbridge.cn.gen;

import X.AbstractC517010K9g;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.im.business.chat.platform.bullet.xbridge.idlbridges.JumpToMessageMethod$handle$1;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes5.dex */
public final class xbridge3_Creator_jumpToMessage {
    public static final xbridge3_Creator_jumpToMessage INSTANCE = new xbridge3_Creator_jumpToMessage();

    @JvmStatic
    public static final IDLXBridgeMethod create() {
        return new AbstractC517010K9g() { // from class: X.0K9i
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                boolean z;
                InterfaceC517020K9h params = (InterfaceC517020K9h) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                IMLog.i("start");
                String messageClientId = params.getMessageClientId();
                if (messageClientId.length() == 0) {
                    IMLog.LIZJ("empty messageClientId");
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "empty messageClientId", null, 4, null);
                    return;
                }
                String targetUserId = params.getTargetUserId();
                String conversationShortId = params.getConversationShortId();
                if (targetUserId.length() > 0 && !Intrinsics.areEqual(targetUserId, "0")) {
                    z = true;
                } else {
                    z = false;
                }
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new JumpToMessageMethod$handle$1(callback, this, bridgeContext, z, targetUserId, conversationShortId, messageClientId, null), 3, null);
            }
        };
    }
}
