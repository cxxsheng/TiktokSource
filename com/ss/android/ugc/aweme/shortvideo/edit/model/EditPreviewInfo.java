package com.ss.android.ugc.aweme.shortvideo.edit.model;

import X.C749900TMz;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.creative.CreativeSuppressCheck;
import com.ss.android.ugc.aweme.draft.DraftTransMark;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@CreativeSuppressCheck
/* loaded from: classes11.dex */
public final class EditPreviewInfo implements Parcelable, Serializable {
    public int calculateHeight;
    public int calculateSourceHeight;
    public int calculateSourceWidth;
    public int calculateWidth;

    @DraftTransMark
    public String draftDir;

    @DraftTransMark
    public final String initDraftDir;
    public int previewHeight;
    public int previewVideoLength;
    public int previewWidth;

    @DraftTransMark
    public String[] reverseAudioArray;

    @DraftTransMark
    public String[] reverseVideoArray;
    public long sceneIn;
    public long sceneOut;

    @DraftTransMark
    public String[] tempVideoArray;

    @DraftTransMark
    public final List<EditVideoSegment> videoList;
    public static final C749900TMz Companion = new Object() { // from class: X.0TMz
    };
    public static final Parcelable.Creator<EditPreviewInfo> CREATOR = new Parcelable.Creator<EditPreviewInfo>() { // from class: X.0TMy
        @Override // android.os.Parcelable.Creator
        public final EditPreviewInfo[] newArray(int i) {
            return new EditPreviewInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final EditPreviewInfo createFromParcel(Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new EditPreviewInfo(source);
        }
    };

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final int getCalculateHeight() {
        return this.calculateHeight;
    }

    public final int getCalculateSourceHeight() {
        return this.calculateSourceHeight;
    }

    public final int getCalculateSourceWidth() {
        return this.calculateSourceWidth;
    }

    public final int getCalculateWidth() {
        return this.calculateWidth;
    }

    public final String getDraftDir() {
        return this.draftDir;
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

    public final List<EditVideoSegment> getVideoList() {
        return this.videoList;
    }

    public final String reverseVideo() {
        String[] strArr = this.reverseVideoArray;
        if (strArr != null) {
            return strArr[0];
        }
        return null;
    }

    public final int[] getTotalVideoHeight() {
        List<EditVideoSegment> list = this.videoList;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((EditVideoSegment) it.next()).getVideoFileInfo().getHeight()));
        }
        return CollectionsKt___CollectionsKt.toIntArray(arrayList);
    }

    public final int[] getTotalVideoWidth() {
        List<EditVideoSegment> list = this.videoList;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((EditVideoSegment) it.next()).getVideoFileInfo().getWidth()));
        }
        return CollectionsKt___CollectionsKt.toIntArray(arrayList);
    }

    public final void setCalculateHeight(int i) {
        this.calculateHeight = i;
    }

    public final void setCalculateSourceHeight(int i) {
        this.calculateSourceHeight = i;
    }

    public final void setCalculateSourceWidth(int i) {
        this.calculateSourceWidth = i;
    }

    public final void setCalculateWidth(int i) {
        this.calculateWidth = i;
    }

    public final void setPreviewHeight(int i) {
        this.previewHeight = i;
    }

    public final void setPreviewVideoLength(int i) {
        this.previewVideoLength = i;
    }

    public final void setPreviewWidth(int i) {
        this.previewWidth = i;
    }

    public final void setReverseAudioArray(String[] strArr) {
        this.reverseAudioArray = strArr;
    }

    public final void setReverseVideoArray(String[] strArr) {
        this.reverseVideoArray = strArr;
    }

    public final void setSceneIn(long j) {
        this.sceneIn = j;
    }

    public final void setSceneOut(long j) {
        this.sceneOut = j;
    }

    public final void setTempVideoArray(String[] strArr) {
        this.tempVideoArray = strArr;
    }

    public final void setDraftDir(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.draftDir = str;
    }

    public final EditPreviewInfo cloneWithNewVideos(List<EditVideoSegment> newVideoList) {
        Intrinsics.checkNotNullParameter(newVideoList, "newVideoList");
        EditPreviewInfo editPreviewInfo = new EditPreviewInfo(newVideoList, this.previewWidth, this.previewHeight, this.sceneIn, this.sceneOut, this.draftDir);
        editPreviewInfo.calculateWidth = this.calculateWidth;
        editPreviewInfo.calculateHeight = this.calculateHeight;
        editPreviewInfo.previewVideoLength = this.previewVideoLength;
        editPreviewInfo.reverseVideoArray = this.reverseVideoArray;
        editPreviewInfo.reverseAudioArray = this.reverseAudioArray;
        editPreviewInfo.tempVideoArray = this.tempVideoArray;
        return editPreviewInfo;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public EditPreviewInfo(Parcel source) {
        Intrinsics.checkNotNullParameter(source, "source");
        ArrayList arrayListCreateTypedArrayList = source.createTypedArrayList(EditVideoSegment.CREATOR);
        this(arrayListCreateTypedArrayList == null ? new ArrayList() : arrayListCreateTypedArrayList, source.readInt(), source.readInt(), source.readLong(), source.readLong(), "");
        String string = source.readString();
        this.draftDir = string == null ? "" : string;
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
        dest.writeString(this.draftDir);
        dest.writeInt(this.calculateWidth);
        dest.writeInt(this.calculateHeight);
        dest.writeInt(this.previewVideoLength);
        dest.writeStringArray(this.reverseVideoArray);
        dest.writeStringArray(this.reverseAudioArray);
        dest.writeStringArray(this.tempVideoArray);
    }

    public final void updateReverseVideoContent(String[] strArr, String[] strArr2, String[] strArr3) {
        this.reverseVideoArray = strArr;
        this.reverseAudioArray = strArr2;
        this.tempVideoArray = strArr3;
    }

    public EditPreviewInfo(List<EditVideoSegment> videoList, int i, int i2, long j, long j2, String initDraftDir) {
        Intrinsics.checkNotNullParameter(videoList, "videoList");
        Intrinsics.checkNotNullParameter(initDraftDir, "initDraftDir");
        this.videoList = videoList;
        this.previewWidth = i;
        this.previewHeight = i2;
        this.sceneIn = j;
        this.sceneOut = j2;
        this.initDraftDir = initDraftDir;
        this.draftDir = initDraftDir;
    }
}
