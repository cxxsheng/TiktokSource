package com.bytedance.oscar.api.director;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes53.dex */
public final class MrInfo {
    public Data data;

    public static final class Data {
        public String author = "";
        public String type = "";
        public String mrDetailUrl = "";

        public final String getAuthor() {
            return this.author;
        }

        public final String getMrDetailUrl() {
            return this.mrDetailUrl;
        }

        public final String getType() {
            return this.type;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Data(author='");
            sb.append(this.author);
            sb.append("', type='");
            sb.append(this.type);
            sb.append("', mrDetailUrl='");
            sb.append(this.mrDetailUrl);
            sb.append("')");
            return StringBuilderCache.release(sb);
        }

        public final void setAuthor(String str) {
            this.author = str;
        }

        public final void setMrDetailUrl(String str) {
            this.mrDetailUrl = str;
        }

        public final void setType(String str) {
            this.type = str;
        }
    }

    public final Data getData() {
        return this.data;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MrInfo(data=");
        sb.append(this.data);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setData(Data data) {
        this.data = data;
    }
}
