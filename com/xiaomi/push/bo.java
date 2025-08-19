package com.xiaomi.push;

import android.content.Context;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.push.bv;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public class bo implements Runnable {
    public CallbackRunnable _d_p;
    public String a;

    /* renamed from: a, reason: collision with other field name */
    public WeakReference<Context> f259a;

    @Override // java.lang.Runnable
    public void run() {
        Context context;
        WeakReference<Context> weakReference = this.f259a;
        if (weakReference == null || (context = weakReference.get()) == null) {
            return;
        }
        if (bz.a(this.a) > bn.f257a) {
            br brVarA = br.a(this.a);
            bq bqVarA = bq.a(this.a);
            brVarA.a(bqVarA);
            bqVarA.a(bp.a(context, this.a, 1000));
            bv.a(context).a((bv.a) brVarA);
            return;
        }
        com.xiaomi.channel.commonutils.logger.b.b("=====> do not need clean db");
    }

    public bo(String str, WeakReference<Context> weakReference) {
        this.a = str;
        this.f259a = weakReference;
    }
}
