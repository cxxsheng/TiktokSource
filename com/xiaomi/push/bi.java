package com.xiaomi.push;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.push.ad;

/* loaded from: classes3.dex */
public class bi extends ad.a {
    public CallbackRunnable _d_p;
    public Context a;

    @Override // com.xiaomi.push.ad.a
    /* renamed from: a */
    public String mo1257a() {
        return "100887";
    }

    private boolean a() {
        return com.xiaomi.clientreport.manager.a.a(this.a).m1128a().isPerfUploadSwitchOpen();
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (a()) {
                com.xiaomi.clientreport.manager.a.a(this.a).c();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.a.getPackageName());
                sb.append(" perf begin upload");
                com.xiaomi.channel.commonutils.logger.b.c(StringBuilderCache.release(sb));
            }
        } catch (Exception e) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("fail to send perf data. ");
            sb2.append(e);
            com.xiaomi.channel.commonutils.logger.b.d(StringBuilderCache.release(sb2));
        }
    }

    public bi(Context context) {
        this.a = context;
    }
}
