package com.bytedance.minigame.merge.appbase.service.protocol.file.entity;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class StatFileEntity {

    public static final class Result extends BaseResult {
        public boolean isSingleStat;
        public JSONObject stat;
        public JSONArray stats;

        public final JSONObject getStat() {
            return this.stat;
        }

        public final JSONArray getStats() {
            return this.stats;
        }

        public final boolean isSingleStat() {
            return this.isSingleStat;
        }

        @Override // com.bytedance.minigame.merge.appbase.service.protocol.file.entity.BaseResult
        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("StatFileEntity.Result(type=");
            sb.append(this.type);
            sb.append(", stat=");
            sb.append(this.stat);
            sb.append(", stats=");
            sb.append(this.stats);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final void setSingleStat(boolean z) {
            this.isSingleStat = z;
        }

        public final void setStat(JSONObject jSONObject) {
            this.stat = jSONObject;
        }

        public final void setStats(JSONArray jSONArray) {
            this.stats = jSONArray;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Result(ResultType type) {
            super(type);
            Intrinsics.checkNotNullParameter(type, "type");
            this.isSingleStat = true;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Result(ResultType type, JSONObject stat) {
            this(type);
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(stat, "stat");
            this.stat = stat;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Result(ResultType type, JSONArray stats, boolean z) {
            this(type);
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(stats, "stats");
            this.stats = stats;
            this.isSingleStat = z;
        }
    }

    public static final class Request {
        public final String path;
        public final boolean recursive;

        public final String component1() {
            return this.path;
        }

        public final boolean component2() {
            return this.recursive;
        }

        public final Request copy(String path, boolean z) {
            Intrinsics.checkNotNullParameter(path, "path");
            return new Request(path, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Request)) {
                return false;
            }
            Request request = (Request) obj;
            return Intrinsics.areEqual(this.path, request.path) && this.recursive == request.recursive;
        }

        public int hashCode() {
            return (this.path.hashCode() * 31) + (this.recursive ? 1231 : 1237);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("StatFileEntity.Request(path='");
            sb.append(this.path);
            sb.append("', recursive='");
            sb.append(this.recursive);
            sb.append("')");
            return StringBuilderCache.release(sb);
        }

        public Request(String path, boolean z) {
            Intrinsics.checkNotNullParameter(path, "path");
            this.path = path;
            this.recursive = z;
        }
    }
}
