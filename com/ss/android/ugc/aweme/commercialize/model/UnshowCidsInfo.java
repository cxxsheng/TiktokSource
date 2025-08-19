package com.ss.android.ugc.aweme.commercialize.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes51.dex */
public final class UnshowCidsInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<UnshowCidsInfo> CREATOR = new C445510HSg(UnshowCidsInfo.class);

    @SerializedName("cid")
    public long cid;

    @SerializedName("ratio")
    public int ratio;

    @SerializedName("req_id")
    public String reqId;

    @SerializedName("rit")
    public int rit;

    @SerializedName("time")
    public long time;

    @SerializedName("type")
    public int type;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.cid);
        parcel.writeInt(this.type);
        parcel.writeLong(this.time);
        parcel.writeString(this.reqId);
        parcel.writeInt(this.rit);
        parcel.writeInt(this.ratio);
    }

    public final long getCid() {
        return this.cid;
    }

    public final int getRatio() {
        return this.ratio;
    }

    public final String getReqId() {
        return this.reqId;
    }

    public final int getRit() {
        return this.rit;
    }

    public final long getTime() {
        return this.time;
    }

    public final int getType() {
        return this.type;
    }

    public UnshowCidsInfo() {
        this(0L, -1, System.currentTimeMillis(), "", 0, 0);
    }

    public final JSONObject toJSONObject() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("cid", this.cid);
        jSONObject.put("type", this.type);
        jSONObject.put("time", this.time);
        jSONObject.put("req_id", this.reqId);
        jSONObject.put("rit", this.rit);
        jSONObject.put("ratio", this.ratio);
        return jSONObject;
    }

    public final void setCid(long j) {
        this.cid = j;
    }

    public final void setRatio(int i) {
        this.ratio = i;
    }

    public final void setRit(int i) {
        this.rit = i;
    }

    public final void setTime(long j) {
        this.time = j;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final void setReqId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.reqId = str;
    }

    public UnshowCidsInfo(Parcel parcel) {
        this(0L, -1, System.currentTimeMillis(), "", 0, 0);
        this.cid = parcel.readLong();
        this.type = parcel.readInt();
        this.time = parcel.readLong();
        this.reqId = parcel.readString();
        this.rit = parcel.readInt();
        this.ratio = parcel.readInt();
    }

    public UnshowCidsInfo(long j, int i, long j2, String reqId, int i2, int i3) {
        Intrinsics.checkNotNullParameter(reqId, "reqId");
        this.cid = j;
        this.type = i;
        this.time = j2;
        this.reqId = reqId;
        this.rit = i2;
        this.ratio = i3;
    }
}
