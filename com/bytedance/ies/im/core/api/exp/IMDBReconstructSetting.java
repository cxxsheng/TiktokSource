package com.bytedance.ies.im.core.api.exp;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.im.core.abtest.IMDBReconstructSettingConfig;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@SettingsKey("im_db_reconstruct_setting")
/* loaded from: classes37.dex */
public final class IMDBReconstructSetting {
    public static final IMDBReconstructSetting INSTANCE = new IMDBReconstructSetting();

    @Group(isDefault = true, value = "对照组")
    public static final IMDBReconstructSettingConfig DEFAULT = new IMDBReconstructSettingConfig(Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL, CollectionsKt__CollectionsKt.arrayListOf("database or disk is full", "disk I/O error", "unknown error (code 14,", "unknown error (code 10,", "unable to open database file (code 14", "database disk image is malformed", "unable to open database file"), CollectionsKt__CollectionsKt.arrayListOf(13, 4874, 11, 14, 10, 4618), 3, 100, 5000, CollectionsKt__CollectionsKt.arrayListOf(13, 4874), 3145728, 86400000, 100, 86400000, 3, 180000, 900000);
    public static final Lazy config$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(32));

    public final IMDBReconstructSettingConfig getDEFAULT() {
        return DEFAULT;
    }

    @JvmStatic
    public static final long getAllowSpResetTime() {
        return INSTANCE.getConfig().getAllowSpResetTime();
    }

    @JvmStatic
    public static final long getDialogInterval() {
        return INSTANCE.getConfig().getDialogInterval();
    }

    @JvmStatic
    public static final long getDialogMaxShowTimes() {
        return INSTANCE.getConfig().getDialogMaxShowTimes();
    }

    @JvmStatic
    public static final long getErrorListMaxSize() {
        return INSTANCE.getConfig().getErrorListMaxSize();
    }

    @JvmStatic
    public static final long getMultipleSize() {
        return INSTANCE.getConfig().getMultipleSize();
    }

    @JvmStatic
    public static final long getReconstructMinFreeSpace() {
        return INSTANCE.getConfig().getReconstructMinFreeSpace();
    }

    @JvmStatic
    public static final long getReconstructTimeNeed() {
        return INSTANCE.getConfig().getReconstructTimeNeed();
    }

    public final IMDBReconstructSettingConfig getConfig() {
        return (IMDBReconstructSettingConfig) config$delegate.getValue();
    }

    public final long getContinueRepairDialogInterval() {
        return getConfig().getContinueRepairDialogInterval();
    }

    public final long getContinueRepairDialogMaxShowTimes() {
        return getConfig().getContinueRepairDialogMaxShowTimes();
    }

    public final long getLongRepairTextShowTime() {
        return getConfig().getLongRepairTextShowTime();
    }

    public final long getLongestRepairTime() {
        return getConfig().getLongestRepairTime();
    }

    @JvmStatic
    public static final List<Integer> getAllowErrorCode() {
        List<Integer> allowErrorCode = INSTANCE.getConfig().getAllowErrorCode();
        if (allowErrorCode == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return allowErrorCode;
    }

    @JvmStatic
    public static final List<String> getAllowErrorList() {
        List<String> allowErrorList = INSTANCE.getConfig().getAllowErrorList();
        if (allowErrorList == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return allowErrorList;
    }

    @JvmStatic
    public static final List<Integer> getDiskFullErrorCode() {
        List<Integer> diskFullErrorCode = INSTANCE.getConfig().getDiskFullErrorCode();
        if (diskFullErrorCode == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return diskFullErrorCode;
    }

    @JvmStatic
    public static final IMDBReconstructSettingConfig getDBReconstructConfig() {
        try {
            IMDBReconstructSettingConfig iMDBReconstructSettingConfig = (IMDBReconstructSettingConfig) PlatformAbility.LIZIZ.getPerfOpt().LIZIZ(true, IMDBReconstructSetting.class, IMDBReconstructSettingConfig.class, DEFAULT);
            if (iMDBReconstructSettingConfig == null) {
                return (IMDBReconstructSettingConfig) SettingsManager.getInstance().getValue("im_db_reconstruct_setting", IMDBReconstructSettingConfig.class);
            }
            return iMDBReconstructSettingConfig;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.i.co.api.exp1.imd9", "gdbrec19con", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
