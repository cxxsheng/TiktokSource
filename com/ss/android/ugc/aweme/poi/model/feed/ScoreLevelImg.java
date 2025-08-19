package com.ss.android.ugc.aweme.poi.model.feed;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class ScoreLevelImg implements Serializable {

    @SerializedName("full")
    public final UrlModel full;

    @SerializedName("half")
    public final UrlModel half;

    @SerializedName("none")
    public UrlModel none;

    public final ScoreLevelImg copy(UrlModel urlModel, UrlModel urlModel2, UrlModel urlModel3) {
        return new ScoreLevelImg(urlModel, urlModel2, urlModel3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScoreLevelImg)) {
            return false;
        }
        ScoreLevelImg scoreLevelImg = (ScoreLevelImg) obj;
        return Intrinsics.areEqual(this.none, scoreLevelImg.none) && Intrinsics.areEqual(this.half, scoreLevelImg.half) && Intrinsics.areEqual(this.full, scoreLevelImg.full);
    }

    public int hashCode() {
        UrlModel urlModel = this.none;
        int iHashCode = (urlModel == null ? 0 : urlModel.hashCode()) * 31;
        UrlModel urlModel2 = this.half;
        int iHashCode2 = (iHashCode + (urlModel2 == null ? 0 : urlModel2.hashCode())) * 31;
        UrlModel urlModel3 = this.full;
        return iHashCode2 + (urlModel3 != null ? urlModel3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ScoreLevelImg(none=");
        sb.append(this.none);
        sb.append(", half=");
        sb.append(this.half);
        sb.append(", full=");
        sb.append(this.full);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlModel getFull() {
        return this.full;
    }

    public final UrlModel getHalf() {
        return this.half;
    }

    public final UrlModel getNone() {
        return this.none;
    }

    public ScoreLevelImg() {
        this(null, null, null);
    }

    public final void setNone(UrlModel urlModel) {
        this.none = urlModel;
    }

    public ScoreLevelImg(UrlModel urlModel, UrlModel urlModel2, UrlModel urlModel3) {
        this.none = urlModel;
        this.half = urlModel2;
        this.full = urlModel3;
    }
}
