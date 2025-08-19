package com.ss.android.ugc.aweme.feed.model.live;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes51.dex */
public final class Appearance implements Serializable, Parcelable {
    public static final Parcelable.Creator<Appearance> CREATOR = new C445510HSg(Appearance.class);

    @SerializedName("head_bubble")
    public HeadBubble bubble;

    @SerializedName("content_tags")
    public List<ContentTag> contentTags;

    @SerializedName("preview_style")
    public long previewStyle;

    @SerializedName("up_right_stats_display_type")
    public int upRightStatsDisplayType;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.bubble, i);
        parcel.writeLong(this.previewStyle);
        parcel.writeInt(this.upRightStatsDisplayType);
        parcel.writeTypedList(this.contentTags);
    }

    public final HeadBubble getBubble() {
        return this.bubble;
    }

    public final List<ContentTag> getContentTags() {
        return this.contentTags;
    }

    public final long getPreviewStyle() {
        return this.previewStyle;
    }

    public final int getUpRightStatsDisplayType() {
        return this.upRightStatsDisplayType;
    }

    public Appearance() {
        this.contentTags = CollectionsKt__CollectionsKt.emptyList();
    }

    public final void setBubble(HeadBubble headBubble) {
        this.bubble = headBubble;
    }

    public final void setContentTags(List<ContentTag> list) {
        this.contentTags = list;
    }

    public final void setPreviewStyle(long j) {
        this.previewStyle = j;
    }

    public final void setUpRightStatsDisplayType(int i) {
        this.upRightStatsDisplayType = i;
    }

    public Appearance(Parcel parcel) {
        this.contentTags = CollectionsKt__CollectionsKt.emptyList();
        this.bubble = (HeadBubble) parcel.readParcelable(HeadBubble.class.getClassLoader());
        this.previewStyle = parcel.readLong();
        this.upRightStatsDisplayType = parcel.readInt();
        this.contentTags = parcel.createTypedArrayList(ContentTag.CREATOR);
    }
}
