package com.ss.android.ugc.aweme.feed.model.search;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchData implements Serializable, Parcelable {
    public static final Parcelable.Creator<SearchData> CREATOR = new C445510HSg(SearchData.class);
    public String innerReRankImplId;
    public LogPbBean innerReRankLogPbBean;
    public String innerReRankLogPbStr;
    public String innerReRankSearchId;
    public boolean isMixAdVideo;
    public boolean isSingleRange;
    public boolean removeSearchResultIdFromExtra;
    public String searchResultId;
    public boolean shouldShowGestureGuide;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.searchResultId);
        parcel.writeString(this.innerReRankSearchId);
        parcel.writeString(this.innerReRankImplId);
        parcel.writeParcelable(this.innerReRankLogPbBean, i);
        parcel.writeString(this.innerReRankLogPbStr);
        parcel.writeByte(this.shouldShowGestureGuide ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isMixAdVideo ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.removeSearchResultIdFromExtra ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isSingleRange ? (byte) 1 : (byte) 0);
    }

    public final String getInnerReRankImplId() {
        return this.innerReRankImplId;
    }

    public final LogPbBean getInnerReRankLogPbBean() {
        return this.innerReRankLogPbBean;
    }

    public final String getInnerReRankLogPbStr() {
        return this.innerReRankLogPbStr;
    }

    public final String getInnerReRankSearchId() {
        return this.innerReRankSearchId;
    }

    public final boolean getRemoveSearchResultIdFromExtra() {
        return this.removeSearchResultIdFromExtra;
    }

    public final String getSearchResultId() {
        return this.searchResultId;
    }

    public final boolean getShouldShowGestureGuide() {
        return this.shouldShowGestureGuide;
    }

    public final boolean isMixAdVideo() {
        return this.isMixAdVideo;
    }

    public final boolean isSingleRange() {
        return this.isSingleRange;
    }

    public SearchData() {
        this.innerReRankLogPbBean = new LogPbBean();
    }

    public final void setInnerReRankImplId(String str) {
        this.innerReRankImplId = str;
    }

    public final void setInnerReRankLogPbStr(String str) {
        this.innerReRankLogPbStr = str;
    }

    public final void setInnerReRankSearchId(String str) {
        this.innerReRankSearchId = str;
    }

    public final void setMixAdVideo(boolean z) {
        this.isMixAdVideo = z;
    }

    public final void setRemoveSearchResultIdFromExtra(boolean z) {
        this.removeSearchResultIdFromExtra = z;
    }

    public final void setSearchResultId(String str) {
        this.searchResultId = str;
    }

    public final void setShouldShowGestureGuide(boolean z) {
        this.shouldShowGestureGuide = z;
    }

    public final void setSingleRange(boolean z) {
        this.isSingleRange = z;
    }

    public final void setInnerReRankLogPbBean(LogPbBean logPbBean) {
        Intrinsics.checkNotNullParameter(logPbBean, "<set-?>");
        this.innerReRankLogPbBean = logPbBean;
    }

    public SearchData(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        this.innerReRankLogPbBean = new LogPbBean();
        this.searchResultId = parcel.readString();
        this.innerReRankSearchId = parcel.readString();
        this.innerReRankImplId = parcel.readString();
        this.innerReRankLogPbBean = (LogPbBean) parcel.readParcelable(LogPbBean.class.getClassLoader());
        this.innerReRankLogPbStr = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.shouldShowGestureGuide = z;
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.isMixAdVideo = z2;
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.removeSearchResultIdFromExtra = z3;
        this.isSingleRange = parcel.readByte() != 0;
    }
}
