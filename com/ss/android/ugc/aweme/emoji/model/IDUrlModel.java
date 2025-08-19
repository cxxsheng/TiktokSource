package com.ss.android.ugc.aweme.emoji.model;

import X.C1734790v8U;
import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.model.IDUrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class IDUrlModel implements Parcelable, Serializable {

    @SerializedName("id")
    public long id;

    @SerializedName("static_type")
    public String imageType;

    @SerializedName("static_url")
    public IMUrlModel urlModel;

    /* renamed from: CREATOR, reason: collision with other field name */
    public static final Parcelable.Creator<IDUrlModel> f31CREATOR = new C445510HSg(IDUrlModel.class);
    public static final C1734790v8U CREATOR = new Parcelable.Creator<IDUrlModel>() { // from class: X.0v8U
        @Override // android.os.Parcelable.Creator
        public final IDUrlModel[] newArray(int i) {
            return new IDUrlModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final IDUrlModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new IDUrlModel(parcel);
        }
    };

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public IDUrlModel() {
    }

    public final long getId() {
        return this.id;
    }

    public final String getImageType() {
        return this.imageType;
    }

    public final IMUrlModel getUrlModel() {
        return this.urlModel;
    }

    public final void setId(long j) {
        this.id = j;
    }

    public final void setImageType(String str) {
        this.imageType = str;
    }

    public final void setUrlModel(IMUrlModel iMUrlModel) {
        this.urlModel = iMUrlModel;
    }

    public final void setUrlModel(UrlModel urlModel) {
        this.urlModel = new IMUrlModel(urlModel);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IDUrlModel(Parcel parcel) {
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.id = parcel.readLong();
        this.urlModel = (IMUrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.imageType = parcel.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeLong(this.id);
        dest.writeParcelable(this.urlModel, i);
        dest.writeString(this.imageType);
    }
}
