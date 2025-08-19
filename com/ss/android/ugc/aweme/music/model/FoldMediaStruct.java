package com.ss.android.ugc.aweme.music.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class FoldMediaStruct {

    @SerializedName("main_media")
    public MDMediaStruct mainMedia;

    @SerializedName("sub_media_list")
    public List<MDMediaStruct> subMediaList;

    public final FoldMediaStruct copy(MDMediaStruct mDMediaStruct, List<MDMediaStruct> list) {
        return new FoldMediaStruct(mDMediaStruct, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FoldMediaStruct)) {
            return false;
        }
        FoldMediaStruct foldMediaStruct = (FoldMediaStruct) obj;
        return Intrinsics.areEqual(this.mainMedia, foldMediaStruct.mainMedia) && Intrinsics.areEqual(this.subMediaList, foldMediaStruct.subMediaList);
    }

    public int hashCode() {
        MDMediaStruct mDMediaStruct = this.mainMedia;
        int iHashCode = (mDMediaStruct == null ? 0 : mDMediaStruct.hashCode()) * 31;
        List<MDMediaStruct> list = this.subMediaList;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FoldMediaStruct(mainMedia=");
        sb.append(this.mainMedia);
        sb.append(", subMediaList=");
        sb.append(this.subMediaList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final MDMediaStruct getMainMedia() {
        return this.mainMedia;
    }

    public final List<MDMediaStruct> getSubMediaList() {
        return this.subMediaList;
    }

    public FoldMediaStruct() {
        this(null, null);
    }

    public final void setMainMedia(MDMediaStruct mDMediaStruct) {
        this.mainMedia = mDMediaStruct;
    }

    public final void setSubMediaList(List<MDMediaStruct> list) {
        this.subMediaList = list;
    }

    public FoldMediaStruct(MDMediaStruct mDMediaStruct, List<MDMediaStruct> list) {
        this.mainMedia = mDMediaStruct;
        this.subMediaList = list;
    }
}
