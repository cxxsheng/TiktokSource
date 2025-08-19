package com.bytedance.minigame.merge.appbase.service.protocol.file.entity;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class TruncateEntity {

    public static final class Request {
        public final String filePath;
        public final long length;

        public final String component1() {
            return this.filePath;
        }

        public final long component2() {
            return this.length;
        }

        public final Request copy(String filePath, long j) {
            Intrinsics.checkNotNullParameter(filePath, "filePath");
            return new Request(filePath, j);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Request)) {
                return false;
            }
            Request request = (Request) obj;
            return Intrinsics.areEqual(this.filePath, request.filePath) && this.length == request.length;
        }

        public int hashCode() {
            int iHashCode = this.filePath.hashCode() * 31;
            long j = this.length;
            return iHashCode + ((int) (j ^ (j >>> 32)));
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Request(filePath='");
            sb.append(this.filePath);
            sb.append("', length='");
            sb.append(this.length);
            sb.append("')");
            return StringBuilderCache.release(sb);
        }

        public Request(String filePath, long j) {
            Intrinsics.checkNotNullParameter(filePath, "filePath");
            this.filePath = filePath;
            this.length = j;
        }
    }
}
