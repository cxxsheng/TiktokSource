package com.ss.android.ugc.aweme.shortvideo.cut.model;

import X.C410370FwG;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.shortvideo.cut.model.CutVideoContext;
import com.ss.android.ugc.aweme.tools.RecordingSpeed;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes42.dex */
public class CutVideoContext implements Parcelable, Serializable {
    public static final Parcelable.Creator<CutVideoContext> CREATOR = new Parcelable.Creator<CutVideoContext>() { // from class: X.1AMw
        @Override // android.os.Parcelable.Creator
        public final CutVideoContext[] newArray(int i) {
            return new CutVideoContext[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CutVideoContext createFromParcel(Parcel parcel) {
            return new CutVideoContext(parcel);
        }
    };
    public float totalSpeed;
    public List<VideoSegment> videoSegmentList;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CutVideoContext() {
    }

    public List<VideoSegment> getVideoSegmentList() {
        return this.videoSegmentList;
    }

    public void resetVideoSegmentList() {
        if (C410370FwG.LIZ(this.videoSegmentList)) {
            return;
        }
        for (int i = 0; i < this.videoSegmentList.size(); i++) {
            VideoSegment videoSegment = this.videoSegmentList.get(i);
            videoSegment.d = 0L;
            videoSegment.e = videoSegment.c;
            videoSegment.f = RecordingSpeed.NORMAL.value();
            videoSegment.k = 0;
            videoSegment.D = 0;
            videoSegment.j = false;
        }
    }

    public void setSpeed(float f) {
        this.totalSpeed = f;
    }

    public void setVideoSegmentList(List<VideoSegment> list) {
        this.videoSegmentList = list;
    }

    public CutVideoContext(Parcel parcel) {
        this.totalSpeed = parcel.readFloat();
        ArrayList arrayList = new ArrayList();
        this.videoSegmentList = arrayList;
        parcel.readList(arrayList, VideoSegment.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeDouble(this.totalSpeed);
        parcel.writeList(this.videoSegmentList);
    }
}
