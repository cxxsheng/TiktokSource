package com.loc;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.provider.Settings;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.ref.WeakReference;
import java.util.List;

/* loaded from: classes41.dex */
public final class aj {
    public static final String a = y.c("SU2hhcmVkUHJlZmVyZW5jZUFkaXU");
    public static aj f;
    public List<String> b;
    public String c;
    public final Context d;
    public final Handler e;

    /* loaded from: classes52.dex */
    public static final class a extends TransmitHandler {
        public final WeakReference<aj> a;

        public a(Looper looper, aj ajVar) {
            super(looper);
            this.a = new WeakReference<>(ajVar);
        }

        public a(aj ajVar) {
            this.a = new WeakReference<>(ajVar);
        }

        public final void com_loc_aj$a_fork_by_async_handleMessage(Message message) {
            Object obj;
            aj ajVar = this.a.get();
            if (ajVar == null || message == null || (obj = message.obj) == null) {
                return;
            }
            ajVar.a((String) obj, message.what);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            try {
                StackCarrier.replay(message);
                com_loc_aj$a_fork_by_async_handleMessage(message);
            } finally {
                StackCarrier.restore();
            }
        }
    }

    public aj(Context context) {
        this.d = context.getApplicationContext();
        a aVar = Looper.myLooper() == null ? new a(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this) : new a(this);
        QmiHandler.setName2(aVar, "aj_<init>_e");
        this.e = aVar;
    }

    public static aj a(Context context) {
        if (f == null) {
            synchronized (aj.class) {
                if (f == null) {
                    f = new aj(context);
                }
            }
        }
        return f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(final String str, final int i) {
        if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            ThreadMethodProxy.start(new TransmitThread() { // from class: com.loc.aj.1
                public CallbackRunnable _d_p;

                public final void com_loc_aj$1_fork_by_async_run() {
                    String strB = ap.b(str);
                    if (TextUtils.isEmpty(strB)) {
                        return;
                    }
                    if ((i & 1) > 0) {
                        try {
                            if (Settings.System.canWrite(aj.this.d)) {
                                Settings.System.putString(aj.this.d.getContentResolver(), aj.this.c, strB);
                            }
                        } catch (Exception unused) {
                        }
                    }
                    if ((i & 16) > 0) {
                        al.a(aj.this.d, aj.this.c, strB);
                    }
                    if ((i & 256) > 0) {
                        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(aj.this.d, aj.a, 0).edit();
                        editorEdit.putString(aj.this.c, strB);
                        editorEdit.apply();
                    }
                }

                @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
                public final void run() {
                    try {
                        StackCarrier.replay((IContextGetter) this);
                        com_loc_aj$1_fork_by_async_run();
                    } finally {
                        StackCarrier.restore((IContextGetter) this);
                    }
                }
            });
            return;
        }
        String strB = ap.b(str);
        if (!TextUtils.isEmpty(strB)) {
            if ((i & 1) > 0) {
                try {
                    Settings.System.putString(this.d.getContentResolver(), this.c, strB);
                } catch (Exception unused) {
                }
            }
            if ((i & 16) > 0) {
                al.a(this.d, this.c, strB);
            }
            if ((i & 256) > 0) {
                SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(this.d, a, 0).edit();
                editorEdit.putString(this.c, strB);
                editorEdit.apply();
            }
        }
    }

    public final void a(String str) {
        this.c = str;
    }

    public final void b(String str) {
        List<String> list = this.b;
        if (list != null) {
            list.clear();
            this.b.add(str);
        }
        a(str, 273);
    }
}
