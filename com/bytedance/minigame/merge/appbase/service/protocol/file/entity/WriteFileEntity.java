package com.bytedance.minigame.merge.appbase.service.protocol.file.entity;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class WriteFileEntity {

    public static final class Request {
        public final boolean append;
        public final Object data;
        public final String encoding;
        public final String filePath;

        public final String component1() {
            return this.filePath;
        }

        public final Object component2() {
            return this.data;
        }

        public final String component3() {
            return this.encoding;
        }

        public final boolean component4() {
            return this.append;
        }

        public final Request copy(String filePath, Object obj, String encoding, boolean z) {
            Intrinsics.checkNotNullParameter(filePath, "filePath");
            Intrinsics.checkNotNullParameter(encoding, "encoding");
            return new Request(filePath, obj, encoding, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Request)) {
                return false;
            }
            Request request = (Request) obj;
            return Intrinsics.areEqual(this.filePath, request.filePath) && Intrinsics.areEqual(this.data, request.data) && Intrinsics.areEqual(this.encoding, request.encoding) && this.append == request.append;
        }

        public int hashCode() {
            int iHashCode = this.filePath.hashCode() * 31;
            Object obj = this.data;
            return ((((iHashCode + (obj == null ? 0 : obj.hashCode())) * 31) + this.encoding.hashCode()) * 31) + (this.append ? 1231 : 1237);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Request(filePath='");
            sb.append(this.filePath);
            sb.append("', data=");
            sb.append(this.data);
            sb.append(", encoding='");
            sb.append(this.encoding);
            sb.append("', append='");
            sb.append(this.append);
            sb.append("')");
            return StringBuilderCache.release(sb);
        }

        public Request(String filePath, Object obj, String encoding, boolean z) {
            Intrinsics.checkNotNullParameter(filePath, "filePath");
            Intrinsics.checkNotNullParameter(encoding, "encoding");
            this.filePath = filePath;
            this.data = obj;
            this.encoding = encoding;
            this.append = z;
        }
    }
}
