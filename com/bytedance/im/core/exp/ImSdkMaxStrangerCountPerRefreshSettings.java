package com.bytedance.im.core.exp;

import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.client.mi.IIMSdkClientInternal;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ImSdkMaxStrangerCountPerRefreshSettings {
    static {
        new ImSdkMaxStrangerCountPerRefreshSettings();
    }

    @JvmStatic
    public static final int getValue(IIMSdkClientInternal context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ABSettingsManager.LIZ.getClass();
        return ABSettingsManager.LIZIZ(context, "im_sdk_max_stranger_count_per_refresh", CameraPositionSearchWaitTime.DEFAULT, true);
    }
}
