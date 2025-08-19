package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.profile.model.User;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class AuthorSecretInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<AuthorSecretInfo> CREATOR = new C445510HSg(AuthorSecretInfo.class);

    @SerializedName("author_info")
    public User author;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.author, i);
    }

    public AuthorSecretInfo() {
    }

    public final User getAuthor() {
        return this.author;
    }

    public final void setAuthor(User user) {
        this.author = user;
    }

    public AuthorSecretInfo(Parcel parcel) {
        this.author = (User) parcel.readParcelable(User.class.getClassLoader());
    }
}
