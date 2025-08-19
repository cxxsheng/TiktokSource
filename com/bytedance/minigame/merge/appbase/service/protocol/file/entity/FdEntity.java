package com.bytedance.minigame.merge.appbase.service.protocol.file.entity;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class FdEntity {

    public static final class Request {
        public final String fd;

        public final String component1() {
            return this.fd;
        }

        public final Request copy(String fd) {
            Intrinsics.checkNotNullParameter(fd, "fd");
            return new Request(fd);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Request) && Intrinsics.areEqual(this.fd, ((Request) obj).fd);
        }

        public int hashCode() {
            return this.fd.hashCode();
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Request(fd='");
            sb.append(this.fd);
            sb.append("')");
            return StringBuilderCache.release(sb);
        }

        public Request(String fd) {
            Intrinsics.checkNotNullParameter(fd, "fd");
            this.fd = fd;
        }
    }
}
