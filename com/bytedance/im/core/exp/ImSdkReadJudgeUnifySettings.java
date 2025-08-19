package com.bytedance.im.core.exp;

import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.mi.IMSdkContext;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class ImSdkReadJudgeUnifySettings {
    static {
        new ImSdkReadJudgeUnifySettings();
    }

    @JvmStatic
    public static final boolean LIZ(IMSdkContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (context.isPigeon()) {
            ABSettingsManager.LIZ.getClass();
            return ABSettingsManager.LIZ(context, "p_im_sdk_read_judge_unify", false, false);
        }
        return true;
    }
}
