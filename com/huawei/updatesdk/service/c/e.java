package com.huawei.updatesdk.service.c;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.updatesdk.service.c.c;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes3.dex */
public class e implements Runnable {
    public CallbackRunnable _d_p;
    public b a;
    public Context b;

    public e(Context context, b bVar) {
        this.b = context;
        this.a = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PackageManagerRunnable run!!!!");
        sb.append(this.a.toString());
        com.huawei.updatesdk.a.a.b.a.a.a.a("PackageManagerRunnable", StringBuilderCache.release(sb));
        if (this.a.e() == c.b.INSTALL) {
            a.a(this.b, this.a);
        }
    }
}
