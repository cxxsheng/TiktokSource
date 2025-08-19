package com.googlecode.mp4parser.authoring.builder;

import com.googlecode.mp4parser.authoring.Track;
import com.googlecode.mp4parser.util.Mp4Arrays;
import java.util.Arrays;

/* loaded from: classes41.dex */
public class BetterFragmenter implements Fragmenter {
    public double targetDuration;

    public BetterFragmenter(double d) {
        this.targetDuration = d;
    }

    @Override // com.googlecode.mp4parser.authoring.builder.Fragmenter
    public long[] sampleNumbers(Track track) {
        int i;
        double timescale = track.getTrackMetaData().getTimescale();
        long j = (long) (this.targetDuration * timescale);
        long[] jArrCopyOfAndAppend = new long[0];
        long[] syncSamples = track.getSyncSamples();
        long[] sampleDurations = track.getSampleDurations();
        long j2 = 2;
        if (syncSamples != null) {
            int length = syncSamples.length;
            long[] jArr = new long[length];
            long duration = track.getDuration();
            long j3 = 0;
            int i2 = 0;
            long j4 = 0;
            while (i2 < sampleDurations.length) {
                int iBinarySearch = Arrays.binarySearch(syncSamples, i2 + 1);
                if (iBinarySearch >= 0) {
                    jArr[iBinarySearch] = j4;
                }
                j4 += sampleDurations[i2];
                i2++;
                j2 = 2;
            }
            int i3 = 0;
            while (true) {
                i = length - 1;
                if (i3 >= i) {
                    break;
                }
                long j5 = jArr[i3];
                int i4 = i3 + 1;
                long j6 = jArr[i4];
                if (j3 <= j6 && Math.abs(j5 - j3) < Math.abs(j6 - j3)) {
                    jArrCopyOfAndAppend = Mp4Arrays.copyOfAndAppend(jArrCopyOfAndAppend, syncSamples[i3]);
                    j3 = jArr[i3] + j;
                }
                i3 = i4;
            }
            if (duration - jArr[i] > j / j2) {
                return Mp4Arrays.copyOfAndAppend(jArrCopyOfAndAppend, syncSamples[i]);
            }
            return jArrCopyOfAndAppend;
        }
        long[] jArrCopyOfAndAppend2 = {1};
        double d = 0.0d;
        for (int i5 = 1; i5 < sampleDurations.length; i5++) {
            d += sampleDurations[i5] / timescale;
            if (d >= this.targetDuration) {
                if (i5 > 0) {
                    jArrCopyOfAndAppend2 = Mp4Arrays.copyOfAndAppend(jArrCopyOfAndAppend2, i5 + 1);
                }
                d = 0.0d;
            }
        }
        if (d >= this.targetDuration || jArrCopyOfAndAppend2.length <= 1) {
            return jArrCopyOfAndAppend2;
        }
        jArrCopyOfAndAppend2[jArrCopyOfAndAppend2.length - 1] = jArrCopyOfAndAppend2[jArrCopyOfAndAppend2.length - 2] + (((sampleDurations.length + 1) - jArrCopyOfAndAppend2[jArrCopyOfAndAppend2.length - 2]) / 2);
        return jArrCopyOfAndAppend2;
    }
}
