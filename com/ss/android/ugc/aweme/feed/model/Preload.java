package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import java.io.Serializable;

/* loaded from: classes49.dex */
public class Preload implements Serializable, Parcelable {

    @SerializedName("comment_median_time")
    public double commentMedianTime;

    @SerializedName(UGCMonitor.EVENT_COMMENT)
    public int commentPreload;

    @SerializedName("comment_pro")
    public double commentPro;

    @SerializedName("comment_thres")
    public double commentThres;

    @SerializedName("model_v2")
    public int modelV2;

    @SerializedName("profile_median_time")
    public double profileMedianTime;

    @SerializedName("profile")
    public int profilePreload;

    @SerializedName("profile_pro")
    public double profilePro;

    @SerializedName("profile_thres")
    public double profileThres;
    public static final Parcelable.Creator<Preload> CREATOR = new C445510HSg(Preload.class);
    public static final ProtoAdapter<Preload> ADAPTER = new ProtobufPreloadStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.commentPreload);
        parcel.writeInt(this.profilePreload);
        parcel.writeDouble(this.commentPro);
        parcel.writeDouble(this.profilePro);
        parcel.writeDouble(this.commentThres);
        parcel.writeDouble(this.profileThres);
        parcel.writeDouble(this.commentMedianTime);
        parcel.writeDouble(this.profileMedianTime);
        parcel.writeInt(this.modelV2);
    }

    public Preload() {
        this.commentPreload = -1;
        this.profilePreload = -1;
    }

    public Preload(Parcel parcel) {
        this.commentPreload = -1;
        this.profilePreload = -1;
        this.commentPreload = parcel.readInt();
        this.profilePreload = parcel.readInt();
        this.commentPro = parcel.readDouble();
        this.profilePro = parcel.readDouble();
        this.commentThres = parcel.readDouble();
        this.profileThres = parcel.readDouble();
        this.commentMedianTime = parcel.readDouble();
        this.profileMedianTime = parcel.readDouble();
        this.modelV2 = parcel.readInt();
    }
}
