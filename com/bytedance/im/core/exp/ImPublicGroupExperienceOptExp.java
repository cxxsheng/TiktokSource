package com.bytedance.im.core.exp;

import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.mi.IMSdkContext;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ImPublicGroupExperienceOptExp {
    static {
        new ImPublicGroupExperienceOptExp();
    }

    @JvmStatic
    public static final boolean LIZ(IMSdkContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (context.isPigeon()) {
            return false;
        }
        ABSettingsManager.LIZ.getClass();
        if (ABSettingsManager.LIZIZ(context, "im_public_group_experience_opt", 0, false) <= 0) {
            return false;
        }
        return true;
    }
}
