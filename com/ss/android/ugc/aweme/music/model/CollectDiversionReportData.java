package com.ss.android.ugc.aweme.music.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class CollectDiversionReportData implements Serializable {

    @SerializedName("is_musician")
    public boolean isMusician;

    @SerializedName("relation_tag")
    public int relationTag;

    @SerializedName("uid")
    public String toUid = "";

    @SerializedName("total_count")
    public Long totalCollectMusicCount;

    public final int getRelationTag() {
        return this.relationTag;
    }

    public final String getToUid() {
        return this.toUid;
    }

    public final Long getTotalCollectMusicCount() {
        return this.totalCollectMusicCount;
    }

    public final boolean isMusician() {
        return this.isMusician;
    }

    public final void setMusician(boolean z) {
        this.isMusician = z;
    }

    public final void setRelationTag(int i) {
        this.relationTag = i;
    }

    public final void setTotalCollectMusicCount(Long l) {
        this.totalCollectMusicCount = l;
    }

    public final void setToUid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.toUid = str;
    }
}
