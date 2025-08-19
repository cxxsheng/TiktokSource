package com.bytedance.minigame.merge.appbase.service.protocol.file.entity;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class DeleteDirEntity {

    public static final class Request {
        public final String dirPath;
        public final boolean recursive;

        public final String component1() {
            return this.dirPath;
        }

        public final boolean component2() {
            return this.recursive;
        }

        public final Request copy(String dirPath, boolean z) {
            Intrinsics.checkNotNullParameter(dirPath, "dirPath");
            return new Request(dirPath, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Request)) {
                return false;
            }
            Request request = (Request) obj;
            return Intrinsics.areEqual(this.dirPath, request.dirPath) && this.recursive == request.recursive;
        }

        public int hashCode() {
            return (this.dirPath.hashCode() * 31) + (this.recursive ? 1231 : 1237);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DeleteDirEntity.Request(dirPath='");
            sb.append(this.dirPath);
            sb.append("', recursive=");
            sb.append(this.recursive);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public Request(String dirPath, boolean z) {
            Intrinsics.checkNotNullParameter(dirPath, "dirPath");
            this.dirPath = dirPath;
            this.recursive = z;
        }
    }
}
