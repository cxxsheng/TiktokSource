package kotlin.system;

import com.GlobalProxyLancet;

/* loaded from: classes3.dex */
public final class ProcessKt {
    public static final Void exitProcess(int i) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_exit(i);
        throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
    }
}
