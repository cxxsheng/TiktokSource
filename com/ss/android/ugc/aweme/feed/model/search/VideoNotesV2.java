package com.ss.android.ugc.aweme.feed.model.search;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class VideoNotesV2 implements Serializable, Parcelable {
    public static final Parcelable.Creator<VideoNotesV2> CREATOR = new C445510HSg(VideoNotesV2.class);

    @SerializedName("doc_summary_outer")
    public final String docSummaryOuter;

    @SerializedName("notes")
    public final List<VideoNoteItem> notes;

    @SerializedName("prefix")
    public final BasicPrefixStruct prefix;

    public final VideoNotesV2 copy(String str, List<VideoNoteItem> list, BasicPrefixStruct basicPrefixStruct) {
        return new VideoNotesV2(str, list, basicPrefixStruct);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoNotesV2)) {
            return false;
        }
        VideoNotesV2 videoNotesV2 = (VideoNotesV2) obj;
        return Intrinsics.areEqual(this.docSummaryOuter, videoNotesV2.docSummaryOuter) && Intrinsics.areEqual(this.notes, videoNotesV2.notes) && Intrinsics.areEqual(this.prefix, videoNotesV2.prefix);
    }

    public int hashCode() {
        String str = this.docSummaryOuter;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<VideoNoteItem> list = this.notes;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        BasicPrefixStruct basicPrefixStruct = this.prefix;
        return iHashCode2 + (basicPrefixStruct != null ? basicPrefixStruct.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoNotesV2(docSummaryOuter=");
        sb.append(this.docSummaryOuter);
        sb.append(", notes=");
        sb.append(this.notes);
        sb.append(", prefix=");
        sb.append(this.prefix);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.docSummaryOuter);
        parcel.writeTypedList(this.notes);
        parcel.writeParcelable(this.prefix, i);
    }

    public final String getDocSummaryOuter() {
        return this.docSummaryOuter;
    }

    public final List<VideoNoteItem> getNotes() {
        return this.notes;
    }

    public final BasicPrefixStruct getPrefix() {
        return this.prefix;
    }

    public VideoNotesV2() {
        this(null, null, null);
    }

    public VideoNotesV2(Parcel parcel) {
        this(null, null, null);
        this.docSummaryOuter = parcel.readString();
        this.notes = parcel.createTypedArrayList(VideoNoteItem.CREATOR);
        this.prefix = (BasicPrefixStruct) parcel.readParcelable(BasicPrefixStruct.class.getClassLoader());
    }

    public VideoNotesV2(String str, List<VideoNoteItem> list, BasicPrefixStruct basicPrefixStruct) {
        this.docSummaryOuter = str;
        this.notes = list;
        this.prefix = basicPrefixStruct;
    }
}
