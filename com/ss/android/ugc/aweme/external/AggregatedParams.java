package com.ss.android.ugc.aweme.external;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.external.AggregatedParams;
import com.ss.android.ugc.aweme.external.CommentParams;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class AggregatedParams implements Parcelable {
    public static final Parcelable.Creator<AggregatedParams> CREATOR = new Parcelable.Creator<AggregatedParams>() { // from class: X.1AjA
        @Override // android.os.Parcelable.Creator
        public final AggregatedParams[] newArray(int i) {
            return new AggregatedParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AggregatedParams createFromParcel(Parcel parcel) {
            CommentParams commentParamsCreateFromParcel;
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            LinkedHashMap linkedHashMap = null;
            if (parcel.readInt() == 0) {
                commentParamsCreateFromParcel = null;
            } else {
                commentParamsCreateFromParcel = CommentParams.CREATOR.createFromParcel(parcel);
            }
            CommentParams commentParams = commentParamsCreateFromParcel;
            boolean z2 = false;
            if (parcel.readInt() != 0) {
                int i = parcel.readInt();
                linkedHashMap = new LinkedHashMap(i);
                for (int i2 = 0; i2 != i; i2++) {
                    linkedHashMap.put(parcel.readString(), parcel.readString());
                }
            }
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            if (parcel.readInt() != 0) {
                z2 = true;
            }
            return new AggregatedParams(commentParams, linkedHashMap, z, z2);
        }
    };
    public final boolean addChorusServiceForRecommendation;
    public final CommentParams lunaInsertCommentParams;
    public final Map<String, String> searchLunaMobParam;
    public final boolean useMyProfileGuide;

    public final AggregatedParams copy(CommentParams commentParams, Map<String, String> map, boolean z, boolean z2) {
        return new AggregatedParams(commentParams, map, z, z2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AggregatedParams)) {
            return false;
        }
        AggregatedParams aggregatedParams = (AggregatedParams) obj;
        return Intrinsics.areEqual(this.lunaInsertCommentParams, aggregatedParams.lunaInsertCommentParams) && Intrinsics.areEqual(this.searchLunaMobParam, aggregatedParams.searchLunaMobParam) && this.useMyProfileGuide == aggregatedParams.useMyProfileGuide && this.addChorusServiceForRecommendation == aggregatedParams.addChorusServiceForRecommendation;
    }

    public int hashCode() {
        CommentParams commentParams = this.lunaInsertCommentParams;
        int iHashCode = (commentParams == null ? 0 : commentParams.hashCode()) * 31;
        Map<String, String> map = this.searchLunaMobParam;
        return ((((iHashCode + (map != null ? map.hashCode() : 0)) * 31) + (this.useMyProfileGuide ? 1231 : 1237)) * 31) + (this.addChorusServiceForRecommendation ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AggregatedParams(lunaInsertCommentParams=");
        sb.append(this.lunaInsertCommentParams);
        sb.append(", searchLunaMobParam=");
        sb.append(this.searchLunaMobParam);
        sb.append(", useMyProfileGuide=");
        sb.append(this.useMyProfileGuide);
        sb.append(", addChorusServiceForRecommendation=");
        sb.append(this.addChorusServiceForRecommendation);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        CommentParams commentParams = this.lunaInsertCommentParams;
        if (commentParams == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            commentParams.writeToParcel(dest, i);
        }
        Map<String, String> map = this.searchLunaMobParam;
        if (map == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(map.size());
            for (Map.Entry<String, String> entry : map.entrySet()) {
                dest.writeString(entry.getKey());
                dest.writeString(entry.getValue());
            }
        }
        dest.writeInt(this.useMyProfileGuide ? 1 : 0);
        dest.writeInt(this.addChorusServiceForRecommendation ? 1 : 0);
    }

    public final boolean getAddChorusServiceForRecommendation() {
        return this.addChorusServiceForRecommendation;
    }

    public final CommentParams getLunaInsertCommentParams() {
        return this.lunaInsertCommentParams;
    }

    public final Map<String, String> getSearchLunaMobParam() {
        return this.searchLunaMobParam;
    }

    public final boolean getUseMyProfileGuide() {
        return this.useMyProfileGuide;
    }

    public AggregatedParams() {
        this(null, null, true, true);
    }

    public AggregatedParams(CommentParams commentParams, Map<String, String> map, boolean z, boolean z2) {
        this.lunaInsertCommentParams = commentParams;
        this.searchLunaMobParam = map;
        this.useMyProfileGuide = z;
        this.addChorusServiceForRecommendation = z2;
    }
}
