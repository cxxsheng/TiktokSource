package com.taobao.accs.data;

import android.content.Context;
import android.content.Intent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes3.dex */
public class f implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Context a;
    public final /* synthetic */ Intent b;

    @Override // java.lang.Runnable
    public void run() {
        e.a().b(this.a, this.b);
    }

    public f(Context context, Intent intent) {
        this.a = context;
        this.b = intent;
    }
}
