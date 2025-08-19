package com.xiaomi.push;

import android.os.Handler;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class ae {
    public int a;

    /* renamed from: a, reason: collision with other field name */
    public Handler f192a;

    /* renamed from: a, reason: collision with other field name */
    public a f193a;

    /* renamed from: a, reason: collision with other field name */
    public volatile b f194a;

    /* renamed from: a, reason: collision with other field name */
    public volatile boolean f195a;
    public final boolean b;

    public static abstract class b {
        public void a() {
        }

        public abstract void b();

        /* renamed from: c */
        public void mo1339c() {
        }
    }

    public ae() {
        this(false);
    }

    public class a extends TransmitThread {
        public CallbackRunnable _d_p;

        /* renamed from: a, reason: collision with other field name */
        public final LinkedBlockingQueue<b> f197a;

        @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                StackCarrier.replay((IContextGetter) this);
                com_xiaomi_push_ae$a_fork_by_async_run();
            } finally {
                StackCarrier.restore((IContextGetter) this);
            }
        }

        public void com_xiaomi_push_ae$a_fork_by_async_run() throws InterruptedException {
            long j;
            if (ae.this.a > 0) {
                j = ae.this.a;
            } else {
                j = Long.MAX_VALUE;
            }
            while (!ae.this.f195a) {
                try {
                    b bVarPoll = this.f197a.poll(j, TimeUnit.SECONDS);
                    ae.this.f194a = bVarPoll;
                    if (bVarPoll != null) {
                        a(0, bVarPoll);
                        bVarPoll.b();
                        a(1, bVarPoll);
                    } else if (ae.this.a > 0) {
                        ae.this.a();
                    }
                } catch (InterruptedException e) {
                    com.xiaomi.channel.commonutils.logger.b.a(e);
                }
            }
        }

        public a() {
            super("PackageProcessor");
            this.f197a = new LinkedBlockingQueue<>();
        }

        public void a(b bVar) {
            try {
                this.f197a.add(bVar);
            } catch (Exception e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }

        private void a(int i, b bVar) {
            try {
                ae.this.f192a.sendMessage(ae.this.f192a.obtainMessage(i, bVar));
            } catch (Exception e) {
                com.xiaomi.channel.commonutils.logger.b.a(e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a() {
        this.f193a = null;
        this.f195a = true;
    }

    public ae(boolean z) {
        this(z, 0);
    }

    public synchronized void a(b bVar) {
        if (this.f193a == null) {
            a aVar = new a();
            this.f193a = aVar;
            aVar.setDaemon(this.b);
            this.f195a = false;
            ThreadMethodProxy.start(this.f193a);
        }
        this.f193a.a(bVar);
    }

    public ae(boolean z, int i) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) { // from class: com.xiaomi.push.ae.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    com_xiaomi_push_ae$1_fork_by_async_handleMessage(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public void com_xiaomi_push_ae$1_fork_by_async_handleMessage(Message message) {
                b bVar = (b) message.obj;
                int i2 = message.what;
                if (i2 == 0) {
                    bVar.a();
                } else if (i2 == 1) {
                    bVar.mo1339c();
                }
                super.handleMessage(message);
            }
        };
        QmiHandler.setName2(transmitHandler, "ae_<init>_a");
        this.f192a = transmitHandler;
        this.b = z;
        this.a = i;
    }

    public void a(final b bVar, long j) {
        this.f192a.postDelayed(new Runnable() { // from class: com.xiaomi.push.ae.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                ae.this.a(bVar);
            }
        }, j);
    }
}
