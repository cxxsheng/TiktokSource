package com.bytedance.minigame.merge.appbase.service.protocol.file.entity;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class UnzipEntity {

    public static final class Request {
        public final String targetPath;
        public final String zipFilePath;

        public final String component1() {
            return this.zipFilePath;
        }

        public final String component2() {
            return this.targetPath;
        }

        public final Request copy(String zipFilePath, String targetPath) {
            Intrinsics.checkNotNullParameter(zipFilePath, "zipFilePath");
            Intrinsics.checkNotNullParameter(targetPath, "targetPath");
            return new Request(zipFilePath, targetPath);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Request)) {
                return false;
            }
            Request request = (Request) obj;
            return Intrinsics.areEqual(this.zipFilePath, request.zipFilePath) && Intrinsics.areEqual(this.targetPath, request.targetPath);
        }

        public int hashCode() {
            return (this.zipFilePath.hashCode() * 31) + this.targetPath.hashCode();
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Request(zipFilePath='");
            sb.append(this.zipFilePath);
            sb.append("', targetPath='");
            sb.append(this.targetPath);
            sb.append("')");
            return StringBuilderCache.release(sb);
        }

        public Request(String zipFilePath, String targetPath) {
            Intrinsics.checkNotNullParameter(zipFilePath, "zipFilePath");
            Intrinsics.checkNotNullParameter(targetPath, "targetPath");
            this.zipFilePath = zipFilePath;
            this.targetPath = targetPath;
        }
    }
}
