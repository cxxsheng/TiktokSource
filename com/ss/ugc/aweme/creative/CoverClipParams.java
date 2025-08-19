package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.CoverClipParams;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class CoverClipParams implements Parcelable, Serializable {
    public static final Parcelable.Creator<CoverClipParams> CREATOR = new Parcelable.Creator<CoverClipParams>() { // from class: X.0Ftb
        @Override // android.os.Parcelable.Creator
        public final CoverClipParams[] newArray(int i) {
            return new CoverClipParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CoverClipParams createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            long j = parcel.readLong();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            String string = parcel.readString();
            int i = parcel.readInt();
            int i2 = parcel.readInt();
            int i3 = parcel.readInt();
            String string2 = parcel.readString();
            int i4 = parcel.readInt();
            int i5 = parcel.readInt();
            int i6 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i6);
            for (int i7 = 0; i7 != i6; i7++) {
                arrayList.add(Float.valueOf(parcel.readFloat()));
            }
            int i8 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i8);
            for (int i9 = 0; i9 != i8; i9++) {
                arrayList2.add(Float.valueOf(parcel.readFloat()));
            }
            return new CoverClipParams(j, z, string, i, i2, i3, string2, i4, i5, arrayList, arrayList2);
        }
    };

    @SerializedName("draft_clip_image_file_path")
    public String draftClipImageFilePath;

    @SerializedName("draft_cover_height")
    public int draftCoverHeight;

    @SerializedName("draft_cover_width")
    public int draftCoverWidth;

    @SerializedName("preview_aspect_ratio")
    public int previewAspectRatio;

    @SerializedName("preview_clip_rect")
    public List<Float> previewClipRect;

    @SerializedName("preview_cover_from_album")
    public boolean previewCoverFromAlbum;

    @SerializedName("preview_cover_origin_height")
    public int previewCoverOriginHeight;

    @SerializedName("preview_cover_origin_path")
    public String previewCoverOriginPath;

    @SerializedName("preview_cover_origin_width")
    public int previewCoverOriginWidth;

    @SerializedName("preview_cover_start_time_in_milliseconds")
    public long previewCoverStartTimeInMilliseconds;

    @SerializedName("preview_matrix")
    public List<Float> previewMatrix;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeLong(this.previewCoverStartTimeInMilliseconds);
        dest.writeInt(this.previewCoverFromAlbum ? 1 : 0);
        dest.writeString(this.previewCoverOriginPath);
        dest.writeInt(this.previewCoverOriginWidth);
        dest.writeInt(this.previewCoverOriginHeight);
        dest.writeInt(this.previewAspectRatio);
        dest.writeString(this.draftClipImageFilePath);
        dest.writeInt(this.draftCoverWidth);
        dest.writeInt(this.draftCoverHeight);
        List<Float> list = this.previewMatrix;
        dest.writeInt(list.size());
        Iterator<Float> it = list.iterator();
        while (it.hasNext()) {
            dest.writeFloat(it.next().floatValue());
        }
        List<Float> list2 = this.previewClipRect;
        dest.writeInt(list2.size());
        Iterator<Float> it2 = list2.iterator();
        while (it2.hasNext()) {
            dest.writeFloat(it2.next().floatValue());
        }
    }

    public final String getDraftClipImageFilePath() {
        return this.draftClipImageFilePath;
    }

    public final int getDraftCoverHeight() {
        return this.draftCoverHeight;
    }

    public final int getDraftCoverWidth() {
        return this.draftCoverWidth;
    }

    public final int getPreviewAspectRatio() {
        return this.previewAspectRatio;
    }

    public final List<Float> getPreviewClipRect() {
        return this.previewClipRect;
    }

    public final boolean getPreviewCoverFromAlbum() {
        return this.previewCoverFromAlbum;
    }

    public final int getPreviewCoverOriginHeight() {
        return this.previewCoverOriginHeight;
    }

    public final String getPreviewCoverOriginPath() {
        return this.previewCoverOriginPath;
    }

    public final int getPreviewCoverOriginWidth() {
        return this.previewCoverOriginWidth;
    }

    public final long getPreviewCoverStartTimeInMilliseconds() {
        return this.previewCoverStartTimeInMilliseconds;
    }

    public final List<Float> getPreviewMatrix() {
        return this.previewMatrix;
    }

    public CoverClipParams() {
        this(0L, false, null, 0, 0, 0, null, 0, 0, new ArrayList(), new ArrayList());
    }

    public final void setDraftClipImageFilePath(String str) {
        this.draftClipImageFilePath = str;
    }

    public final void setDraftCoverHeight(int i) {
        this.draftCoverHeight = i;
    }

    public final void setDraftCoverWidth(int i) {
        this.draftCoverWidth = i;
    }

    public final void setPreviewAspectRatio(int i) {
        this.previewAspectRatio = i;
    }

    public final void setPreviewCoverFromAlbum(boolean z) {
        this.previewCoverFromAlbum = z;
    }

    public final void setPreviewCoverOriginHeight(int i) {
        this.previewCoverOriginHeight = i;
    }

    public final void setPreviewCoverOriginPath(String str) {
        this.previewCoverOriginPath = str;
    }

    public final void setPreviewCoverOriginWidth(int i) {
        this.previewCoverOriginWidth = i;
    }

    public final void setPreviewCoverStartTimeInMilliseconds(long j) {
        this.previewCoverStartTimeInMilliseconds = j;
    }

    public final void setPreviewClipRect(List<Float> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.previewClipRect = list;
    }

    public final void setPreviewMatrix(List<Float> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.previewMatrix = list;
    }

    public CoverClipParams(long j, boolean z, String str, int i, int i2, int i3, String str2, int i4, int i5, List<Float> previewMatrix, List<Float> previewClipRect) {
        Intrinsics.checkNotNullParameter(previewMatrix, "previewMatrix");
        Intrinsics.checkNotNullParameter(previewClipRect, "previewClipRect");
        this.previewCoverStartTimeInMilliseconds = j;
        this.previewCoverFromAlbum = z;
        this.previewCoverOriginPath = str;
        this.previewCoverOriginWidth = i;
        this.previewCoverOriginHeight = i2;
        this.previewAspectRatio = i3;
        this.draftClipImageFilePath = str2;
        this.draftCoverWidth = i4;
        this.draftCoverHeight = i5;
        this.previewMatrix = previewMatrix;
        this.previewClipRect = previewClipRect;
    }
}
