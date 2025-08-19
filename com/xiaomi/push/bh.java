package com.xiaomi.push;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.push.ad;

/* loaded from: classes3.dex */
public class bh extends ad.a {
    public CallbackRunnable _d_p;
    public Context a;

    @Override // com.xiaomi.push.ad.a
    /* renamed from: a, reason: collision with other method in class */
    public String mo1257a() {
        return "100886";
    }

    private boolean a() {
        return com.xiaomi.clientreport.manager.a.a(this.a).m1128a().isEventUploadSwitchOpen();
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (a()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.a.getPackageName());
                sb.append(" begin upload event");
                com.xiaomi.channel.commonutils.logger.b.c(StringBuilderCache.release(sb));
                com.xiaomi.clientreport.manager.a.a(this.a).m1130b();
            }
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
        }
    }

    public bh(Context context) {
        this.a = context;
    }
}
