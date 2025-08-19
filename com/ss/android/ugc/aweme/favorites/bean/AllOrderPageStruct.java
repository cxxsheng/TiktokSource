package com.ss.android.ugc.aweme.favorites.bean;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class AllOrderPageStruct {
    public final String text;
    public final String url;

    public final AllOrderPageStruct copy(String str, String str2) {
        return new AllOrderPageStruct(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AllOrderPageStruct)) {
            return false;
        }
        AllOrderPageStruct allOrderPageStruct = (AllOrderPageStruct) obj;
        return Intrinsics.areEqual(this.url, allOrderPageStruct.url) && Intrinsics.areEqual(this.text, allOrderPageStruct.text);
    }

    public int hashCode() {
        String str = this.url;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.text;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AllOrderPageStruct(url=");
        sb.append(this.url);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getText() {
        return this.text;
    }

    public final String getUrl() {
        return this.url;
    }

    public AllOrderPageStruct() {
        this(null, null);
    }

    public AllOrderPageStruct(String str, String str2) {
        this.url = str;
        this.text = str2;
    }
}
