package com.ss.android.ugc.aweme.commerce;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class EliteCenter implements Serializable, Parcelable {
    public static final Parcelable.Creator<EliteCenter> CREATOR = new C445510HSg(EliteCenter.class);

    @SerializedName("candidates")
    public final List<EliteCenterCandidate> candidates;

    @SerializedName("recommend_target")
    public final String recommendTarget;

    public final EliteCenter copy(String str, List<EliteCenterCandidate> list) {
        return new EliteCenter(str, list);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EliteCenter)) {
            return false;
        }
        EliteCenter eliteCenter = (EliteCenter) obj;
        return Intrinsics.areEqual(this.recommendTarget, eliteCenter.recommendTarget) && Intrinsics.areEqual(this.candidates, eliteCenter.candidates);
    }

    public int hashCode() {
        String str = this.recommendTarget;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<EliteCenterCandidate> list = this.candidates;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EliteCenter(recommendTarget=");
        sb.append(this.recommendTarget);
        sb.append(", candidates=");
        sb.append(this.candidates);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.recommendTarget);
        parcel.writeTypedList(this.candidates);
    }

    public final List<EliteCenterCandidate> getCandidates() {
        return this.candidates;
    }

    public final String getRecommendTarget() {
        return this.recommendTarget;
    }

    public EliteCenter() {
        this(null, null);
    }

    public EliteCenter(Parcel parcel) {
        this(null, null);
        this.recommendTarget = parcel.readString();
        this.candidates = parcel.createTypedArrayList(EliteCenterCandidate.CREATOR);
    }

    public EliteCenter(String str, List<EliteCenterCandidate> list) {
        this.recommendTarget = str;
        this.candidates = list;
    }
}
