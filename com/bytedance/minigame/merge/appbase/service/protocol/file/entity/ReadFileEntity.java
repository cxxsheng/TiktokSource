package com.bytedance.minigame.merge.appbase.service.protocol.file.entity;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class ReadFileEntity {

    public static final class Result extends BaseResult {
        public Object data;

        public final Object getData() {
            return this.data;
        }

        @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.entity.BaseResult
        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Result(type=");
            sb.append(this.type);
            sb.append(", data=");
            sb.append(this.data);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final void setData(Object obj) {
            this.data = obj;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Result(ResultType type) {
            super(type);
            Intrinsics.checkNotNullParameter(type, "type");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Result(ResultType type, Object data) {
            this(type);
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
        }
    }

    public static final class Request {
        public final String encoding;
        public final String filePath;

        public final String component1() {
            return this.filePath;
        }

        public final String component2() {
            return this.encoding;
        }

        public final Request copy(String filePath, String str) {
            Intrinsics.checkNotNullParameter(filePath, "filePath");
            return new Request(filePath, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Request)) {
                return false;
            }
            Request request = (Request) obj;
            return Intrinsics.areEqual(this.filePath, request.filePath) && Intrinsics.areEqual(this.encoding, request.encoding);
        }

        public int hashCode() {
            int iHashCode = this.filePath.hashCode() * 31;
            String str = this.encoding;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Request(filePath='");
            sb.append(this.filePath);
            sb.append("', encoding='");
            sb.append(this.encoding);
            sb.append("')");
            return StringBuilderCache.release(sb);
        }

        public Request(String filePath, String str) {
            Intrinsics.checkNotNullParameter(filePath, "filePath");
            this.filePath = filePath;
            this.encoding = str;
        }
    }
}
