package com.xiaomi.push;

import android.content.Context;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.io.IOException;

/* loaded from: classes3.dex */
public abstract class t implements Runnable {
    public CallbackRunnable _d_p;
    public Context a;

    /* renamed from: a, reason: collision with other field name */
    public File f1137a;

    /* renamed from: a, reason: collision with other field name */
    public Runnable f1138a;

    public abstract void a(Context context);

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        s sVarA = null;
        try {
            try {
                if (this.f1137a == null) {
                    this.f1137a = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(this.a), "default_locker");
                }
                sVarA = s.a(this.a, this.f1137a);
                Runnable runnable = this.f1138a;
                if (runnable != null) {
                    runnable.run();
                }
                a(this.a);
            } catch (IOException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                if (sVarA == null) {
                }
            }
        } finally {
            if (sVarA != null) {
                sVarA.a();
            }
        }
    }

    public t(Context context, File file) {
        this.a = context;
        this.f1137a = file;
    }

    public static void a(Context context, File file, final Runnable runnable) throws IOException {
        new t(context, file) { // from class: com.xiaomi.push.t.1
            public CallbackRunnable _d_p;

            @Override // com.xiaomi.push.t
            public void a(Context context2) {
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
        }.run();
    }
}
