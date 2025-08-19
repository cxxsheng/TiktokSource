package com.ss.android.ugc.aweme.dsp.anchor;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.dsp.anchor.PublishPlaylistAnchorInfo;
import com.ss.android.ugc.aweme.dsp.anchor.PublishPlaylistAnchorUserInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class PublishPlaylistAnchorInfo implements Parcelable {
    public static final Parcelable.Creator<PublishPlaylistAnchorInfo> CREATOR = new Parcelable.Creator<PublishPlaylistAnchorInfo>() { // from class: X.1AhA
        @Override // android.os.Parcelable.Creator
        public final PublishPlaylistAnchorInfo[] newArray(int i) {
            return new PublishPlaylistAnchorInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final PublishPlaylistAnchorInfo createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            Boolean boolValueOf2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            boolean z2 = true;
            PublishPlaylistAnchorUserInfo publishPlaylistAnchorUserInfoCreateFromParcel = null;
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                if (parcel.readInt() == 0) {
                    z2 = false;
                }
                boolValueOf2 = Boolean.valueOf(z2);
            }
            String string = parcel.readString();
            String string2 = parcel.readString();
            int i = parcel.readInt();
            if (parcel.readInt() != 0) {
                publishPlaylistAnchorUserInfoCreateFromParcel = PublishPlaylistAnchorUserInfo.CREATOR.createFromParcel(parcel);
            }
            return new PublishPlaylistAnchorInfo(boolValueOf, boolValueOf2, string, string2, i, publishPlaylistAnchorUserInfoCreateFromParcel);
        }
    };
    public final Boolean a;
    public final Boolean b;
    public final String c;
    public final String d;
    public final int e;
    public final PublishPlaylistAnchorUserInfo f;

    public PublishPlaylistAnchorInfo() {
        this(0);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PublishPlaylistAnchorInfo)) {
            return false;
        }
        PublishPlaylistAnchorInfo publishPlaylistAnchorInfo = (PublishPlaylistAnchorInfo) obj;
        return Intrinsics.areEqual(this.a, publishPlaylistAnchorInfo.a) && Intrinsics.areEqual(this.b, publishPlaylistAnchorInfo.b) && Intrinsics.areEqual(this.c, publishPlaylistAnchorInfo.c) && Intrinsics.areEqual(this.d, publishPlaylistAnchorInfo.d) && this.e == publishPlaylistAnchorInfo.e && Intrinsics.areEqual(this.f, publishPlaylistAnchorInfo.f);
    }

    public final int hashCode() {
        Boolean bool = this.a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.b;
        int iHashCode2 = (((((((iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e) * 31;
        PublishPlaylistAnchorUserInfo publishPlaylistAnchorUserInfo = this.f;
        return iHashCode2 + (publishPlaylistAnchorUserInfo != null ? publishPlaylistAnchorUserInfo.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishPlaylistAnchorInfo(isNewCreate=");
        sb.append(this.a);
        sb.append(", fromCreate=");
        sb.append(this.b);
        sb.append(", creationId=");
        sb.append(this.c);
        sb.append(", shootWay=");
        sb.append(this.d);
        sb.append(", playlistCount=");
        sb.append(this.e);
        sb.append(", userInfo=");
        sb.append(this.f);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Boolean bool = this.a;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.b;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.c);
        dest.writeString(this.d);
        dest.writeInt(this.e);
        PublishPlaylistAnchorUserInfo publishPlaylistAnchorUserInfo = this.f;
        if (publishPlaylistAnchorUserInfo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            publishPlaylistAnchorUserInfo.writeToParcel(dest, i);
        }
    }

    public final PublishPlaylistAnchorInfo LIZ() {
        return new PublishPlaylistAnchorInfo(this.a, this.b, this.c, this.d, this.e, this.f);
    }

    public /* synthetic */ PublishPlaylistAnchorInfo(int i) {
        this(null, null, "", "", 0, null);
    }

    public PublishPlaylistAnchorInfo(Boolean bool, Boolean bool2, String creationId, String shootWay, int i, PublishPlaylistAnchorUserInfo publishPlaylistAnchorUserInfo) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        this.a = bool;
        this.b = bool2;
        this.c = creationId;
        this.d = shootWay;
        this.e = i;
        this.f = publishPlaylistAnchorUserInfo;
    }
}
