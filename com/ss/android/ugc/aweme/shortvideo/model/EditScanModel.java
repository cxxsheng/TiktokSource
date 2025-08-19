package com.ss.android.ugc.aweme.shortvideo.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.services.external.ScanResultCrop;
import com.ss.ugc.aweme.creative.ScanObjectModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class EditScanModel extends ScanObjectModel {
    public static final Parcelable.Creator<EditScanModel> CREATOR = new Creator();

    @SerializedName("scan_crops")
    public List<ScanResultCrop> scanCrops;

    @SerializedName("scan_id")
    public String scanId;

    @SerializedName("scan_tos_id")
    public String srcImageTosId;

    @Override // com.ss.ugc.aweme.creative.ScanObjectModel, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final List<ScanResultCrop> getScanCrops() {
        return this.scanCrops;
    }

    public final String getScanId() {
        return this.scanId;
    }

    public final String getSrcImageTosId() {
        return this.srcImageTosId;
    }

    public EditScanModel() {
        super(null, null);
        this.scanId = "";
        this.srcImageTosId = "";
    }

    public static final class Creator implements Parcelable.Creator<EditScanModel> {
        @Override // android.os.Parcelable.Creator
        public final EditScanModel[] newArray(int i) {
            return new EditScanModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final EditScanModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new EditScanModel();
        }
    }

    public final void setScanCrops(List<ScanResultCrop> list) {
        this.scanCrops = list;
    }

    public final void setScanId(String str) {
        this.scanId = str;
    }

    public final void setSrcImageTosId(String str) {
        this.srcImageTosId = str;
    }
}
