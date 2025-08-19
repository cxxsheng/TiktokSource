package com.ss.android.ugc.aweme.compliance.business.guestmode.uiwidget.widget;

import X.C1077650e2a;
import X.C2026907q4;
import Y.ACListenerS40S0100000_2;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class Utils {
    public static final TransmitHandler LIZ;
    public static final Lazy LIZIZ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "Utils_<clinit>_main");
        LIZ = transmitHandler;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(164));
    }

    public static ACListenerS40S0100000_2 LIZIZ(FragmentActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new ACListenerS40S0100000_2(context, 4681);
    }

    public static void LIZJ(final int i, final View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "Utils_setViewVisibility");
        transmitHandler.post(new Runnable() { // from class: X.0k9X
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                view.setVisibility(i);
            }
        });
    }

    public static String LIZ(Aweme aweme, long j, String defaultText) {
        Intrinsics.checkNotNullParameter(defaultText, "defaultText");
        if (C2026907q4.LIZIZ(aweme)) {
            return "0";
        }
        if (j <= 0) {
            return defaultText;
        }
        return C1077650e2a.LIZIZ(C1077650e2a.LIZ, j, defaultText, true, false, false, 24);
    }
}
