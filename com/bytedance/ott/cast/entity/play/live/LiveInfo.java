package com.bytedance.ott.cast.entity.play.live;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes50.dex */
public final class LiveInfo {

    @SerializedName("room_id")
    public long LIZ;

    @SerializedName("camera_id")
    public long LIZIZ;

    @SerializedName("orientation")
    public int LIZLLL;

    @SerializedName("from_change_camera_pos")
    public boolean LJIIIIZZ;

    @SerializedName("enable_seek")
    public boolean LJIIIZ;

    @SerializedName("room_start_time")
    public long LJIIJ;

    @SerializedName("stream_data")
    public String LIZJ = "";

    @SerializedName("source")
    public String LJ = "";

    @SerializedName("h265_stream_data")
    public String LJFF = "";

    @SerializedName("camera_pos_info_list")
    public List<CameraPosInfo> LJI = new ArrayList();

    @SerializedName("target_camera_pos")
    public String LJII = "";

    @SerializedName("quality_info")
    public LiveQualityInfo LJIIJJI = new LiveQualityInfo();
    public String LJIIL = "";

    static {
        new Companion(0);
    }

    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(int i) {
            this();
        }
    }

    public final List<CameraPosInfo> LIZ() {
        return this.LJI;
    }

    public final boolean LIZIZ() {
        return this.LJIIIZ;
    }

    public final boolean LIZJ() {
        return this.LJIIIIZZ;
    }

    public final String LIZLLL() {
        return this.LJFF;
    }

    public final int LJ() {
        return this.LIZLLL;
    }

    public final long LJFF() {
        return this.LJIIJ;
    }

    public final String LJI() {
        return this.LJ;
    }

    public final String LJII() {
        return this.LIZJ;
    }

    public final String LJIIIIZZ() {
        return this.LJII;
    }

    public final long getCameraId() {
        return this.LIZIZ;
    }

    public final LiveQualityInfo getQualityInfo() {
        return this.LJIIJJI;
    }

    public final long getRoomId() {
        return this.LIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveInfo(roomId=");
        sb.append(this.LIZ);
        sb.append(", streamData='");
        sb.append(this.LIZJ);
        sb.append("', orientation=");
        sb.append(this.LIZLLL);
        sb.append(", source='");
        sb.append(this.LJ);
        sb.append("', h265StreamData='");
        sb.append(this.LJFF);
        sb.append("', cameraPosInfoList=");
        sb.append(this.LJI);
        sb.append(", targetCameraPos='");
        sb.append(this.LJII);
        sb.append("', fromChangeCameraPos=");
        sb.append(this.LJIIIIZZ);
        sb.append(", enableSeek=");
        sb.append(this.LJIIIZ);
        sb.append(", roomStartTime=");
        sb.append(this.LJIIJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LJIIIZ(long j) {
        this.LIZIZ = j;
    }

    public final void LJIIJ(List<CameraPosInfo> list) {
        this.LJI = list;
    }

    public final void LJIIJJI(boolean z) {
        this.LJIIIZ = z;
    }

    public final void LJIIL(boolean z) {
        this.LJIIIIZZ = z;
    }

    public final void LJIILIIL(String str) {
        this.LJFF = str;
    }

    public final void LJIILJJIL(int i) {
        this.LIZLLL = i;
    }

    public final void LJIILL(LiveQualityInfo liveQualityInfo) {
        this.LJIIJJI = liveQualityInfo;
    }

    public final void LJIILLIIL(long j) {
        this.LIZ = j;
    }

    public final void LJIIZILJ(long j) {
        this.LJIIJ = j;
    }

    public final void LJIJ(String str) {
        this.LJ = str;
    }

    public final void LJIJI(String str) {
        this.LIZJ = str;
    }

    public final void LJIJJ(String str) {
        this.LJII = str;
    }
}
