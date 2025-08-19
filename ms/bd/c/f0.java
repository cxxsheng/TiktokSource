package ms.bd.c;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import ms.bd.c.p;

/* loaded from: classes3.dex */
public final class f0 {
    public final Context a;
    public g0 b;
    public ServiceConnection c = new a();

    public class a implements ServiceConnection {
        public AsyncContext _async_context;

        public a() {
        }

        public final void ms_bd_c_f0$a_fork_by_transmit_onServiceConnected(ComponentName componentName, IBinder iBinder) {
            f0.this.b = new g0(iBinder);
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                ms_bd_c_f0$a_fork_by_transmit_onServiceConnected(componentName, iBinder);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
        }
    }

    public f0(Context context) {
        this.a = context;
    }

    public final void a(p.a aVar) {
        Intent intent = new Intent();
        intent.setClassName((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "fef608", new byte[]{116, 104, 24, 12, 21, 58, 108, 10, 51, 99, 97, 110, 22, 71, 6, 43, 118, 65, 37, 112, 126, 100, 16}), (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "576fc9", new byte[]{39, 58, 72, 92, 70, 59, 63, 88, 99, 51, 50, 60, 70, 23, 85, 42, 37, 19, 117, 32, 45, 54, 64, 92, 120, 43, 32, 31, 100, 51, 45, 49, 118, 23, 78, 56, 63, 21, 98}));
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(this.a, intent, this.c, 1)) {
            try {
                g0 g0Var = this.b;
                if (g0Var != null) {
                    String strA = g0Var.a();
                    if (aVar != null) {
                        aVar.a(strA);
                    }
                }
            } catch (Throwable unused) {
            }
            this.a.unbindService(this.c);
        }
    }
}
