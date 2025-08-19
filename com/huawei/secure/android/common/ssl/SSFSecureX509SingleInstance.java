package com.huawei.secure.android.common.ssl;

import android.content.Context;
import android.os.AsyncTask;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.secure.android.common.ssl.util.BksUtil;
import com.huawei.secure.android.common.ssl.util.e;
import com.huawei.secure.android.common.ssl.util.g;
import com.ss.android.ugc.bytex.async.stack.delegate.hook.AsyncTaskHook;
import java.io.InputStream;

/* loaded from: classes3.dex */
public class SSFSecureX509SingleInstance {
    public static volatile SecureX509TrustManager b;

    public static SecureX509TrustManager getInstance(Context context) {
        if (context != null) {
            com.huawei.secure.android.common.ssl.util.c.a(context);
            if (b == null) {
                synchronized (SSFSecureX509SingleInstance.class) {
                    if (b == null) {
                        InputStream filesBksIS = BksUtil.getFilesBksIS(context);
                        if (filesBksIS == null) {
                            g.c("SSFSecureX509SingleInstance", "get assets bks");
                            filesBksIS = context.getAssets().open("hmsrootcas.bks");
                        } else {
                            g.c("SSFSecureX509SingleInstance", "get files bks");
                        }
                        b = new SecureX509TrustManager(filesBksIS, "", true);
                        AsyncTaskHook.executeOnExecutor(new e(), AsyncTaskHook.delegateExecutor(AsyncTask.THREAD_POOL_EXECUTOR), context);
                    }
                }
            }
            return b;
        }
        throw new NullPointerException("context is null");
    }

    public static void updateBks(InputStream inputStream) {
        g.c("SSFSecureX509SingleInstance", "update bks");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (inputStream != null && b != null) {
            b = new SecureX509TrustManager(inputStream, "", true);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateBks: new SecureX509TrustManager cost : ");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            sb.append(" ms");
            g.a("SSFSecureX509SingleInstance", StringBuilderCache.release(sb));
            SSFCompatiableSystemCA.a(b);
            SASFCompatiableSystemCA.a(b);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("update bks cost : ");
        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb2.append(" ms");
        g.a("SSFSecureX509SingleInstance", StringBuilderCache.release(sb2));
    }
}
