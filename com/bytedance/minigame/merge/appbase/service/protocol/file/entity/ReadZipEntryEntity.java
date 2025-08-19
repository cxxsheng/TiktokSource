package com.bytedance.minigame.merge.appbase.service.protocol.file.entity;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class ReadZipEntryEntity {

    public static final class Result extends BaseResult {
        public JSONObject data;

        public final JSONObject getData() {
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

        public final void setData(JSONObject jSONObject) {
            this.data = jSONObject;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Result(ResultType type) {
            super(type);
            Intrinsics.checkNotNullParameter(type, "type");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Result(ResultType type, JSONObject jSONObject) {
            this(type);
            Intrinsics.checkNotNullParameter(type, "type");
            this.data = jSONObject;
        }
    }

    public static final class Request {
        public final String encoding;
        public final JSONArray entries;
        public final String filePath;
        public final boolean readAllEntries;

        public final String component1() {
            return this.filePath;
        }

        public final String component2() {
            return this.encoding;
        }

        public final JSONArray component3() {
            return this.entries;
        }

        public final boolean component4() {
            return this.readAllEntries;
        }

        public final Request copy(String filePath, String str, JSONArray jSONArray, boolean z) {
            Intrinsics.checkNotNullParameter(filePath, "filePath");
            return new Request(filePath, str, jSONArray, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Request)) {
                return false;
            }
            Request request = (Request) obj;
            return Intrinsics.areEqual(this.filePath, request.filePath) && Intrinsics.areEqual(this.encoding, request.encoding) && Intrinsics.areEqual(this.entries, request.entries) && this.readAllEntries == request.readAllEntries;
        }

        public int hashCode() {
            int iHashCode = this.filePath.hashCode() * 31;
            String str = this.encoding;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            JSONArray jSONArray = this.entries;
            return ((iHashCode2 + (jSONArray != null ? jSONArray.hashCode() : 0)) * 31) + (this.readAllEntries ? 1231 : 1237);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Request(filePath='");
            sb.append(this.filePath);
            sb.append("', encoding='");
            sb.append(this.encoding);
            sb.append("', entries='");
            sb.append(this.encoding);
            sb.append("', readAllEntries='");
            sb.append(this.readAllEntries);
            sb.append("')");
            return StringBuilderCache.release(sb);
        }

        public Request(String filePath, String str, JSONArray jSONArray, boolean z) {
            Intrinsics.checkNotNullParameter(filePath, "filePath");
            this.filePath = filePath;
            this.encoding = str;
            this.entries = jSONArray;
            this.readAllEntries = z;
        }
    }
}
