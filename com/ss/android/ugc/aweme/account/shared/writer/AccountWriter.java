package com.ss.android.ugc.aweme.account.shared.writer;

import X.C0VO9;
import X.C801730VQi;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS29S0010000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class AccountWriter {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(330));

    public static void LIZJ() {
        boolean z = true;
        if (Keva.getRepo("account_writer_repo").getInt("run_write_on_upgrade", -1) != 1) {
            z = false;
        }
        int i = AccountWriterHelper.LIZ;
        AccountWriterHelper.LIZIZ(new ALambdaS29S0010000_19(z, 10));
    }

    @JvmStatic
    public static final void LIZ() {
        final ALambdaS850S0100000_19 aLambdaS850S0100000_19 = new ALambdaS850S0100000_19((C801730VQi) null, 380);
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            C0VO9.LIZ(new Runnable() { // from class: X.0Jag
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    aLambdaS850S0100000_19.invoke();
                }
            });
        } else {
            aLambdaS850S0100000_19.invoke();
        }
    }

    public static void LIZIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AccountWriter: ");
        sb.append(msg);
        EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final void LIZLLL(C801730VQi c801730VQi) {
        final ALambdaS850S0100000_19 aLambdaS850S0100000_19 = new ALambdaS850S0100000_19(c801730VQi, 381);
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            C0VO9.LIZ(new Runnable() { // from class: X.0Jaf
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    aLambdaS850S0100000_19.invoke();
                }
            });
        } else {
            aLambdaS850S0100000_19.invoke();
        }
    }
}
