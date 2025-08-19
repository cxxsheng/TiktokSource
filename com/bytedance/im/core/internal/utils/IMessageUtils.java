package com.bytedance.im.core.internal.utils;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ModifyMsgPropertyMsg;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.im.core.model.UserAction;
import com.bytedance.im.core.proto.ActionType;
import com.bytedance.im.core.proto.SendUserActionResponseBody;
import com.bytedance.im.core.proto.UserActionType;
import com.ss.android.ugc.aweme.im.utils.ClearMsgAction$run$1;
import java.util.List;
import java.util.Map;

/* loaded from: classes29.dex */
public interface IMessageUtils {

    /* renamed from: com.bytedance.im.core.internal.utils.IMessageUtils$-CC, reason: invalid class name */
    /* loaded from: classes54.dex */
    public final /* synthetic */ class CC {
        public static void $default$updateLocalExt(IMessageUtils iMessageUtils, Message message, boolean z, boolean z2, IRequestListener iRequestListener) {
        }

        public static void $default$updateMessage(IMessageUtils iMessageUtils, Message message, boolean z, IRequestListener iRequestListener) {
        }
    }

    Message A(String str);

    void A1(Message message, IRequestListener iRequestListener);

    void I2(IRequestListener iRequestListener, Message message, Runnable runnable);

    void K1(List<Long> list, String str, IRequestListener<List<Message>> iRequestListener);

    void LJJLIIIJJIZ(String str, ClearMsgAction$run$1 clearMsgAction$run$1);

    Message LLIILZL(String str, String str2);

    void LLIL(Message message);

    void LLJJIII(Message message, IRequestListener<Message> iRequestListener);

    void LLLIILIL(Message message, boolean z, boolean z2);

    void LLLLII(Message message, IRequestListener<Message> iRequestListener, UpdateMessageParam updateMessageParam);

    boolean LLLLLLZ(Message message);

    boolean LLLLZI(Message message);

    void LLLLZLLLI(Message message, boolean z, ActionType actionType, IRequestListener<Long> iRequestListener);

    void N1(Message message, IRequestListener<Message> iRequestListener, UpdateMessageParam updateMessageParam);

    void X(String str, List<Long> list, IRequestListener<List<Message>> iRequestListener);

    void Y2(String str, String str2, IRequestListener<Message> iRequestListener);

    void addMessage(Message message, IRequestListener<Message> iRequestListener);

    void d1(Message message, Runnable runnable, IRequestListener<Message> iRequestListener, UpdateMessageParam updateMessageParam);

    void getMsgByServerId(long j, Conversation conversation, IRequestListener<Message> iRequestListener);

    void modifyMsgProperty(ModifyMsgPropertyMsg modifyMsgPropertyMsg, IRequestListener<ModifyMsgPropertyMsg> iRequestListener);

    void modifyMsgProperty(ModifyMsgPropertyMsg modifyMsgPropertyMsg, boolean z, IRequestListener<ModifyMsgPropertyMsg> iRequestListener);

    void p2(Message message, boolean z, IRequestListener<Message> iRequestListener, UpdateMessageParam updateMessageParam);

    void pullMsgByServerId(long j, Conversation conversation, IRequestListener<Message> iRequestListener);

    void queryMessage(String str, String str2, IRequestListener<Message> iRequestListener);

    void queryMessageByIndex(String str, Long l, IRequestListener<Message> iRequestListener);

    void r2(IRequestListener iRequestListener, List list, boolean z);

    void sendCommonUserAction(UserActionType userActionType, String str, Map<String, String> map, IRequestListener<SendUserActionResponseBody> iRequestListener);

    void sendMessage(Message message, Map<String, String> map, IRequestListener<Message> iRequestListener);

    void sendP2PMessage(Message message, long j);

    void sendUserAction(UserAction userAction, IRequestListener<Boolean> iRequestListener);

    void updateLocalExt(Message message, boolean z, IRequestListener<Message> iRequestListener);

    void updateMessage(Message message, IRequestListener<Message> iRequestListener);

    void updateMessageLocalExtOnly(String str, Map<String, String> map, IRequestListener<Message> iRequestListener);

    void v2(Message message, boolean z, IRequestListener<Message> iRequestListener);
}
