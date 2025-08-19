package com.bytedance.minigame.merge.appbase.service.protocol.file.entity;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class ReadEntity {

    public static final class Result extends BaseResult {
        public byte[] arrayBuffer;
        public Long bytesRead;

        public final byte[] getArrayBuffer() {
            return this.arrayBuffer;
        }

        public final Long getBytesRead() {
            return this.bytesRead;
        }

        @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.entity.BaseResult
        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Result(type=");
            sb.append(this.type);
            sb.append(", bytesRead=");
            sb.append(this.bytesRead);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final void setArrayBuffer(byte[] bArr) {
            this.arrayBuffer = bArr;
        }

        public final void setBytesRead(Long l) {
            this.bytesRead = l;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Result(ResultType type) {
            super(type);
            Intrinsics.checkNotNullParameter(type, "type");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Result(ResultType type, long j, byte[] arrayBuffer) {
            this(type);
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(arrayBuffer, "arrayBuffer");
            this.bytesRead = Long.valueOf(j);
            this.arrayBuffer = arrayBuffer;
        }
    }

    public static final class Request {
        public final String fd;
        public final long length;
        public final long offset;
        public final Long position;

        public final String component1() {
            return this.fd;
        }

        public final long component2() {
            return this.offset;
        }

        public final long component3() {
            return this.length;
        }

        public final Long component4() {
            return this.position;
        }

        public final Request copy(String fd, long j, long j2, Long l) {
            Intrinsics.checkNotNullParameter(fd, "fd");
            return new Request(fd, j, j2, l);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Request)) {
                return false;
            }
            Request request = (Request) obj;
            return Intrinsics.areEqual(this.fd, request.fd) && this.offset == request.offset && this.length == request.length && Intrinsics.areEqual(this.position, request.position);
        }

        public int hashCode() {
            int iHashCode = this.fd.hashCode() * 31;
            long j = this.offset;
            int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
            long j2 = this.length;
            int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
            Long l = this.position;
            return i2 + (l == null ? 0 : l.hashCode());
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Request(fd='");
            sb.append(this.fd);
            sb.append("', offset=");
            sb.append(this.offset);
            sb.append(", length=");
            sb.append(this.length);
            sb.append(", position=");
            sb.append(this.position);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public Request(String fd, long j, long j2, Long l) {
            Intrinsics.checkNotNullParameter(fd, "fd");
            this.fd = fd;
            this.offset = j;
            this.length = j2;
            this.position = l;
        }
    }
}
