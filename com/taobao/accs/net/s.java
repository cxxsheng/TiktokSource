package com.taobao.accs.net;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.taobao.accs.data.Message;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class s implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ k d;

    @Override // java.lang.Runnable
    public void run() {
        int i = this.a;
        if (i > 0) {
            Message.Id id = new Message.Id(i, "");
            Iterator<Message.Id> it = this.d.e.d().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Message.Id next = it.next();
                if (next.equals(id)) {
                    Message messageB = this.d.e.b(next.getDataId());
                    if (messageB != null && (!this.b || !this.d.a(messageB, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL))) {
                        this.d.e.a(messageB, this.c);
                    }
                }
            }
        }
        int i2 = this.a;
        if (i2 < 0 && this.b) {
            this.d.b(i2);
        }
    }

    public s(k kVar, int i, boolean z, int i2) {
        this.d = kVar;
        this.a = i;
        this.b = z;
        this.c = i2;
    }
}
