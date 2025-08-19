package com.ss.android.ugc.aweme.feed.adapter;

import X.C2272081Dpj;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class TDViewHelper {
    public static boolean LIZ = true;
    public static final Lazy<Method> LIZIZ;
    public static final Lazy<Field> LIZJ;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        LIZIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS347S0000000_49.get$arr$(101));
        LIZJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS347S0000000_49.get$arr$(100));
    }

    @JvmStatic
    public static final boolean LIZ(View child, ViewGroup container) throws IllegalAccessException, IllegalArgumentException {
        Object obj;
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(child, "child");
        if (C2272081Dpj.LIZ() == null || !LIZ) {
            return false;
        }
        try {
            Field fieldLIZ = C2272081Dpj.LIZ();
            if (fieldLIZ != null) {
                obj = fieldLIZ.get(child);
            } else {
                obj = null;
            }
            Field fieldLIZ2 = C2272081Dpj.LIZ();
            if (fieldLIZ2 != null) {
                fieldLIZ2.set(child, null);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, child);
            Field fieldLIZ3 = C2272081Dpj.LIZ();
            if (fieldLIZ3 != null) {
                fieldLIZ3.set(child, obj);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ada.td", "tmpdet4", "java/lang/Exception", ProfileManager.VERSION);
            LIZ = false;
        }
        return LIZ;
    }
}
