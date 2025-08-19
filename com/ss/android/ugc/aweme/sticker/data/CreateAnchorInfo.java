package com.ss.android.ugc.aweme.sticker.data;

import X.C0LK2;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.sticker.data.CreateAnchorInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class CreateAnchorInfo implements Parcelable {
    public final String content;
    public final String keyword;
    public final String language;
    public final int type;
    public final String url;
    public static final C0LK2 Companion = new Object() { // from class: X.0LK2
    };
    public static final Parcelable.Creator<CreateAnchorInfo> CREATOR = new Parcelable.Creator<CreateAnchorInfo>() { // from class: X.0LK1
        @Override // android.os.Parcelable.Creator
        public final CreateAnchorInfo[] newArray(int i) {
            return new CreateAnchorInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CreateAnchorInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CreateAnchorInfo(parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.type), this.keyword, this.url, this.language, this.content};
    }

    public final CreateAnchorInfo copy(int i, String keyword, String url, String language, String content) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(content, "content");
        return new CreateAnchorInfo(i, keyword, url, language, content);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CreateAnchorInfo) {
            return CheckNpe.checkEqual(((CreateAnchorInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CreateAnchorInfo:%s,%s,%s,%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.type);
        dest.writeString(this.keyword);
        dest.writeString(this.url);
        dest.writeString(this.language);
        dest.writeString(this.content);
    }

    public final String getContent() {
        return this.content;
    }

    public final String getKeyword() {
        return this.keyword;
    }

    public final String getLanguage() {
        return this.language;
    }

    public final int getType() {
        return this.type;
    }

    public final String getUrl() {
        return this.url;
    }

    public CreateAnchorInfo(int i, String keyword, String url, String language, String content) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(content, "content");
        this.type = i;
        this.keyword = keyword;
        this.url = url;
        this.language = language;
        this.content = content;
    }
}
