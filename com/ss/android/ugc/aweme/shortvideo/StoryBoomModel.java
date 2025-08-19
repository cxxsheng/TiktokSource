package com.ss.android.ugc.aweme.shortvideo;

import X.C0S50;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.shortvideo.StoryBoomModel;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class StoryBoomModel implements Parcelable, Serializable {
    public static final C0S50 CREATOR = new Parcelable.Creator<StoryBoomModel>() { // from class: X.0S50
        @Override // android.os.Parcelable.Creator
        public final StoryBoomModel[] newArray(int i) {
            return new StoryBoomModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final StoryBoomModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new StoryBoomModel(parcel);
        }
    };
    public int fps;
    public String originVideoPath;
    public int replayTime;
    public String reverseVideoPath;
    public int singleDuration;
    public int totalDuration;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final int getFps() {
        return this.fps;
    }

    public final String getOriginVideoPath() {
        return this.originVideoPath;
    }

    public final int getReplayTime() {
        return this.replayTime;
    }

    public final String getReverseVideoPath() {
        return this.reverseVideoPath;
    }

    public final int getSingleDuration() {
        return this.singleDuration;
    }

    public final int getTotalDuration() {
        return this.totalDuration;
    }

    public StoryBoomModel() {
        this.replayTime = 3;
        this.fps = 20;
    }

    public final String[] getVideoList() {
        ArrayList arrayList = new ArrayList();
        int i = this.replayTime;
        for (int i2 = 0; i2 < i; i2++) {
            String str = this.reverseVideoPath;
            if (str != null) {
                arrayList.add(str);
            }
            String str2 = this.originVideoPath;
            if (str2 != null) {
                arrayList.add(str2);
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public final void setFps(int i) {
        this.fps = i;
    }

    public final void setOriginVideoPath(String str) {
        this.originVideoPath = str;
    }

    public final void setReplayTime(int i) {
        this.replayTime = i;
    }

    public final void setReverseVideoPath(String str) {
        this.reverseVideoPath = str;
    }

    public final void setSingleDuration(int i) {
        this.singleDuration = i;
    }

    public final void setTotalDuration(int i) {
        this.totalDuration = i;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StoryBoomModel(Parcel parcel) {
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.replayTime = parcel.readInt();
        this.fps = parcel.readInt();
        this.singleDuration = parcel.readInt();
        this.totalDuration = parcel.readInt();
        this.originVideoPath = parcel.readString();
        this.reverseVideoPath = parcel.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeInt(this.replayTime);
        parcel.writeInt(this.fps);
        parcel.writeInt(this.singleDuration);
        parcel.writeInt(this.totalDuration);
        parcel.writeString(this.originVideoPath);
        parcel.writeString(this.reverseVideoPath);
    }
}
