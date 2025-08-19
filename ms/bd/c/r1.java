package ms.bd.c;

import android.app.Application;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.HandlerThread;
import android.text.TextUtils;
import android.view.Display;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;

/* loaded from: classes3.dex */
public final class r1 {
    public static r1 f;
    public final HandlerThread a;
    public Context b;
    public boolean c = false;
    public DisplayManager d;
    public q e;

    public class a implements Runnable {
        public CallbackRunnable _d_p;

        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                if (r1.this.b != null) {
                    ThreadMethodProxy.start(r1.this.a);
                    TransmitHandler transmitHandler = new TransmitHandler(r1.this.a.getLooper());
                    r1 r1Var = r1.this;
                    r1Var.d = (DisplayManager) r1Var.b.getApplicationContext().getSystemService((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "9e6192", new byte[]{44, 110, 86, 85, 10, 36, 35}));
                    if (r1.this.d != null) {
                        Display[] displays = r1.this.d.getDisplays();
                        int length = displays.length;
                        if (length > 1) {
                            q1 q1VarA = q1.a();
                            q1VarA.getClass();
                            String strB = q1.b(displays);
                            String strA = q1.a(displays);
                            q1VarA.a(length);
                            q1VarA.d();
                            if (!TextUtils.isEmpty(strB)) {
                                q1VarA.b(strB);
                            }
                            if (!TextUtils.isEmpty(strA)) {
                                q1VarA.a(strA);
                            }
                        }
                        r1 r1Var2 = r1.this;
                        r1Var2.e = new q(r1Var2.d);
                        r1.this.d.registerDisplayListener(r1.this.e, transmitHandler);
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    public r1(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.b = applicationContext;
        if (!(applicationContext instanceof Application)) {
            Context contextA = a();
            this.b = contextA == null ? this.b : contextA;
        }
        this.a = new PthreadHandlerThreadV2((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "21ff4f", new byte[]{14, 0, 38, 32}));
    }

    public static Application a() {
        try {
            try {
                return (Application) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "a3dc77", new byte[]{113, 63, 19, 5, 7, 41, 102, 92, 52, 35, 96, Byte.MAX_VALUE, 54, 20, 28, 41, 116, 27, 33, 42, 68, 57, 5, 18, 9, 36})).getMethod((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "72620e", new byte[]{37, 37, 87, 84, 10, 124, 32, 50, 119, 114, 42, 57, 70, 71, 27, 123, 59, 29}), new Class[0]), null, null);
            } catch (Throwable unused) {
                return null;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static r1 a(Context context) {
        r1 r1Var;
        synchronized (r1.class) {
            if (f == null) {
                f = new r1(context);
            }
            r1Var = f;
        }
        return r1Var;
    }

    public final synchronized void b() {
        if (this.c) {
            return;
        }
        this.c = true;
        ThreadMethodProxy.start(new TransmitThread(new a()));
    }

    public final void finalize() throws Throwable {
        q qVar;
        synchronized (this) {
            try {
                DisplayManager displayManager = this.d;
                if (displayManager != null && (qVar = this.e) != null) {
                    displayManager.unregisterDisplayListener(qVar);
                }
            } catch (Throwable unused) {
            }
            HandlerThread handlerThread = this.a;
            if (handlerThread != null) {
                try {
                    handlerThread.quitSafely();
                } catch (Throwable unused2) {
                }
            }
        }
        super.finalize();
    }
}
