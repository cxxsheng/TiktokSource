package com.ss.android.ugc.aweme.shortvideo.subtitle;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class Highlight implements Serializable, Cloneable {

    @SerializedName("length")
    public int length;

    @SerializedName("start_index")
    public int startIndex;

    @SerializedName("text")
    public String text;

    private Object[] getObjects() {
        return new Object[]{this.text, Integer.valueOf(this.startIndex), Integer.valueOf(this.length)};
    }

    public final Highlight copy(String text, int i, int i2) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new Highlight(text, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Highlight) {
            return CheckNpe.checkEqual(((Highlight) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("Highlight:%s,%s,%s", getObjects());
    }

    public final int getLength() {
        return this.length;
    }

    public final int getStartIndex() {
        return this.startIndex;
    }

    public final String getText() {
        return this.text;
    }

    public Highlight() {
        this("", 0, 0);
    }

    public Object clone() {
        return super.clone();
    }

    public final Highlight deepCopy() {
        return new Highlight(this.text, this.startIndex, this.length);
    }

    public final void setLength(int i) {
        this.length = i;
    }

    public final void setStartIndex(int i) {
        this.startIndex = i;
    }

    public final void setText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.text = str;
    }

    public Highlight(String text, int i, int i2) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
        this.startIndex = i;
        this.length = i2;
    }
}
