package com.tt.miniapp.base.file;

import android.os.SystemClock;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.file.FileService;
import com.bytedance.bdp.appbase.service.protocol.file.entity.AccessFileEntity$Request;
import com.bytedance.bdp.appbase.service.protocol.file.entity.BaseResult;
import com.bytedance.bdp.appbase.service.protocol.file.entity.CopyFileEntity$Request;
import com.bytedance.bdp.appbase.service.protocol.file.entity.DeleteDirEntity$Request;
import com.bytedance.bdp.appbase.service.protocol.file.entity.DeleteFileEntity$Request;
import com.bytedance.bdp.appbase.service.protocol.file.entity.GetFileInfoEntity$Request;
import com.bytedance.bdp.appbase.service.protocol.file.entity.GetFileInfoEntity$Result;
import com.bytedance.bdp.appbase.service.protocol.file.entity.MkDirEntity$Request;
import com.bytedance.bdp.appbase.service.protocol.file.entity.ProtocolToAbsPathEntity$Request;
import com.bytedance.bdp.appbase.service.protocol.file.entity.ProtocolToAbsPathEntity$Result;
import com.bytedance.bdp.appbase.service.protocol.file.entity.ReadDirEntity$Request;
import com.bytedance.bdp.appbase.service.protocol.file.entity.ReadDirEntity$Result;
import com.bytedance.bdp.appbase.service.protocol.file.entity.ReadFileEntity$Request;
import com.bytedance.bdp.appbase.service.protocol.file.entity.ReadFileEntity$Result;
import com.bytedance.bdp.appbase.service.protocol.file.entity.RenameFileEntity$Request;
import com.bytedance.bdp.appbase.service.protocol.file.entity.SaveFileEntity;
import com.bytedance.bdp.appbase.service.protocol.file.entity.StatFileEntity$Request;
import com.bytedance.bdp.appbase.service.protocol.file.entity.StatFileEntity$Result;
import com.bytedance.bdp.appbase.service.protocol.file.entity.TruncateEntity$Request;
import com.bytedance.bdp.appbase.service.protocol.file.entity.UnzipEntity$Request;
import com.bytedance.bdp.appbase.service.protocol.file.entity.WriteFileEntity$Request;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.base.file.handler.CommandAccessFileHandler;
import com.tt.miniapp.base.file.handler.CommandCopyFileHandler;
import com.tt.miniapp.base.file.handler.CommandDeleteDirHandler;
import com.tt.miniapp.base.file.handler.CommandDeleteFileHandler;
import com.tt.miniapp.base.file.handler.CommandGetFileInfoHandler;
import com.tt.miniapp.base.file.handler.CommandMakeDirHandler;
import com.tt.miniapp.base.file.handler.CommandReadDirHandler;
import com.tt.miniapp.base.file.handler.CommandReadFileHandler;
import com.tt.miniapp.base.file.handler.CommandRenameFileHandler;
import com.tt.miniapp.base.file.handler.CommandSaveFileHandler;
import com.tt.miniapp.base.file.handler.CommandStatHandler;
import com.tt.miniapp.base.file.handler.CommandToAbsPathHandler;
import com.tt.miniapp.base.file.handler.CommandTruncateHandler;
import com.tt.miniapp.base.file.handler.CommandUnZipHandler;
import com.tt.miniapp.base.file.handler.CommandWriteFileHandler;
import com.vivo.push.BuildConfig;
import java.io.File;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS535S0200000_10;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class FileServiceImpl extends FileService {
    public static final Companion Companion = new Companion();
    public final Lazy userDirConfig$delegate;
    public final Lazy userDirLimitedSize$delegate;

    public static final class Companion {
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        cleanTempDirAsync();
    }

    private final long getUserDirLimitedSize() {
        return ((Number) this.userDirLimitedSize$delegate.getValue()).longValue();
    }

    public final List<String> getUserDirConfig() {
        Object value = this.userDirConfig$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-userDirConfig>(...)");
        return (List) value;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.file.FileService
    public long getAvailableUserDirSpace() {
        return getUserDirLimitedSize() - IOUtils.getFileSize(((PathService) getAppContext().getService(PathService.class)).getCurrentContextUserDir());
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.file.FileService
    public BaseResult accessFile(AccessFileEntity$Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return CommandAccessFileHandler.handle(getAppContext(), request);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.file.FileService
    public ProtocolToAbsPathEntity$Result convertProtocolPathToAbsPath(ProtocolToAbsPathEntity$Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return CommandToAbsPathHandler.handle(getAppContext(), request);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.file.FileService
    public BaseResult copyFile(CopyFileEntity$Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return CommandCopyFileHandler.handle(getAppContext(), request);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.file.FileService
    public BaseResult deleteDir(DeleteDirEntity$Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return CommandDeleteDirHandler.handle(getAppContext(), request);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.file.FileService
    public BaseResult deleteFile(DeleteFileEntity$Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return CommandDeleteFileHandler.handle(getAppContext(), request);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.file.FileService
    public GetFileInfoEntity$Result getFileInfo(GetFileInfoEntity$Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return CommandGetFileInfoHandler.handle(getAppContext(), request);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.file.FileService
    public BaseResult makeDir(MkDirEntity$Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return CommandMakeDirHandler.handle(getAppContext(), request);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.file.FileService
    public ReadDirEntity$Result readDir(ReadDirEntity$Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return CommandReadDirHandler.handle(getAppContext(), request);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.file.FileService
    public ReadFileEntity$Result readFile(ReadFileEntity$Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return CommandReadFileHandler.handle(getAppContext(), request);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.file.FileService
    public BaseResult renameFile(RenameFileEntity$Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return CommandRenameFileHandler.handle(getAppContext(), request);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.file.FileService
    public SaveFileEntity.Result saveFile(SaveFileEntity.Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return CommandSaveFileHandler.handle(getAppContext(), request);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.file.FileService
    public StatFileEntity$Result statFile(StatFileEntity$Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return CommandStatHandler.handle(getAppContext(), request);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.file.FileService
    public BaseResult truncate(TruncateEntity$Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return CommandTruncateHandler.handle(getAppContext(), request);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.file.FileService
    public BaseResult unzipFile(UnzipEntity$Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return CommandUnZipHandler.handle(getAppContext(), request);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.file.FileService
    public BaseResult writeFile(WriteFileEntity$Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return CommandWriteFileHandler.handle(getAppContext(), request);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.userDirLimitedSize$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new ALambdaS535S0200000_10(appContext, this, 15));
        this.userDirConfig$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(appContext, BuildConfig.VERSION_CODE));
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.file.FileService
    public boolean allocUserDirSpace(long j) {
        if (j + IOUtils.getFileSize(((PathService) getAppContext().getService(PathService.class)).getCurrentContextUserDir()) <= getUserDirLimitedSize()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.file.FileService
    public void cleanTempDirAsync(long j) {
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
        File file = new File(parentFile, StringBuilderCache.release(sb));
        boolean zRenameTo = currentContextTempDir.renameTo(file);
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("toFile:");
            sb2.append(file.getAbsoluteFile());
            sb2.append("result:");
            sb2.append(zRenameTo);
            BdpLogger.d("FileService", StringBuilderCache.release(sb2));
        }
        if (zRenameTo) {
            BdpTask.Builder builder = new BdpTask.Builder();
            builder.onIO();
            builder.runnable(new ALambdaS858S0100000_27(file, 239));
            if (j < 0) {
                j = 0;
            }
            builder.delayedMillis(j);
            builder.start();
        }
    }
}
