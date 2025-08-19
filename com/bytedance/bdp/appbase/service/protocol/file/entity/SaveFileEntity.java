package com.bytedance.bdp.appbase.service.protocol.file.entity;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class SaveFileEntity {

    public static final class Result extends BaseResult {
        public String LIZIZ;
        public String LIZJ;

        public final String getErrorPath() {
            return this.LIZJ;
        }

        public final String getSavedFilePath() {
            return this.LIZIZ;
        }

        @Override // com.bytedance.bdp.appbase.service.protocol.file.entity.BaseResult
        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SaveFileEntity.Result(type=");
            sb.append(this.type);
            sb.append(", savedFilePath='");
            sb.append(this.LIZIZ);
            sb.append("')");
            return StringBuilderCache.release(sb);
        }

        public final void setErrorPath(String str) {
            this.LIZJ = str;
        }

        public final void setSavedFilePath(String str) {
            this.LIZIZ = str;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Result(ResultType type) {
            super(type);
            Intrinsics.checkNotNullParameter(type, "type");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Result(ResultType type, String savedFilePath) {
            this(type);
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(savedFilePath, "savedFilePath");
            this.LIZIZ = savedFilePath;
        }
    }

    public static final class Request {
        public final String filePath;
        public final String tempFilePath;

        public final String component1() {
            return this.filePath;
        }

        public final String component2() {
            return this.tempFilePath;
        }

        public final Request copy(String filePath, String tempFilePath) {
            Intrinsics.checkNotNullParameter(filePath, "filePath");
            Intrinsics.checkNotNullParameter(tempFilePath, "tempFilePath");
            return new Request(filePath, tempFilePath);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Request)) {
                return false;
            }
            Request request = (Request) obj;
            return Intrinsics.areEqual(this.filePath, request.filePath) && Intrinsics.areEqual(this.tempFilePath, request.tempFilePath);
        }

        public int hashCode() {
            return (this.filePath.hashCode() * 31) + this.tempFilePath.hashCode();
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SaveFileEntity.Request(filePath='");
            sb.append(this.filePath);
            sb.append("', tempFilePath=");
            sb.append(this.tempFilePath);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public Request(String filePath, String tempFilePath) {
            Intrinsics.checkNotNullParameter(filePath, "filePath");
            Intrinsics.checkNotNullParameter(tempFilePath, "tempFilePath");
            this.filePath = filePath;
            this.tempFilePath = tempFilePath;
        }
    }
}
