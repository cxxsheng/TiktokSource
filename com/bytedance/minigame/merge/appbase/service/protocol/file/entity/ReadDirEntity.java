package com.bytedance.minigame.merge.appbase.service.protocol.file.entity;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class ReadDirEntity {

    public static final class Result extends BaseResult {
        public List<String> fileList;

        public final List<String> getFileList() {
            return this.fileList;
        }

        @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.entity.BaseResult
        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Result(type=");
            sb.append(this.type);
            sb.append(", fileList=");
            sb.append(this.fileList);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final void setFileList(List<String> list) {
            this.fileList = list;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Result(ResultType type) {
            super(type);
            Intrinsics.checkNotNullParameter(type, "type");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Result(ResultType type, List<String> fileList) {
            this(type);
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(fileList, "fileList");
            this.fileList = fileList;
        }
    }

    public static final class Request {
        public final String dirPath;

        public final String component1() {
            return this.dirPath;
        }

        public final Request copy(String dirPath) {
            Intrinsics.checkNotNullParameter(dirPath, "dirPath");
            return new Request(dirPath);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Request) && Intrinsics.areEqual(this.dirPath, ((Request) obj).dirPath);
        }

        public int hashCode() {
            return this.dirPath.hashCode();
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ReadDirEntity.Request(dirPath='");
            sb.append(this.dirPath);
            sb.append("')");
            return StringBuilderCache.release(sb);
        }

        public Request(String dirPath) {
            Intrinsics.checkNotNullParameter(dirPath, "dirPath");
            this.dirPath = dirPath;
        }
    }
}
