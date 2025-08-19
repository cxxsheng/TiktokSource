package com.ss.android.ugc.aweme.ecommerce.im.edit.next;

import X.C706520Rgl;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.ecommerce.im.edit.next.ECommerceIMEditVideoSegment;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class ECommerceIMEditVideoSegment implements Parcelable, Serializable {
    public String audioPath;
    public ECommerceIMVideoCutInfo mVideoCutInfo;
    public final ECommerceIMVideoFileInfo videoFileInfo;
    public final String videoPath;
    public static final C706520Rgl Companion = new Object() { // from class: X.0Rgl
    };
    public static final Parcelable.Creator<ECommerceIMEditVideoSegment> CREATOR = new Parcelable.Creator<ECommerceIMEditVideoSegment>() { // from class: X.0Rgh
        @Override // android.os.Parcelable.Creator
        public final ECommerceIMEditVideoSegment[] newArray(int i) {
            return new ECommerceIMEditVideoSegment[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ECommerceIMEditVideoSegment createFromParcel(Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new ECommerceIMEditVideoSegment(source);
        }
    };

    public final ECommerceIMEditVideoSegment copy() {
        return copy$default(this, null, null, null, null, 15, null);
    }

    public final ECommerceIMEditVideoSegment copy(String videoPath) {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        return copy$default(this, videoPath, null, null, null, 14, null);
    }

    public final ECommerceIMEditVideoSegment copy(String videoPath, String str) {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        return copy$default(this, videoPath, str, null, null, 12, null);
    }

    public final ECommerceIMEditVideoSegment copy(String videoPath, String str, ECommerceIMVideoFileInfo ECommerceIMVideoFileInfo) {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(ECommerceIMVideoFileInfo, "ECommerceIMVideoFileInfo");
        return copy$default(this, videoPath, str, ECommerceIMVideoFileInfo, null, 8, null);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final String getAudioPath() {
        return this.audioPath;
    }

    public final ECommerceIMVideoCutInfo getMVideoCutInfo() {
        return this.mVideoCutInfo;
    }

    public final ECommerceIMVideoFileInfo getVideoFileInfo() {
        return this.videoFileInfo;
    }

    public final String getVideoPath() {
        return this.videoPath;
    }

    public final void setAudioPath(String str) {
        this.audioPath = str;
    }

    public final void setMVideoCutInfo(ECommerceIMVideoCutInfo eCommerceIMVideoCutInfo) {
        this.mVideoCutInfo = eCommerceIMVideoCutInfo;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ECommerceIMEditVideoSegment(Parcel source) {
        Intrinsics.checkNotNullParameter(source, "source");
        String string = source.readString();
        if (string != null) {
            String string2 = source.readString();
            ECommerceIMVideoFileInfo eCommerceIMVideoFileInfo = (ECommerceIMVideoFileInfo) source.readParcelable(ECommerceIMVideoFileInfo.class.getClassLoader());
            if (eCommerceIMVideoFileInfo != null) {
                this(string, string2, eCommerceIMVideoFileInfo);
                this.mVideoCutInfo = (ECommerceIMVideoCutInfo) source.readParcelable(ECommerceIMVideoCutInfo.class.getClassLoader());
                return;
            }
            throw new IllegalArgumentException("create EditVideoSegment instance with invalid VideoFileInfo");
        }
        throw new IllegalArgumentException("create EditVideoSegment instance with invalid videoPath");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.videoPath);
        dest.writeString(this.audioPath);
        dest.writeParcelable(this.videoFileInfo, i);
        dest.writeParcelable(this.mVideoCutInfo, i);
    }

    public ECommerceIMEditVideoSegment(String videoPath, String str, ECommerceIMVideoFileInfo videoFileInfo) {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(videoFileInfo, "videoFileInfo");
        this.videoPath = videoPath;
        this.audioPath = str;
        this.videoFileInfo = videoFileInfo;
    }

    public final ECommerceIMEditVideoSegment copy(String videoPath, String str, ECommerceIMVideoFileInfo ECommerceIMVideoFileInfo, ECommerceIMVideoCutInfo eCommerceIMVideoCutInfo) {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(ECommerceIMVideoFileInfo, "ECommerceIMVideoFileInfo");
        ECommerceIMEditVideoSegment eCommerceIMEditVideoSegment = new ECommerceIMEditVideoSegment(videoPath, str, ECommerceIMVideoFileInfo);
        eCommerceIMEditVideoSegment.mVideoCutInfo = eCommerceIMVideoCutInfo;
        return eCommerceIMEditVideoSegment;
    }

    public static /* synthetic */ ECommerceIMEditVideoSegment copy$default(ECommerceIMEditVideoSegment eCommerceIMEditVideoSegment, String str, String str2, ECommerceIMVideoFileInfo eCommerceIMVideoFileInfo, ECommerceIMVideoCutInfo eCommerceIMVideoCutInfo, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                str = eCommerceIMEditVideoSegment.videoPath;
            }
            if ((i & 2) != 0) {
                str2 = eCommerceIMEditVideoSegment.audioPath;
            }
            if ((i & 4) != 0) {
                ECommerceIMVideoFileInfo eCommerceIMVideoFileInfo2 = eCommerceIMEditVideoSegment.videoFileInfo;
                eCommerceIMVideoFileInfo = eCommerceIMVideoFileInfo2.copy(eCommerceIMVideoFileInfo2.width, eCommerceIMVideoFileInfo2.height, eCommerceIMVideoFileInfo2.duration, eCommerceIMVideoFileInfo2.fps, eCommerceIMVideoFileInfo2.bitrate);
            }
            if ((i & 8) != 0) {
                ECommerceIMVideoCutInfo eCommerceIMVideoCutInfo2 = eCommerceIMEditVideoSegment.mVideoCutInfo;
                if (eCommerceIMVideoCutInfo2 != null) {
                    eCommerceIMVideoCutInfo = eCommerceIMVideoCutInfo2.copy(eCommerceIMVideoCutInfo2.start, eCommerceIMVideoCutInfo2.end, eCommerceIMVideoCutInfo2.speed, eCommerceIMVideoCutInfo2.rotate);
                } else {
                    eCommerceIMVideoCutInfo = null;
                }
            }
            return eCommerceIMEditVideoSegment.copy(str, str2, eCommerceIMVideoFileInfo, eCommerceIMVideoCutInfo);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
    }
}
