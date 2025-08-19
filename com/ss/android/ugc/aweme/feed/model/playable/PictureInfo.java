package com.ss.android.ugc.aweme.feed.model.playable;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PictureInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<PictureInfo> CREATOR = new C445510HSg(PictureInfo.class);

    @SerializedName("picture_list")
    public final List<UrlModel> pictures;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final PictureInfo copy(String str, List<? extends UrlModel> list) {
        return new PictureInfo(str, list);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PictureInfo)) {
            return false;
        }
        PictureInfo pictureInfo = (PictureInfo) obj;
        return Intrinsics.areEqual(this.title, pictureInfo.title) && Intrinsics.areEqual(this.pictures, pictureInfo.pictures);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<UrlModel> list = this.pictures;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PictureInfo(title=");
        sb.append(this.title);
        sb.append(", pictures=");
        sb.append(this.pictures);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.title);
        parcel.writeTypedList(this.pictures);
    }

    public final List<UrlModel> getPictures() {
        return this.pictures;
    }

    public final String getTitle() {
        return this.title;
    }

    public PictureInfo() {
        this(null, null);
    }

    public PictureInfo(Parcel parcel) {
        this(null, null);
        this.title = parcel.readString();
        this.pictures = parcel.createTypedArrayList(UrlModel.CREATOR);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PictureInfo(String str, List<? extends UrlModel> list) {
        this.title = str;
        this.pictures = list;
    }
}
