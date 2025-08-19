package com.bytedance.minigame.webglgame.service.file;

import X.C0J9U;
import X.C2224811Bvg;
import X.C2224821Bvh;
import X.C2224831Bvi;
import X.C2224841Bvj;
import X.C2224851Bvk;
import X.C2225001Bvz;
import X.C2225011Bw0;
import X.C2225021Bw1;
import android.os.ParcelFileDescriptor;
import android.os.SystemClock;
import android.system.Os;
import android.system.OsConstants;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.thread.ThreadPools;
import com.bytedance.minigame.merge.appbase.service.protocol.file.FileService;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.AccessFileEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.BaseResult;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.CopyFileEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.DeleteDirEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.DeleteFileEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.FTruncateEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.FdEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.GetFileInfoEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.MkDirEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.OpenEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ProtocolToAbsPathEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ReadCompressedFileEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ReadDirEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ReadEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ReadFileEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ReadZipEntryEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.RenameFileEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.SaveFileEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.StatFileEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.TruncateEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.UnzipEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.WriteEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.WriteFileEntity;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS535S0200000_10;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class FileServiceImpl extends FileService {
    public static final Companion Companion = new Companion();
    public final Map<String, FileService.FileDescriptorEntity> fdMap;
    public final Map<String, Long> readPositionMap;
    public final Lazy userDirConfig$delegate;
    public final Lazy userDirLimitedSize$delegate;

    public static final class Companion {
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public boolean allocUserDirSpace(long j) {
        return true;
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    private final long getUserDirLimitedSize() {
        return ((Number) this.userDirLimitedSize$delegate.getValue()).longValue();
    }

    public final List<String> getUserDirConfig() {
        Object value = this.userDirConfig$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-userDirConfig>(...)");
        return (List) value;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public long getAvailableUserDirSpace() {
        return getUserDirLimitedSize() - IOUtils.getFileSize(((PathService) getAppContext().getService(PathService.class)).getCurrentContextUserDir());
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public void cleanTempDirAsync() {
        File[] fileArrListFiles;
        File parentFile;
        File currentContextTempDir = ((PathService) getAppContext().getService(PathService.class)).getCurrentContextTempDir();
        if (!currentContextTempDir.exists() || (fileArrListFiles = currentContextTempDir.listFiles()) == null || fileArrListFiles.length == 0 || (parentFile = currentContextTempDir.getParentFile()) == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(currentContextTempDir.getName());
        sb.append("_clean_");
        sb.append(SystemClock.elapsedRealtime());
        final File file = new File(parentFile, StringBuilderCache.release(sb));
        boolean zRenameTo = currentContextTempDir.renameTo(file);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("toFile:");
        sb2.append(file.getAbsoluteFile());
        sb2.append("result:");
        sb2.append(zRenameTo);
        BdpLogger.i("FileServiceImpl", StringBuilderCache.release(sb2));
        if (zRenameTo) {
            C0J9U.LJFF(new Runnable() { // from class: com.bytedance.minigame.webglgame.service.file.FileServiceImpl.cleanTempDirAsync.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        IOUtils.clearDir(file);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.mi.web4.se.fil.FileServiceImpl$cleanTempDirAsync$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("clear temp dir");
                        sb3.append(file.getAbsoluteFile());
                        sb3.append("fail");
                        BdpLogger.e("FileServiceImpl", StringBuilderCache.release(sb3));
                    }
                }
            }, ThreadPools.longIO(), true);
        }
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public BaseResult accessFile(AccessFileEntity.Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return CommandAccessFileHandler.handle(getAppContext(), request);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public BaseResult close(FdEntity.Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return C2224841Bvj.LIZ(getAppContext(), request);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public ProtocolToAbsPathEntity.Result convertProtocolPathToAbsPath(ProtocolToAbsPathEntity.Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return CommandToAbsPathHandler.handle(getAppContext(), request);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public BaseResult copyFile(CopyFileEntity.Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return CommandCopyFileHandler.handle(getAppContext(), request);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public BaseResult deleteDir(DeleteDirEntity.Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return CommandDeleteDirHandler.handle(getAppContext(), request);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public BaseResult deleteFile(DeleteFileEntity.Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return CommandDeleteFileHandler.handle(getAppContext(), request);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public StatFileEntity.Result fstat(FdEntity.Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return C2224851Bvk.LIZ(getAppContext(), request);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public BaseResult ftruncate(FTruncateEntity.Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return C2224831Bvi.LIZ(getAppContext(), request);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public FileService.FileDescriptorEntity getFd(String fd) {
        Intrinsics.checkNotNullParameter(fd, "fd");
        return this.fdMap.get(fd);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public GetFileInfoEntity.Result getFileInfo(GetFileInfoEntity.Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return CommandGetFileInfoHandler.handle(getAppContext(), request);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public BaseResult makeDir(MkDirEntity.Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return CommandMakeDirHandler.handle(getAppContext(), request);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public OpenEntity.Result open(OpenEntity.Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return C2225011Bw0.LIZIZ(getAppContext(), request);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public ReadEntity.Result read(ReadEntity.Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return C2224811Bvg.LIZ(getAppContext(), request);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public ReadCompressedFileEntity.Result readCompressedFile(ReadCompressedFileEntity.Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return C2225001Bvz.LIZ(getAppContext(), request);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public ReadDirEntity.Result readDir(ReadDirEntity.Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return CommandReadDirHandler.handle(getAppContext(), request);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public ReadFileEntity.Result readFile(ReadFileEntity.Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return CommandReadFileHandler.handle(getAppContext(), request);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public ReadZipEntryEntity.Result readZipEntry(ReadZipEntryEntity.Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return CommandReadZipHandler.handle(getAppContext(), request);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public BaseResult renameFile(RenameFileEntity.Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return CommandRenameFileHandler.handle(getAppContext(), request);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public SaveFileEntity.Result saveFile(SaveFileEntity.Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return CommandSaveFileHandler.handle(getAppContext(), request);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public StatFileEntity.Result statFile(StatFileEntity.Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return CommandStatHandler.handle(getAppContext(), request);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public BaseResult truncate(TruncateEntity.Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return C2225021Bw1.LIZ(getAppContext(), request);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public BaseResult unzipFile(UnzipEntity.Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return CommandUnZipHandler.handle(getAppContext(), request);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public WriteEntity.Result write(WriteEntity.Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return C2224821Bvh.LIZ(getAppContext(), request);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public BaseResult writeFile(WriteFileEntity.Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return CommandWriteFileHandler.handle(getAppContext(), request);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public long getReadPosition(String fd) {
        Intrinsics.checkNotNullParameter(fd, "fd");
        Long l = this.readPositionMap.get(fd);
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public boolean isFdReadable(FileDescriptor fd) {
        Intrinsics.checkNotNullParameter(fd, "fd");
        int iFcntlInt = Os.fcntlInt(fd, OsConstants.F_GETFL, 0) & OsConstants.O_ACCMODE;
        if (iFcntlInt != OsConstants.O_RDONLY && iFcntlInt != OsConstants.O_RDWR) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public boolean isFdWritable(FileDescriptor fd) {
        Intrinsics.checkNotNullParameter(fd, "fd");
        int iFcntlInt = Os.fcntlInt(fd, OsConstants.F_GETFL, 0) & OsConstants.O_ACCMODE;
        if (iFcntlInt != OsConstants.O_WRONLY && iFcntlInt != OsConstants.O_RDWR) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public void releaseFd(String fd) throws IOException {
        ParcelFileDescriptor pfd;
        Intrinsics.checkNotNullParameter(fd, "fd");
        FileService.FileDescriptorEntity fileDescriptorEntityRemove = this.fdMap.remove(fd);
        if (fileDescriptorEntityRemove != null && (pfd = fileDescriptorEntityRemove.getPfd()) != null) {
            pfd.close();
        }
        this.readPositionMap.remove(fd);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.fdMap = new LinkedHashMap();
        this.readPositionMap = new LinkedHashMap();
        this.userDirLimitedSize$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new ALambdaS535S0200000_10(appContext, this, 7));
        this.userDirConfig$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(appContext, 348));
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public void putReadPosition(String fd, long j) {
        Intrinsics.checkNotNullParameter(fd, "fd");
        this.readPositionMap.put(fd, Long.valueOf(j));
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.FileService
    public void setFd(String fd, FileService.FileDescriptorEntity fileDescriptorEntity) {
        Intrinsics.checkNotNullParameter(fd, "fd");
        Intrinsics.checkNotNullParameter(fileDescriptorEntity, "fileDescriptorEntity");
        this.fdMap.put(fd, fileDescriptorEntity);
    }
}
