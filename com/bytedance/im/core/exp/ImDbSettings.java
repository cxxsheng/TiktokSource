package com.bytedance.im.core.exp;

import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.abtest.IMMsgEncryptedDBSettingConfig;
import com.bytedance.im.core.mi.IMSdkContext;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ImDbSettings {
    static {
        new ImDbSettings();
    }

    @JvmStatic
    public static final IMMsgEncryptedDBSettingConfig LIZ(IMSdkContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ABSettingsManager aBSettingsManager = ABSettingsManager.LIZ;
        IMMsgEncryptedDBSettingConfig iMMsgEncryptedDBSettingConfig = new IMMsgEncryptedDBSettingConfig(false, 104857600L, 3L, 3L);
        aBSettingsManager.getClass();
        return (IMMsgEncryptedDBSettingConfig) ABSettingsManager.LIZLLL(context, "im_db", iMMsgEncryptedDBSettingConfig, true);
    }
}
