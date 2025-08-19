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
public final class a {
    public final Context a;
    public final LinkedBlockingQueue<IBinder> b = new LinkedBlockingQueue<>(1);
    public ServiceConnection c = new ServiceConnectionC0487a();

    /* renamed from: ms.bd.c.a$a, reason: collision with other inner class name */
    public class ServiceConnectionC0487a implements ServiceConnection {
        public AsyncContext _async_context;

        public ServiceConnectionC0487a() {
        }

        public final void ms_bd_c_a$a_fork_by_transmit_onServiceConnected(ComponentName componentName, IBinder iBinder) throws InterruptedException {
            try {
                a.this.b.put(iBinder);
            } catch (Exception unused) {
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                ms_bd_c_a$a_fork_by_transmit_onServiceConnected(componentName, iBinder);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
        }
    }

    public a(Context context) {
        this.a = context;
    }

    public final void a(p.a aVar) {
        if (!c1.a(this.a, (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "147265", new byte[]{35, 57, 73, 8, 8, 49, 39, 6, 40, 111, 51, 55, 10, 117, 28, 50, 34, 25, 99, 111, 37, 56, 80, 71, 27, 59, 22, 60, 66}))) {
            return;
        }
        Intent intent = new Intent();
        intent.setAction((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "d3e954", new byte[]{118, 62, 27, 3, 11, 48, 114, 1, 122, 100, 102, 48, 88, 76, 9, 55, 110, 29, 58, 39, 84, 18, 53, 104, 57, 16, 88, 54, 29, 77}));
        intent.setComponent(new ComponentName((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "1c3428", new byte[]{35, 110, 77, 14, 12, 60, 39, 81, 44, 105, 51, 96, 14, 115, 24, 63, 34, 78, 103, 105, 37, 111, 84, 65, 31, 54, 22, 107, 70}), (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "ed3bff", new byte[]{119, 105, 77, 88, 88, 98, 115, 86, 44, 63, 103, 103, 14, 37, 76, 97, 118, 73, 103, 63, 113, 104, 84, 23, 75, 104, 66, 108, 70, 124, 71, 115, 80, 6, 85, 116, 107, 64, 108, 38, 117, 116, 89, 50, 112, 85, 85, 64, 112, 36, 125, 101, 69})));
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(this.a, intent, this.c, 1)) {
            try {
                String strA = new b(this.b.take()).a();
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
