package com.ss.android.ugc.aweme.shortvideo.infini;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniScanModel;
import com.ss.android.ugc.aweme.shortvideo.model.EditScanModel;
import com.ss.ugc.aweme.creative.SmartScanModel;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class InfiniScanModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<InfiniScanModel> CREATOR = new Parcelable.Creator<InfiniScanModel>() { // from class: X.0TOV
        @Override // android.os.Parcelable.Creator
        public final InfiniScanModel[] newArray(int i) {
            return new InfiniScanModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final InfiniScanModel createFromParcel(Parcel parcel) {
            HashMap map;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            SmartScanModel smartScanModel = (SmartScanModel) parcel.readParcelable(InfiniScanModel.class.getClassLoader());
            if (parcel.readInt() == 0) {
                map = null;
            } else {
                int i = parcel.readInt();
                map = new HashMap(i);
                for (int i2 = 0; i2 != i; i2++) {
                    map.put(parcel.readString(), parcel.readString());
                }
            }
            return new InfiniScanModel(smartScanModel, map, EditScanModel.CREATOR.createFromParcel(parcel));
        }
    };
    public EditScanModel editScanModel;
    public HashMap<String, String> scanParams;
    public SmartScanModel smartScanModel;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.smartScanModel, i);
        HashMap<String, String> map = this.scanParams;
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
        this.editScanModel.writeToParcel(dest, i);
    }

    public final EditScanModel getEditScanModel() {
        return this.editScanModel;
    }

    public final HashMap<String, String> getScanParams() {
        return this.scanParams;
    }

    public final SmartScanModel getSmartScanModel() {
        return this.smartScanModel;
    }

    public InfiniScanModel() {
        this(new SmartScanModel(false), null, new EditScanModel());
    }

    public final void setScanParams(HashMap<String, String> map) {
        this.scanParams = map;
    }

    public final void setEditScanModel(EditScanModel editScanModel) {
        Intrinsics.checkNotNullParameter(editScanModel, "<set-?>");
        this.editScanModel = editScanModel;
    }

    public final void setSmartScanModel(SmartScanModel smartScanModel) {
        Intrinsics.checkNotNullParameter(smartScanModel, "<set-?>");
        this.smartScanModel = smartScanModel;
    }

    public InfiniScanModel(SmartScanModel smartScanModel, HashMap<String, String> map, EditScanModel editScanModel) {
        Intrinsics.checkNotNullParameter(smartScanModel, "smartScanModel");
        Intrinsics.checkNotNullParameter(editScanModel, "editScanModel");
        this.smartScanModel = smartScanModel;
        this.scanParams = map;
        this.editScanModel = editScanModel;
    }
}
