package com.ss.android.ugc.aweme.im.sdk.videofileplay.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.model.VideoReqInfoItem;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.model.VideoReqInfoList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class VideoReqInfoList implements Parcelable {
    public static final Parcelable.Creator<VideoReqInfoList> CREATOR = new Parcelable.Creator<VideoReqInfoList>() { // from class: X.0cWj
        @Override // android.os.Parcelable.Creator
        public final VideoReqInfoList[] newArray(int i) {
            return new VideoReqInfoList[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VideoReqInfoList createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            boolean z2 = false;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(VideoReqInfoItem.CREATOR.createFromParcel(parcel));
                }
            }
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            if (parcel.readInt() != 0) {
                z2 = true;
            }
            return new VideoReqInfoList(arrayList, z, z2);
        }
    };

    @SerializedName("req_infos")
    public List<VideoReqInfoItem> a;

    @SerializedName("with_caption")
    public boolean b;

    @SerializedName("support_second_transcode")
    public boolean c;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoReqInfoList)) {
            return false;
        }
        VideoReqInfoList videoReqInfoList = (VideoReqInfoList) obj;
        return Intrinsics.areEqual(this.a, videoReqInfoList.a) && this.b == videoReqInfoList.b && this.c == videoReqInfoList.c;
    }

    public final int hashCode() {
        List<VideoReqInfoItem> list = this.a;
        return ((((list == null ? 0 : list.hashCode()) * 31) + (this.b ? 1231 : 1237)) * 31) + (this.c ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoReqInfoList(reqInfoList=");
        sb.append(this.a);
        sb.append(", withCaption=");
        sb.append(this.b);
        sb.append(", supportSecondTranscode=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<VideoReqInfoItem> list = this.a;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<VideoReqInfoItem> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, i);
            }
        }
        dest.writeInt(this.b ? 1 : 0);
        dest.writeInt(this.c ? 1 : 0);
    }

    public VideoReqInfoList() {
        this(CollectionsKt__CollectionsKt.emptyList(), true, false);
    }

    public VideoReqInfoList(List<VideoReqInfoItem> list, boolean z, boolean z2) {
        this.a = list;
        this.b = z;
        this.c = z2;
    }
}
