package org.android.agoo.control;

import android.content.Intent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes3.dex */
public class f implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Intent a;
    public final /* synthetic */ e b;

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.b.a.onHandleIntent(this.a);
        } catch (Throwable unused) {
        }
    }

    public f(e eVar, Intent intent) {
        this.b = eVar;
        this.a = intent;
    }
}
