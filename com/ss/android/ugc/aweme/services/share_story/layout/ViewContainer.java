package com.ss.android.ugc.aweme.services.share_story.layout;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ViewContainer extends View {
    public static final Parcelable.Creator<ViewContainer> CREATOR = new Creator();

    @SerializedName("subviews")
    public List<? extends View> subviews;

    @SerializedName("type")
    public final String type = "container";

    public static final class Creator implements Parcelable.Creator<ViewContainer> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ViewContainer createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new ViewContainer();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ViewContainer[] newArray(int i) {
            return new ViewContainer[i];
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final List<View> getSubviews() {
        return this.subviews;
    }

    @Override // com.ss.android.ugc.aweme.services.share_story.layout.View
    public String getType() {
        return this.type;
    }

    public final void setSubviews(List<? extends View> list) {
        this.subviews = list;
    }
}
