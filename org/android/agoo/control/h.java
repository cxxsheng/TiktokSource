package org.android.agoo.control;

import android.content.Intent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes3.dex */
public class h implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Intent a;
    public final /* synthetic */ BaseIntentService b;

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.b.onHandleIntent(this.a);
        } catch (Throwable unused) {
        }
    }

    public h(BaseIntentService baseIntentService, Intent intent) {
        this.b = baseIntentService;
        this.a = intent;
    }
}
