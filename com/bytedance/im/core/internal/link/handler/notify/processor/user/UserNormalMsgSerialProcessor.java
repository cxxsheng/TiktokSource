package com.bytedance.im.core.internal.link.handler.notify.processor.user;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.internal.link.handler.conversation.GetConversationInfoHandler;
import com.bytedance.im.core.internal.link.handler.notify.ProcessNotifyResult;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.proto.NewMessageNotify;

/* loaded from: classes37.dex */
public class UserNormalMsgSerialProcessor extends MultiInstanceBaseObject {
    public UserNormalMsgSerialProcessor(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
    }

    public final void g3(int i, final ProcessNotifyResult processNotifyResult, NewMessageNotify newMessageNotify, String str) {
        IRequestListener<Conversation> iRequestListener = new IRequestListener<Conversation>() { // from class: com.bytedance.im.core.internal.link.handler.notify.processor.user.UserNormalMsgSerialProcessor.1
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(Conversation conversation) {
                UserNormalMsgSerialProcessor.this.getNewMsgNotifyHandlerMultiInstanceExt().l3(processNotifyResult);
            }
        };
        Conversation conversation = processNotifyResult.LJIIIIZZ;
        if (conversation != null && conversation.isReadBadgeCountUpdated()) {
            if (getCommonUtil().l3() && processNotifyResult.LJIIJ) {
                new GetConversationInfoHandler(this.imSdkContext, iRequestListener).H3(i, processNotifyResult.LJII, newMessageNotify.badge_count.intValue(), processNotifyResult.LJIILJJIL, newMessageNotify.conv_unread_union);
                getConversationCheckEventUtils().h3(str);
                if (processNotifyResult.LJIIIZ) {
                    getNewMsgNotifyHandlerMultiInstanceExt().m3(processNotifyResult);
                    return;
                }
                return;
            }
            getNewMsgNotifyHandlerMultiInstanceExt().l3(processNotifyResult);
            return;
        }
        if (isPigeon() && !getOptions().isNeedMsgCallbackWhenConvMiss) {
            new GetConversationInfoHandler(this.imSdkContext).H3(i, processNotifyResult.LJII, newMessageNotify.badge_count.intValue(), processNotifyResult.LJIILJJIL, newMessageNotify.conv_unread_union);
            return;
        }
        new GetConversationInfoHandler(this.imSdkContext, iRequestListener).H3(i, processNotifyResult.LJII, newMessageNotify.badge_count.intValue(), processNotifyResult.LJIILJJIL, newMessageNotify.conv_unread_union);
        if (processNotifyResult.LJIIIZ) {
            getNewMsgNotifyHandlerMultiInstanceExt().m3(processNotifyResult);
        }
        getConversationCheckEventUtils().h3(str);
    }
}
