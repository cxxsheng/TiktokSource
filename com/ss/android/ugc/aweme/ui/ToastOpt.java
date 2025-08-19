package com.ss.android.ugc.aweme.ui;

import X.C954403hT;
import android.app.Activity;
import android.content.Context;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastLocation;
import com.bytedance.dux.toast.DuxToastTopLocation;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

@ABKey("toast_style_opt")
/* loaded from: classes22.dex */
public final class ToastOpt {
    public static final int LIZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int LIZIZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 74, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int LIZJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1402));

    public static boolean LIZ() {
        return ((Boolean) LIZLLL.getValue()).booleanValue();
    }

    public static void LIZIZ(int i, Activity activity) {
        if (activity == null) {
            return;
        }
        DuxToastV2.INSTANCE.LJFF(activity, new DuxToastContent.DuxToastTextContent(activity.getText(i).toString()), new C954403hT(LIZJ), new DuxToastTopLocation(0, LIZ), Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, false, true, false);
    }

    @JvmStatic
    public static final void LIZJ(int i, Function2 originToastAction, Context context) {
        Intrinsics.checkNotNullParameter(originToastAction, "originToastAction");
        LIZLLL(context, i, null, originToastAction);
    }

    @JvmStatic
    public static final void LJ(int i, Function2 originToastAction, Context context) {
        Intrinsics.checkNotNullParameter(originToastAction, "originToastAction");
        if (context == null) {
            return;
        }
        if (LIZ()) {
            DuxToast.showText(context, context.getText(i), 48, 0, LIZ, LIZJ, 1);
        } else {
            originToastAction.invoke(context, Integer.valueOf(i));
        }
    }

    @JvmStatic
    public static final void LIZLLL(Context context, int i, DuxToastLocation duxToastLocation, Function2<? super Context, ? super Integer, Unit> originToastAction) {
        Intrinsics.checkNotNullParameter(originToastAction, "originToastAction");
        LJFF(context, i, false, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, duxToastLocation, originToastAction);
    }

    public static void LJFF(Context context, int i, boolean z, int i2, DuxToastLocation duxToastLocation, Function2 originToastAction) {
        DuxToastLocation duxToastTopLocation = duxToastLocation;
        Intrinsics.checkNotNullParameter(originToastAction, "originToastAction");
        if (context == null) {
            return;
        }
        if (LIZ()) {
            int iIntValue = ((Number) BackgroundToastOptType.LIZ.getValue()).intValue();
            if (iIntValue != 1) {
                if (iIntValue != 2) {
                    if (iIntValue != 3) {
                        if (iIntValue == 4) {
                            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                            if (currentActivity == null) {
                                return;
                            }
                            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                            DuxToastContent.DuxToastTextContent duxToastTextContent = new DuxToastContent.DuxToastTextContent(context.getText(i).toString());
                            C954403hT c954403hT = new C954403hT(LIZJ);
                            if (duxToastTopLocation == null) {
                                duxToastTopLocation = new DuxToastTopLocation(0, LIZ);
                            }
                            duxToastV2.LJFF(currentActivity, duxToastTextContent, c954403hT, duxToastTopLocation, i2, false, true, false);
                            return;
                        }
                    } else if (z) {
                        Activity currentActivity2 = AppMonitor.INSTANCE.getCurrentActivity();
                        if (currentActivity2 == null) {
                            return;
                        }
                        DuxToastV2 duxToastV22 = DuxToastV2.INSTANCE;
                        DuxToastContent.DuxToastTextContent duxToastTextContent2 = new DuxToastContent.DuxToastTextContent(context.getText(i).toString());
                        C954403hT c954403hT2 = new C954403hT(LIZJ);
                        if (duxToastTopLocation == null) {
                            duxToastTopLocation = new DuxToastTopLocation(0, LIZ);
                        }
                        duxToastV22.LJFF(currentActivity2, duxToastTextContent2, c954403hT2, duxToastTopLocation, i2, false, true, false);
                        return;
                    }
                } else if (AppMonitor.INSTANCE.isAppBackground()) {
                    return;
                }
            } else if (z && AppMonitor.INSTANCE.isAppBackground()) {
                return;
            }
            DuxToast.showText(context, context.getText(i), 48, 0, LIZ, LIZJ, 0);
            return;
        }
        originToastAction.invoke(context, Integer.valueOf(i));
    }
}
