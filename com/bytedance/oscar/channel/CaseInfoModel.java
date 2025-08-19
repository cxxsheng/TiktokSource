package com.bytedance.oscar.channel;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes53.dex */
public final class CaseInfoModel {
    public Data data;
    public Boolean success;

    public static final class Data {
        public String anywhereNodeId;

        public final String getAnywhereNodeId() {
            return this.anywhereNodeId;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Data(anywhereNodeId=");
            sb.append(this.anywhereNodeId);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final void setAnywhereNodeId(String str) {
            this.anywhereNodeId = str;
        }
    }

    public final Data getData() {
        return this.data;
    }

    public final Boolean getSuccess() {
        return this.success;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CaseInfoModel(success=");
        sb.append(this.success);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setData(Data data) {
        this.data = data;
    }

    public final void setSuccess(Boolean bool) {
        this.success = bool;
    }
}
