package com.ss.android.ugc.aweme.lancet;

import android.os.Looper;
import bolts.Task;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.lancet.XCloseSocketMethodLancet;
import java.util.concurrent.Callable;
import me.ele.lancet.base.Origin;

/* loaded from: classes26.dex */
public class XCloseSocketMethodLancet {
    public static /* synthetic */ Void lambda$callReleaseAsync$0() {
        Origin.callVoid();
        return null;
    }

    public static void callReleaseAsync() {
        Task.callInBackground(new Callable() { // from class: X.0pBe
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return XCloseSocketMethodLancet.lambda$callReleaseAsync$0();
            }
        });
    }

    public void release() {
        if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            callReleaseAsync();
        } else {
            Origin.callVoid();
        }
    }
}
