package com.bytedance.minigame.merge.appbase.service.protocol.file;

import android.os.ParcelFileDescriptor;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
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
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.FileDescriptor;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public abstract class FileService extends ContextService<BdpAppContext> {

    /* loaded from: classes4.dex */
    public static final class Constent {
        public static final Constent INSTANCE = new Constent();
    }

    public abstract BaseResult accessFile(AccessFileEntity.Request request);

    public abstract boolean allocUserDirSpace(long j);

    public abstract void cleanTempDirAsync();

    public abstract BaseResult close(FdEntity.Request request);

    public abstract ProtocolToAbsPathEntity.Result convertProtocolPathToAbsPath(ProtocolToAbsPathEntity.Request request);

    public abstract BaseResult copyFile(CopyFileEntity.Request request);

    public abstract BaseResult deleteDir(DeleteDirEntity.Request request);

    public abstract BaseResult deleteFile(DeleteFileEntity.Request request);

    public abstract StatFileEntity.Result fstat(FdEntity.Request request);

    public abstract BaseResult ftruncate(FTruncateEntity.Request request);

    public abstract long getAvailableUserDirSpace();

    public abstract FileDescriptorEntity getFd(String str);

    public abstract GetFileInfoEntity.Result getFileInfo(GetFileInfoEntity.Request request);

    public abstract long getReadPosition(String str);

    public abstract boolean isFdReadable(FileDescriptor fileDescriptor);

    public abstract boolean isFdWritable(FileDescriptor fileDescriptor);

    public abstract BaseResult makeDir(MkDirEntity.Request request);

    public abstract OpenEntity.Result open(OpenEntity.Request request);

    public abstract void putReadPosition(String str, long j);

    public abstract ReadEntity.Result read(ReadEntity.Request request);

    public abstract ReadCompressedFileEntity.Result readCompressedFile(ReadCompressedFileEntity.Request request);

    public abstract ReadDirEntity.Result readDir(ReadDirEntity.Request request);

    public abstract ReadFileEntity.Result readFile(ReadFileEntity.Request request);

    public abstract ReadZipEntryEntity.Result readZipEntry(ReadZipEntryEntity.Request request);

    public abstract void releaseFd(String str);

    public abstract BaseResult renameFile(RenameFileEntity.Request request);

    public abstract SaveFileEntity.Result saveFile(SaveFileEntity.Request request);

    public abstract void setFd(String str, FileDescriptorEntity fileDescriptorEntity);

    public abstract StatFileEntity.Result statFile(StatFileEntity.Request request);

    public abstract BaseResult truncate(TruncateEntity.Request request);

    public abstract BaseResult unzipFile(UnzipEntity.Request request);

    public abstract WriteEntity.Result write(WriteEntity.Request request);

    public abstract BaseResult writeFile(WriteFileEntity.Request request);

    public static final class FileDescriptorEntity {
        public final String mode;
        public final ParcelFileDescriptor pfd;

        private Object[] getObjects() {
            return new Object[]{this.pfd, this.mode};
        }

        public final FileDescriptorEntity copy(ParcelFileDescriptor pfd, String mode) {
            Intrinsics.checkNotNullParameter(pfd, "pfd");
            Intrinsics.checkNotNullParameter(mode, "mode");
            return new FileDescriptorEntity(pfd, mode);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof FileDescriptorEntity) {
                return CheckNpe.checkEqual(((FileDescriptorEntity) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("FileService$FileDescriptorEntity:%s,%s", getObjects());
        }

        public final String getMode() {
            return this.mode;
        }

        public final ParcelFileDescriptor getPfd() {
            return this.pfd;
        }

        public FileDescriptorEntity(ParcelFileDescriptor pfd, String mode) {
            Intrinsics.checkNotNullParameter(pfd, "pfd");
            Intrinsics.checkNotNullParameter(mode, "mode");
            this.pfd = pfd;
            this.mode = mode;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
