package com.bytedance.ies.im.core.api.exp;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.im.core.abtest.IMMsgEncryptedDBSettingConfig;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@SettingsKey("im_db")
/* loaded from: classes37.dex */
public final class ImDbEncryptedSetting {
    public static final ImDbEncryptedSetting INSTANCE = new ImDbEncryptedSetting();

    @Group(isDefault = true, value = "对照组")
    public static final IMMsgEncryptedDBSettingConfig DEFAULT = new IMMsgEncryptedDBSettingConfig(false, 104857600, 3, 3);
    public static final Lazy config$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(37));

    public final IMMsgEncryptedDBSettingConfig getDEFAULT() {
        return DEFAULT;
    }

    @JvmStatic
    public static final long getMigrateDbSizeLimit() {
        return INSTANCE.getConfig().getMigrateDbSizeLimit();
    }

    @JvmStatic
    public static final long getMigrateFreeSpaceLimit() {
        return INSTANCE.getConfig().getMigrateFreeSpaceLimit();
    }

    @JvmStatic
    public static final long getMigrateTotalRetryTimes() {
        return INSTANCE.getConfig().getMigrateTotalRetryTimes();
    }

    @JvmStatic
    public static final boolean isAllowDeleteOldMsgDb() {
        return INSTANCE.getConfig().getAllowDeleteOldMsgDb();
    }

    public final IMMsgEncryptedDBSettingConfig getConfig() {
        return (IMMsgEncryptedDBSettingConfig) config$delegate.getValue();
    }

    @JvmStatic
    public static final IMMsgEncryptedDBSettingConfig getEncryptedDBConfig() {
        try {
            return (IMMsgEncryptedDBSettingConfig) SettingsManager.getInstance().getValue("im_db", IMMsgEncryptedDBSettingConfig.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.i.co.api.exp1.imd11", "genc4dbcon", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
