package com.bytedance.android.shopping.verse.api;

import X.C01XF;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.tt.miniapphost.AppbrandHostConstants;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class VerseSocketMessage {
    public static final C01XF Companion = new Object() { // from class: X.01XF
    };

    @SerializedName("code")
    public final Integer code;

    @SerializedName("data")
    public final Object data;

    @SerializedName("key")
    public final String key;

    @SerializedName("msg")
    public final String msg;

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public final String path;

    public final VerseSocketMessage copy(String str, String str2, Integer num, String str3, Object obj) {
        return new VerseSocketMessage(str, str2, num, str3, obj);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VerseSocketMessage)) {
            return false;
        }
        VerseSocketMessage verseSocketMessage = (VerseSocketMessage) obj;
        return Intrinsics.areEqual(this.key, verseSocketMessage.key) && Intrinsics.areEqual(this.path, verseSocketMessage.path) && Intrinsics.areEqual(this.code, verseSocketMessage.code) && Intrinsics.areEqual(this.msg, verseSocketMessage.msg) && Intrinsics.areEqual(this.data, verseSocketMessage.data);
    }

    public int hashCode() {
        String str = this.key;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.path;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.code;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.msg;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Object obj = this.data;
        return iHashCode4 + (obj != null ? obj.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VerseSocketMessage(key=");
        sb.append(this.key);
        sb.append(", path=");
        sb.append(this.path);
        sb.append(", code=");
        sb.append(this.code);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getCode() {
        return this.code;
    }

    public final Object getData() {
        return this.data;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final String getPath() {
        return this.path;
    }

    public VerseSocketMessage(String str, String str2, Integer num, String str3, Object obj) {
        this.key = str;
        this.path = str2;
        this.code = num;
        this.msg = str3;
        this.data = obj;
    }
}
