package com.ss.android.ugc.aweme.services.external.ui;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ShopCommentModel implements Parcelable {
    public static final Parcelable.Creator<ShopCommentModel> CREATOR = new Creator();
    public final String shareContent;
    public final String shareTag;
    public final String shareTitle;

    public static final class Creator implements Parcelable.Creator<ShopCommentModel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ShopCommentModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ShopCommentModel(parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ShopCommentModel[] newArray(int i) {
            return new ShopCommentModel[i];
        }
    }

    private Object[] getObjects() {
        return new Object[]{this.shareTag, this.shareTitle, this.shareContent};
    }

    public final ShopCommentModel copy(String shareTag, String shareTitle, String shareContent) {
        Intrinsics.checkNotNullParameter(shareTag, "shareTag");
        Intrinsics.checkNotNullParameter(shareTitle, "shareTitle");
        Intrinsics.checkNotNullParameter(shareContent, "shareContent");
        return new ShopCommentModel(shareTag, shareTitle, shareContent);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ShopCommentModel) {
            return CheckNpe.checkEqual(((ShopCommentModel) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ShopCommentModel:%s,%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.shareTag);
        dest.writeString(this.shareTitle);
        dest.writeString(this.shareContent);
    }

    public final String getShareContent() {
        return this.shareContent;
    }

    public final String getShareTag() {
        return this.shareTag;
    }

    public final String getShareTitle() {
        return this.shareTitle;
    }

    public ShopCommentModel(String shareTag, String shareTitle, String shareContent) {
        Intrinsics.checkNotNullParameter(shareTag, "shareTag");
        Intrinsics.checkNotNullParameter(shareTitle, "shareTitle");
        Intrinsics.checkNotNullParameter(shareContent, "shareContent");
        this.shareTag = shareTag;
        this.shareTitle = shareTitle;
        this.shareContent = shareContent;
    }
}
