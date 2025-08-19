package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling;

import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.settings.VideoScalingOptSettings;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class VideoScalingHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(104));
    public static boolean LIZIZ;

    public static int LIZ(int i, int i2, int i3) {
        float f = i;
        float f2 = (1.0f * f) / i2;
        return (f2 <= 0.0f || f2 > 0.75f) ? i3 : (int) ((f - (f - (i3 * 0.75f))) / f2);
    }

    public static int LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Resources resources = context.getResources();
        try {
            int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, "status_bar_height", "dimen", "android");
            if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0) {
                return resources.getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
            }
            return 0;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.con6.videoscaling.VideoScalingHelper", "gstabarhe", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }

    public static void LIZJ(ViewGroup.MarginLayoutParams layoutParams, Boolean bool, Float f, Float f2, int i, int i2, int i3, float f3, float f4, float f5) {
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
        float f6 = i;
        float f7 = i2;
        float f8 = (1.0f * f6) / f7;
        if (f8 > 0.0f && f8 <= 0.75f) {
            float f9 = i3;
            float f10 = f6 - (0.75f * f9);
            float f11 = (((f6 - f10) / f8) - f9) / 2;
            int i4 = layoutParams.height;
            int i5 = (int) (f6 - (f10 * f5));
            layoutParams.width = i5;
            int i6 = (int) (i5 / f8);
            layoutParams.height = i6;
            layoutParams.topMargin = (int) (f3 - (((f3 - f4) + f11) * f5));
            if (i4 > i6) {
                LIZIZ = true;
            }
            if (i4 < i6) {
                LIZIZ = false;
            }
            if (VideoScalingOptSettings.LIZ() && bool != null && f != null && f2 != null) {
                if (LIZIZ) {
                    layoutParams.topMargin += ((int) f2.floatValue()) + ((layoutParams.height - ((int) f.floatValue())) / 2);
                    return;
                } else {
                    if (!bool.booleanValue()) {
                        return;
                    }
                    layoutParams.topMargin += ((int) f2.floatValue()) + ((layoutParams.height - ((int) f.floatValue())) / 2);
                    return;
                }
            }
            return;
        }
        int i7 = layoutParams.height;
        int i8 = (int) (f7 - ((i2 - i3) * f5));
        layoutParams.height = i8;
        layoutParams.width = (int) (i8 * f8);
        layoutParams.topMargin = (int) (f3 - ((f3 - f4) * f5));
        if (i7 > i8) {
            LIZIZ = true;
        }
        if (i7 < i8) {
            LIZIZ = false;
        }
        if (!VideoScalingOptSettings.LIZ() || bool == null || f == null || f2 == null) {
            return;
        }
        if (LIZIZ) {
            layoutParams.topMargin += ((int) f2.floatValue()) + ((layoutParams.height - ((int) f.floatValue())) / 2);
        } else {
            if (!bool.booleanValue()) {
                return;
            }
            layoutParams.topMargin += ((int) f2.floatValue()) + ((layoutParams.height - ((int) f.floatValue())) / 2);
        }
    }
}
