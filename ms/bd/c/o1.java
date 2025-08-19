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
public final class o1 {
    public final Context a;
    public final LinkedBlockingQueue<IBinder> b = new LinkedBlockingQueue<>(1);
    public ServiceConnection c = new a();

    public class a implements ServiceConnection {
        public AsyncContext _async_context;

        public a() {
        }

        public final void ms_bd_c_o1$a_fork_by_transmit_onServiceConnected(ComponentName componentName, IBinder iBinder) throws InterruptedException {
            try {
                o1.this.b.put(iBinder);
            } catch (Exception unused) {
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                ms_bd_c_o1$a_fork_by_transmit_onServiceConnected(componentName, iBinder);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
        }
    }

    public o1(Context context) {
        this.a = context;
    }

    public final void a(p.a aVar) {
        boolean zCom_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService = false;
        if (!c1.a(this.a, (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "6b48f6", new byte[]{36, 111, 74, 2, 74, 32, 56, 80, 112, 102, 32, 46, 70, 66, 93, 51, 58, 74, 97, 38, 35, 101, 81, 69, 90, 36, 60, 71, 118, 109, 53, 118, 78, 79, 92}))) {
            return;
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(this.a.getPackageManager(), (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "e1cde6", new byte[]{119, 60, 29, 94, 73, 32, 107, 3, 39, 58, 115, 125, 17, 30, 94, 51, 105, 25, 54, 122, 112, 54, 6, 25, 89, 36, 111, 20, 33, 49, 102, 37, 25, 19, 95}), 0);
        } catch (Exception unused) {
        }
        Intent intent = new Intent();
        intent.setClassName((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "2d1d8f", new byte[]{32, 105, 79, 94, 20, 112, 60, 86, 117, 58, 36, 40, 67, 30, 3, 99, 62, 76, 100, 122, 39, 99, 84, 25, 4, 116, 56, 65, 115, 49, 49, 112, 75, 19, 2}), (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "7986fa", new byte[]{37, 52, 70, 12, 74, 119, 57, 11, 124, 104, 33, 117, 74, 76, 93, 100, 59, 17, 109, 40, 34, 62, 93, 75, 90, 115, 61, 28, 122, 99, 52, 45, 66, 65, 92, 56, 16, 29, Byte.MAX_VALUE, 111, 37, 62, 98, 70, 106, 115, 38, 14, 96, 101, 35}));
        try {
            zCom_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(this.a, intent, this.c, 1);
        } catch (Exception unused2) {
            if (!zCom_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService) {
                return;
            }
        } catch (Throwable th) {
            if (zCom_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService) {
                this.a.unbindService(this.c);
            }
            throw th;
        }
        if (zCom_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService) {
            String strA = new p1(this.b.take()).a();
            if (aVar != null) {
                aVar.a(strA);
            }
            this.a.unbindService(this.c);
        }
    }
}
