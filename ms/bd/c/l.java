package ms.bd.c;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.concurrent.LinkedBlockingQueue;
import ms.bd.c.p;

/* loaded from: classes3.dex */
public final class l {
    public Context a;
    public String b = (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0, "95b9e4", new byte[]{43, 56, 28, 3, 87, 39, 51, 16, 125, 100, 59, 54});
    public final LinkedBlockingQueue<IBinder> c = new LinkedBlockingQueue<>(1);
    public ServiceConnection d = new a();

    public class a implements ServiceConnection {
        public AsyncContext _async_context;

        public a() {
        }

        public final void ms_bd_c_l$a_fork_by_transmit_onServiceConnected(ComponentName componentName, IBinder iBinder) throws InterruptedException {
            try {
                l.this.c.put(iBinder);
            } catch (Exception unused) {
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                ms_bd_c_l$a_fork_by_transmit_onServiceConnected(componentName, iBinder);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
        }
    }

    public l(Context context) {
        this.a = context;
    }

    public final void a(p.a aVar) {
        if (Build.VERSION.SDK_INT > 28 && c1.a(this.a, this.b)) {
            String packageName = this.a.getPackageName();
            Intent intent = new Intent();
            intent.setClassName(this.b, (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "7bbb2d", new byte[]{37, 111, 28, 88, 0, 119, 61, 71, 125, 63, 53, 97, 95, 5, 8, 97, 34, 74, 48, 55, 104, 77, 2, 23, 38, Byte.MAX_VALUE, 7, 70, 33, 36, 47, 99, 20}));
            intent.setAction((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "f83a9a", new byte[]{116, 53, 77, 91, 4, 99, 107, 87, 111, 34, 118, 116, 65, 22, 18, Byte.MAX_VALUE, 106, 23, 44, 34, 99, 59, 82, 1, 72, 101, 96, 11, 116, 56, 116, 63}));
            intent.putExtra((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "d322a2", new byte[]{118, 62, 76, 8, 92, 48, 105, 92, 110, 113, 116, Byte.MAX_VALUE, 81, 71, 76, 36, 106, 92, 115, 105, 114, 63, 64, 75, 91}), packageName);
            try {
                intent.putExtra((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "c32c6a", new byte[]{113, 62, 76, 89, 11, 99, 110, 92, 110, 32, 115, Byte.MAX_VALUE, 81, 22, 27, 119, 109, 92, 113, 38, 124, 56, 79, 4, 12, 98}), true);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(this.a, intent);
            } catch (Exception unused) {
            }
            Intent intent2 = new Intent();
            intent2.setClassName((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "a25c60", new byte[]{115, 63, 75, 89, 4, 35, 107, 23, 42, 62, 99, 49}), (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "ba8fe0", new byte[]{112, 108, 70, 92, 87, 35, 104, 68, 39, 59, 96, 98, 5, 1, 95, 53, 119, 73, 106, 51, 61, 78, 88, 19, 115, 35, 82, 69, 123, 32, 122, 96, 78}));
            intent2.setAction((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "a7931c", new byte[]{115, 58, 71, 9, 12, 97, 108, 88, 101, 112, 113, 123, 75, 68, 26, 125, 109, 24, 38, 97, 121, 59, 78, 83, 1, 58, 113, 19, 122, 117, 121, 54, 79}));
            intent2.putExtra((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "bb9b7a", new byte[]{112, 111, 71, 88, 10, 99, 111, 13, 101, 33, 114, 46, 90, 23, 26, 119, 108, 13, 120, 57, 116, 110, 75, 27, 13}), packageName);
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(this.a, intent2, this.d, 1)) {
                try {
                    String strA = new m(this.c.take()).a();
                    if (aVar != null) {
                        aVar.a(strA);
                    }
                } catch (Exception unused2) {
                } catch (Throwable th) {
                    this.a.unbindService(this.d);
                    throw th;
                }
                this.a.unbindService(this.d);
            }
        }
    }
}
