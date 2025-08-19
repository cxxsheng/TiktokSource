package com.ss.android.ugc.aweme.discover.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes22.dex */
public class ChallengeTransform implements Serializable, Parcelable {

    @SerializedName("action")
    public String action;

    @SerializedName("icon")
    public UrlModel iconUrlModel;

    @SerializedName("text")
    public String text;
    public static final Parcelable.Creator<ChallengeTransform> CREATOR = new C445510HSg(ChallengeTransform.class);
    public static final ProtoAdapter<ChallengeTransform> ADAPTER = new ProtobufIconButtonStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.text);
        parcel.writeParcelable(this.iconUrlModel, i);
        parcel.writeString(this.action);
    }

    public ChallengeTransform() {
    }

    public String getAction() {
        return this.action;
    }

    public UrlModel getIconUrlModel() {
        return this.iconUrlModel;
    }

    public String getText() {
        return this.text;
    }

    public void setAction(String str) {
        this.action = str;
    }

    public void setIconUrlModel(UrlModel urlModel) {
        this.iconUrlModel = urlModel;
    }

    public void setText(String str) {
        this.text = str;
    }

    public ChallengeTransform(Parcel parcel) {
        this.text = parcel.readString();
        this.iconUrlModel = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.action = parcel.readString();
    }

    public ChallengeTransform(String str, UrlModel urlModel, String str2) {
        this.text = str;
        this.iconUrlModel = urlModel;
        this.action = str2;
    }
}
