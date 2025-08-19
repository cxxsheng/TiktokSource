package com.ss.android.ugc.aweme.im.sdk.module.session.session;

import X.AbstractC1859050yMu;
import X.C1723450uqC;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.MessageReadStatusModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.service.model.EnterChatReadStateParams;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes31.dex */
public abstract class IMBaseSession extends AbstractC1859050yMu {

    @SerializedName("has_read_count")
    public int q;

    @SerializedName("all_chat_count")
    public int r;

    @SerializedName("read_uid_list")
    public List<Long> s = new ArrayList();

    /* renamed from: t, reason: collision with root package name */
    @SerializedName("msg_status")
    public Status f10768t = Status.SUCCESS;

    @SerializedName("is_active_show")
    public boolean u = false;

    @SerializedName("session_id")
    public String v;

    public enum Status {
        SENDING,
        FAILED,
        SUCCESS,
        HAS_READ
    }

    @Override // X.AbstractC1859050yMu
    public final void LJJIIZ() {
    }

    @Override // X.AbstractC1859050yMu
    public String LJIIZILJ() {
        return this.v;
    }

    public final int LJJJLZIJ() {
        return this.r;
    }

    public final int LJJLI() {
        return this.q;
    }

    public final Status LJJLIIIJ() {
        return this.f10768t;
    }

    public final boolean LJJLIIIJILLIZJL() {
        return this.u;
    }

    public final Message LJJLIIIIJ() {
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.v);
        if (conversationLJII != null) {
            return conversationLJII.getLastMessage();
        }
        return null;
    }

    public final boolean LJJLIIIJJI() {
        int i;
        if (this.f10768t == Status.HAS_READ && (i = this.r) > 0 && this.q == i) {
            return true;
        }
        return false;
    }

    public final boolean LJJLIIIJL() {
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.v);
        if (conversationLJII != null && conversationLJII.getLastMessage() != null) {
            Message lastMessage = conversationLJII.getLastMessage();
            int msgType = lastMessage.getMsgType();
            if (!lastMessage.isRecalled() && msgType != 1 && msgType != 9995 && msgType != 1007 && msgType != 1002 && msgType != 1001 && msgType != 1010 && msgType != 1011 && msgType != 2000 && msgType != 1006 && msgType != 1008 && msgType != 1017 && msgType != 1012 && msgType != 9996 && msgType != 1009 && msgType != 9992 && msgType != 9988 && msgType != 13 && msgType != 121 && msgType != 9987 && msgType != 9989 && msgType != 103) {
                return lastMessage.isSelf();
            }
        }
        return false;
    }

    public final void LJJLIIIJLJLI(boolean z) {
        this.u = z;
    }

    public final void LJJLIIIJLLLLLLLZ(Status status) {
        this.f10768t = status;
    }

    public static Status LJJJJZ(int i) {
        Status status = Status.SUCCESS;
        if (i != 0 && i != 1) {
            if (i != 2 && i == 3) {
                return Status.FAILED;
            }
            return status;
        }
        return Status.SENDING;
    }

    public static EnterChatReadStateParams LJJJLL(AbstractC1859050yMu abstractC1859050yMu) {
        EnterChatReadStateParams enterChatReadStateParams = new EnterChatReadStateParams();
        if (abstractC1859050yMu instanceof IMBaseSession) {
            IMBaseSession iMBaseSession = (IMBaseSession) abstractC1859050yMu;
            if (iMBaseSession.LJJLIIIJL()) {
                enterChatReadStateParams.setReaders(iMBaseSession.s);
            }
            Message messageLJJLIIIIJ = iMBaseSession.LJJLIIIIJ();
            if (messageLJJLIIIIJ != null) {
                enterChatReadStateParams.setLastMsgId(messageLJJLIIIIJ.getMsgId());
            }
        }
        return enterChatReadStateParams;
    }

    public static Status LJJJJZI(IMBaseSession iMBaseSession, Message message, MessageReadStatusModel messageReadStatusModel) {
        if (message != null) {
            if (messageReadStatusModel == null) {
                return LJJJJZ(message.getMsgStatus());
            }
            if (message.getMsgId() == messageReadStatusModel.getMsgId() && message.isSelf()) {
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(iMBaseSession.LJIIZILJ());
                if (conversationLJII != null && conversationLJII.getMemberIds() != null) {
                    iMBaseSession.r = conversationLJII.getMemberIds().size() - 1;
                } else if (messageReadStatusModel.getAllUidList() != null) {
                    int size = messageReadStatusModel.getAllUidList().size();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("session id");
                    sb.append(iMBaseSession.LJIIZILJ());
                    sb.append(" all chat count ");
                    sb.append(size);
                    CrashlyticsWrapper.log(StringBuilderCache.release(sb));
                    iMBaseSession.r = size;
                } else {
                    CrashlyticsWrapper.log("model.getAllUidList() is null");
                }
                if (message.getMsgStatus() == 3) {
                    return Status.FAILED;
                }
                if (message.getMsgStatus() != 1 && message.getMsgStatus() != 0) {
                    if (message.getMsgStatus() != 2 && message.getMsgStatus() != 5) {
                        return Status.SUCCESS;
                    }
                    if (messageReadStatusModel.getReadUidList() != null && messageReadStatusModel.getReadUidList().size() > 0) {
                        int size2 = messageReadStatusModel.getReadUidList().size();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("read count = ");
                        sb2.append(size2);
                        IMLog.i(StringBuilderCache.release(sb2));
                        iMBaseSession.q = size2;
                        List<Long> readUidList = messageReadStatusModel.getReadUidList();
                        iMBaseSession.s.clear();
                        iMBaseSession.s.addAll(readUidList);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("session id ");
                        sb3.append(iMBaseSession.LJIIZILJ());
                        sb3.append(" hasReadCount ");
                        sb3.append(size2);
                        IMLog.i(StringBuilderCache.release(sb3));
                        return Status.HAS_READ;
                    }
                    return Status.SUCCESS;
                }
                return Status.SENDING;
            }
            IMLog.i("not belong to self");
            return LJJJJZ(message.getMsgStatus());
        }
        IMLog.LIZJ("lastMsg or session is null");
        return Status.FAILED;
    }
}
