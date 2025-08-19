package com.bytedance.minigame.nativegame.downloader.config;

import X.AbstractC481060Imz;
import X.C0HG1;
import X.C472390IXq;
import X.C480980Imr;
import X.C481050Imy;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.nativegame.SCBoxIniter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.engine.GameEngineVersion;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.gamemanager.GameInfo;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.paths.ParentDir;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes4.dex */
public class SItemInfo {
    public static final Companion Companion = new Companion();
    public boolean isCommonFile;
    public transient File mPrivatePkgSaveFile;
    public transient File mSaveFile;
    public boolean needAddSuffix;
    public ParentDir parent_dir_type = ParentDir.EXTERNAL_FILES;
    public String sub_dir = "";
    public String filename = "";
    public String md5 = "";
    public GameEngineVersion gameEngineVersion = GameEngineVersion.Unity2019_4_4_LTS;
    public GameInfo gameInfo = new GameInfo();
    public String download_folder = "";
    public String engine_folder = "";

    public static final class Companion {
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ParentDir.values().length];
            try {
                iArr[ParentDir.EXTERNAL_FILES.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.nat.dow.con1.SItemInfo$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ParentDir.EXTERNAL_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.mi.nat.dow.con1.SItemInfo$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ParentDir.INTERNAL_CACHE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.b.mi.nat.dow.con1.SItemInfo$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ParentDir.INTERNAL_FILES.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.b.mi.nat.dow.con1.SItemInfo$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ParentDir.LIBRARY.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.b.mi.nat.dow.con1.SItemInfo$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ParentDir.PACKAGE.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
                CatcherTrace.reportThrowable(e6, "c.b.mi.nat.dow.con1.SItemInfo$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final String getDownload_folder() {
        return this.download_folder;
    }

    public final String getEngine_folder() {
        return this.engine_folder;
    }

    public final String getFilename() {
        return this.filename;
    }

    public final GameEngineVersion getGameEngineVersion() {
        return this.gameEngineVersion;
    }

    public final GameInfo getGameInfo() {
        return this.gameInfo;
    }

    public final String getMd5() {
        return this.md5;
    }

    public final ParentDir getParent_dir_type() {
        return this.parent_dir_type;
    }

    public final String getSub_dir() {
        return this.sub_dir;
    }

    public final boolean isCommonFile() {
        return this.isCommonFile;
    }

    private final void deleteSaveFile() {
        if (exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(saveFile());
        }
    }

    private final boolean exists() {
        return saveFile().exists();
    }

    private final File compatSaveFile() {
        if (!this.needAddSuffix) {
            return saveFile();
        }
        if (this.mPrivatePkgSaveFile == null) {
            this.mPrivatePkgSaveFile = new File(compatSavePath());
        }
        File file = this.mPrivatePkgSaveFile;
        Intrinsics.checkNotNull(file);
        return file;
    }

    private final boolean isNeedHaveSuffix() {
        if (this.isCommonFile || !StringsKt__StringsJVMKt.endsWith$default(this.filename, ".so", false, 2, null) || this.gameEngineVersion != GameEngineVersion.Unity2019_4_4_LTS_Multipack) {
            return false;
        }
        return true;
    }

    private final File saveFile() {
        if (this.mSaveFile == null) {
            this.mSaveFile = new File(savePath());
        }
        File file = this.mSaveFile;
        Intrinsics.checkNotNull(file);
        return file;
    }

    private final String saveFilename() {
        if (isInternalDir()) {
            return this.md5;
        }
        if (TextUtils.isEmpty(this.filename)) {
            return this.md5;
        }
        return this.filename;
    }

    public final boolean checkCommonPkgExists() {
        if (!exists()) {
            return false;
        }
        if (checkMD5Matches()) {
            return true;
        }
        deleteSaveFile();
        return false;
    }

    public final String compatSaveFileName() {
        if (!this.needAddSuffix) {
            return saveFilename();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.md5);
        sb.append(".so");
        return StringBuilderCache.release(sb);
    }

    private final String getPackageStoragePath() {
        if (this.isCommonFile) {
            return C481050Imy.LJIIJ();
        }
        Map<String, AbstractC481060Imz> map = C481050Imy.LIZ;
        return C481050Imy.LJIILIIL(this.gameEngineVersion, this.gameInfo.getAppid(), this.gameInfo.getVersion(), this.gameInfo.getVersionType());
    }

    private final String savePath() {
        Map<String, AbstractC481060Imz> map = C481050Imy.LIZ;
        String strLIZIZ = C481050Imy.LIZIZ(this.gameEngineVersion, this.gameInfo.getAppid(), this.gameInfo.getVersion(), this.gameInfo.getVersionType(), saveFolder(), saveFilename());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("savePath: ");
        sb.append(strLIZIZ);
        BdpLogger.i("SItemInfo", StringBuilderCache.release(sb));
        return strLIZIZ;
    }

    public final boolean checkPrivatePkgExists() {
        if (compatIsExists()) {
            if (compatCheckMD5Matches()) {
                return true;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.filename);
            sb.append(" set needAddSuffix in check md5");
            BdpLogger.i("SItemInfo", StringBuilderCache.release(sb));
            compatDeleteSaveFile();
            return false;
        }
        return checkSpecificFileMd5Matches(new File(C481050Imy.LJIIJ(), saveFilename()));
    }

    public final void compatDeleteSaveFile() {
        if (!this.needAddSuffix) {
            deleteSaveFile();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("compatDeleteSaveFile: ");
        sb.append(this.filename);
        BdpLogger.i("SItemInfo", StringBuilderCache.release(sb));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(compatSaveFile());
    }

    public final boolean compatIsExists() {
        if (!this.needAddSuffix) {
            return exists();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("compatIsExists: ");
        sb.append(this.filename);
        BdpLogger.i("SItemInfo", StringBuilderCache.release(sb));
        return compatSaveFile().exists();
    }

    private final boolean checkMD5Matches() {
        String strSavePath = savePath();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkMD5Matches: ");
        sb.append(strSavePath);
        BdpLogger.i("SItemInfo", StringBuilderCache.release(sb));
        String strLIZ = C0HG1.LIZ(strSavePath);
        boolean zAreEqual = Intrinsics.areEqual(strLIZ, this.md5);
        if (!zAreEqual) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("File ");
            sb2.append(this.filename);
            sb2.append(" md5 ");
            sb2.append(strLIZ);
            sb2.append(", expected ");
            sb2.append(this.md5);
            sb2.append(", failed of check.");
            BdpLogger.e("SItemInfo", StringBuilderCache.release(sb2));
        }
        return zAreEqual;
    }

    public final boolean compatCheckMD5Matches() {
        if (!this.needAddSuffix) {
            return checkMD5Matches();
        }
        String strCompatSavePath = compatSavePath();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("compatCheckMD5Matches: ");
        sb.append(strCompatSavePath);
        BdpLogger.i("SItemInfo", StringBuilderCache.release(sb));
        String strLIZ = C0HG1.LIZ(strCompatSavePath);
        boolean zAreEqual = Intrinsics.areEqual(strLIZ, this.md5);
        if (!zAreEqual) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("File ");
            sb2.append(this.filename);
            sb2.append(" md5 ");
            sb2.append(strLIZ);
            sb2.append(", expected ");
            sb2.append(this.md5);
            sb2.append(", failed of check.");
            BdpLogger.e("SItemInfo", StringBuilderCache.release(sb2));
        }
        return zAreEqual;
    }

    public final String compatSavePath() {
        if (!this.needAddSuffix) {
            return savePath();
        }
        Map<String, AbstractC481060Imz> map = C481050Imy.LIZ;
        String strLIZIZ = C481050Imy.LIZIZ(this.gameEngineVersion, this.gameInfo.getAppid(), this.gameInfo.getVersion(), this.gameInfo.getVersionType(), saveFolder(), compatSaveFileName());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("savePath: ");
        sb.append(strLIZIZ);
        BdpLogger.i("SItemInfo", StringBuilderCache.release(sb));
        return strLIZIZ;
    }

    public final boolean isInternalDir() {
        switch (WhenMappings.$EnumSwitchMapping$0[this.parent_dir_type.ordinal()]) {
            case 1:
            case 2:
                return false;
            case 3:
            case 4:
            case 5:
                return true;
            case 6:
                Map<String, AbstractC481060Imz> map = C481050Imy.LIZ;
                GameEngineVersion gameEngineVersion = this.gameEngineVersion;
                String appId = this.gameInfo.getAppid();
                String version = this.gameInfo.getVersion();
                String versionType = this.gameInfo.getVersionType();
                Intrinsics.checkNotNullParameter(gameEngineVersion, "gameEngineVersion");
                Intrinsics.checkNotNullParameter(appId, "appId");
                Intrinsics.checkNotNullParameter(version, "version");
                Intrinsics.checkNotNullParameter(versionType, "versionType");
                return C481050Imy.LJIIIZ(gameEngineVersion, appId, version, versionType).LJIIIZ();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final String saveFolder() {
        switch (WhenMappings.$EnumSwitchMapping$0[this.parent_dir_type.ordinal()]) {
            case 1:
                Map<String, AbstractC481060Imz> map = C481050Imy.LIZ;
                return C481050Imy.LIZIZ(this.gameEngineVersion, this.gameInfo.getAppid(), this.gameInfo.getVersion(), this.gameInfo.getVersionType(), C481050Imy.LJI(this.gameEngineVersion, this.gameInfo.getAppid(), this.gameInfo.getVersion(), this.gameInfo.getVersionType()), this.sub_dir);
            case 2:
                Map<String, AbstractC481060Imz> map2 = C481050Imy.LIZ;
                return C481050Imy.LIZIZ(this.gameEngineVersion, this.gameInfo.getAppid(), this.gameInfo.getVersion(), this.gameInfo.getVersionType(), C481050Imy.LJFF(this.gameEngineVersion, this.gameInfo.getAppid(), this.gameInfo.getVersion(), this.gameInfo.getVersionType()), this.sub_dir);
            case 3:
                return getPackageStoragePath();
            case 4:
                return getPackageStoragePath();
            case 5:
                return getPackageStoragePath();
            case 6:
                return getPackageStoragePath();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final void setCommonFile(boolean z) {
        this.isCommonFile = z;
    }

    public final void setDownload_folder(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.download_folder = str;
    }

    public final void setEngine_folder(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.engine_folder = str;
    }

    public final void setFilename(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.filename = str;
    }

    public final void setGameEngineVersion(GameEngineVersion gameEngineVersion) {
        Intrinsics.checkNotNullParameter(gameEngineVersion, "<set-?>");
        this.gameEngineVersion = gameEngineVersion;
    }

    public final void setGameInfo(GameInfo gameInfo) {
        Intrinsics.checkNotNullParameter(gameInfo, "<set-?>");
        this.gameInfo = gameInfo;
    }

    public final void setMd5(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.md5 = str;
    }

    public final void setParent_dir_type(ParentDir parentDir) {
        Intrinsics.checkNotNullParameter(parentDir, "<set-?>");
        this.parent_dir_type = parentDir;
    }

    public final void setSub_dir(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sub_dir = str;
    }

    private final boolean checkSpecificFileMd5Matches(File file) {
        if (!file.exists()) {
            return false;
        }
        if (Intrinsics.areEqual(C0HG1.LIZ(file.getAbsolutePath()), this.md5)) {
            SharedPreferences sharedPreferences = C472390IXq.LIZ;
            ArrayList arrayListLIZ = C472390IXq.LIZ(this.md5);
            if (arrayListLIZ != null) {
                Iterator it = arrayListLIZ.iterator();
                while (it.hasNext()) {
                    File file2 = new File((String) it.next());
                    if (file2.exists()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                    }
                }
            }
            SharedPreferences sharedPreferences2 = C472390IXq.LIZ;
            String sourceFileMD5 = this.md5;
            Intrinsics.checkNotNullParameter(sourceFileMD5, "sourceFileMD5");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Calling delete ");
            sb.append(sourceFileMD5);
            sb.append(" all linkPath");
            BdpLogger.i("StarkFileLinksDatabase", StringBuilderCache.release(sb));
            if (C472390IXq.LIZ(sourceFileMD5) != null) {
                ((HashMap) C472390IXq.LIZJ).remove(sourceFileMD5);
                C472390IXq.LIZLLL(sourceFileMD5, null);
            }
            C480980Imr.LJIIJJI(file, compatSaveFile());
            return true;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        return false;
    }

    public void bindGameEngineVersion(GameEngineVersion gameEngineVersion, GameInfo gameInfo) {
        Intrinsics.checkNotNullParameter(gameEngineVersion, "gameEngineVersion");
        Intrinsics.checkNotNullParameter(gameInfo, "gameInfo");
        this.gameEngineVersion = gameEngineVersion;
        this.gameInfo = gameInfo;
        boolean configSwitch = SCBoxIniter.INSTANCE.getConfigSwitch(gameInfo.getAppid());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bindGameEngineVersion: ");
        sb.append(this.filename);
        sb.append(':');
        sb.append(this.md5);
        sb.append(", switch: ");
        sb.append(configSwitch);
        BdpLogger.i("SItemInfo", StringBuilderCache.release(sb));
        if (isNeedHaveSuffix() && configSwitch && !exists()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.filename);
            sb2.append(" set needAddSuffix");
            BdpLogger.i("SItemInfo", StringBuilderCache.release(sb2));
            this.needAddSuffix = true;
        }
    }
}
