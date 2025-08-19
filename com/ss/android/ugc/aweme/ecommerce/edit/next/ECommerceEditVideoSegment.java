package com.ss.android.ugc.aweme.ecommerce.edit.next;

import X.C706430Rgc;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.ecommerce.edit.next.ECommerceEditVideoSegment;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class ECommerceEditVideoSegment implements Parcelable, Serializable {
    public String audioPath;
    public ECommerceVideoCutInfo mVideoCutInfo;
    public final ECommerceVideoFileInfo videoFileInfo;
    public final String videoPath;
    public static final C706430Rgc Companion = new Object() { // from class: X.0Rgc
    };
    public static final Parcelable.Creator<ECommerceEditVideoSegment> CREATOR = new Parcelable.Creator<ECommerceEditVideoSegment>() { // from class: X.0Rgb
        @Override // android.os.Parcelable.Creator
        public final ECommerceEditVideoSegment[] newArray(int i) {
            return new ECommerceEditVideoSegment[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ECommerceEditVideoSegment createFromParcel(Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new ECommerceEditVideoSegment(source);
        }
    };

    public final ECommerceEditVideoSegment copy() {
        return copy$default(this, null, null, null, null, 15, null);
    }

    public final ECommerceEditVideoSegment copy(String videoPath) {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        return copy$default(this, videoPath, null, null, null, 14, null);
    }

    public final ECommerceEditVideoSegment copy(String videoPath, String str) {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        return copy$default(this, videoPath, str, null, null, 12, null);
    }

    public final ECommerceEditVideoSegment copy(String videoPath, String str, ECommerceVideoFileInfo ECommerceVideoFileInfo) {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(ECommerceVideoFileInfo, "ECommerceVideoFileInfo");
        return copy$default(this, videoPath, str, ECommerceVideoFileInfo, null, 8, null);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final String getAudioPath() {
        return this.audioPath;
    }

    public final ECommerceVideoCutInfo getMVideoCutInfo() {
        return this.mVideoCutInfo;
    }

    public final ECommerceVideoFileInfo getVideoFileInfo() {
        return this.videoFileInfo;
    }

    public final String getVideoPath() {
        return this.videoPath;
    }

    public final void setAudioPath(String str) {
        this.audioPath = str;
    }

    public final void setMVideoCutInfo(ECommerceVideoCutInfo eCommerceVideoCutInfo) {
        this.mVideoCutInfo = eCommerceVideoCutInfo;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ECommerceEditVideoSegment(Parcel source) {
        Intrinsics.checkNotNullParameter(source, "source");
        String string = source.readString();
        if (string != null) {
            String string2 = source.readString();
            ECommerceVideoFileInfo eCommerceVideoFileInfo = (ECommerceVideoFileInfo) source.readParcelable(ECommerceVideoFileInfo.class.getClassLoader());
            if (eCommerceVideoFileInfo != null) {
                this(string, string2, eCommerceVideoFileInfo);
                this.mVideoCutInfo = (ECommerceVideoCutInfo) source.readParcelable(ECommerceVideoCutInfo.class.getClassLoader());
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

    public ECommerceEditVideoSegment(String videoPath, String str, ECommerceVideoFileInfo videoFileInfo) {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(videoFileInfo, "videoFileInfo");
        this.videoPath = videoPath;
        this.audioPath = str;
        this.videoFileInfo = videoFileInfo;
    }

    public final ECommerceEditVideoSegment copy(String videoPath, String str, ECommerceVideoFileInfo ECommerceVideoFileInfo, ECommerceVideoCutInfo eCommerceVideoCutInfo) {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(ECommerceVideoFileInfo, "ECommerceVideoFileInfo");
        ECommerceEditVideoSegment eCommerceEditVideoSegment = new ECommerceEditVideoSegment(videoPath, str, ECommerceVideoFileInfo);
        eCommerceEditVideoSegment.mVideoCutInfo = eCommerceVideoCutInfo;
        return eCommerceEditVideoSegment;
    }

    public static /* synthetic */ ECommerceEditVideoSegment copy$default(ECommerceEditVideoSegment eCommerceEditVideoSegment, String str, String str2, ECommerceVideoFileInfo eCommerceVideoFileInfo, ECommerceVideoCutInfo eCommerceVideoCutInfo, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                str = eCommerceEditVideoSegment.videoPath;
            }
            if ((i & 2) != 0) {
                str2 = eCommerceEditVideoSegment.audioPath;
            }
            if ((i & 4) != 0) {
                ECommerceVideoFileInfo eCommerceVideoFileInfo2 = eCommerceEditVideoSegment.videoFileInfo;
                eCommerceVideoFileInfo = eCommerceVideoFileInfo2.copy(eCommerceVideoFileInfo2.width, eCommerceVideoFileInfo2.height, eCommerceVideoFileInfo2.duration, eCommerceVideoFileInfo2.fps, eCommerceVideoFileInfo2.bitrate);
            }
            if ((i & 8) != 0) {
                ECommerceVideoCutInfo eCommerceVideoCutInfo2 = eCommerceEditVideoSegment.mVideoCutInfo;
                if (eCommerceVideoCutInfo2 != null) {
                    eCommerceVideoCutInfo = eCommerceVideoCutInfo2.copy(eCommerceVideoCutInfo2.start, eCommerceVideoCutInfo2.end, eCommerceVideoCutInfo2.speed, eCommerceVideoCutInfo2.rotate);
                } else {
                    eCommerceVideoCutInfo = null;
                }
            }
            return eCommerceEditVideoSegment.copy(str, str2, eCommerceVideoFileInfo, eCommerceVideoCutInfo);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
    }
}
