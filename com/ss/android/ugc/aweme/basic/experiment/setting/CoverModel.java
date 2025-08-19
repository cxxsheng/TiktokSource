package com.ss.android.ugc.aweme.basic.experiment.setting;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class CoverModel {

    @SerializedName("cover_string")
    public final String coverString;

    @SerializedName("cover_type")
    public final int coverType;

    @SerializedName("is_strong_cover")
    public final int isStrongCover;

    public final CoverModel copy(String str, int i, int i2) {
        return new CoverModel(str, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CoverModel)) {
            return false;
        }
        CoverModel coverModel = (CoverModel) obj;
        return Intrinsics.areEqual(this.coverString, coverModel.coverString) && this.isStrongCover == coverModel.isStrongCover && this.coverType == coverModel.coverType;
    }

    public int hashCode() {
        String str = this.coverString;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.isStrongCover) * 31) + this.coverType;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoverModel(coverString=");
        sb.append(this.coverString);
        sb.append(", isStrongCover=");
        sb.append(this.isStrongCover);
        sb.append(", coverType=");
        sb.append(this.coverType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCoverString() {
        return this.coverString;
    }

    public final int getCoverType() {
        return this.coverType;
    }

    public final int isStrongCover() {
        return this.isStrongCover;
    }

    public CoverModel() {
        this(null, 0, 0);
    }

    public CoverModel(String str, int i, int i2) {
        this.coverString = str;
        this.isStrongCover = i;
        this.coverType = i2;
    }
}
