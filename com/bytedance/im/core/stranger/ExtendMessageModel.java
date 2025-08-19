package com.bytedance.im.core.stranger;

import android.os.SystemClock;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.MessageModel;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;

/* loaded from: classes37.dex */
public class ExtendMessageModel extends MessageModel {
    public static final /* synthetic */ int C = 0;

    public final boolean C3() {
        Conversation conversation = getConversation();
        if (conversation != null && conversation.isStranger()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.im.core.model.MessageModel, com.bytedance.im.core.model.IExtendMessageModel
    public final void initMessageList() {
        this.r = SystemClock.uptimeMillis();
        this.u = C3();
        if (C3() && !getCommonUtil().isStrangerSyncOptimization()) {
            getStrangerManager().h3(this.a, new IRequestListener<List<Message>>() { // from class: com.bytedance.im.core.stranger.ExtendMessageModel.1
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    ExtendMessageModel.super.initMessageList();
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(List<Message> list) {
                    ExtendMessageModel.super.initMessageList();
                }
            });
        } else {
            super.initMessageList();
        }
    }

    @Override // com.bytedance.im.core.model.MessageModel, com.bytedance.im.core.model.IExtendMessageModel
    public final void LLLLLJLJLL(IRequestListener<List<Message>> iRequestListener) {
        this.y = iRequestListener;
    }

    /* renamed from: com.bytedance.im.core.stranger.ExtendMessageModel$4, reason: invalid class name */
    public class AnonymousClass4 implements IRequestListener<List<Message>> {
        public final /* synthetic */ long a;
        public final /* synthetic */ boolean b;

        @Override // com.bytedance.im.core.client.callback.IRequestListener
        public final void onFailure(IMError iMError) {
            ExtendMessageModel.this.k3(this.a, this.b);
        }

        @Override // com.bytedance.im.core.client.callback.IRequestListener
        public final void onSuccess(List<Message> list) {
            ExtendMessageModel.this.k3(this.a, this.b);
        }

        public AnonymousClass4(long j, boolean z) {
            this.a = j;
            this.b = z;
        }
    }

    @Override // com.bytedance.im.core.model.MessageModel
    public final void t3(int i) {
        if (!C3()) {
            super.t3(this.f);
        }
    }

    public ExtendMessageModel(String str, IMSdkContext iMSdkContext) {
        this(str, true, iMSdkContext);
    }

    @Override // com.bytedance.im.core.model.MessageModel
    public final void j3(int i, String str, IRequestListener iRequestListener) {
        B0(str, false, iRequestListener, i);
    }

    public ExtendMessageModel(String str, boolean z, IMSdkContext iMSdkContext) {
        this(str, z, false, iMSdkContext);
    }

    @Override // com.bytedance.im.core.model.MessageModel, com.bytedance.im.core.model.IExtendMessageModel
    public final void T0(final long j, final IRequestListener iRequestListener, final String str) {
        this.r = SystemClock.uptimeMillis();
        this.u = C3();
        if (C3() && !getCommonUtil().isStrangerSyncOptimization()) {
            getStrangerManager().h3(this.a, new IRequestListener<List<Message>>() { // from class: com.bytedance.im.core.stranger.ExtendMessageModel.3
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    ExtendMessageModel.super.T0(j, iRequestListener, str);
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(List<Message> list) {
                    ExtendMessageModel.super.T0(j, iRequestListener, str);
                }
            });
        } else {
            super.T0(j, iRequestListener, str);
        }
    }

    @Override // com.bytedance.im.core.model.MessageModel, com.bytedance.im.core.model.IMessageObserver
    public final void onQueryMessage(List<Message> list, int i, String str) {
        Message message;
        Conversation conversation;
        Conversation conversation2;
        if ((C3() || ((conversation2 = getConversation()) != null && conversation2.isInStrangerBox())) && !getCommonUtil().isStrangerSyncOptimization()) {
            StrangerManager strangerManager = getStrangerManager();
            String str2 = this.a;
            if (this.e.isEmpty()) {
                message = null;
            } else {
                message = this.e.get(r1.size() - 1);
            }
            if (strangerManager.getIMClient().getOptions().enableStranger && (conversation = strangerManager.getConversation(str2)) != null && message != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("cid:");
                sb.append(str2);
                sb.append(", msgUuid:");
                sb.append(message.getUuid());
                sb.append(", msgSvrId:");
                sb.append(message.getMsgId());
                sb.append(", msgIndex:");
                sb.append(message.getIndex());
                sb.append(", msgOrderIndex:");
                sb.append(message.getOrderIndex());
                strangerManager.logi(StringBuilderCache.release(sb));
                strangerManager.getStrangerUtil().updateConversationWithLastMsg(conversation, message);
            }
        }
        super.onQueryMessage(list, i, str);
    }

    public ExtendMessageModel(String str, boolean z, boolean z2, IMSdkContext iMSdkContext) {
        super(iMSdkContext, str, z, z2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("constructor, conversationId:");
        sb.append(str);
        logi(StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.im.core.model.MessageModel, com.bytedance.im.core.model.IExtendMessageModel
    public final void B0(final String str, final boolean z, final IRequestListener iRequestListener, final int i) {
        this.r = SystemClock.uptimeMillis();
        this.u = C3();
        if (C3() && !getCommonUtil().isStrangerSyncOptimization()) {
            getStrangerManager().h3(this.a, new IRequestListener<List<Message>>() { // from class: com.bytedance.im.core.stranger.ExtendMessageModel.2
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    ExtendMessageModel extendMessageModel = ExtendMessageModel.this;
                    int i2 = i;
                    ExtendMessageModel.super.B0(str, z, iRequestListener, i2);
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(List<Message> list) {
                    ExtendMessageModel extendMessageModel = ExtendMessageModel.this;
                    int i2 = i;
                    ExtendMessageModel.super.B0(str, z, iRequestListener, i2);
                }
            });
        } else {
            super.B0(str, z, iRequestListener, i);
        }
    }

    public ExtendMessageModel(String str, boolean z, boolean z2, IMSdkContext iMSdkContext, boolean z3) {
        super(iMSdkContext, str, z, z2, z3);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("constructor, conversationId:");
        sb.append(str);
        logi(StringBuilderCache.release(sb));
    }
}
