package com.ss.android.ugc.aweme.feed.model.live.vs;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes12.dex */
public class MarkDetail implements Parcelable {
    public static final Parcelable.Creator<MarkDetail> CREATOR = new C445510HSg(MarkDetail.class);

    @SerializedName("item_mark_list_v1")
    public List<String> itemMarkList1;

    @SerializedName("item_mark_list_v2")
    public List<String> item_MarkList2;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeStringList(this.itemMarkList1);
        parcel.writeStringList(this.item_MarkList2);
    }

    public MarkDetail() {
    }

    public MarkDetail(Parcel parcel) {
        this.itemMarkList1 = parcel.createStringArrayList();
        this.item_MarkList2 = parcel.createStringArrayList();
    }
}
