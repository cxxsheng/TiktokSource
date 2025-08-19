package com.ss.android.ugc.aweme.musicdsp;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class MDMusicMedia {

    @SerializedName("pictures")
    public ArrayList<UrlModel> pictures;

    public final MDMusicMedia copy(ArrayList<UrlModel> arrayList) {
        return new MDMusicMedia(arrayList);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MDMusicMedia) && Intrinsics.areEqual(this.pictures, ((MDMusicMedia) obj).pictures);
    }

    public int hashCode() {
        ArrayList<UrlModel> arrayList = this.pictures;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MDMusicMedia(pictures=");
        sb.append(this.pictures);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ArrayList<UrlModel> getPictures() {
        return this.pictures;
    }

    public MDMusicMedia() {
        this(null);
    }

    public final void setPictures(ArrayList<UrlModel> arrayList) {
        this.pictures = arrayList;
    }

    public MDMusicMedia(ArrayList<UrlModel> arrayList) {
        this.pictures = arrayList;
    }
}
