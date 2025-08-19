package com.ss.android.ugc.aweme.sandbox_ext.net;

import X.C0H1Z;
import X.C438440H1b;
import Y.AContinuationS299S0200000_10;
import android.text.TextUtils;
import bolts.Task;
import com.ss.android.ugc.aweme.sandbox_api.SandboxApkUriListener;
import com.ss.android.ugc.aweme.sandbox_ext.net.SandboxExtApi;
import com.ss.android.ugc.aweme.sandbox_ext.net.SandboxUrlResponse;
import java.util.concurrent.Callable;

/* loaded from: classes3.dex */
public class SandboxExtNetService {
    public static void fetchDySandboxUri(SandboxApkUriListener sandboxApkUriListener) {
        if (C0H1Z.LIZJ == null) {
            synchronized (C0H1Z.class) {
                if (C0H1Z.LIZJ == null) {
                    C0H1Z.LIZJ = new C0H1Z();
                }
            }
        }
        C0H1Z c0h1z = C0H1Z.LIZJ;
        if (!TextUtils.equals(c0h1z.LIZIZ, "https://developer.open-douyin.com/") && Math.abs(System.currentTimeMillis() - c0h1z.LIZ) / 1000 <= 604800) {
            sandboxApkUriListener.onResult(c0h1z.LIZIZ);
        } else {
            Task.callInBackground(new Callable<SandboxUrlResponse>() { // from class: X.0Fwt
                @Override // java.util.concurrent.Callable
                public final SandboxUrlResponse call() {
                    return SandboxExtApi.LIZ();
                }
            }).continueWith(new AContinuationS299S0200000_10(new C438440H1b(sandboxApkUriListener), c0h1z, 2), Task.UI_THREAD_EXECUTOR);
        }
    }
}
