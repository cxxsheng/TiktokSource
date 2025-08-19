package com.bytedance.oscar.api.director;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes2.dex */
public final class AppGraphResponse {
    public int code;
    public Data data;
    public boolean success = true;

    public static final class Data {
        public int id;

        public final int getId() {
            return this.id;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Data(id='");
            sb.append(this.id);
            sb.append("')");
            return StringBuilderCache.release(sb);
        }

        public final void setId(int i) {
            this.id = i;
        }
    }

    public final int getCode() {
        return this.code;
    }

    public final Data getData() {
        return this.data;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AppGraphResponse(code=");
        sb.append(this.code);
        sb.append(", success=");
        sb.append(this.success);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setCode(int i) {
        this.code = i;
    }

    public final void setData(Data data) {
        this.data = data;
    }

    public final void setSuccess(boolean z) {
        this.success = z;
    }
}
