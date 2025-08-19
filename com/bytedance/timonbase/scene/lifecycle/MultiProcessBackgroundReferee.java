package com.bytedance.timonbase.scene.lifecycle;

import X.C1243720iMR;
import X.InterfaceC833580WgD;
import android.os.Process;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;

/* loaded from: classes4.dex */
public final class MultiProcessBackgroundReferee implements InterfaceC833580WgD {
    public static int c;
    public static long d;
    public static final CopyOnWriteArrayList<Function1<Boolean, Unit>> e;
    public static final String f;
    public static final MultiProcessBackgroundReferee g = new MultiProcessBackgroundReferee();
    public static boolean a = true;
    public static final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(307));

    @Override // X.InterfaceC833580WgD
    public final long LIZIZ() {
        return d;
    }

    @Override // X.InterfaceC833580WgD
    public final boolean isAppBackground() {
        if (a) {
            return true;
        }
        return false;
    }

    static {
        Process.myPid();
        e = new CopyOnWriteArrayList<>();
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "MultiProcessBackgroundReferee_<clinit>_handler");
        f = "";
    }

    @Override // X.InterfaceC833580WgD
    public final void LIZ(Function1<? super Boolean, Unit> function1) {
        e.add(function1);
    }

    public final void LIZJ(int i, boolean z) {
        if (z) {
            if (isAppBackground()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append((String) b.getValue());
                sb.append(" 已经在后台, 不需要再更新");
                C1243720iMR.LJ("MultiProcessBackgroundReferee", StringBuilderCache.release(sb));
                return;
            }
            if (c == i) {
                a = true;
                d = SystemClock.elapsedRealtime();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append((String) b.getValue());
                sb2.append(" 切到后台 _isProcessBackground: ");
                sb2.append(true);
                sb2.append(" _isAppBackground: ");
                sb2.append(a);
                sb2.append(", ");
                sb2.append(System.currentTimeMillis());
                C1243720iMR.LJ("MultiProcessBackgroundReferee", StringBuilderCache.release(sb2));
                return;
            }
            return;
        }
        a = false;
        c = i;
        d = 0L;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append((String) b.getValue());
        sb3.append(" 切到前台 _isProcessBackground: ");
        sb3.append(true);
        sb3.append(" _isAppBackground: ");
        sb3.append(a);
        sb3.append(", ");
        sb3.append(System.currentTimeMillis());
        C1243720iMR.LJ("MultiProcessBackgroundReferee", StringBuilderCache.release(sb3));
    }
}
