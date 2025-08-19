package com.bytedance.scx.core;

import X.C19794912Qe;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.scx.core.NotificationData;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class NotificationData implements Parcelable {
    public static final C19794912Qe CREATOR = new Parcelable.Creator<NotificationData>() { // from class: X.12Qe
        @Override // android.os.Parcelable.Creator
        public final NotificationData[] newArray(int i) {
            return new NotificationData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final NotificationData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new NotificationData(parcel);
        }
    };
    public String channelName;
    public String contentText;
    public String contentTitle;
    public int smallIcon;

    private Object[] getObjects() {
        return new Object[]{this.channelName, this.contentTitle, this.contentText, Integer.valueOf(this.smallIcon)};
    }

    public final NotificationData copy(String channelName, String contentTitle, String contentText, int i) {
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        Intrinsics.checkNotNullParameter(contentTitle, "contentTitle");
        Intrinsics.checkNotNullParameter(contentText, "contentText");
        return new NotificationData(channelName, contentTitle, contentText, i);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NotificationData) {
            return CheckNpe.checkEqual(((NotificationData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("NotificationData:%s,%s,%s,%s", getObjects());
    }

    public final String getChannelName() {
        return this.channelName;
    }

    public final String getContentText() {
        return this.contentText;
    }

    public final String getContentTitle() {
        return this.contentTitle;
    }

    public final int getSmallIcon() {
        return this.smallIcon;
    }

    public final void setSmallIcon(int i) {
        this.smallIcon = i;
    }

    public final void setChannelName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.channelName = str;
    }

    public final void setContentText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.contentText = str;
    }

    public final void setContentTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.contentTitle = str;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NotificationData(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String string = parcel.readString();
        string = string == null ? "" : string;
        String string2 = parcel.readString();
        string2 = string2 == null ? "" : string2;
        String string3 = parcel.readString();
        this(string, string2, string3 != null ? string3 : "", parcel.readInt());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.channelName);
        parcel.writeString(this.contentTitle);
        parcel.writeString(this.contentText);
        parcel.writeInt(this.smallIcon);
    }

    public NotificationData(String channelName, String contentTitle, String contentText, int i) {
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        Intrinsics.checkNotNullParameter(contentTitle, "contentTitle");
        Intrinsics.checkNotNullParameter(contentText, "contentText");
        this.channelName = channelName;
        this.contentTitle = contentTitle;
        this.contentText = contentText;
        this.smallIcon = i;
    }
}
