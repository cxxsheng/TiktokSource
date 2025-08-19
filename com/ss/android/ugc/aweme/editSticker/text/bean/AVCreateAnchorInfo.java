package com.ss.android.ugc.aweme.editSticker.text.bean;

import X.C0T27;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.editSticker.text.bean.AVCreateAnchorInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class AVCreateAnchorInfo implements Parcelable {
    public final String content;
    public final String keyword;
    public final String language;
    public final int type;
    public final String url;
    public static final C0T27 Companion = new Object() { // from class: X.0T27
    };
    public static final Parcelable.Creator<AVCreateAnchorInfo> CREATOR = new Parcelable.Creator<AVCreateAnchorInfo>() { // from class: X.0T1z
        @Override // android.os.Parcelable.Creator
        public final AVCreateAnchorInfo[] newArray(int i) {
            return new AVCreateAnchorInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AVCreateAnchorInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AVCreateAnchorInfo(parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.type), this.keyword, this.url, this.language, this.content};
    }

    public final AVCreateAnchorInfo copy(int i, String keyword, String url, String language, String content) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(content, "content");
        return new AVCreateAnchorInfo(i, keyword, url, language, content);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AVCreateAnchorInfo) {
            return CheckNpe.checkEqual(((AVCreateAnchorInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AVCreateAnchorInfo:%s,%s,%s,%s,%s", getObjects());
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

    public AVCreateAnchorInfo(int i, String keyword, String url, String language, String content) {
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
