package ms.bd.c;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.concurrent.LinkedBlockingQueue;
import ms.bd.c.d0;
import ms.bd.c.p;

/* loaded from: classes3.dex */
public final class b0 {
    public final Context b;
    public String a = (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0, "b20635", new byte[]{124, 49, 124, 75, 8, 29, 103, 31, 96, 97});
    public final LinkedBlockingQueue<IBinder> c = new LinkedBlockingQueue<>(1);
    public ServiceConnection d = new a();

    public class a implements ServiceConnection {
        public AsyncContext _async_context;

        public a() {
        }

        public final void ms_bd_c_b0$a_fork_by_transmit_onServiceConnected(ComponentName componentName, IBinder iBinder) throws InterruptedException {
            try {
                b0.this.c.put(iBinder);
            } catch (Exception unused) {
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                ms_bd_c_b0$a_fork_by_transmit_onServiceConnected(componentName, iBinder);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
        }
    }

    public class b extends c0 {
        public volatile String b = "";
        public p.a c;

        public b(p.a aVar) {
            this.c = aVar;
        }

        public final void a(int i, Bundle bundle) {
            b0.this.getClass();
            if (i != 0 || bundle == null) {
                return;
            }
            this.b = bundle.getString(b0.this.a);
            p.a aVar = this.c;
            if (aVar != null) {
                aVar.a(this.b);
            }
        }
    }

    public b0(Context context) {
        this.b = context;
    }

    public final void a(p.a aVar) {
        if (!c1.a(this.b, (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "2f50e1", new byte[]{32, 107, 75, 10, 82, 47, 57, 72, 106, 111, 49, 42, 79, 64}))) {
            return;
        }
        Intent intent = new Intent();
        intent.setAction((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "70a0ea", new byte[]{37, 61, 31, 10, 82, Byte.MAX_VALUE, 60, 30, 62, 111, 52, 124, 27, 64, 20, 94, 58, 62, 49, 73, 34, 1, 23, 86, 76, Byte.MAX_VALUE, 55, 20}));
        intent.setPackage((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "1fe429", new byte[]{35, 107, 27, 14, 5, 39, 58, 72, 58, 107, 50, 42, 31, 68}));
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(this.b, intent, this.d, 1)) {
            try {
                d0.a.a(this.c.take()).a(new b(aVar));
            } catch (Exception unused) {
            } catch (Throwable th) {
                this.b.unbindService(this.d);
                throw th;
            }
            this.b.unbindService(this.d);
        }
    }
}
