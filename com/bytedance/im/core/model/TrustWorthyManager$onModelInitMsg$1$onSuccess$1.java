package com.bytedance.im.core.model;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.internal.task.ITaskCallback;

/* loaded from: classes37.dex */
public final class TrustWorthyManager$onModelInitMsg$1$onSuccess$1 implements IRequestListener<Conversation> {
    public final /* synthetic */ ITaskCallback<Long> a;

    public TrustWorthyManager$onModelInitMsg$1$onSuccess$1(ITaskCallback<Long> iTaskCallback) {
        this.a = iTaskCallback;
    }

    @Override // com.bytedance.im.core.client.callback.IRequestListener
    public final void onFailure(IMError iMError) {
        this.a.LLIIJI(-1L);
    }

    @Override // com.bytedance.im.core.client.callback.IRequestListener
    public final void onSuccess(Conversation conversation) {
        long maxIndexV2FromServer;
        Conversation conversation2 = conversation;
        ITaskCallback<Long> iTaskCallback = this.a;
        if (conversation2 != null) {
            maxIndexV2FromServer = conversation2.getMaxIndexV2FromServer();
        } else {
            maxIndexV2FromServer = -1;
        }
        iTaskCallback.LLIIJI(Long.valueOf(maxIndexV2FromServer));
    }
}
