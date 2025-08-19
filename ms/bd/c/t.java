package ms.bd.c;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;

/* loaded from: classes48.dex */
public final class t {
    public static volatile t d;
    public Handler a;
    public HandlerThread b;
    public c c;

    public class a extends TransmitHandler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            try {
                StackCarrier.replay(message);
                ms_bd_c_t$a_fork_by_async_handleMessage(message);
            } finally {
                StackCarrier.restore();
            }
        }

        public final void ms_bd_c_t$a_fork_by_async_handleMessage(Message message) {
            c cVar;
            int iOrdinal = b.values()[message.what].ordinal();
            if ((iOrdinal == 1 || iOrdinal == 2) && (cVar = t.this.c) != null) {
                try {
                    ((u) cVar).a((String) message.obj, message.what);
                } catch (Exception e) {
                    e.getMessage();
                }
            }
        }
    }

    public enum b {
        /* JADX INFO: Fake field, exist only in values array */
        EF5((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0, "e8b7f5", new byte[]{80, 3, 46, 110, 106, 5, 89, 45, 10, 87, 81, 5, 63, 108, 119, 7})),
        b((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0, "8c9d28", new byte[]{13, 88, 117, 61, 62, 8, 4, 118, 81, 4, 12, 94, 110, 41})),
        c((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0, "f03b86", new byte[]{83, 11, Byte.MAX_VALUE, 59, 52, 6, 90, 37, 91, 2, 82, 13, 100, 47, 56, 9, 81, 37, 82, 13, 71, 19, 116, 62})),
        d((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0, "282ede", new byte[]{7, 3, 126, 60, 104, 85, 14, 45, 90, 5, 6, 5, 101, 40, 100, 81, 29, 60, 66, 7, 28, 11, 116, 52, 110, 87})),
        /* JADX INFO: Fake field, exist only in values array */
        EF134((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0, "c5289d", new byte[]{68, 22, 109, 121, 35, 76, 67, 57, 71, 87, 87, 25, 101}));

        public int a;

        b(String str) {
            this.a = i;
        }

        public final int a() {
            return this.a;
        }
    }

    public interface c {
    }

    static {
        com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "676b8c", new byte[]{3, 44, 104, 5, 0, 69, 32, 19, 114, 55});
        d = null;
    }

    public t() {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "b8ec6a", new byte[]{87, 35, 59, 4, 14, 71, 116, 28, 33, 54}));
        this.b = pthreadHandlerThreadV2;
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        a aVar = new a(this.b.getLooper());
        QmiHandler.setName2(aVar, "t_<init>_a");
        this.a = aVar;
    }

    public static t a() {
        if (d == null) {
            synchronized (t.class) {
                if (d == null) {
                    d = new t();
                }
            }
        }
        return d;
    }

    public final void a(c cVar) {
        this.c = cVar;
    }

    public final boolean a(b bVar, String str) {
        Handler handler = this.a;
        if (handler == null) {
            return false;
        }
        if (bVar == b.d) {
            QmiHandler.removeMessages2(handler, bVar.a());
            return true;
        }
        Message message = new Message();
        message.what = bVar.ordinal();
        message.obj = str;
        return this.a.sendMessage(message);
    }
}
