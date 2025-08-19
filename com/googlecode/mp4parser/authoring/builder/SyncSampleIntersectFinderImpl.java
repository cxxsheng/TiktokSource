package com.googlecode.mp4parser.authoring.builder;

import com.coremedia.iso.boxes.OriginalFormatBox;
import com.coremedia.iso.boxes.SampleDescriptionBox;
import com.coremedia.iso.boxes.sampleentry.AudioSampleEntry;
import com.googlecode.mp4parser.AbstractContainerBox;
import com.googlecode.mp4parser.authoring.Movie;
import com.googlecode.mp4parser.authoring.Track;
import com.googlecode.mp4parser.util.Math;
import com.googlecode.mp4parser.util.Path;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Logger;

/* loaded from: classes41.dex */
public class SyncSampleIntersectFinderImpl implements Fragmenter {
    public static Logger LOG = Logger.getLogger(SyncSampleIntersectFinderImpl.class.getName());
    public final int minFragmentDurationSeconds;
    public Movie movie;
    public Track referenceTrack;

    public static String getFormat(Track track) {
        SampleDescriptionBox sampleDescriptionBox = track.getSampleDescriptionBox();
        OriginalFormatBox originalFormatBox = (OriginalFormatBox) Path.getPath((AbstractContainerBox) sampleDescriptionBox, "enc./sinf/frma");
        if (originalFormatBox != null) {
            return originalFormatBox.getDataFormat();
        }
        return sampleDescriptionBox.getSampleEntry().getType();
    }

    @Override // com.googlecode.mp4parser.authoring.builder.Fragmenter
    public long[] sampleNumbers(Track track) {
        long sampleRate;
        if ("vide".equals(track.getHandler())) {
            if (track.getSyncSamples() != null && track.getSyncSamples().length > 0) {
                List<long[]> syncSamplesTimestamps = getSyncSamplesTimestamps(this.movie, track);
                return getCommonIndices(track.getSyncSamples(), getTimes(track, this.movie), track.getTrackMetaData().getTimescale(), (long[][]) syncSamplesTimestamps.toArray(new long[syncSamplesTimestamps.size()][]));
            }
            throw new RuntimeException("Video Tracks need sync samples. Only tracks other than video may have no sync samples.");
        }
        int i = 0;
        if ("soun".equals(track.getHandler())) {
            if (this.referenceTrack == null) {
                for (Track track2 : this.movie.getTracks()) {
                    if (track2.getSyncSamples() != null && "vide".equals(track2.getHandler()) && track2.getSyncSamples().length > 0) {
                        this.referenceTrack = track2;
                    }
                }
            }
            Track track3 = this.referenceTrack;
            if (track3 != null) {
                long[] jArrSampleNumbers = sampleNumbers(track3);
                int size = this.referenceTrack.getSamples().size();
                int length = jArrSampleNumbers.length;
                long[] jArr = new long[length];
                Iterator<Track> it = this.movie.getTracks().iterator();
                while (true) {
                    sampleRate = 192000;
                    if (!it.hasNext()) {
                        break;
                    }
                    Track next = it.next();
                    if (getFormat(track).equals(getFormat(next))) {
                        AudioSampleEntry audioSampleEntry = (AudioSampleEntry) next.getSampleDescriptionBox().getSampleEntry();
                        if (audioSampleEntry.getSampleRate() < 192000) {
                            sampleRate = audioSampleEntry.getSampleRate();
                            double size2 = next.getSamples().size() / size;
                            long j = next.getSampleDurations()[0];
                            int i2 = 0;
                            while (i2 < length) {
                                jArr[i2] = (long) Math.ceil((jArrSampleNumbers[i2] - 1) * size2 * j);
                                i2++;
                                i = 0;
                            }
                        }
                    }
                }
                AudioSampleEntry audioSampleEntry2 = (AudioSampleEntry) track.getSampleDescriptionBox().getSampleEntry();
                long j2 = track.getSampleDurations()[i];
                double sampleRate2 = audioSampleEntry2.getSampleRate() / sampleRate;
                if (sampleRate2 != Math.rint(sampleRate2)) {
                    throw new RuntimeException("Sample rates must be a multiple of the lowest sample rate to create a correct file!");
                }
                while (i < length) {
                    jArr[i] = (long) (((jArr[i] * sampleRate2) / j2) + 1.0d);
                    i++;
                }
                return jArr;
            }
            throw new RuntimeException("There was absolutely no Track with sync samples. I can't work with that!");
        }
        for (Track track4 : this.movie.getTracks()) {
            if (track4.getSyncSamples() != null && track4.getSyncSamples().length > 0) {
                long[] jArrSampleNumbers2 = sampleNumbers(track4);
                int size3 = track4.getSamples().size();
                int length2 = jArrSampleNumbers2.length;
                long[] jArr2 = new long[length2];
                double size4 = track.getSamples().size() / size3;
                for (int i3 = 0; i3 < length2; i3++) {
                    jArr2[i3] = ((long) Math.ceil((jArrSampleNumbers2[i3] - 1) * size4)) + 1;
                }
                return jArr2;
            }
        }
        throw new RuntimeException("There was absolutely no Track with sync samples. I can't work with that!");
    }

    public static List<long[]> getSyncSamplesTimestamps(Movie movie, Track track) {
        long[] syncSamples;
        LinkedList linkedList = new LinkedList();
        for (Track track2 : movie.getTracks()) {
            if (track2.getHandler().equals(track.getHandler()) && (syncSamples = track2.getSyncSamples()) != null && syncSamples.length > 0) {
                linkedList.add(getTimes(track2, movie));
            }
        }
        return linkedList;
    }

    public static long[] getTimes(Track track, Movie movie) {
        long[] syncSamples = track.getSyncSamples();
        long[] jArr = new long[syncSamples.length];
        long jCalculateTracktimesScalingFactor = calculateTracktimesScalingFactor(movie, track);
        long j = 0;
        int i = 0;
        int i2 = 1;
        while (true) {
            long j2 = i2;
            if (j2 > syncSamples[syncSamples.length - 1]) {
                return jArr;
            }
            if (j2 == syncSamples[i]) {
                jArr[i] = j * jCalculateTracktimesScalingFactor;
                i++;
            }
            j += track.getSampleDurations()[i2 - 1];
            i2++;
        }
    }

    public static long calculateTracktimesScalingFactor(Movie movie, Track track) {
        long jLcm = 1;
        for (Track track2 : movie.getTracks()) {
            if (track2.getHandler().equals(track.getHandler()) && track2.getTrackMetaData().getTimescale() != track.getTrackMetaData().getTimescale()) {
                jLcm = Math.lcm(jLcm, track2.getTrackMetaData().getTimescale());
            }
        }
        return jLcm;
    }

    public SyncSampleIntersectFinderImpl(Movie movie, Track track, int i) {
        this.movie = movie;
        this.referenceTrack = track;
        this.minFragmentDurationSeconds = i;
    }

    public long[] getCommonIndices(long[] jArr, long[] jArr2, long j, long[]... jArr3) {
        boolean z;
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        for (int i = 0; i < jArr2.length; i++) {
            boolean z2 = true;
            for (long[] jArr4 : jArr3) {
                if (Arrays.binarySearch(jArr4, jArr2[i]) >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                z2 &= z;
            }
            if (z2) {
                linkedList.add(Long.valueOf(jArr[i]));
                linkedList2.add(Long.valueOf(jArr2[i]));
            }
        }
        if (linkedList.size() < jArr.length * 0.25d) {
            String str = "" + String.format("%5d - Common:  [", Integer.valueOf(linkedList.size()));
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                str = String.valueOf(str) + String.format("%10d,", Long.valueOf(((Long) it.next()).longValue()));
            }
            LOG.warning(String.valueOf(str).concat("]"));
            String str2 = "" + String.format("%5d - In    :  [", Integer.valueOf(jArr.length));
            for (long j2 : jArr) {
                str2 = String.valueOf(str2) + String.format("%10d,", Long.valueOf(j2));
            }
            LOG.warning(String.valueOf(str2).concat("]"));
            LOG.warning("There are less than 25% of common sync samples in the given track.");
            throw new RuntimeException("There are less than 25% of common sync samples in the given track.");
        }
        if (linkedList.size() < jArr.length * 0.5d) {
            LOG.fine("There are less than 50% of common sync samples in the given track. This is implausible but I'm ok to continue.");
        } else if (linkedList.size() < jArr.length) {
            LOG.finest("Common SyncSample positions vs. this tracks SyncSample positions: " + linkedList.size() + " vs. " + jArr.length);
        }
        LinkedList linkedList3 = new LinkedList();
        if (this.minFragmentDurationSeconds > 0) {
            Iterator it2 = linkedList.iterator();
            Iterator it3 = linkedList2.iterator();
            long j3 = -1;
            long j4 = -1;
            while (it2.hasNext() && it3.hasNext()) {
                long jLongValue = ((Long) it2.next()).longValue();
                long jLongValue2 = ((Long) it3.next()).longValue();
                if (j4 == j3 || (jLongValue2 - j4) / j >= this.minFragmentDurationSeconds) {
                    linkedList3.add(Long.valueOf(jLongValue));
                    j4 = jLongValue2;
                }
                j3 = -1;
            }
        } else {
            linkedList3 = linkedList;
        }
        int size = linkedList3.size();
        long[] jArr5 = new long[size];
        for (int i2 = 0; i2 < size; i2++) {
            jArr5[i2] = ((Long) linkedList3.get(i2)).longValue();
        }
        return jArr5;
    }
}
