package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes16.dex */
public enum DetailLivePreviewStatus implements Parcelable {
    INITIAL,
    LIVE_PREVIEW,
    LIVE_DETAIL;

    public static final Parcelable.Creator<DetailLivePreviewStatus> CREATOR = new C445510HSg(DetailLivePreviewStatus.class);

    DetailLivePreviewStatus(Parcel parcel) {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
    }
}
