package com.ss.android.ugc.aweme.ecommerce.im.edit.next;

import X.C706510Rgk;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.ecommerce.im.edit.next.ECommerceIMEditPreviewInfo;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ECommerceIMEditPreviewInfo implements Parcelable, Serializable {
    public int calculateHeight;
    public int calculateWidth;
    public final int previewHeight;
    public int previewVideoLength;
    public final int previewWidth;
    public String[] reverseAudioArray;
    public String[] reverseVideoArray;
    public final long sceneIn;
    public final long sceneOut;
    public String[] tempVideoArray;
    public final List<ECommerceIMEditVideoSegment> videoList;
    public static final C706510Rgk Companion = new Object() { // from class: X.0Rgk
    };
    public static final Parcelable.Creator<ECommerceIMEditPreviewInfo> CREATOR = new Parcelable.Creator<ECommerceIMEditPreviewInfo>() { // from class: X.0Rgg
        @Override // android.os.Parcelable.Creator
        public final ECommerceIMEditPreviewInfo[] newArray(int i) {
            return new ECommerceIMEditPreviewInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ECommerceIMEditPreviewInfo createFromParcel(Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new ECommerceIMEditPreviewInfo(source);
        }
    };

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final int getCalculateHeight() {
        return this.calculateHeight;
    }

    public final int getCalculateWidth() {
        return this.calculateWidth;
    }

    public final int getPreviewHeight() {
        return this.previewHeight;
    }

    public final int getPreviewVideoLength() {
        return this.previewVideoLength;
    }

    public final int getPreviewWidth() {
        return this.previewWidth;
    }

    public final String[] getReverseAudioArray() {
        return this.reverseAudioArray;
    }

    public final String[] getReverseVideoArray() {
        return this.reverseVideoArray;
    }

    public final long getSceneIn() {
        return this.sceneIn;
    }

    public final long getSceneOut() {
        return this.sceneOut;
    }

    public final String[] getTempVideoArray() {
        return this.tempVideoArray;
    }

    public final List<ECommerceIMEditVideoSegment> getVideoList() {
        return this.videoList;
    }

    public final void setCalculateHeight(int i) {
        this.calculateHeight = i;
    }

    public final void setCalculateWidth(int i) {
        this.calculateWidth = i;
    }

    public final void setPreviewVideoLength(int i) {
        this.previewVideoLength = i;
    }

    public final void setReverseAudioArray(String[] strArr) {
        this.reverseAudioArray = strArr;
    }

    public final void setReverseVideoArray(String[] strArr) {
        this.reverseVideoArray = strArr;
    }

    public final void setTempVideoArray(String[] strArr) {
        this.tempVideoArray = strArr;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ECommerceIMEditPreviewInfo(Parcel source) {
        Intrinsics.checkNotNullParameter(source, "source");
        ArrayList arrayListCreateTypedArrayList = source.createTypedArrayList(ECommerceIMEditVideoSegment.CREATOR);
        this(arrayListCreateTypedArrayList == null ? new ArrayList() : arrayListCreateTypedArrayList, source.readInt(), source.readInt(), source.readLong(), source.readLong());
        this.calculateWidth = source.readInt();
        this.calculateHeight = source.readInt();
        this.previewVideoLength = source.readInt();
        this.reverseVideoArray = source.createStringArray();
        this.reverseAudioArray = source.createStringArray();
        this.tempVideoArray = source.createStringArray();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeTypedList(this.videoList);
        dest.writeInt(this.previewWidth);
        dest.writeInt(this.previewHeight);
        dest.writeLong(this.sceneIn);
        dest.writeLong(this.sceneOut);
        dest.writeInt(this.calculateWidth);
        dest.writeInt(this.calculateHeight);
        dest.writeInt(this.previewVideoLength);
        dest.writeStringArray(this.reverseVideoArray);
        dest.writeStringArray(this.reverseAudioArray);
        dest.writeStringArray(this.tempVideoArray);
    }

    public ECommerceIMEditPreviewInfo(List<ECommerceIMEditVideoSegment> videoList, int i, int i2, long j, long j2) {
        Intrinsics.checkNotNullParameter(videoList, "videoList");
        this.videoList = videoList;
        this.previewWidth = i;
        this.previewHeight = i2;
        this.sceneIn = j;
        this.sceneOut = j2;
    }
}
