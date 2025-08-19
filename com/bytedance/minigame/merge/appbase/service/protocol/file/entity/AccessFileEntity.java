package com.bytedance.minigame.merge.appbase.service.protocol.file.entity;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class AccessFileEntity {

    public static final class Request {
        public final String filePath;

        public final String component1() {
            return this.filePath;
        }

        public final Request copy(String filePath) {
            Intrinsics.checkNotNullParameter(filePath, "filePath");
            return new Request(filePath);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Request) && Intrinsics.areEqual(this.filePath, ((Request) obj).filePath);
        }

        public int hashCode() {
            return this.filePath.hashCode();
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AccessFileEntity.Request(filePath='");
            sb.append(this.filePath);
            sb.append("')");
            return StringBuilderCache.release(sb);
        }

        public Request(String filePath) {
            Intrinsics.checkNotNullParameter(filePath, "filePath");
            this.filePath = filePath;
        }
    }
}
