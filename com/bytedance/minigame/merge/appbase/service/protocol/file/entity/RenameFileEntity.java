package com.bytedance.minigame.merge.appbase.service.protocol.file.entity;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class RenameFileEntity {

    public static final class Request {
        public final String newPath;
        public final String oldPath;

        public final String component1() {
            return this.oldPath;
        }

        public final String component2() {
            return this.newPath;
        }

        public final Request copy(String oldPath, String newPath) {
            Intrinsics.checkNotNullParameter(oldPath, "oldPath");
            Intrinsics.checkNotNullParameter(newPath, "newPath");
            return new Request(oldPath, newPath);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Request)) {
                return false;
            }
            Request request = (Request) obj;
            return Intrinsics.areEqual(this.oldPath, request.oldPath) && Intrinsics.areEqual(this.newPath, request.newPath);
        }

        public int hashCode() {
            return (this.oldPath.hashCode() * 31) + this.newPath.hashCode();
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Request(oldPath='");
            sb.append(this.oldPath);
            sb.append("', newPath='");
            sb.append(this.newPath);
            sb.append("')");
            return StringBuilderCache.release(sb);
        }

        public Request(String oldPath, String newPath) {
            Intrinsics.checkNotNullParameter(oldPath, "oldPath");
            Intrinsics.checkNotNullParameter(newPath, "newPath");
            this.oldPath = oldPath;
            this.newPath = newPath;
        }
    }
}
