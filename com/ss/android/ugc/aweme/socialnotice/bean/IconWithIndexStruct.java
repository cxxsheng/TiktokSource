package com.ss.android.ugc.aweme.socialnotice.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class IconWithIndexStruct implements Serializable {

    @SerializedName("icon")
    public final UrlModel icon;

    @SerializedName("index")
    public final Integer index;

    public final IconWithIndexStruct copy(Integer num, UrlModel urlModel) {
        return new IconWithIndexStruct(num, urlModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IconWithIndexStruct)) {
            return false;
        }
        IconWithIndexStruct iconWithIndexStruct = (IconWithIndexStruct) obj;
        return Intrinsics.areEqual(this.index, iconWithIndexStruct.index) && Intrinsics.areEqual(this.icon, iconWithIndexStruct.icon);
    }

    public int hashCode() {
        Integer num = this.index;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        UrlModel urlModel = this.icon;
        return iHashCode + (urlModel != null ? urlModel.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IconWithIndexStruct(index=");
        sb.append(this.index);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlModel getIcon() {
        return this.icon;
    }

    public final Integer getIndex() {
        return this.index;
    }

    public IconWithIndexStruct(Integer num, UrlModel urlModel) {
        this.index = num;
        this.icon = urlModel;
    }
}
