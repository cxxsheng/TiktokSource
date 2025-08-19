package com.bytedance.im.core.model;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.proto.SyncScene;

/* loaded from: classes37.dex */
public final class GroupMemberHelper$wrapListener$1 implements IRequestListener<Object> {
    public final /* synthetic */ GroupMemberHelper a;
    public final /* synthetic */ String b;
    public final /* synthetic */ IRequestListener<Object> c;

    @Override // com.bytedance.im.core.client.callback.IRequestListener
    public final void onFailure(IMError iMError) {
        IRequestListener<Object> iRequestListener = this.c;
        if (iRequestListener != null) {
            iRequestListener.onFailure(iMError);
        }
    }

    @Override // com.bytedance.im.core.client.callback.IRequestListener
    public final void onSuccess(Object obj) {
        if (!this.a.getBridge().isWsConnected()) {
            this.a.getIMHandlerCenter().getConversationMemberList(this.a.getConversationListModel().getConversation(this.b), SyncScene.Default, null);
        }
        IRequestListener<Object> iRequestListener = this.c;
        if (iRequestListener != null) {
            iRequestListener.onSuccess(obj);
        }
    }

    public GroupMemberHelper$wrapListener$1(GroupMemberHelper groupMemberHelper, String str, IRequestListener<Object> iRequestListener) {
        this.a = groupMemberHelper;
        this.b = str;
        this.c = iRequestListener;
    }
}
