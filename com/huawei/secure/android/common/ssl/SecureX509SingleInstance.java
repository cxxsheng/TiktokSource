package com.huawei.secure.android.common.ssl;

import android.content.Context;
import android.os.AsyncTask;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.secure.android.common.ssl.util.BksUtil;
import com.huawei.secure.android.common.ssl.util.d;
import com.huawei.secure.android.common.ssl.util.g;
import com.ss.android.ugc.bytex.async.stack.delegate.hook.AsyncTaskHook;
import java.io.InputStream;

/* loaded from: classes3.dex */
public class SecureX509SingleInstance {
    public static volatile SecureX509TrustManager b;

    public static SecureX509TrustManager getInstance(Context context) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (context != null) {
            com.huawei.secure.android.common.ssl.util.c.a(context);
            if (b == null) {
                synchronized (SecureX509SingleInstance.class) {
                    if (b == null) {
                        InputStream filesBksIS = BksUtil.getFilesBksIS(context);
                        if (filesBksIS == null) {
                            g.c("SecureX509SingleInstance", "get assets bks");
                            filesBksIS = context.getAssets().open("hmsrootcas.bks");
                        } else {
                            g.c("SecureX509SingleInstance", "get files bks");
                        }
                        b = new SecureX509TrustManager(filesBksIS, "");
                        AsyncTaskHook.executeOnExecutor(new d(), AsyncTaskHook.delegateExecutor(AsyncTask.THREAD_POOL_EXECUTOR), context);
                    }
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SecureX509TrustManager getInstance: cost : ");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            sb.append(" ms");
            g.a("SecureX509SingleInstance", StringBuilderCache.release(sb));
            return b;
        }
        throw new NullPointerException("context is null");
    }

    public static void updateBks(InputStream inputStream) {
        g.c("SecureX509SingleInstance", "update bks");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (inputStream != null && b != null) {
            b = new SecureX509TrustManager(inputStream, "");
            SecureSSLSocketFactory.a(b);
            SecureApacheSSLSocketFactory.a(b);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SecureX509TrustManager update bks cost : ");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb.append(" ms");
        g.c("SecureX509SingleInstance", StringBuilderCache.release(sb));
    }
}
