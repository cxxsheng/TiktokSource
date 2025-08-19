package com.ss.android.ugc.aweme.poi.collect.net;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class CollectEduScheme implements Serializable {

    @SerializedName("gif_btn")
    public final String forDialog;

    @SerializedName("bar")
    public final String forToast;

    public final CollectEduScheme copy(String str, String str2) {
        return new CollectEduScheme(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CollectEduScheme)) {
            return false;
        }
        CollectEduScheme collectEduScheme = (CollectEduScheme) obj;
        return Intrinsics.areEqual(this.forDialog, collectEduScheme.forDialog) && Intrinsics.areEqual(this.forToast, collectEduScheme.forToast);
    }

    public int hashCode() {
        String str = this.forDialog;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.forToast;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CollectEduScheme(forDialog=");
        sb.append(this.forDialog);
        sb.append(", forToast=");
        sb.append(this.forToast);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getForDialog() {
        return this.forDialog;
    }

    public final String getForToast() {
        return this.forToast;
    }

    public CollectEduScheme() {
        this(null, null);
    }

    public CollectEduScheme(String str, String str2) {
        this.forDialog = str;
        this.forToast = str2;
    }
}
