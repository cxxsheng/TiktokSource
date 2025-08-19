package com.ss.ugc.effectplatform.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.effectplatform.model.AuthorModel;
import com.ss.ugc.effectplatform.model.AuthorThumbModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AuthorModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<AuthorModel> CREATOR = new Parcelable.Creator<AuthorModel>() { // from class: X.0FgB
        @Override // android.os.Parcelable.Creator
        public final AuthorModel[] newArray(int i) {
            return new AuthorModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AuthorModel createFromParcel(Parcel parcel) {
            AuthorThumbModel authorThumbModelCreateFromParcel;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            if (parcel.readInt() == 0) {
                authorThumbModelCreateFromParcel = null;
            } else {
                authorThumbModelCreateFromParcel = AuthorThumbModel.CREATOR.createFromParcel(parcel);
            }
            return new AuthorModel(string, authorThumbModelCreateFromParcel);
        }
    };
    public AuthorThumbModel avatar_thumb;
    public String nickname;

    public final AuthorModel copy(String str, AuthorThumbModel authorThumbModel) {
        return new AuthorModel(str, authorThumbModel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AuthorModel)) {
            return false;
        }
        AuthorModel authorModel = (AuthorModel) obj;
        return Intrinsics.areEqual(this.nickname, authorModel.nickname) && Intrinsics.areEqual(this.avatar_thumb, authorModel.avatar_thumb);
    }

    public int hashCode() {
        String str = this.nickname;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        AuthorThumbModel authorThumbModel = this.avatar_thumb;
        return iHashCode + (authorThumbModel != null ? authorThumbModel.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AuthorModel(nickname=");
        sb.append((Object) this.nickname);
        sb.append(", avatar_thumb=");
        sb.append(this.avatar_thumb);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeString(this.nickname);
        AuthorThumbModel authorThumbModel = this.avatar_thumb;
        if (authorThumbModel == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            authorThumbModel.writeToParcel(out, i);
        }
    }

    public final AuthorThumbModel getAvatar_thumb() {
        return this.avatar_thumb;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public AuthorModel() {
        this(null, null);
    }

    public final void setAvatar_thumb(AuthorThumbModel authorThumbModel) {
        this.avatar_thumb = authorThumbModel;
    }

    public final void setNickname(String str) {
        this.nickname = str;
    }

    public AuthorModel(String str, AuthorThumbModel authorThumbModel) {
        this.nickname = str;
        this.avatar_thumb = authorThumbModel;
    }
}
