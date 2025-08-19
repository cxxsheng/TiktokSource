package com.bytedance.im.core.exp;

import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.abtest.IMDBReconstructSettingConfig;
import com.bytedance.im.core.mi.IMSdkContext;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ImDbReconstructSettingSettings {
    static {
        new ImDbReconstructSettingSettings();
    }

    @JvmStatic
    public static final IMDBReconstructSettingConfig LIZ(IMSdkContext context) {
        IMDBReconstructSettingConfig iMDBReconstructSettingConfig;
        Intrinsics.checkNotNullParameter(context, "context");
        if (context.isPigeon()) {
            iMDBReconstructSettingConfig = new IMDBReconstructSettingConfig(Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL, CollectionsKt__CollectionsKt.arrayListOf("database or disk is full", "disk I/O error", "unknown error (code 14,", "unknown error (code 10,", "unable to open database file (code 14", "database disk image is malformed", "unable to open database file"), CollectionsKt__CollectionsKt.arrayListOf(13, 4874, 11, 14, 10, 4618), 3L, 100L, 5000L, CollectionsKt__CollectionsKt.arrayListOf(13, 4874), 3145728L, 86400000L, 100L, 86400000L, 3L, 180000L, 900000L);
            iMDBReconstructSettingConfig.setAllowSpResetTime(3600000L);
            iMDBReconstructSettingConfig.setAllowErrorList(new ArrayList());
            iMDBReconstructSettingConfig.setAllowErrorCode(new ArrayList());
            iMDBReconstructSettingConfig.setDiskFullErrorCode(new ArrayList());
            iMDBReconstructSettingConfig.setReconstructTimeNeed(10L);
        } else {
            iMDBReconstructSettingConfig = new IMDBReconstructSettingConfig(Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL, CollectionsKt__CollectionsKt.arrayListOf("database or disk is full", "disk I/O error", "unknown error (code 14,", "unknown error (code 10,", "unable to open database file (code 14", "database disk image is malformed", "unable to open database file"), CollectionsKt__CollectionsKt.arrayListOf(13, 4874, 11, 14, 10, 4618), 3L, 100L, 5000L, CollectionsKt__CollectionsKt.arrayListOf(13, 4874), 3145728L, 86400000L, 100L, 86400000L, 3L, 180000L, 900000L);
        }
        ABSettingsManager.LIZ.getClass();
        return (IMDBReconstructSettingConfig) ABSettingsManager.LIZLLL(context, "im_db_reconstruct_setting", iMDBReconstructSettingConfig, true);
    }
}
