package ms.bd.c;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.concurrent.LinkedBlockingQueue;
import ms.bd.c.p;

/* loaded from: classes3.dex */
public final class y {
    public final Context a;
    public final LinkedBlockingQueue<IBinder> b = new LinkedBlockingQueue<>(1024);
    public ServiceConnection c = new a();

    public class a implements ServiceConnection {
        public AsyncContext _async_context;

        public a() {
        }

        public final void ms_bd_c_y$a_fork_by_transmit_onServiceConnected(ComponentName componentName, IBinder iBinder) throws InterruptedException {
            try {
                y.this.b.put(iBinder);
            } catch (Exception unused) {
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                ms_bd_c_y$a_fork_by_transmit_onServiceConnected(componentName, iBinder);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
        }
    }

    public y(Context context) {
        this.a = context;
    }

    public final void a(p.a aVar) {
        if (!c1.a(this.a, (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "c3d58d", new byte[]{113, 62, 26, 15, 15, 102, 97, 5, 48, 108, 60, 57, 0, 72, 3}))) {
            return;
        }
        Intent intent = new Intent((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "ced107", new byte[]{113, 104, 26, 11, 26, 47, 100, 77, 38, 47, 125, 119, 18, 75, 11, 37, 118, 77, 54, 100, 60, 72, 39, 96, 33, 9, 68, 119, 10, 82, 87, 85, 33, 108, 44, 5}));
        intent.setPackage((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "d71739", new byte[]{118, 58, 79, 13, 4, 59, 102, 1, 101, 110, 59, 61, 85, 74, 8}));
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(this.a, intent, this.c, 1)) {
            try {
                String strA = new z(this.b.take()).a();
                if (aVar != null) {
                    aVar.a(strA);
                }
            } catch (Exception unused) {
            } catch (Throwable th) {
                this.a.unbindService(this.c);
                throw th;
            }
            this.a.unbindService(this.c);
        }
    }
}
