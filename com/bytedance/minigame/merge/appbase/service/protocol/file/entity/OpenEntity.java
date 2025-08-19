package com.bytedance.minigame.merge.appbase.service.protocol.file.entity;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class OpenEntity {

    public static final class Result extends BaseResult {
        public String fd;

        public final String getFd() {
            return this.fd;
        }

        @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.entity.BaseResult
        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("OpenEntity.Result(type=");
            sb.append(this.type);
            sb.append(", fd=");
            sb.append(this.fd);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final void setFd(String str) {
            this.fd = str;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Result(ResultType type) {
            super(type);
            Intrinsics.checkNotNullParameter(type, "type");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Result(ResultType type, String fd) {
            this(type);
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(fd, "fd");
            this.fd = fd;
        }
    }

    public static final class Request {
        public final String filePath;
        public final String flag;

        public final String component1() {
            return this.filePath;
        }

        public final String component2() {
            return this.flag;
        }

        public final Request copy(String filePath, String flag) {
            Intrinsics.checkNotNullParameter(filePath, "filePath");
            Intrinsics.checkNotNullParameter(flag, "flag");
            return new Request(filePath, flag);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Request)) {
                return false;
            }
            Request request = (Request) obj;
            return Intrinsics.areEqual(this.filePath, request.filePath) && Intrinsics.areEqual(this.flag, request.flag);
        }

        public int hashCode() {
            return (this.filePath.hashCode() * 31) + this.flag.hashCode();
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("OpenEntity.Request(filePath='");
            sb.append(this.filePath);
            sb.append("', flag=");
            sb.append(this.flag);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public Request(String filePath, String flag) {
            Intrinsics.checkNotNullParameter(filePath, "filePath");
            Intrinsics.checkNotNullParameter(flag, "flag");
            this.filePath = filePath;
            this.flag = flag;
        }
    }
}
