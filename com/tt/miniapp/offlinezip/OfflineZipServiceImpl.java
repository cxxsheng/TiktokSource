package com.tt.miniapp.offlinezip;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.mmkv.KVUtil;
import com.tt.miniapp.offlinezip.IOfflineZipService;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes30.dex */
public final class OfflineZipServiceImpl implements IOfflineZipService {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    @Override // com.tt.miniapp.offlinezip.IOfflineZipService
    public String getDEBUG_FLAG() {
        return IOfflineZipService.DefaultImpls.getDEBUG_FLAG(this);
    }

    @Override // com.tt.miniapp.offlinezip.IOfflineZipService
    public String getEXTERNAL_OFFLINE_PATH() {
        return IOfflineZipService.DefaultImpls.getEXTERNAL_OFFLINE_PATH(this);
    }

    @Override // com.tt.miniapp.offlinezip.IOfflineZipService
    public String getMD5_FILE_SUFFIX() {
        return IOfflineZipService.DefaultImpls.getMD5_FILE_SUFFIX(this);
    }

    @Override // com.tt.miniapp.offlinezip.IOfflineZipService
    public String getVERSION_FILE_NAME() {
        return IOfflineZipService.DefaultImpls.getVERSION_FILE_NAME(this);
    }

    @Override // com.tt.miniapp.offlinezip.IOfflineZipService
    public String getZIP_FILE_SUFFIX() {
        return IOfflineZipService.DefaultImpls.getZIP_FILE_SUFFIX(this);
    }

    @Override // com.tt.miniapp.offlinezip.IOfflineZipService
    public int getInternalOfflineZipVersion(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return KVUtil.getSharedPreferences(context, "offline_zip").getInt("offline_zip_version", 0);
    }

    @Override // com.tt.miniapp.offlinezip.IOfflineZipService
    public void setInternalOfflineZipVersion(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        KVUtil.getSharedPreferences(context, "offline_zip").edit().putInt("offline_zip_version", i).apply();
    }

    @Override // com.tt.miniapp.offlinezip.IOfflineZipService
    public String getSpecifiedOfflineModuleMd5(Context context, String moduleName) {
        String[] list;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        File moduleDir = OfflineZipFileHelper.INSTANCE.getModuleDir(context, moduleName);
        if (moduleDir.exists() && (list = moduleDir.list(new FilenameFilter() { // from class: com.tt.miniapp.offlinezip.OfflineZipServiceImpl$getSpecifiedOfflineModuleMd5$md5Files$1
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String s) {
                Intrinsics.checkNotNullExpressionValue(s, "s");
                return StringsKt__StringsJVMKt.endsWith$default(s, this.this$0.getMD5_FILE_SUFFIX(), false, 2, null);
            }
        })) != null && list.length != 0) {
            String str = list[0];
            Intrinsics.checkNotNullExpressionValue(str, "md5Files[0]");
            return StringsKt__StringsJVMKt.replace$default(str, getMD5_FILE_SUFFIX(), "", false, 4, (Object) null);
        }
        return "";
    }

    @Override // com.tt.miniapp.offlinezip.IOfflineZipService
    public String getSpecifiedOfflineModuleVersion(Context context, String moduleName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        File file = new File(OfflineZipFileHelper.INSTANCE.getModuleDir(context, moduleName), getVERSION_FILE_NAME());
        if (file.exists()) {
            String string = IOUtils.readString(file.getAbsolutePath(), "utf-8");
            Intrinsics.checkNotNullExpressionValue(string, "readString(versionFile.absolutePath, \"utf-8\")");
            return string;
        }
        return "";
    }

    @Override // com.tt.miniapp.offlinezip.IOfflineZipService
    public void setSpecifiedOfflineModuleMd5(String path, String md5) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(md5, "md5");
        File file = new File(path);
        if (file.exists()) {
            File[] fileArrListFiles = file.listFiles(new FilenameFilter() { // from class: com.tt.miniapp.offlinezip.OfflineZipServiceImpl$setSpecifiedOfflineModuleMd5$md5Files$1
                @Override // java.io.FilenameFilter
                public final boolean accept(File file2, String s) {
                    Intrinsics.checkNotNullExpressionValue(s, "s");
                    return StringsKt__StringsJVMKt.endsWith$default(s, this.this$0.getMD5_FILE_SUFFIX(), false, 2, null);
                }
            });
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(md5);
            sb.append(getMD5_FILE_SUFFIX());
            try {
                new File(file, StringBuilderCache.release(sb)).createNewFile();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.off1.off13", "sespe2offmod2md", "java/io/IOException", ProfileManager.VERSION);
                BdpLogger.e("tma_OfflineZipServiceImpl", "setSpecifiedOfflineModuleMd5", e);
            }
        }
    }

    @Override // com.tt.miniapp.offlinezip.IOfflineZipService
    public void setSpecifiedOfflineModuleVersion(String path, String version) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(version, "version");
        File file = new File(path, getVERSION_FILE_NAME());
        try {
            if (!file.exists()) {
                file.createNewFile();
            }
            IOUtils.writeStringToFile(file.getAbsolutePath(), version, "utf-8");
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.off1.off13", "sespe2offmod2ve", "java/io/IOException", ProfileManager.VERSION);
            BdpLogger.e("tma_OfflineZipServiceImpl", "setSpecifiedOfflineModuleVersion", e);
        }
    }

    @Override // com.tt.miniapp.offlinezip.IOfflineZipService
    public boolean isOfflineModuleNeedUpdate(Context context, String moduleName, String md5) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(md5, "md5");
        String specifiedOfflineModuleMd5 = getSpecifiedOfflineModuleMd5(context, moduleName);
        if (!Intrinsics.areEqual(md5, specifiedOfflineModuleMd5) && !Intrinsics.areEqual(getDEBUG_FLAG(), specifiedOfflineModuleMd5)) {
            return true;
        }
        return false;
    }
}
