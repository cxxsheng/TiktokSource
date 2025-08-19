package com.huawei.hms.push;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.hms.support.log.HMSLog;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import java.net.URISyntaxException;

/* loaded from: classes3.dex */
public class n extends TransmitThread {
    public CallbackRunnable _d_p;
    public Context a;
    public m b;

    @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
    public void run() {
        try {
            StackCarrier.replay((IContextGetter) this);
            com_huawei_hms_push_n_fork_by_async_run();
        } finally {
            StackCarrier.restore((IContextGetter) this);
        }
    }

    public void com_huawei_hms_push_n_fork_by_async_run() {
        HMSLog.i("PushSelfShowLog", "enter run()");
        try {
            if (!b(this.a) || b(this.a, this.b)) {
                return;
            }
            l.a(this.a, this.b);
        } catch (Exception e) {
            HMSLog.e("PushSelfShowLog", e.toString());
        }
    }

    private boolean a(Context context) {
        return d.c(context, this.b.d());
    }

    private boolean b(Context context) {
        if ("cosa".equals(this.b.i())) {
            return a(context);
        }
        return true;
    }

    public n(Context context, m mVar) {
        this.a = context;
        this.b = mVar;
    }

    private boolean b(Context context, m mVar) {
        if ("cosa".equals(mVar.i()) && a(context, mVar) == null) {
            HMSLog.d("PushSelfShowLog", "launchCosaApp,intent == null");
            return true;
        }
        return false;
    }

    public static Intent a(Context context, m mVar) throws URISyntaxException {
        if (mVar == null) {
            return null;
        }
        Intent intentB = d.b(context, mVar.d());
        if (mVar.n() != null) {
            try {
                Intent uri = Intent.parseUri(mVar.n(), 0);
                uri.setSelector(null);
                if (uri.getClipData() == null) {
                    uri.setClipData(ClipData.newPlainText("avoid intent add read permission flags", "avoid"));
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Intent.parseUri(msg.intentUri, 0), action:");
                sb.append(uri.getAction());
                HMSLog.d("PushSelfShowLog", StringBuilderCache.release(sb));
                if (d.a(context, mVar.d(), uri).booleanValue()) {
                    return uri;
                }
                return intentB;
            } catch (Exception e) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("intentUri error,");
                sb2.append(e.toString());
                HMSLog.w("PushSelfShowLog", StringBuilderCache.release(sb2));
                return intentB;
            }
        }
        if (mVar.a() != null) {
            Intent intent = new Intent(mVar.a());
            if (d.a(context, mVar.d(), intent).booleanValue()) {
                intentB = intent;
            }
        }
        intentB.setPackage(mVar.d());
        return intentB;
    }
}
