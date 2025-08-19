package com.ss.android.ugc.aweme.services.share_story.layout;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class DynamicLayout implements Parcelable, Serializable {
    public static final Parcelable.Creator<DynamicLayout> CREATOR = new Creator();

    @SerializedName("container")
    public ViewContainer container;

    @SerializedName("pageID")
    public String pageID;

    @SerializedName("messageIDArray")
    public String[] messageIDArray = new String[0];

    @SerializedName("version")
    public String version = "2.0";

    @SerializedName("uiVersion")
    public String uiVersion = "1.0";

    public static final class Creator implements Parcelable.Creator<DynamicLayout> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DynamicLayout createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new DynamicLayout();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DynamicLayout[] newArray(int i) {
            return new DynamicLayout[i];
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

    public final ViewContainer getContainer() {
        return this.container;
    }

    public final String[] getMessageIDArray() {
        return this.messageIDArray;
    }

    public final String getPageID() {
        return this.pageID;
    }

    public final String getUiVersion() {
        return this.uiVersion;
    }

    public final String getVersion() {
        return this.version;
    }

    public final void setContainer(ViewContainer viewContainer) {
        this.container = viewContainer;
    }

    public final void setPageID(String str) {
        this.pageID = str;
    }

    public final void setUiVersion(String str) {
        this.uiVersion = str;
    }

    public final void setMessageIDArray(String[] strArr) {
        Intrinsics.checkNotNullParameter(strArr, "<set-?>");
        this.messageIDArray = strArr;
    }

    public final void setVersion(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.version = str;
    }
}
