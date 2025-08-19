package com.bytedance.im.core.exp;

import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.mi.IMSdkContext;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ImGroupMemberVersionExp {
    static {
        new ImGroupMemberVersionExp();
    }

    @JvmStatic
    public static final boolean LIZ(IMSdkContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (LIZIZ(context) > 0) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final int LIZIZ(IMSdkContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (context.isPigeon()) {
            return 0;
        }
        ABSettingsManager.LIZ.getClass();
        return ABSettingsManager.LIZIZ(context, "im_group_member_version_exp", 0, false);
    }
}
