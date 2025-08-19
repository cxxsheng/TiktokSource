package com.huawei.hms.push;

import android.os.Message;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public class e extends TransmitHandler {
    public WeakReference<a> a;

    public interface a {
        void a(Message message);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            com_huawei_hms_push_e_fork_by_async_handleMessage(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public e(a aVar) {
        this.a = new WeakReference<>(aVar);
    }

    public void com_huawei_hms_push_e_fork_by_async_handleMessage(Message message) {
        super.handleMessage(message);
        a aVar = this.a.get();
        if (aVar != null) {
            aVar.a(message);
        }
    }
}
