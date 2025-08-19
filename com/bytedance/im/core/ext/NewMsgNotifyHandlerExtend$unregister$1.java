package com.bytedance.im.core.ext;

import com.bytedance.im.core.model.IMessageObserver;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes37.dex */
public final class NewMsgNotifyHandlerExtend$unregister$1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ NewMsgNotifyHandlerExtend a;
    public final /* synthetic */ String b;
    public final /* synthetic */ IMessageObserver c;

    public NewMsgNotifyHandlerExtend$unregister$1(NewMsgNotifyHandlerExtend newMsgNotifyHandlerExtend, String str, IMessageObserver iMessageObserver) {
        this.a = newMsgNotifyHandlerExtend;
        this.b = str;
        this.c = iMessageObserver;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List list = (List) ((ConcurrentHashMap) this.a.a).get(this.b);
        if (list != null) {
            list.remove(this.c);
        }
    }
}
