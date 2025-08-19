package com.ss.android.ugc.aweme.search.smart.common.utils;

import X.C1213250hZI;
import Y.ACallableS389S0100000_1;
import android.os.Looper;
import android.widget.Toast;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchSmartTools {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(793));
    public static WeakReference<C1213250hZI> LIZIZ = new WeakReference<>(null);

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }

    public static void LIZIZ(final String msg, final boolean z, final boolean z2) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (LIZ()) {
            Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.search.smart.common.utils.SearchSmartTools$testToast$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    Toast toastMakeText;
                    C1213250hZI c1213250hZI;
                    Toast toast;
                    Lazy lazy = SearchSmartTools.LIZ;
                    C1213250hZI c1213250hZI2 = SearchSmartTools.LIZIZ.get();
                    if (c1213250hZI2 != null && c1213250hZI2.LIZIZ && (c1213250hZI = SearchSmartTools.LIZIZ.get()) != null && (toast = c1213250hZI.LIZ) != null) {
                        toast.cancel();
                    }
                    if (z2) {
                        toastMakeText = Toast.makeText(AppContextManager.INSTANCE.getApplicationContext(), msg, 1);
                    } else {
                        toastMakeText = Toast.makeText(AppContextManager.INSTANCE.getApplicationContext(), msg, 0);
                    }
                    Intrinsics.checkNotNull(toastMakeText);
                    SearchSmartTools.LIZIZ = new WeakReference<>(new C1213250hZI(toastMakeText, z));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(toastMakeText);
                    return Unit.INSTANCE;
                }
            };
            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                function0.invoke();
            } else {
                Task.call(new ACallableS389S0100000_1(function0, 17), Task.UI_THREAD_EXECUTOR);
            }
        }
    }
}
