package com.bytedance.minigame.nativegame.downloader.config;

import X.AbstractC481060Imz;
import X.C481040Imx;
import X.C481050Imy;
import android.system.ErrnoException;
import android.system.Os;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.filesystem.LinkFile;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.paths.ParentDir;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes4.dex */
public class SFileInfo extends SItemInfo implements Comparable<SFileInfo> {
    public int beginOffset;
    public int endOffset;
    public int fileLength;
    public C481040Imx mSymlinkFile;
    public int offsetInFile;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ParentDir.values().length];
            try {
                iArr[ParentDir.LIBRARY.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.nat.dow.con1.SFileInfo$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ParentDir.PACKAGE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.mi.nat.dow.con1.SFileInfo$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ParentDir.EXTERNAL_FILES.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.b.mi.nat.dow.con1.SFileInfo$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ParentDir.EXTERNAL_CACHE.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.b.mi.nat.dow.con1.SFileInfo$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ParentDir.INTERNAL_FILES.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.b.mi.nat.dow.con1.SFileInfo$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ParentDir.INTERNAL_CACHE.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
                CatcherTrace.reportThrowable(e6, "c.b.mi.nat.dow.con1.SFileInfo$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final int getBeginOffset() {
        return this.beginOffset;
    }

    public final int getEndOffset() {
        return this.endOffset;
    }

    public final int getFileLength() {
        return this.fileLength;
    }

    public final int getOffsetInFile() {
        return this.offsetInFile;
    }

    private final C481040Imx getSymlinkFile() {
        if (this.mSymlinkFile == null) {
            this.mSymlinkFile = new C481040Imx(saveFolder(), compatSaveFileName(), targetPath());
        }
        C481040Imx c481040Imx = this.mSymlinkFile;
        Intrinsics.checkNotNull(c481040Imx);
        return c481040Imx;
    }

    public final boolean linkExists() {
        if (isInternalDir()) {
            return getSymlinkFile().LJ();
        }
        return compatIsExists();
    }

    public final String targetPath() {
        Map<String, AbstractC481060Imz> map = C481050Imy.LIZ;
        return C481050Imy.LIZIZ(getGameEngineVersion(), getGameInfo().getAppid(), getGameInfo().getVersion(), getGameInfo().getVersionType(), targetFolder(), getFilename());
    }

    public final boolean createLink() throws IOException, ErrnoException {
        if (!isInternalDir()) {
            return true;
        }
        C481040Imx symlinkFile = getSymlinkFile();
        if (!symlinkFile.LIZLLL().exists()) {
            String str = symlinkFile.LIZLLL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#createLink source file ");
            sb.append(symlinkFile.LIZLLL().getPath());
            sb.append(" not existed");
            BdpLogger.e(str, StringBuilderCache.release(sb));
        } else {
            File parentFile = symlinkFile.LIZJ().getParentFile();
            if (parentFile != null && !parentFile.exists()) {
                parentFile.mkdirs();
            }
            if (!symlinkFile.LJ()) {
                String str2 = symlinkFile.LIZLLL;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("link file links to old path ");
                sb2.append(symlinkFile.LIZJ().getCanonicalPath());
                sb2.append(", delete the link and create new");
                BdpLogger.i(str2, StringBuilderCache.release(sb2));
                File canonicalFile = symlinkFile.LIZJ().getCanonicalFile();
                Intrinsics.checkNotNullExpressionValue(canonicalFile, "linkFile.canonicalFile");
                LinkFile linkFileLIZJ = symlinkFile.LIZJ();
                linkFileLIZJ.delete();
                String name = canonicalFile.getName();
                Intrinsics.checkNotNullExpressionValue(name, "sourceFile.name");
                String path = linkFileLIZJ.getPath();
                Intrinsics.checkNotNullExpressionValue(path, "linkFile.path");
                C481040Imx.LIZIZ(name, path);
                try {
                    String path2 = symlinkFile.LIZLLL().getPath();
                    String str3 = symlinkFile.LIZJ;
                    String str4 = symlinkFile.LIZLLL;
                    String str5 = String.format("Make soft link from %s to %s", Arrays.copyOf(new Object[]{path2, str3}, 2));
                    Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
                    BdpLogger.i(str4, str5);
                    Os.symlink(path2, str3);
                    C481040Imx.LIZ(symlinkFile.LIZIZ, str3);
                    return true;
                } catch (ErrnoException e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.sta.com.fil20.sym", "clin", "android/system/ErrnoException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    String str6 = symlinkFile.LIZLLL;
                    String str7 = String.format("createSoftLink exception, md5=%s not existed, exception=%s", Arrays.copyOf(new Object[]{symlinkFile.LIZIZ, e.toString()}, 2));
                    Intrinsics.checkNotNullExpressionValue(str7, "format(...)");
                    BdpLogger.e(str6, str7);
                }
            } else {
                String str8 = symlinkFile.LIZLLL;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("link file ");
                sb3.append(symlinkFile.LIZJ());
                sb3.append(" already existed");
                BdpLogger.d(str8, StringBuilderCache.release(sb3));
                return true;
            }
        }
        return false;
    }

    private final String targetFolder() {
        switch (WhenMappings.$EnumSwitchMapping$0[getParent_dir_type().ordinal()]) {
            case 1:
                Map<String, AbstractC481060Imz> map = C481050Imy.LIZ;
                String str = C481050Imy.LJIIL(getGameEngineVersion(), getGameInfo().getAppid(), getGameInfo().getVersion(), getGameInfo().getVersionType())[0];
                if (!TextUtils.isEmpty(getEngine_folder()) && !StringsKt__StringsJVMKt.endsWith$default(str, getEngine_folder(), false, 2, null)) {
                    str = String.format("%s/%s", Arrays.copyOf(new Object[]{str, getEngine_folder()}, 2));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                }
                return C481050Imy.LIZIZ(getGameEngineVersion(), getGameInfo().getAppid(), getGameInfo().getVersion(), getGameInfo().getVersionType(), str, getSub_dir());
            case 2:
                Map<String, AbstractC481060Imz> map2 = C481050Imy.LIZ;
                return C481050Imy.LIZIZ(getGameEngineVersion(), getGameInfo().getAppid(), getGameInfo().getVersion(), getGameInfo().getVersionType(), C481050Imy.LJIILIIL(getGameEngineVersion(), getGameInfo().getAppid(), getGameInfo().getVersion(), getGameInfo().getVersionType()), getSub_dir());
            case 3:
                Map<String, AbstractC481060Imz> map3 = C481050Imy.LIZ;
                return C481050Imy.LIZIZ(getGameEngineVersion(), getGameInfo().getAppid(), getGameInfo().getVersion(), getGameInfo().getVersionType(), C481050Imy.LJI(getGameEngineVersion(), getGameInfo().getAppid(), getGameInfo().getVersion(), getGameInfo().getVersionType()), getSub_dir());
            case 4:
                Map<String, AbstractC481060Imz> map4 = C481050Imy.LIZ;
                return C481050Imy.LIZIZ(getGameEngineVersion(), getGameInfo().getAppid(), getGameInfo().getVersion(), getGameInfo().getVersionType(), C481050Imy.LJFF(getGameEngineVersion(), getGameInfo().getAppid(), getGameInfo().getVersion(), getGameInfo().getVersionType()), getSub_dir());
            case 5:
                Map<String, AbstractC481060Imz> map5 = C481050Imy.LIZ;
                return C481050Imy.LIZIZ(getGameEngineVersion(), getGameInfo().getAppid(), getGameInfo().getVersion(), getGameInfo().getVersionType(), C481050Imy.LJII(getGameEngineVersion(), getGameInfo().getAppid(), getGameInfo().getVersion(), getGameInfo().getVersionType()), getSub_dir());
            case 6:
                Map<String, AbstractC481060Imz> map6 = C481050Imy.LIZ;
                return C481050Imy.LIZIZ(getGameEngineVersion(), getGameInfo().getAppid(), getGameInfo().getVersion(), getGameInfo().getVersionType(), C481050Imy.LIZ(getGameEngineVersion(), getGameInfo().getAppid(), getGameInfo().getVersion(), getGameInfo().getVersionType()), getSub_dir());
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final void setBeginOffset(int i) {
        this.beginOffset = i;
    }

    public final void setEndOffset(int i) {
        this.endOffset = i;
    }

    public final void setFileLength(int i) {
        this.fileLength = i;
    }

    public final void setOffsetInFile(int i) {
        this.offsetInFile = i;
    }

    @Override // java.lang.Comparable
    public int compareTo(SFileInfo other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return this.beginOffset - other.beginOffset;
    }
}
