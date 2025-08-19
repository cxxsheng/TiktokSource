package com.bytedance.bdp.appbase.settings.dao;

import X.C492300JCf;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.settings.SettingsModel;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileInputStream;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class BdpSettingsDaoHelper {
    public static final BdpSettingsDaoHelper INSTANCE = new BdpSettingsDaoHelper();

    public final String readSettingTmpFileString(BdpSettingsDao settingsDao) {
        Intrinsics.checkNotNullParameter(settingsDao, "settingsDao");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(settingsDao.getSettingFilePath());
        sb.append(".tmp");
        File file = new File(StringBuilderCache.release(sb));
        LockObject.Companion.getClass();
        LockObject lockObjectLIZ = C492300JCf.LIZ(file);
        if (!lockObjectLIZ.tryLock(200L, false)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("read settingModelTmpFile lock failed: ");
            sb2.append(file.getName());
            BdpLogger.e("BdpSettingsDaoHelper", StringBuilderCache.release(sb2));
            return null;
        }
        try {
            if (!file.exists()) {
                return null;
            }
            return IOUtils.fromInputStream(new FileInputStream(file));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.set1.da.bdp69", "reasettmpfistr", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("BdpSettingsDaoHelper", "readSettingTmpFileString", e);
            return null;
        } finally {
            lockObjectLIZ.unlock();
        }
    }

    public final File createSettingTmpFile(BdpSettingsDao settingsDao, SettingsModel settingsModel) {
        Intrinsics.checkNotNullParameter(settingsDao, "settingsDao");
        if (settingsModel == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(settingsDao.getSettingFilePath());
        sb.append(".tmp");
        File file = new File(StringBuilderCache.release(sb));
        LockObject.Companion.getClass();
        LockObject lockObjectLIZ = C492300JCf.LIZ(file);
        if (!lockObjectLIZ.tryLock(200L, false)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("write settingModelTmpFile lock failed: ");
            sb2.append(file.getName());
            BdpLogger.e("BdpSettingsDaoHelper", StringBuilderCache.release(sb2));
            return null;
        }
        if (file.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
        try {
            try {
                file.createNewFile();
                IOUtils.writeStringToFile(file.getAbsolutePath(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(settingsModel.toJson()), "utf-8");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.app.set1.da.bdp69", "csettmpfi", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("BdpSettingsDaoHelper", "newFile", e);
            }
            return file;
        } finally {
            lockObjectLIZ.unlock();
        }
    }
}
