package com.vivo.push;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes43.dex */
public abstract class s implements Runnable {
    public CallbackRunnable _d_p;
    public Context a;
    public int b;
    public v c;

    public abstract void a(v vVar);

    public final int a() {
        return this.b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.a;
        if (context != null && !(this.c instanceof com.vivo.push.b.n)) {
            com.vivo.push.util.t.a(context, "[执行指令]" + this.c);
        }
        a(this.c);
    }

    public String toString() {
        String string;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getClass().getSimpleName());
        sb.append("{");
        v vVar = this.c;
        if (vVar == null) {
            string = "[null]";
        } else {
            string = vVar.toString();
        }
        sb.append(string);
        sb.append("}");
        return StringBuilderCache.release(sb);
    }

    public s(v vVar) {
        this.b = -1;
        this.c = vVar;
        int iB = vVar.b();
        this.b = iB;
        if (iB >= 0) {
            this.a = m.a().h();
            return;
        }
        throw new IllegalArgumentException("PushTask need a > 0 task id.");
    }
}
