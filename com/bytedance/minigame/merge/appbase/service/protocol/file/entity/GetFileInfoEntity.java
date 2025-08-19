package com.bytedance.minigame.merge.appbase.service.protocol.file.entity;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class GetFileInfoEntity {

    public enum FileType {
        FILE,
        DIR
    }

    public static final class Result extends BaseResult {
        public List<FileInfo> fileInfoList;

        public final List<FileInfo> getFileInfoList() {
            return this.fileInfoList;
        }

        @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.entity.BaseResult
        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("GetFileInfoEntity.Result(type=");
            sb.append(this.type);
            sb.append(", fileInfoList=");
            sb.append(this.fileInfoList);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final void setFileInfoList(List<FileInfo> list) {
            this.fileInfoList = list;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Result(ResultType type) {
            super(type);
            Intrinsics.checkNotNullParameter(type, "type");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Result(ResultType type, List<FileInfo> fileInfoList) {
            this(type);
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(fileInfoList, "fileInfoList");
            this.fileInfoList = fileInfoList;
        }
    }

    public static final class FileInfo {
        public final long createTime;
        public final String digest;
        public final String path;
        public final long size;

        public final String component1() {
            return this.path;
        }

        public final long component2() {
            return this.createTime;
        }

        public final long component3() {
            return this.size;
        }

        public final String component4() {
            return this.digest;
        }

        public final FileInfo copy(String path, long j, long j2, String str) {
            Intrinsics.checkNotNullParameter(path, "path");
            return new FileInfo(path, j, j2, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FileInfo)) {
                return false;
            }
            FileInfo fileInfo = (FileInfo) obj;
            return Intrinsics.areEqual(this.path, fileInfo.path) && this.createTime == fileInfo.createTime && this.size == fileInfo.size && Intrinsics.areEqual(this.digest, fileInfo.digest);
        }

        public int hashCode() {
            int iHashCode = this.path.hashCode() * 31;
            long j = this.createTime;
            int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
            long j2 = this.size;
            int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
            String str = this.digest;
            return i2 + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FileInfo(path='");
            sb.append(this.path);
            sb.append("', createTime=");
            sb.append(this.createTime);
            sb.append(", size=");
            sb.append(this.size);
            sb.append(", digest=");
            sb.append(this.digest);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public FileInfo(String path, long j, long j2, String str) {
            Intrinsics.checkNotNullParameter(path, "path");
            this.path = path;
            this.createTime = j;
            this.size = j2;
            this.digest = str;
        }
    }

    public static final class Request {
        public final String digestAlgorithm;
        public final String filePath;
        public final FileType fileType;

        public final String component1() {
            return this.filePath;
        }

        public final FileType component2() {
            return this.fileType;
        }

        public final String component3() {
            return this.digestAlgorithm;
        }

        public final Request copy(String filePath, FileType fileType, String str) {
            Intrinsics.checkNotNullParameter(filePath, "filePath");
            Intrinsics.checkNotNullParameter(fileType, "fileType");
            return new Request(filePath, fileType, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Request)) {
                return false;
            }
            Request request = (Request) obj;
            return Intrinsics.areEqual(this.filePath, request.filePath) && this.fileType == request.fileType && Intrinsics.areEqual(this.digestAlgorithm, request.digestAlgorithm);
        }

        public int hashCode() {
            int iHashCode = ((this.filePath.hashCode() * 31) + this.fileType.hashCode()) * 31;
            String str = this.digestAlgorithm;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("GetFileInfoEntity.Request(filePath='");
            sb.append(this.filePath);
            sb.append("', fileType=");
            sb.append(this.fileType);
            sb.append(", digestAlgorithm=");
            sb.append(this.digestAlgorithm);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public Request(String filePath, FileType fileType, String str) {
            Intrinsics.checkNotNullParameter(filePath, "filePath");
            Intrinsics.checkNotNullParameter(fileType, "fileType");
            this.filePath = filePath;
            this.fileType = fileType;
            this.digestAlgorithm = str;
        }
    }
}
