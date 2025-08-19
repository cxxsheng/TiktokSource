package ms.bd.c;

import android.os.Looper;
import android.os.Message;
import com.bytedance.mobsec.metasec.ml.MSManager;
import com.bytedance.mobsec.metasec.ml.MSManagerUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes48.dex */
public final class h0 extends TransmitHandler {
    public MSManager a;
    public final /* synthetic */ i0 b;

    public class a implements Runnable {
        public CallbackRunnable _d_p;

        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            h0.this.b.a.a(false);
            com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "630331", new byte[]{3, 62, 86, 126, 5, 40, 25, 27, 119, 102});
            com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "eb3b05", new byte[]{40, 60, 28, 86, 60, 54, 105, 83, 114, 55, 112, 44, 0, 1, 6, 46, 106, 3, 96, 55, 52, 114, 69, 5, 27, 35, 116, 87, 103, 54, 52, 97, 70, 2, 10, 48, 38, 6, 102, 33});
            h0.this.b.b.c();
        }
    }

    public class b implements Runnable {
        public CallbackRunnable _d_p;

        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            h0.this.b.a.b();
            com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "3d8cb7", new byte[]{6, 105, 94, 46, 84, 46, 28, 76, Byte.MAX_VALUE, 54});
            com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "c0bd1b", new byte[]{44, 108, 79, 80, 61, 97, 97, 3, 39, 49, 118, 126, 81, 7, 7, 121, 108, 81, 49, 49, 50, 33, 5, 31, 30, 101, 101, 21, 115, 53, 116, 38, 20, 2, 78, 48, 100, 2});
            h0.this.b.b.a();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(i0 i0Var, Looper looper) {
        super(looper);
        this.b = i0Var;
    }

    private void a() {
        if (this.a == null) {
            this.a = MSManagerUtils.get(this.b.c);
        }
        com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "a454a8", new byte[]{84, 57, 83, 121, 87, 33, 78, 28, 114, 97});
        com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "ee7070", new byte[]{80, 104, 4, 119, 44, 12, 38, 86, 99, 112, 123, 117, 80, 77, 6, 32, 40, 10, 40});
        this.a.report((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "464865", new byte[]{41, 61, 81, 73, 54, 54, 50, 4}));
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            ms_bd_c_h0_fork_by_async_handleMessage(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public final void ms_bd_c_h0_fork_by_async_handleMessage(Message message) {
        super.handleMessage(message);
        int i = message.what;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            a();
                            this.b.a.a(true);
                            QmiHandler.removeCallbacks2(this.b.e, null);
                            this.b.h.countDown();
                            return;
                        }
                        return;
                    }
                    a();
                    long jB = this.b.b.b();
                    Message message2 = new Message();
                    message2.what = 3;
                    sendMessageDelayed(message2, jB);
                    return;
                }
                this.b.a.d();
                long jA = this.b.b.a();
                Message message3 = new Message();
                message3.what = 2;
                sendMessageDelayed(message3, jA);
                return;
            }
            this.b.f.post(new b());
            if (this.b.b.e()) {
                long jA2 = this.b.b.a();
                Message message4 = new Message();
                message4.what = 2;
                sendMessageDelayed(message4, jA2);
                return;
            }
            long jA3 = this.b.b.a();
            Message message5 = new Message();
            message5.what = 0;
            sendMessageDelayed(message5, jA3);
            return;
        }
        this.b.f.post(new a());
        this.b.a.d();
        long jC = this.b.b.c();
        Message message6 = new Message();
        message6.what = 1;
        sendMessageDelayed(message6, jC);
    }
}
