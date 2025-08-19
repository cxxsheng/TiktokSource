package com.bytedance.ies.sdk.widgets;

/* loaded from: classes34.dex */
public class KVData {
    public Object data;
    public String key;

    public String getKey() {
        return this.key;
    }

    public <T> T getData() {
        T t2 = (T) this.data;
        if (t2 == null) {
            return null;
        }
        return t2;
    }

    public <T> T getData(T t2) {
        return (T) DataCenter.get(this.data, t2);
    }

    public KVData(String str, Object obj) {
        this.key = str;
        this.data = obj;
    }
}
