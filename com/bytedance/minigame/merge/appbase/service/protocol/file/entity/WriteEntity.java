package com.bytedance.minigame.merge.appbase.service.protocol.file.entity;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class WriteEntity {

    public static final class Result extends BaseResult {
        public Long bytesWritten;

        public final Long getBytesWritten() {
            return this.bytesWritten;
        }

        @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.entity.BaseResult
        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Result(type=");
            sb.append(this.type);
            sb.append(", bytesWritten=");
            sb.append(this.bytesWritten);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final void setBytesWritten(Long l) {
            this.bytesWritten = l;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Result(ResultType type) {
            super(type);
            Intrinsics.checkNotNullParameter(type, "type");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Result(ResultType type, long j) {
            this(type);
            Intrinsics.checkNotNullParameter(type, "type");
            this.bytesWritten = Long.valueOf(j);
        }
    }

    public static final class Request {
        public final Object data;
        public final String encoding;
        public final String fd;
        public final Long length;
        public final long offset;

        public final String component1() {
            return this.fd;
        }

        public final Object component2() {
            return this.data;
        }

        public final String component3() {
            return this.encoding;
        }

        public final long component4() {
            return this.offset;
        }

        public final Long component5() {
            return this.length;
        }

        public final Request copy(String fd, Object obj, String encoding, long j, Long l) {
            Intrinsics.checkNotNullParameter(fd, "fd");
            Intrinsics.checkNotNullParameter(encoding, "encoding");
            return new Request(fd, obj, encoding, j, l);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Request)) {
                return false;
            }
            Request request = (Request) obj;
            return Intrinsics.areEqual(this.fd, request.fd) && Intrinsics.areEqual(this.data, request.data) && Intrinsics.areEqual(this.encoding, request.encoding) && this.offset == request.offset && Intrinsics.areEqual(this.length, request.length);
        }

        public int hashCode() {
            int iHashCode = this.fd.hashCode() * 31;
            Object obj = this.data;
            int iHashCode2 = (((iHashCode + (obj == null ? 0 : obj.hashCode())) * 31) + this.encoding.hashCode()) * 31;
            long j = this.offset;
            int i = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
            Long l = this.length;
            return i + (l != null ? l.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Request(fd='");
            sb.append(this.fd);
            sb.append("', data=");
            sb.append(this.data);
            sb.append(", encoding='");
            sb.append(this.encoding);
            sb.append("', offset=");
            sb.append(this.offset);
            sb.append(", length=");
            sb.append(this.length);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public Request(String fd, Object obj, String encoding, long j, Long l) {
            Intrinsics.checkNotNullParameter(fd, "fd");
            Intrinsics.checkNotNullParameter(encoding, "encoding");
            this.fd = fd;
            this.data = obj;
            this.encoding = encoding;
            this.offset = j;
            this.length = l;
        }
    }
}
