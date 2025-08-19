package com.ss.android.ugc.aweme.poi.model.feed;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PoiFeedAwemeResStruct implements Serializable {

    @SerializedName("nothing_todo_desc")
    public final String noVideoDesc;

    public final PoiFeedAwemeResStruct copy(String str) {
        return new PoiFeedAwemeResStruct(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PoiFeedAwemeResStruct) && Intrinsics.areEqual(this.noVideoDesc, ((PoiFeedAwemeResStruct) obj).noVideoDesc);
    }

    public int hashCode() {
        String str = this.noVideoDesc;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiFeedAwemeResStruct(noVideoDesc=");
        sb.append(this.noVideoDesc);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getNoVideoDesc() {
        return this.noVideoDesc;
    }

    public PoiFeedAwemeResStruct(String str) {
        this.noVideoDesc = str;
    }
}
