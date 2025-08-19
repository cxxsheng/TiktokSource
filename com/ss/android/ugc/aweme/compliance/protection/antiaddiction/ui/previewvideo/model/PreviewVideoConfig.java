package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.model.PreviewVideoConfig;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.model.RemindType;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.model.VideoType;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class PreviewVideoConfig implements Parcelable {
    public static final Parcelable.Creator<PreviewVideoConfig> CREATOR = new Parcelable.Creator<PreviewVideoConfig>() { // from class: X.0k4R
        @Override // android.os.Parcelable.Creator
        public final PreviewVideoConfig[] newArray(int i) {
            return new PreviewVideoConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final PreviewVideoConfig createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            RemindType remindTypeValueOf = RemindType.valueOf(parcel.readString());
            VideoType videoTypeValueOf = VideoType.valueOf(parcel.readString());
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            return new PreviewVideoConfig(arrayListCreateStringArrayList, remindTypeValueOf, videoTypeValueOf, z, parcel.readString(), parcel.readString(), parcel.readString());
        }
    };
    public final List<String> a;
    public final RemindType b;
    public final VideoType c;
    public final boolean d;
    public final String e;
    public final String f;
    public final String g;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public PreviewVideoConfig() {
        int i = NitaOptAB.OPEN_ALL;
        this(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, false, 0 == true ? 1 : 0, i);
    }

    public final Object[] LIZ() {
        return new Object[]{this.a, this.b, this.c, Boolean.valueOf(this.d), this.e, this.f, this.g};
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PreviewVideoConfig) {
            return CheckNpe.checkEqual(((PreviewVideoConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PreviewVideoConfig:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeStringList(this.a);
        dest.writeString(this.b.name());
        dest.writeString(this.c.name());
        dest.writeInt(this.d ? 1 : 0);
        dest.writeString(this.e);
        dest.writeString(this.f);
        dest.writeString(this.g);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PreviewVideoConfig(List list, RemindType remindType, VideoType videoType, boolean z, String str, int i) {
        String str2;
        String str3 = str;
        boolean z2 = z;
        VideoType videoType2 = videoType;
        RemindType remindType2 = remindType;
        List listEmptyList = (i & 1) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list;
        remindType2 = (i & 2) != 0 ? RemindType.Unknown : remindType2;
        videoType2 = (i & 4) != 0 ? VideoType.Unknown : videoType2;
        z2 = (i & 8) != 0 ? false : z2;
        str3 = (i & 16) != 0 ? "" : str3;
        if ((i & 32) != 0) {
            str2 = "";
        } else {
            str2 = null;
        }
        this(listEmptyList, remindType2, videoType2, z2, str3, str2, (i & 64) == 0 ? null : "");
    }

    public PreviewVideoConfig(List<String> aidList, RemindType remindType, VideoType videoType, boolean z, String enterFrom, String prePage, String videoTag) {
        Intrinsics.checkNotNullParameter(aidList, "aidList");
        Intrinsics.checkNotNullParameter(remindType, "remindType");
        Intrinsics.checkNotNullParameter(videoType, "videoType");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(prePage, "prePage");
        Intrinsics.checkNotNullParameter(videoTag, "videoTag");
        this.a = aidList;
        this.b = remindType;
        this.c = videoType;
        this.d = z;
        this.e = enterFrom;
        this.f = prePage;
        this.g = videoTag;
    }
}
