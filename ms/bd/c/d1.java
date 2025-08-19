package ms.bd.c;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.concurrent.CountDownLatch;
import ms.bd.c.p;

/* loaded from: classes3.dex */
public final class d1 {
    public final Context a;
    public String b;
    public e1 c;
    public final CountDownLatch d;
    public ServiceConnection e;

    public class a implements ServiceConnection {
        public AsyncContext _async_context;

        public a() {
        }

        public final void ms_bd_c_d1$a_fork_by_transmit_onServiceConnected(ComponentName componentName, IBinder iBinder) {
            d1.this.c = new e1(iBinder);
            d1.this.d.countDown();
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                ms_bd_c_d1$a_fork_by_transmit_onServiceConnected(componentName, iBinder);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            d1.this.c = null;
            d1.this.d.countDown();
        }
    }

    public d1(Context context) {
        com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "018b3d", new byte[]{14, 6, 98, 50});
        this.e = new a();
        this.a = context;
        this.d = new CountDownLatch(1);
    }

    public final void a(p.a aVar) {
        boolean z;
        if (!c1.a(this.a, (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "0c8ec0", new byte[]{34, 110, 70, 95, 84, 34, 42, 86, 104, 37, 111, 110, 91, 20, 82, 46, 55}))) {
            return;
        }
        if (Looper.myLooper() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            Intent intent = new Intent();
            intent.setComponent(new ComponentName((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "052069", new byte[]{34, 56, 76, 10, 1, 43, 42, 0, 98, 112, 111, 56, 81, 65, 7, 39, 55}), (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "061275", new byte[]{34, 59, 79, 8, 0, 39, 42, 3, 97, 114, 111, 59, 82, 67, 6, 43, 55, 89, 73, 102, 36, 58, 86, 79, 14, 59, 0, 18, 114, 116, 40, 55, 71})));
            intent.setAction((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "d1fe86", new byte[]{116, 48, 1, 24, 8, 47, 41, 19, 56, 56, 59, 59, 16, 8, 19, 32, 119, 94, 56, 37, 112, 61, 28, 21, 73, 14, 87, 53, 25, 10, 92, 23, 42, 34, 34, 19, 81, 57, 20, 16}));
            try {
            } catch (Throwable unused) {
                z = false;
            }
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(this.a, intent, this.e, 1)) {
                try {
                    this.d.await();
                    e1 e1Var = this.c;
                    if (e1Var != null) {
                        String strA = a(e1Var, (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "4662e2", new byte[]{10, 1, 108, 98}));
                        if (aVar != null) {
                            aVar.a(strA);
                        }
                    }
                } catch (Throwable unused2) {
                    z = true;
                    try {
                        if (!z) {
                            return;
                        }
                        return;
                    } finally {
                        if (z) {
                            this.a.unbindService(this.e);
                        }
                    }
                }
                return;
            }
            return;
        }
        throw new IllegalStateException((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "b3e1fe", new byte[]{80, 48, 24, 75, 86, 102, 33, 0, 33, 111, 51, 62, 24, 5, 116, 115, 104, 28, 0, 105, 97, 52, 23, 65}));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String a(ms.bd.c.e1 r21, java.lang.String r22) throws java.security.NoSuchAlgorithmException {
        /*
            Method dump skipped, instructions count: 353
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ms.bd.c.d1.a(ms.bd.c.e1, java.lang.String):java.lang.String");
    }
}
