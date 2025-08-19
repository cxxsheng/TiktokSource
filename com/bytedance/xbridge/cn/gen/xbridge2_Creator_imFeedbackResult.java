package com.bytedance.xbridge.cn.gen;

import X.AbstractC533770Kpo;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class xbridge2_Creator_imFeedbackResult {
    public static final xbridge2_Creator_imFeedbackResult INSTANCE = new xbridge2_Creator_imFeedbackResult();

    @JvmStatic
    public static final IDLXBridgeMethod create() {
        return new AbstractC533770Kpo() { // from class: X.0Kpr
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) throws NumberFormatException {
                InterfaceC533790Kpq params = (InterfaceC533790Kpq) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                long j = Long.parseLong(params.getMessageId());
                params.getResult();
                C1745320vPT.LIZ().LJ(CollectionsKt__CollectionsJVMKt.listOf(Long.valueOf(j)), "ImFeedbackResultMethod", new IRequestListener<List<? extends Message>>() { // from class: X.0LrM
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(List<? extends Message> list) {
                        Message message;
                        List<? extends Message> list2 = list;
                        if (list2 != null && (message = (Message) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) != null) {
                            C1708980uSr.LJIJ(message, "2");
                            getClass();
                            C0FF8 c0ff8 = new C0FF8();
                            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
                            c0ff8.LIZ.LJ = "ImFeedbackResultMethod-mobClick";
                            c0ff8.LIZ.LIZ = String.valueOf(message.getSender());
                            String secSender = message.getSecSender();
                            UserRequestParam userRequestParam = c0ff8.LIZ;
                            userRequestParam.LIZIZ = secSender;
                            IMUser iMUserLJJ = IMUserRepository.LJJ(userRequestParam);
                            if (iMUserLJJ != null) {
                                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                                c1849320y7D.LJJIFFI("enter_from", "chat");
                                c1849320y7D.LJJIFFI("enter_method", "");
                                c1849320y7D.LJJIFFI("conversation_id", message.getConversationId());
                                c1849320y7D.LJJIFFI("ai_name", C1729700v0H.LJIIJ(message, iMUserLJJ, message.getConversationId()));
                                c1849320y7D.LJIJJLI(message.getSender(), "ai_user_id");
                                c1849320y7D.LJJIFFI("chat_type", "ai_role");
                                c1849320y7D.LJJIFFI(PushMessageHelper.MESSAGE_TYPE, "reply");
                                c1849320y7D.LJJIFFI("action_type", "dislike_reason");
                                C1866710yZG.LJFF("ai_send_message_judge", c1849320y7D.builder());
                            }
                        }
                    }
                });
            }
        };
    }
}
