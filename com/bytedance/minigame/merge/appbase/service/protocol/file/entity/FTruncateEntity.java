package com.bytedance.minigame.merge.appbase.service.protocol.file.entity;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class FTruncateEntity {

    public static final class Request {
        public final String fd;
        public final long length;

        public final String component1() {
            return this.fd;
        }

        public final long component2() {
            return this.length;
        }

        public final Request copy(String fd, long j) {
            Intrinsics.checkNotNullParameter(fd, "fd");
            return new Request(fd, j);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Request)) {
                return false;
            }
            Request request = (Request) obj;
            return Intrinsics.areEqual(this.fd, request.fd) && this.length == request.length;
        }

        public int hashCode() {
            int iHashCode = this.fd.hashCode() * 31;
            long j = this.length;
            return iHashCode + ((int) (j ^ (j >>> 32)));
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Request(fd='");
            sb.append(this.fd);
            sb.append("', length=");
            sb.append(this.length);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public Request(String fd, long j) {
            Intrinsics.checkNotNullParameter(fd, "fd");
            this.fd = fd;
            this.length = j;
        }
    }
}
