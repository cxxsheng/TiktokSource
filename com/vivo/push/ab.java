package com.vivo.push;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;

/* loaded from: classes3.dex */
public abstract class ab {
    public Context a;
    public Handler b;
    public final Object c = new Object();

    public abstract void b(Message message);

    public ab() {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2(getClass().getSimpleName(), 1);
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        a aVar = new a(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(aVar, "ab_<init>");
        this.b = aVar;
    }

    public final void a(Context context) {
        this.a = context;
    }

    public class a extends TransmitHandler {
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            try {
                StackCarrier.replay(message);
                com_vivo_push_ab$a_fork_by_async_handleMessage(message);
            } finally {
                StackCarrier.restore();
            }
        }

        public final void com_vivo_push_ab$a_fork_by_async_handleMessage(Message message) {
            ab.this.b(message);
        }

        public a(Looper looper) {
            super(looper);
        }
    }

    public final void a(Message message) {
        synchronized (this.c) {
            Handler handler = this.b;
            if (handler == null) {
                String str = "Dead worker dropping a message: " + message.what;
                String simpleName = getClass().getSimpleName();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(" (Thread ");
                sb.append(ThreadMethodProxy.currentThread().getId());
                sb.append(")");
                com.vivo.push.util.t.e(simpleName, StringBuilderCache.release(sb));
            } else {
                handler.sendMessage(message);
            }
        }
    }
}
