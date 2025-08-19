package com.ss.android.ugc.aweme.shortvideo.cut.model;

import X.C532680Ko3;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.aweme.tools.RecordingSpeed;
import com.ss.android.ugc.aweme.utils.FileMetaInfoQueryManager;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.vesdk.VEUtils;
import com.ss.android.vesdk.clipparam.VEClipAlgorithmParam;

/* loaded from: classes9.dex */
public class VideoSegment implements Parcelable {
    public static final Parcelable.Creator<VideoSegment> CREATOR = new Parcelable.Creator<VideoSegment>() { // from class: X.0Raz
        @Override // android.os.Parcelable.Creator
        public final VideoSegment[] newArray(int i) {
            return new VideoSegment[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VideoSegment createFromParcel(Parcel parcel) {
            return new VideoSegment(parcel);
        }
    };
    public String A;
    public boolean B;
    public String C;
    public int D;
    public boolean E;
    public int a;
    public String b;
    public long c;
    public long d;
    public long e;
    public float f;
    public int g;
    public int h;
    public final String i;
    public boolean j;
    public int k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public float f12381m;
    public final String n;
    public final String o;
    public StickPointVideoSegment p;
    public boolean q;
    public boolean r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f12382t;
    public int u;
    public int v;
    public int w;
    public String x;
    public String y;
    public String z;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final int LIZIZ() {
        if (this.u == 0) {
            LIZ();
        }
        return this.u;
    }

    public final int LIZJ() {
        if (this.w == 0) {
            LIZ();
        }
        return this.w;
    }

    public final long LJ() {
        if (LJIIIZ()) {
            return this.p.getVideoEnd();
        }
        return this.e;
    }

    public final int LJFF() {
        if (this.f12382t == 0) {
            LIZ();
        }
        return this.f12382t;
    }

    public final float LJII() {
        if (LJIIIZ()) {
            return this.p.getSpeed();
        }
        return this.f;
    }

    public final long LJIIIIZZ() {
        if (LJIIIZ()) {
            return this.p.getVideoStart();
        }
        return this.d;
    }

    public final boolean LJIIIZ() {
        if (this.q && this.p != null) {
            return true;
        }
        return false;
    }

    public final void LIZ() {
        if (this.B || TextUtils.isEmpty(this.b)) {
            return;
        }
        try {
            VEUtils.VEVideoFileInfo vEVideoFileInfoLIZ = C532680Ko3.LIZ(this.b);
            if (vEVideoFileInfoLIZ != null) {
                this.g = vEVideoFileInfoLIZ.width;
                this.h = vEVideoFileInfoLIZ.height;
                this.f12382t = vEVideoFileInfoLIZ.fps;
                this.w = vEVideoFileInfoLIZ.codec;
                this.u = vEVideoFileInfoLIZ.bitrate;
                this.v = vEVideoFileInfoLIZ.keyFrameCount;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.cut2.mo.vid148", "fil1viiifnee1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final int[] LIZLLL() {
        int i = this.D;
        if (i == 0) {
            i = this.k;
        }
        if (i != 90 && i != 270) {
            return new int[]{this.g, this.h};
        }
        return new int[]{this.h, this.g};
    }

    public final void LJIIJ(long j) {
        if (LJIIIZ()) {
            this.p.setVideoEnd(j);
        } else {
            this.e = j;
        }
    }

    public final void LJIIL(long j) {
        if (LJIIIZ()) {
            this.p.setVideoStart(j);
        } else {
            this.d = j;
        }
    }

    public final String LJI(boolean z) {
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.a);
            sb.append("");
            return StringBuilderCache.release(sb);
        }
        return this.b;
    }

    public final void LJIIJJI(float f) {
        if (LJIIIZ()) {
            this.p.setSpeed(1.0f);
        } else {
            this.f = f;
        }
    }

    public VideoSegment(MediaModel mediaModel) {
        this.l = 1.0f;
        this.f12381m = 1.0f;
        this.s = VEClipAlgorithmParam.BINGO_EFFECT_NULL;
        String fileLocalUriPath = mediaModel.getFileLocalUriPath();
        this.b = fileLocalUriPath;
        this.C = fileLocalUriPath;
        this.g = mediaModel.getWidth();
        this.h = mediaModel.getHeight();
        this.i = mediaModel.getThumbnail();
        this.c = mediaModel.getDuration();
        this.d = mediaModel.getStartTime();
        if (mediaModel.getEndTime() > 0) {
            this.e = mediaModel.getEndTime();
        } else {
            this.e = this.c;
        }
        this.D = FileMetaInfoQueryManager.LJFF(mediaModel.getOrientation());
        this.f = mediaModel.getSpeed();
        this.n = mediaModel.getLngLatStr();
        this.B = FileAdapterUtils.LJIJI(mediaModel);
    }

    public VideoSegment(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        this.l = 1.0f;
        this.f12381m = 1.0f;
        this.s = VEClipAlgorithmParam.BINGO_EFFECT_NULL;
        this.a = parcel.readInt();
        this.b = parcel.readString();
        this.C = parcel.readString();
        this.D = parcel.readInt();
        this.c = parcel.readLong();
        this.d = parcel.readLong();
        this.e = parcel.readLong();
        this.f = parcel.readFloat();
        this.g = parcel.readInt();
        this.h = parcel.readInt();
        this.i = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.j = z;
        this.k = parcel.readInt();
        this.n = parcel.readString();
        this.o = parcel.readString();
        this.l = parcel.readFloat();
        this.f12381m = parcel.readFloat();
        this.p = (StickPointVideoSegment) parcel.readSerializable();
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.q = z2;
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.r = z3;
        this.s = parcel.readInt();
        if (parcel.readByte() != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.B = z4;
        this.E = parcel.readByte() != 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoSegment)) {
            return false;
        }
        VideoSegment videoSegment = (VideoSegment) obj;
        if (this.a == videoSegment.a && this.c == videoSegment.c && this.d == videoSegment.d && this.e == videoSegment.e && Float.compare(videoSegment.f, this.f) == 0 && this.g == videoSegment.g && this.h == videoSegment.h && this.j == videoSegment.j) {
            String str = this.C;
            String str2 = videoSegment.C;
            if (str == str2 || (str != null && str.equals(str2))) {
                String str3 = this.b;
                String str4 = videoSegment.b;
                if (str3 == str4 || (str3 != null && str3.equals(str4))) {
                    String str5 = this.i;
                    String str6 = videoSegment.i;
                    if (str5 == str6 || (str5 != null && str5.equals(str6))) {
                        String str7 = this.n;
                        String str8 = videoSegment.n;
                        if (str7 == str8 || (str7 != null && str7.equals(str8))) {
                            String str9 = this.o;
                            String str10 = videoSegment.o;
                            if (str9 == str10 || (str9 != null && str9.equals(str10))) {
                                return true;
                            }
                            return false;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.C);
        parcel.writeInt(this.D);
        parcel.writeLong(this.c);
        parcel.writeLong(this.d);
        parcel.writeLong(this.e);
        parcel.writeFloat(this.f);
        parcel.writeInt(this.g);
        parcel.writeInt(this.h);
        parcel.writeString(this.i);
        parcel.writeByte(this.j ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.k);
        parcel.writeString(this.n);
        parcel.writeString(this.o);
        parcel.writeFloat(this.l);
        parcel.writeFloat(this.f12381m);
        parcel.writeSerializable(this.p);
        parcel.writeInt(this.q ? 1 : 0);
        parcel.writeInt(this.r ? 1 : 0);
        parcel.writeInt(this.s);
        parcel.writeByte(this.B ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.E ? (byte) 1 : (byte) 0);
    }

    public VideoSegment(String str, int i, int i2, int i3) {
        this.l = 1.0f;
        this.f12381m = 1.0f;
        this.s = VEClipAlgorithmParam.BINGO_EFFECT_NULL;
        this.b = str;
        this.C = str;
        this.g = i;
        this.h = i2;
        this.i = "";
        long j = i3;
        this.c = j;
        this.e = j;
        this.f = RecordingSpeed.NORMAL.value();
        this.B = FileAdapterUtils.LJIJ(str, false);
    }
}
