package com.bytedance.xbridge.cn.gen;

import X.C0L2E;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeResultModelArguments;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class xbridge2_Creator_cancelInvitePetElf {
    public static IDLXBridgeMethod create() {
        return new C0L2E() { // from class: X.0L2F
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, final CompletionBlock callback, XBridgePlatformType type) {
                C0L2G params = (C0L2G) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("zyh ttt ImCancelInvitePetElfMethod ");
                sb.append(params.getMsgId());
                sb.append(' ');
                sb.append(params.getConversationShortId());
                IMLog.i(StringBuilderCache.release(sb));
                C1745320vPT.LIZ().LJFF(C522410KUa.LJ(params.getMsgId()), C1723450uqC.LIZ().LJI(Long.valueOf(C522410KUa.LJ(params.getConversationShortId()))), new IRequestListener<Message>() { // from class: X.0L2C
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("zyh ttt ImCancelInvitePetElfMethod getMessage fail ");
                        sb2.append(iMError);
                        IMLog.i(StringBuilderCache.release(sb2));
                        C0L2D c0l2d = (C0L2D) XBridgeResultModelArguments.INSTANCE.createModel(C0L2D.class);
                        c0l2d.setSuccess(0);
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, c0l2d, null, 2, null);
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(Message message) {
                        Map<String, String> map;
                        Message message2 = message;
                        if (message2 == null || (map = message2.getExt()) == null) {
                            map = new HashMap<>();
                        }
                        map.put("a:pet_elf_invite_accept", "2");
                        if (message2 != null) {
                            message2.setExt(map);
                        }
                        IMLog.i("zyh ttt ImCancelInvitePetElfMethod getMessage success");
                        CompletionBlock<C0L2D> completionBlock = callback;
                        XBaseModel xBaseModelCreateModel = XBridgeResultModelArguments.INSTANCE.createModel(C0L2D.class);
                        ((C0L2D) xBaseModelCreateModel).setSuccess(1);
                        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateModel, null, 2, null);
                    }
                });
            }
        };
    }
}
