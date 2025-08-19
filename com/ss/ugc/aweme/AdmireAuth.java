package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import java.io.Serializable;

/* loaded from: classes18.dex */
public final class AdmireAuth implements Serializable, Parcelable {
    public static final long serialVersionUID = 0;

    @SerializedName("admire_button")
    public int admireButton;

    @SerializedName("author_can_admire")
    public int authorCanAdmire;

    @SerializedName("exit_admire_in_aweme_post")
    public int exitAdmireInAwemePost;

    @SerializedName("is_admire")
    public int isAdmire;

    @SerializedName("is_click_admire_icon_recently")
    public int isClickAdmireIconRecently;

    @SerializedName("is_fifty_admire_author_stable_fans")
    public int isFiftyAdmireAuthorStableFans;

    @SerializedName("is_iron_fans_in_aweme_post")
    public int isIronFansInAwemePost;

    @SerializedName("is_show_admire_button")
    public int isShowAdmireButton;

    @SerializedName("is_show_admire_tab")
    public int isShowAdmireTab;
    public static final Parcelable.Creator<AdmireAuth> CREATOR = new C445510HSg(AdmireAuth.class);
    public static final ProtoAdapter<AdmireAuth> ADAPTER = new ProtobufAdmireAuthV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.isShowAdmireTab);
        parcel.writeInt(this.isShowAdmireButton);
        parcel.writeInt(this.admireButton);
        parcel.writeInt(this.isAdmire);
        parcel.writeInt(this.isClickAdmireIconRecently);
        parcel.writeInt(this.isFiftyAdmireAuthorStableFans);
        parcel.writeInt(this.isIronFansInAwemePost);
        parcel.writeInt(this.exitAdmireInAwemePost);
        parcel.writeInt(this.authorCanAdmire);
    }

    public AdmireAuth() {
    }

    public AdmireAuth(Parcel parcel) {
        this.isShowAdmireTab = parcel.readInt();
        this.isShowAdmireButton = parcel.readInt();
        this.admireButton = parcel.readInt();
        this.isAdmire = parcel.readInt();
        this.isClickAdmireIconRecently = parcel.readInt();
        this.isFiftyAdmireAuthorStableFans = parcel.readInt();
        this.isIronFansInAwemePost = parcel.readInt();
        this.exitAdmireInAwemePost = parcel.readInt();
        this.authorCanAdmire = parcel.readInt();
    }
}
