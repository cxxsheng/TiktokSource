package com.bytedance.android.livesdkapi.minigame;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class ImageModel implements Serializable {

    @SerializedName("url_list")
    public List<String> mUrls;

    public final ImageModel copy(List<String> list) {
        return new ImageModel(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ImageModel) && Intrinsics.areEqual(this.mUrls, ((ImageModel) obj).mUrls);
    }

    public int hashCode() {
        List<String> list = this.mUrls;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageModel(mUrls=");
        sb.append(this.mUrls);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getMUrls() {
        return this.mUrls;
    }

    public ImageModel() {
        this(null);
    }

    public final void setMUrls(List<String> list) {
        this.mUrls = list;
    }

    public ImageModel(List<String> list) {
        this.mUrls = list;
    }
}
