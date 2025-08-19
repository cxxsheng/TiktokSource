package com.ss.android.ugc.aweme.miniapp_impl.dependImpl;

import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.miniapp_api.depend.IIMDepend;

/* loaded from: classes38.dex */
public final class g<T> implements Callback {
    public final /* synthetic */ IIMDepend.ImSendMessageCallBack LIZ;

    public g(IIMDepend.ImSendMessageCallBack imSendMessageCallBack) {
        this.LIZ = imSendMessageCallBack;
    }

    @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
    public final void run(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            IIMDepend.ImSendMessageCallBack imSendMessageCallBack = this.LIZ;
            if (imSendMessageCallBack != null) {
                IIMDepend.IMResponse iMResponse = new IIMDepend.IMResponse();
                iMResponse.setCode(0);
                imSendMessageCallBack.onSendMessage(iMResponse);
                return;
            }
            return;
        }
        IIMDepend.ImSendMessageCallBack imSendMessageCallBack2 = this.LIZ;
        if (imSendMessageCallBack2 == null) {
            return;
        }
        IIMDepend.IMResponse iMResponse2 = new IIMDepend.IMResponse();
        iMResponse2.setCode(-1);
        imSendMessageCallBack2.onSendMessage(iMResponse2);
    }
}
