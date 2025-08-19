package com.ss.android.ugc.aweme.commerce.sdk.collection;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class TxtModel implements Serializable {

    @SerializedName("color")
    public String color;

    @SerializedName("format")
    public String txt;

    public final TxtModel copy(String txt, String str) {
        Intrinsics.checkNotNullParameter(txt, "txt");
        return new TxtModel(txt, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TxtModel)) {
            return false;
        }
        TxtModel txtModel = (TxtModel) obj;
        return Intrinsics.areEqual(this.txt, txtModel.txt) && Intrinsics.areEqual(this.color, txtModel.color);
    }

    public int hashCode() {
        int iHashCode = this.txt.hashCode() * 31;
        String str = this.color;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TxtModel(txt=");
        sb.append(this.txt);
        sb.append(", color=");
        sb.append(this.color);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getColor() {
        return this.color;
    }

    public final String getTxt() {
        return this.txt;
    }

    public TxtModel() {
        this("", null);
    }

    public final void setColor(String str) {
        this.color = str;
    }

    public final void setTxt(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.txt = str;
    }

    public TxtModel(String txt, String str) {
        Intrinsics.checkNotNullParameter(txt, "txt");
        this.txt = txt;
        this.color = str;
    }
}
