package com.ss.android.ugc.aweme.miniluna.idl.media;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.miniluna.idl.base.UrlInfo;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetTrackAnchor;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class NetTrackAnchor implements Parcelable {
    public static final Parcelable.Creator<NetTrackAnchor> CREATOR = new Parcelable.Creator<NetTrackAnchor>() { // from class: X.0vnF
        @Override // android.os.Parcelable.Creator
        public final NetTrackAnchor[] newArray(int i) {
            return new NetTrackAnchor[i];
        }

        @Override // android.os.Parcelable.Creator
        public final NetTrackAnchor createFromParcel(Parcel parcel) {
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            UrlInfo urlInfo = (UrlInfo) parcel.readParcelable(NetTrackAnchor.class.getClassLoader());
            String string3 = parcel.readString();
            Integer numValueOf2 = null;
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            if (parcel.readInt() != 0) {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
            return new NetTrackAnchor(string, string2, urlInfo, string3, numValueOf, arrayListCreateStringArrayList, numValueOf2);
        }
    };
    public final UrlInfo image;
    public final String link;
    public final Integer priority;
    public final String text;
    public final List<String> textList;
    public final Integer truncPos;
    public final String type;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.link);
        dest.writeString(this.text);
        dest.writeParcelable(this.image, i);
        dest.writeString(this.type);
        Integer num = this.priority;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        dest.writeStringList(this.textList);
        Integer num2 = this.truncPos;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
    }

    public final UrlInfo getImage() {
        return this.image;
    }

    public final String getLink() {
        return this.link;
    }

    public final Integer getPriority() {
        return this.priority;
    }

    public final String getText() {
        return this.text;
    }

    public final List<String> getTextList() {
        return this.textList;
    }

    public final Integer getTruncPos() {
        return this.truncPos;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        String str = this.link;
        int iHashCode5 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String str2 = this.text;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        UrlInfo urlInfo = this.image;
        if (urlInfo != null) {
            iHashCode3 = urlInfo.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i3 = (i2 + iHashCode3) * 31;
        String str3 = this.type;
        if (str3 != null) {
            iHashCode4 = str3.hashCode();
        } else {
            iHashCode4 = 0;
        }
        int i4 = (i3 + iHashCode4) * 31;
        Integer num = this.priority;
        if (num != null) {
            iHashCode5 = num.hashCode();
        }
        return i4 + iHashCode5;
    }

    public boolean equals(Object obj) {
        NetTrackAnchor netTrackAnchor;
        if (obj instanceof NetTrackAnchor) {
            netTrackAnchor = (NetTrackAnchor) obj;
        } else {
            netTrackAnchor = null;
        }
        if (netTrackAnchor == null || !Intrinsics.areEqual(this.link, netTrackAnchor.link) || !Intrinsics.areEqual(this.text, netTrackAnchor.text) || !Intrinsics.areEqual(this.image, netTrackAnchor.image) || !Intrinsics.areEqual(this.type, netTrackAnchor.type) || !Intrinsics.areEqual(this.priority, netTrackAnchor.priority)) {
            return false;
        }
        return true;
    }

    public NetTrackAnchor(String str, String str2, UrlInfo urlInfo, String str3, Integer num, List<String> list, Integer num2) {
        this.link = str;
        this.text = str2;
        this.image = urlInfo;
        this.type = str3;
        this.priority = num;
        this.textList = list;
        this.truncPos = num2;
    }
}
