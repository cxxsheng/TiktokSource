package com.ss.android.ugc.aweme.music.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class LunaDiversionStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<LunaDiversionStruct> CREATOR = new C445510HSg(LunaDiversionStruct.class);

    @SerializedName("artist_id")
    public String artistId;
    public HashMap<String, LunaDiversionBtnStruct> lunaDiversionBtnMap;

    @SerializedName("luna_diversion_btn")
    public List<LunaDiversionBtnStruct> lunaDiversionBtns;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.artistId);
        parcel.writeTypedList(this.lunaDiversionBtns);
        parcel.writeMap(this.lunaDiversionBtnMap);
    }

    public LunaDiversionStruct() {
    }

    public final String getArtistId() {
        return this.artistId;
    }

    public final List<LunaDiversionBtnStruct> getLunaDiversionBtns() {
        return this.lunaDiversionBtns;
    }

    public final HashMap<String, LunaDiversionBtnStruct> getLunaDiversionBtnMap() {
        if (this.lunaDiversionBtnMap == null && this.lunaDiversionBtns != null) {
            this.lunaDiversionBtnMap = new HashMap<>();
            List<LunaDiversionBtnStruct> list = this.lunaDiversionBtns;
            Intrinsics.checkNotNull(list);
            for (LunaDiversionBtnStruct lunaDiversionBtnStruct : list) {
                HashMap<String, LunaDiversionBtnStruct> map = this.lunaDiversionBtnMap;
                Intrinsics.checkNotNull(map);
                map.put(lunaDiversionBtnStruct.getBtnKey(), lunaDiversionBtnStruct);
            }
        }
        return this.lunaDiversionBtnMap;
    }

    public final void setArtistId(String str) {
        this.artistId = str;
    }

    public final void setLunaDiversionBtns(List<LunaDiversionBtnStruct> list) {
        this.lunaDiversionBtns = list;
    }

    public LunaDiversionStruct(Parcel parcel) {
        this.artistId = parcel.readString();
        this.lunaDiversionBtns = parcel.createTypedArrayList(LunaDiversionBtnStruct.CREATOR);
        this.lunaDiversionBtnMap = parcel.readHashMap(LunaDiversionStruct.class.getClassLoader());
    }
}
