package com.bytedance.minigame.merge.appbase.service.protocol.file.entity;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class ProtocolToAbsPathEntity {

    public static final class Request {
        public final String protocolPath;

        public final String component1() {
            return this.protocolPath;
        }

        public final Request copy(String protocolPath) {
            Intrinsics.checkNotNullParameter(protocolPath, "protocolPath");
            return new Request(protocolPath);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Request) && Intrinsics.areEqual(this.protocolPath, ((Request) obj).protocolPath);
        }

        public int hashCode() {
            return this.protocolPath.hashCode();
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ProtocolToAbsPathEntity.Request(protocolPath='");
            sb.append(this.protocolPath);
            sb.append("')");
            return StringBuilderCache.release(sb);
        }

        public Request(String protocolPath) {
            Intrinsics.checkNotNullParameter(protocolPath, "protocolPath");
            this.protocolPath = protocolPath;
        }
    }

    public static final class Result {
        public final String absPath;
        public final ResultType type;

        public final ResultType component1() {
            return this.type;
        }

        public final String component2() {
            return this.absPath;
        }

        public final Result copy(ResultType type, String absPath) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(absPath, "absPath");
            return new Result(type, absPath);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Result)) {
                return false;
            }
            Result result = (Result) obj;
            return this.type == result.type && Intrinsics.areEqual(this.absPath, result.absPath);
        }

        public int hashCode() {
            return (this.type.hashCode() * 31) + this.absPath.hashCode();
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ProtocolToAbsPathEntity.Result(type=");
            sb.append(this.type);
            sb.append(", absPath='");
            sb.append(this.absPath);
            sb.append("')");
            return StringBuilderCache.release(sb);
        }

        public Result(ResultType type, String absPath) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(absPath, "absPath");
            this.type = type;
            this.absPath = absPath;
        }
    }
}
