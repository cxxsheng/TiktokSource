package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes40.dex */
public final class AdFeedbackCategoryTag extends AdFeedbackTag {
    public static final Parcelable.Creator<AdFeedbackCategoryTag> CREATOR = new C445510HSg(AdFeedbackCategoryTag.class);

    @SerializedName("sub_text")
    public String subText;

    public AdFeedbackCategoryTag(Parcel parcel) {
        super(parcel);
        this.subText = parcel.readString();
    }

    @Override // com.ss.android.ugc.aweme.feed.model.AdFeedbackTag, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.ss.android.ugc.aweme.feed.model.AdFeedbackTag, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.subText);
    }

    public AdFeedbackCategoryTag() {
    }

    public final String getSubText() {
        return this.subText;
    }

    @Override // com.ss.android.ugc.aweme.feed.model.AdFeedbackTag
    public String getReportName() {
        if (getName() == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("不喜欢");
        sb.append(getName());
        return StringBuilderCache.release(sb);
    }

    public final void setSubText(String str) {
        this.subText = str;
    }
}
