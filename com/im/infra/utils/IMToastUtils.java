package com.im.infra.utils;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes.dex */
public final class IMToastUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((IMToastUtils$uiHandler$2) new Function0<Handler>() { // from class: com.im.infra.utils.IMToastUtils$uiHandler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "IMToastUtils$uiHandler$2_invoke");
            return transmitHandler;
        }
    });

    public static void LIZ(Context context, final String string, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(string, "string");
        final Ref.IntRef intRef = new Ref.IntRef();
        boolean z = false;
        if (i == 1) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        intRef.element = i2;
        if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            z = true;
        }
        final Context applicationContext = context.getApplicationContext();
        if (!z) {
            ((Handler) LIZ.getValue()).post(new Runnable() { // from class: X.02IQ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(applicationContext, string, intRef.element));
                }
            });
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(applicationContext, string, intRef.element));
        }
    }
}
