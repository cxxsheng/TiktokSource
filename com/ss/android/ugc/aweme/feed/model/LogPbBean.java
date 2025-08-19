package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.google.gson.internal.LinkedTreeMap;
import com.squareup.wire.ProtoAdapter;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes2.dex */
public class LogPbBean implements Serializable, Parcelable {

    @SerializedName("impr_id")
    public String imprId;

    @SerializedName("log_extra")
    public Map<String, Object> logExtra;

    @SerializedName("stab_extra")
    public StabExtraStruct stabExtra;
    public static final Parcelable.Creator<LogPbBean> CREATOR = new C445510HSg(LogPbBean.class);
    public static final ProtoAdapter<LogPbBean> ADAPTER = new ProtobufLogPbStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.imprId);
        parcel.writeMap(this.logExtra);
        parcel.writeParcelable(this.stabExtra, i);
    }

    public LogPbBean() {
    }

    public Map getExtra() {
        return this.logExtra;
    }

    public String getImprId() {
        return this.imprId;
    }

    public StabExtraStruct getStabExtra() {
        return this.stabExtra;
    }

    public Map logPbToMap() {
        LinkedTreeMap linkedTreeMap = new LinkedTreeMap();
        linkedTreeMap.put("impr_id", this.imprId);
        linkedTreeMap.put("log_extra", this.logExtra);
        return linkedTreeMap;
    }

    public void setExtra(Map map) {
        this.logExtra = map;
    }

    public void setImprId(String str) {
        this.imprId = str;
    }

    public void setStabExtra(StabExtraStruct stabExtraStruct) {
        this.stabExtra = stabExtraStruct;
    }

    public LogPbBean(Parcel parcel) {
        this.imprId = parcel.readString();
        this.logExtra = parcel.readHashMap(LogPbBean.class.getClassLoader());
        this.stabExtra = (StabExtraStruct) parcel.readParcelable(StabExtraStruct.class.getClassLoader());
    }
}
