package com.bytedance.android.livesdk.vs.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.livesdk.chatroom.ui.VideoViewParams;
import com.bytedance.android.livesdk.vs.model.MatchShareParam;
import com.bytedance.android.livesdk.vs.model.PublishParam;
import com.bytedance.android.livesdk.vs.model.SearchPanelParam;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.match.CollectionItem;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class MatchShareParam implements Parcelable {
    public static final Parcelable.Creator<MatchShareParam> CREATOR = new Parcelable.Creator<MatchShareParam>() { // from class: X.0s5w
        @Override // android.os.Parcelable.Creator
        public final MatchShareParam[] newArray(int i) {
            return new MatchShareParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MatchShareParam createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            VideoViewParams videoViewParamsCreateFromParcel;
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            SearchPanelParam searchPanelParamCreateFromParcel = null;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(CollectionItem.CREATOR.createFromParcel(parcel));
                }
            }
            if (parcel.readInt() == 0) {
                videoViewParamsCreateFromParcel = null;
            } else {
                videoViewParamsCreateFromParcel = VideoViewParams.CREATOR.createFromParcel(parcel);
            }
            VideoViewParams videoViewParams = videoViewParamsCreateFromParcel;
            IRoom iRoom = (IRoom) parcel.readSerializable();
            Episode episode = (Episode) parcel.readSerializable();
            long j = parcel.readLong();
            String string4 = parcel.readString();
            if (parcel.readInt() != 0) {
                searchPanelParamCreateFromParcel = SearchPanelParam.CREATOR.createFromParcel(parcel);
            }
            SearchPanelParam searchPanelParam = searchPanelParamCreateFromParcel;
            int i3 = parcel.readInt();
            PublishParam publishParamCreateFromParcel = PublishParam.CREATOR.createFromParcel(parcel);
            String string5 = parcel.readString();
            int i4 = parcel.readInt();
            HashMap map = new HashMap(i4);
            for (int i5 = 0; i5 != i4; i5++) {
                map.put(parcel.readString(), parcel.readString());
            }
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            return new MatchShareParam(string, string2, string3, arrayList, videoViewParams, iRoom, episode, j, string4, searchPanelParam, i3, publishParamCreateFromParcel, string5, map, z, parcel.readLong());
        }
    };
    public String a;
    public String b;
    public String c;
    public List<CollectionItem> d;
    public VideoViewParams e;
    public IRoom f;
    public Episode g;
    public long h;
    public final String i;
    public SearchPanelParam j;
    public int k;
    public PublishParam l;

    /* renamed from: m, reason: collision with root package name */
    public String f6917m;
    public HashMap<String, String> n;
    public final boolean o;
    public final long p;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MatchShareParam)) {
            return false;
        }
        MatchShareParam matchShareParam = (MatchShareParam) obj;
        return Intrinsics.areEqual(this.a, matchShareParam.a) && Intrinsics.areEqual(this.b, matchShareParam.b) && Intrinsics.areEqual(this.c, matchShareParam.c) && Intrinsics.areEqual(this.d, matchShareParam.d) && Intrinsics.areEqual(this.e, matchShareParam.e) && Intrinsics.areEqual(this.f, matchShareParam.f) && Intrinsics.areEqual(this.g, matchShareParam.g) && this.h == matchShareParam.h && Intrinsics.areEqual(this.i, matchShareParam.i) && Intrinsics.areEqual(this.j, matchShareParam.j) && this.k == matchShareParam.k && Intrinsics.areEqual(this.l, matchShareParam.l) && Intrinsics.areEqual(this.f6917m, matchShareParam.f6917m) && Intrinsics.areEqual(this.n, matchShareParam.n) && this.o == matchShareParam.o && this.p == matchShareParam.p;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<CollectionItem> list = this.d;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        VideoViewParams videoViewParams = this.e;
        int iHashCode5 = (iHashCode4 + (videoViewParams == null ? 0 : videoViewParams.hashCode())) * 31;
        IRoom iRoom = this.f;
        int iHashCode6 = (iHashCode5 + (iRoom == null ? 0 : iRoom.hashCode())) * 31;
        Episode episode = this.g;
        int iHashCode7 = episode == null ? 0 : episode.hashCode();
        long j = this.h;
        int i = (((iHashCode6 + iHashCode7) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str4 = this.i;
        int iHashCode8 = (i + (str4 == null ? 0 : str4.hashCode())) * 31;
        SearchPanelParam searchPanelParam = this.j;
        int iHashCode9 = (((((((((iHashCode8 + (searchPanelParam != null ? searchPanelParam.hashCode() : 0)) * 31) + this.k) * 31) + this.l.hashCode()) * 31) + this.f6917m.hashCode()) * 31) + this.n.hashCode()) * 31;
        int i2 = this.o ? 1231 : 1237;
        long j2 = this.p;
        return ((iHashCode9 + i2) * 31) + ((int) (j2 ^ (j2 >>> 32)));
    }

    public final String toString() {
        return "MatchShareParam(enterFrom=" + this.a + ", originTargetCollectionId=" + this.b + ", finalShareCollectionId=" + this.c + ", totalcollectionInfo=" + this.d + ", videoParam=" + this.e + ", room=" + this.f + ", episode=" + this.g + ", recordVideoDuration=" + this.h + ", roomOrEpisodeId=" + this.i + ", searchPanelParam=" + this.j + ", currentIndex=" + this.k + ", publishParam=" + this.l + ", contentType=" + this.f6917m + ", shareLogParam=" + this.n + ", isScreenShotShare=" + this.o + ", clickTime=" + this.p + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeString(this.b);
        dest.writeString(this.c);
        List<CollectionItem> list = this.d;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<CollectionItem> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, i);
            }
        }
        VideoViewParams videoViewParams = this.e;
        if (videoViewParams == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            videoViewParams.writeToParcel(dest, i);
        }
        dest.writeSerializable(this.f);
        dest.writeSerializable(this.g);
        dest.writeLong(this.h);
        dest.writeString(this.i);
        SearchPanelParam searchPanelParam = this.j;
        if (searchPanelParam == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            searchPanelParam.writeToParcel(dest, i);
        }
        dest.writeInt(this.k);
        this.l.writeToParcel(dest, i);
        dest.writeString(this.f6917m);
        HashMap<String, String> map = this.n;
        dest.writeInt(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            dest.writeString(entry.getKey());
            dest.writeString(entry.getValue());
        }
        dest.writeInt(this.o ? 1 : 0);
        dest.writeLong(this.p);
    }

    public final long getClickTime() {
        return this.p;
    }

    public final IRoom getRoom() {
        return this.f;
    }

    public MatchShareParam() {
        this("", "", "", new ArrayList(), new VideoViewParams(0, 0, 0, 0.0f), null, null, 0L, "", null, 0, new PublishParam("", "", 4, 0), "", new HashMap(), false, 0L);
    }

    public final void setRoom(IRoom iRoom) {
        this.f = iRoom;
    }

    public MatchShareParam(String str, String str2, String str3, List<CollectionItem> list, VideoViewParams videoViewParams, IRoom iRoom, Episode episode, long j, String str4, SearchPanelParam searchPanelParam, int i, PublishParam publishParam, String contentType, HashMap<String, String> shareLogParam, boolean z, long j2) {
        Intrinsics.checkNotNullParameter(publishParam, "publishParam");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(shareLogParam, "shareLogParam");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = list;
        this.e = videoViewParams;
        this.f = iRoom;
        this.g = episode;
        this.h = j;
        this.i = str4;
        this.j = searchPanelParam;
        this.k = i;
        this.l = publishParam;
        this.f6917m = contentType;
        this.n = shareLogParam;
        this.o = z;
        this.p = j2;
    }
}
