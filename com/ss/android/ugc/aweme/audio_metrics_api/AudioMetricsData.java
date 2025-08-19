package com.ss.android.ugc.aweme.audio_metrics_api;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;

/* loaded from: classes47.dex */
public final class AudioMetricsData {
    public static final Companion Companion = new Companion();
    public static final int LJIIIZ = 1;
    public static final int LJIIJ = 2;
    public static final int LJIIJJI = 4;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public long LJFF;
    public ArrayList<float[]> LJI;
    public String LJIIIIZZ;
    public int LIZ = -1;
    public float LJII = -1.0f;

    public final void setAweme(Aweme aweme) {
    }

    public final void setFormat(int i) {
    }

    public static final class Companion {
        public final int getTYPE_CLOSE() {
            return AudioMetricsData.LJIIJ;
        }

        public final int getTYPE_OPEN() {
            return 0;
        }

        public final int getTYPE_PROCESS() {
            return AudioMetricsData.LJIIIZ;
        }

        public final int getTYPE_PROCESS_END_AND_REPORT() {
            return AudioMetricsData.LJIIJJI;
        }
    }

    public final int getChannels() {
        return this.LIZJ;
    }

    public final int getDuration() {
        return this.LIZLLL;
    }

    public final String getFeedEnterMethod() {
        return this.LJIIIIZZ;
    }

    public final float getPlayVolumeOnStart() {
        return this.LJII;
    }

    public final ArrayList<float[]> getProcessFloatArrayData() {
        return this.LJI;
    }

    public final int getProcessSamples() {
        return this.LJ;
    }

    public final long getProcessTimestamp() {
        return this.LJFF;
    }

    public final int getSamplerate() {
        return this.LIZIZ;
    }

    public final int getType() {
        return this.LIZ;
    }

    public final void setChannels(int i) {
        this.LIZJ = i;
    }

    public final void setDuration(int i) {
        this.LIZLLL = i;
    }

    public final void setFeedEnterMethod(String str) {
        this.LJIIIIZZ = str;
    }

    public final void setPlayVolumeOnStart(float f) {
        this.LJII = f;
    }

    public final void setProcessFloatArrayData(ArrayList<float[]> arrayList) {
        this.LJI = arrayList;
    }

    public final void setProcessSamples(int i) {
        this.LJ = i;
    }

    public final void setProcessTimestamp(long j) {
        this.LJFF = j;
    }

    public final void setSamplerate(int i) {
        this.LIZIZ = i;
    }

    public final void setType(int i) {
        this.LIZ = i;
    }
}
