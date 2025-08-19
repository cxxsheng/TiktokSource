package com.ss.ugc.aweme.sharetostory;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.sharetostory.StoryContentModel;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class StoryContentModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<StoryContentModel> CREATOR = new Parcelable.Creator<StoryContentModel>() { // from class: X.0LD8
        @Override // android.os.Parcelable.Creator
        public final StoryContentModel[] newArray(int i) {
            return new StoryContentModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final StoryContentModel createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            return new StoryContentModel(i, string, string2, string3, string4, z);
        }
    };

    @SerializedName(Constants.APP_ID)
    public String appId;

    @SerializedName("content_type")
    public int contentType;

    @SerializedName("is_text_mode")
    public boolean isTextMode;

    @SerializedName("source_from")
    public String sourceFrom;

    @SerializedName("subtitle")
    public String subtitle;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.contentType);
        dest.writeString(this.title);
        dest.writeString(this.subtitle);
        dest.writeString(this.sourceFrom);
        dest.writeString(this.appId);
        dest.writeInt(this.isTextMode ? 1 : 0);
    }

    public final String getAppId() {
        return this.appId;
    }

    public final int getContentType() {
        return this.contentType;
    }

    public final String getSourceFrom() {
        return this.sourceFrom;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final boolean isTextMode() {
        return this.isTextMode;
    }

    public StoryContentModel() {
        this(0, null, null, "", "", false);
    }

    public final void setContentType(int i) {
        this.contentType = i;
    }

    public final void setSubtitle(String str) {
        this.subtitle = str;
    }

    public final void setTextMode(boolean z) {
        this.isTextMode = z;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setAppId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.appId = str;
    }

    public final void setSourceFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sourceFrom = str;
    }

    public StoryContentModel(int i, String str, String str2, String sourceFrom, String appId, boolean z) {
        Intrinsics.checkNotNullParameter(sourceFrom, "sourceFrom");
        Intrinsics.checkNotNullParameter(appId, "appId");
        this.contentType = i;
        this.title = str;
        this.subtitle = str2;
        this.sourceFrom = sourceFrom;
        this.appId = appId;
        this.isTextMode = z;
    }
}
