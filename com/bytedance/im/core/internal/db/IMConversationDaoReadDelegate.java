package com.bytedance.im.core.internal.db;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.db.IMConversationDaoReadDelegate;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.Conversation;

/* loaded from: classes37.dex */
public class IMConversationDaoReadDelegate extends MultiInstanceBaseObject {
    public final boolean a;

    public IMConversationDaoReadDelegate(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
        this.a = true;
    }

    public final Conversation i3(final String str) {
        Conversation conversation;
        if (!this.a || (conversation = getConversationListModel().getConversation(str)) == null) {
            return (Conversation) executeReadBlock("getConversation(String,String)", DbType.CONV, DbExePriority.NORMAL, null, new ITaskRunnable() { // from class: X.14eP
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    IMConversationDaoReadDelegate iMConversationDaoReadDelegate = this.a;
                    return iMConversationDaoReadDelegate.getIMConversationDaoDelegate().getConversation(str);
                }
            });
        }
        return conversation;
    }

    public final Conversation k3(final String str) {
        Conversation conversation;
        if (!this.a || (conversation = getConversationListModel().getConversation(str)) == null) {
            return (Conversation) executeReadBlock("getConversation(String,int,String)", DbType.CONV, DbExePriority.NORMAL, null, new ITaskRunnable() { // from class: X.14eQ
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    IMConversationDaoReadDelegate iMConversationDaoReadDelegate = this.a;
                    return iMConversationDaoReadDelegate.getIMConversationDaoDelegate().getConversation(str);
                }
            });
        }
        return conversation;
    }

    public final Conversation g3(final String str, String str2) {
        Conversation conversation;
        if (!this.a || (conversation = getConversationListModel().getConversation(str)) == null) {
            conversation = (Conversation) executeReadBlock("getConversation(String,String,bool)", DbType.CONV, DbExePriority.NORMAL, null, new ITaskRunnable() { // from class: X.14gu
                public final /* synthetic */ boolean c = true;

                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    IMConversationDaoReadDelegate iMConversationDaoReadDelegate = this.a;
                    return iMConversationDaoReadDelegate.getIMConversationDaoDelegate().getConversation(str, true, this.c);
                }
            });
        }
        m3(conversation, str, str2);
        return conversation;
    }

    public final Conversation j3(final String str, String str2) {
        Conversation conversation;
        if (!this.a || (conversation = getConversationListModel().getConversation(str)) == null) {
            conversation = (Conversation) executeReadBlock("getConversation(String,bool,String)", DbType.CONV, DbExePriority.NORMAL, null, new ITaskRunnable() { // from class: X.14gv
                public final /* synthetic */ boolean c = false;

                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    IMConversationDaoReadDelegate iMConversationDaoReadDelegate = this.a;
                    return iMConversationDaoReadDelegate.getIMConversationDaoDelegate().getConversation(str, this.c);
                }
            });
        }
        m3(conversation, str, str2);
        return conversation;
    }

    public final void l3(final String str, final IRequestListener iRequestListener) {
        Conversation conversation;
        if (this.a && (conversation = getConversationListModel().getConversation(str)) != null) {
            iRequestListener.onSuccess(conversation);
            return;
        }
        ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14gw
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                IRequestListener iRequestListener2 = iRequestListener;
                if (iRequestListener2 != null) {
                    iRequestListener2.onSuccess(obj);
                }
            }
        };
        DbTaskParams dbTaskParams = new DbTaskParams("IMConversationDaoReadDelegate_getConversationAsync", DbType.CONV, DbAction.READ, DbExePriority.NORMAL, new ITaskRunnable() { // from class: X.14eR
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                IMConversationDaoReadDelegate iMConversationDaoReadDelegate = this.a;
                return iMConversationDaoReadDelegate.getIMConversationDaoDelegate().getConversation(str);
            }
        });
        dbTaskParams.LJIIIIZZ = true;
        dbTaskParams.LJFF = iTaskCallback;
        executeDB(dbTaskParams);
    }

    public final Conversation h3(final String str, String str2, final boolean z) {
        Conversation conversation;
        if (!this.a || (conversation = getConversationListModel().getConversation(str)) == null) {
            conversation = (Conversation) executeReadBlock("getConversation(String,int,String,bool)", DbType.CONV, DbExePriority.NORMAL, null, new ITaskRunnable() { // from class: X.14gt
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    IMConversationDaoReadDelegate iMConversationDaoReadDelegate = this.a;
                    return iMConversationDaoReadDelegate.getIMConversationDaoDelegate().getConversation(str, true, z);
                }
            });
        }
        m3(conversation, str, str2);
        return conversation;
    }

    public final void m3(Conversation conversation, String str, String str2) {
        StringBuilder sb = new StringBuilder("cid=");
        sb.append(str);
        if (conversation == null) {
            sb.append(" not find in cache and db");
        } else {
            if (conversation.isFromDB()) {
                sb.append(" find in db");
            } else {
                sb.append(" find in cache");
            }
            sb.append(" lastMsgUuid=");
            sb.append(conversation.getLastShowMessageUuid());
            sb.append(" updateTime=");
            sb.append(conversation.getUpdatedTime());
            sb.append(" from=");
            sb.append(str2);
        }
        logi(sb.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void n3(com.bytedance.im.core.model.Conversation r9, com.bytedance.im.core.model.Message r10, com.bytedance.im.core.model.Message r11, long r12) {
        /*
            Method dump skipped, instructions count: 357
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.db.IMConversationDaoReadDelegate.n3(com.bytedance.im.core.model.Conversation, com.bytedance.im.core.model.Message, com.bytedance.im.core.model.Message, long):void");
    }
}
