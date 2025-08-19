package com.ss.android.ugc.aweme.commercialize.search.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class Icon implements Serializable {

    @SerializedName("IconUrlStruct")
    public final IconStruct iconStruct;

    public final Icon copy(IconStruct iconStruct) {
        return new Icon(iconStruct);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Icon) && Intrinsics.areEqual(this.iconStruct, ((Icon) obj).iconStruct);
    }

    public int hashCode() {
        IconStruct iconStruct = this.iconStruct;
        if (iconStruct == null) {
            return 0;
        }
        return iconStruct.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Icon(iconStruct=");
        sb.append(this.iconStruct);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final IconStruct getIconStruct() {
        return this.iconStruct;
    }

    public Icon() {
        this(null);
    }

    public Icon(IconStruct iconStruct) {
        this.iconStruct = iconStruct;
    }
}
