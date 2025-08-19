package com.ss.android.ugc.aweme.im.service.experiment;

import X.C1726180uub;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.lang.reflect.Field;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.Intrinsics;

@ABKey("im_conv_page_perf_opt1_exp")
/* loaded from: classes29.dex */
public final class ImConvPagePerfOpt1Exp {

    @Group(isDefault = true, value = "线上对照")
    public static final C1726180uub LIZ = new C1726180uub(false, false, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS332S0000000_34.get$arr$(701));
    public static Field LIZJ;

    public static boolean LIZIZ() {
        return ((C1726180uub) LIZIZ.getValue()).LIZJ();
    }

    public static void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("opt ");
        sb.append(msg);
        IMLog.LIZ(StringBuilderCache.release(sb));
    }

    public static void LIZJ(int i, View view, boolean z) throws IllegalAccessException, IllegalArgumentException {
        Field field;
        IMLog.LIZ("fullScreen is " + z);
        if (!z || !((C1726180uub) LIZIZ.getValue()).LIZLLL()) {
            return;
        }
        if ((view != null && view.getVisibility() == i) || (field = LIZJ) == null) {
            return;
        }
        try {
            LIZ("setVisibility start ");
            Object obj = field.get(view);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
            field.set(view, Integer.valueOf((((Integer) obj).intValue() & (-13)) | i));
            LIZ("setVisibility = " + i + " true");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.se.ex.imc21", "sevis1", "java/lang/Exception", ProfileManager.VERSION);
            LIZ("setVisibility = " + i + " false");
        }
    }
}
