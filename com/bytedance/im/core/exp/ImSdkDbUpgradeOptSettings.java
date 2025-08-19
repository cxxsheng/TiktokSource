package com.bytedance.im.core.exp;

import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.client.mi.IIMSdkClientInternal;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ImSdkDbUpgradeOptSettings {
    static {
        new ImSdkDbUpgradeOptSettings();
    }

    @JvmStatic
    public static final boolean LIZ(IIMSdkClientInternal context) {
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z = !context.isPigeon();
        ABSettingsManager.LIZ.getClass();
        return ABSettingsManager.LIZ(context, "im_sdk_db_upgrade_opt", z, false);
    }
}
