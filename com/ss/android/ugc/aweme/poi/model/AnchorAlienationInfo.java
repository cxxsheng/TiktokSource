package com.ss.android.ugc.aweme.poi.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AnchorAlienationInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<AnchorAlienationInfo> CREATOR = new C445510HSg(AnchorAlienationInfo.class);

    @SerializedName("tags")
    public final List<PoiAnchorContentStruct> alienationTags;

    @SerializedName("icon")
    public final com.ss.android.ugc.aweme.share.command.UrlStruct icon;

    public final AnchorAlienationInfo copy(com.ss.android.ugc.aweme.share.command.UrlStruct urlStruct, List<PoiAnchorContentStruct> list) {
        return new AnchorAlienationInfo(urlStruct, list);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchorAlienationInfo)) {
            return false;
        }
        AnchorAlienationInfo anchorAlienationInfo = (AnchorAlienationInfo) obj;
        return Intrinsics.areEqual(this.icon, anchorAlienationInfo.icon) && Intrinsics.areEqual(this.alienationTags, anchorAlienationInfo.alienationTags);
    }

    public int hashCode() {
        com.ss.android.ugc.aweme.share.command.UrlStruct urlStruct = this.icon;
        int iHashCode = (urlStruct == null ? 0 : urlStruct.hashCode()) * 31;
        List<PoiAnchorContentStruct> list = this.alienationTags;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorAlienationInfo(icon=");
        sb.append(this.icon);
        sb.append(", alienationTags=");
        sb.append(this.alienationTags);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.icon, i);
        parcel.writeTypedList(this.alienationTags);
    }

    public final List<PoiAnchorContentStruct> getAlienationTags() {
        return this.alienationTags;
    }

    public final com.ss.android.ugc.aweme.share.command.UrlStruct getIcon() {
        return this.icon;
    }

    public AnchorAlienationInfo() {
        this(null, CollectionsKt__CollectionsKt.emptyList());
    }

    public AnchorAlienationInfo(Parcel parcel) {
        this(null, CollectionsKt__CollectionsKt.emptyList());
        this.icon = (com.ss.android.ugc.aweme.share.command.UrlStruct) parcel.readParcelable(com.ss.android.ugc.aweme.share.command.UrlStruct.class.getClassLoader());
        this.alienationTags = parcel.createTypedArrayList(PoiAnchorContentStruct.CREATOR);
    }

    public AnchorAlienationInfo(com.ss.android.ugc.aweme.share.command.UrlStruct urlStruct, List<PoiAnchorContentStruct> list) {
        this.icon = urlStruct;
        this.alienationTags = list;
    }
}
