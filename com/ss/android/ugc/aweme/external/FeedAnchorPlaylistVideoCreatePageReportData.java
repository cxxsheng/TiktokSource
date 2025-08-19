package com.ss.android.ugc.aweme.external;

import X.C2187621Acn;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.external.FeedAnchorPlaylistVideoCreatePageReportData;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class FeedAnchorPlaylistVideoCreatePageReportData implements Parcelable {
    public static final C2187621Acn CREATOR = new Parcelable.Creator<FeedAnchorPlaylistVideoCreatePageReportData>() { // from class: X.1Acn
        @Override // android.os.Parcelable.Creator
        public final FeedAnchorPlaylistVideoCreatePageReportData[] newArray(int i) {
            return new FeedAnchorPlaylistVideoCreatePageReportData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final FeedAnchorPlaylistVideoCreatePageReportData createFromParcel(Parcel parcel) {
            Long l;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            FeedAnchorPlaylistVideoCreatePageReportData feedAnchorPlaylistVideoCreatePageReportData = new FeedAnchorPlaylistVideoCreatePageReportData();
            feedAnchorPlaylistVideoCreatePageReportData.a = parcel.readString();
            feedAnchorPlaylistVideoCreatePageReportData.b = parcel.readString();
            feedAnchorPlaylistVideoCreatePageReportData.c = parcel.readString();
            feedAnchorPlaylistVideoCreatePageReportData.d = parcel.readString();
            feedAnchorPlaylistVideoCreatePageReportData.e = parcel.readString();
            Object value = parcel.readValue(Long.TYPE.getClassLoader());
            String str = null;
            if (value instanceof Long) {
                l = (Long) value;
            } else {
                l = null;
            }
            feedAnchorPlaylistVideoCreatePageReportData.f = l;
            String string = parcel.readString();
            if (string == null) {
                string = "0";
            }
            feedAnchorPlaylistVideoCreatePageReportData.g = string;
            Object value2 = parcel.readValue(String.class.getClassLoader());
            if (value2 instanceof String) {
                str = (String) value2;
            }
            feedAnchorPlaylistVideoCreatePageReportData.h = str;
            return feedAnchorPlaylistVideoCreatePageReportData;
        }
    };
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public Long f;
    public String g = "0";
    public String h;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final HashMap<String, String> LIZ() {
        HashMap<String, String> map = new HashMap<>();
        String str = this.a;
        if (str != null) {
            map.put("from_item_id", str);
        }
        String str2 = this.b;
        if (str2 != null) {
            map.put("from_playlist_id", str2);
        }
        String str3 = this.c;
        if (str3 != null) {
            map.put("from_author_id", str3);
        }
        String str4 = this.d;
        if (str4 != null) {
            map.put("enter_from", str4);
        }
        String str5 = this.e;
        if (str5 != null) {
            map.put("enter_method", str5);
        }
        Long l = this.f;
        if (l != null) {
            map.put("num_of_playlist", String.valueOf(l.longValue()));
        }
        map.put("is_music_target", this.g);
        String str6 = this.h;
        if (str6 != null) {
            map.put("is_empty", str6);
        }
        return map;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeString(this.d);
        parcel.writeString(this.e);
        parcel.writeValue(this.f);
        parcel.writeString(this.g);
        parcel.writeString(this.h);
    }
}
