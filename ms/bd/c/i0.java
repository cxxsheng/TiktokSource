package ms.bd.c;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes48.dex */
public final class i0 {
    public k0 a;
    public n0 b;
    public String c;
    public boolean d;
    public Handler e;
    public Handler f;
    public HandlerThread g;
    public CountDownLatch h;

    public class a implements Runnable {
        public CallbackRunnable _d_p;

        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() throws InterruptedException {
            try {
                i0.this.h.await();
            } catch (InterruptedException unused) {
            }
            i0.this.g.quitSafely();
            com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "fa1e18", new byte[]{83, 108, 87, 40, 7, 33, 73, 73, 118, 48});
            com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "3da0b0", new byte[]{22, 110, 23, 4, 74, 40, 34, 73, 52, 32, 53, 103, 1, 4, 83, 40, 39, 5, 33, 117, 43, 99, 6, 10});
        }
    }

    static {
        com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "f8ea3e", new byte[]{83, 53, 3, 44, 5, 124, 73, 16, 34, 52});
    }

    public i0(k0 k0Var, String str) {
        this.d = false;
        if (TextUtils.isEmpty(str)) {
            com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "2cba6a", new byte[]{7, 110, 4, 44, 0, 120, 29, 75, 37, 52});
            com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "92962b", new byte[]{1, 62, 67, 86, 77, 115, 59, 26, 100, 99, 44, 124, 10, 67, 29, 101, 19, 55, 40, 111, 59, 112, 88, 71, 28, 96, 51, 1, 109, 98, 102});
            return;
        }
        n0 n0Var = new n0();
        this.b = n0Var;
        if (n0Var.d()) {
            com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "e72817", new byte[]{80, 58, 84, 117, 7, 46, 74, 31, 117, 109});
            com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "361a9f", new byte[]{11, 58, 84, 20, 10, 120, 52, 87, 115, 52, 54, 32, 75, 27, 1, 98, 126});
        }
        if (this.b.f()) {
            this.c = str;
            this.a = k0Var;
            this.h = new CountDownLatch(1);
            this.d = true;
        }
    }

    public final String a() {
        n0 n0Var = this.b;
        if (n0Var == null || !n0Var.d()) {
            return this.d ? this.a.c() : "";
        }
        m0 m0Var = new m0();
        m0Var.b = -2L;
        return m0Var.toString();
    }

    public final void c() {
        if (this.d && this.a.a()) {
            Message message = new Message();
            message.what = 4;
            this.e.sendMessage(message);
            ThreadMethodProxy.start(new TransmitThread(new a()));
        }
    }

    public final void b() {
        if (this.d && this.a.a()) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "i0_b_f");
            this.f = transmitHandler;
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "ee93ee", new byte[]{120, 110, 92, 66, 101, 102, 99, 87}));
            this.g = pthreadHandlerThreadV2;
            ThreadMethodProxy.start(pthreadHandlerThreadV2);
            h0 h0Var = new h0(this, this.g.getLooper());
            QmiHandler.setName2(h0Var, "i0_b_e");
            this.e = h0Var;
            Message message = new Message();
            message.what = 1;
            this.e.sendMessage(message);
            Message message2 = new Message();
            message2.what = 3;
            this.e.sendMessageDelayed(message2, this.b.b());
        }
    }
}
