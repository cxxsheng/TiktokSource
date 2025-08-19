package com.googlecode.mp4parser.authoring.tracks;

import O.O;
import com.coremedia.iso.boxes.CompositionTimeToSample;
import com.coremedia.iso.boxes.SampleDependencyTypeBox;
import com.coremedia.iso.boxes.SampleDescriptionBox;
import com.coremedia.iso.boxes.SubSampleInformationBox;
import com.coremedia.iso.boxes.TimeToSampleBox;
import com.googlecode.mp4parser.authoring.AbstractTrack;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.Track;
import com.googlecode.mp4parser.authoring.TrackMetaData;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes41.dex */
public class CroppedTrack extends AbstractTrack {
    public static final /* synthetic */ boolean $assertionsDisabled = false;
    public int fromSample;
    public Track origTrack;
    public int toSample;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.origTrack.close();
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public String getHandler() {
        return this.origTrack.getHandler();
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public SampleDescriptionBox getSampleDescriptionBox() {
        return this.origTrack.getSampleDescriptionBox();
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractTrack, com.googlecode.mp4parser.authoring.Track
    public SubSampleInformationBox getSubsampleInformationBox() {
        return this.origTrack.getSubsampleInformationBox();
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public TrackMetaData getTrackMetaData() {
        return this.origTrack.getTrackMetaData();
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public List<Sample> getSamples() {
        return this.origTrack.getSamples().subList(this.fromSample, this.toSample);
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractTrack, com.googlecode.mp4parser.authoring.Track
    public List<CompositionTimeToSample.Entry> getCompositionTimeEntries() {
        return getCompositionTimeEntries(this.origTrack.getCompositionTimeEntries(), this.fromSample, this.toSample);
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public synchronized long[] getSampleDurations() {
        long[] jArr;
        int i = this.toSample - this.fromSample;
        jArr = new long[i];
        System.arraycopy(this.origTrack.getSampleDurations(), this.fromSample, jArr, 0, i);
        return jArr;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractTrack, com.googlecode.mp4parser.authoring.Track
    public List<SampleDependencyTypeBox.Entry> getSampleDependencies() {
        if (this.origTrack.getSampleDependencies() != null && !this.origTrack.getSampleDependencies().isEmpty()) {
            return this.origTrack.getSampleDependencies().subList(this.fromSample, this.toSample);
        }
        return null;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractTrack, com.googlecode.mp4parser.authoring.Track
    public synchronized long[] getSyncSamples() {
        if (this.origTrack.getSyncSamples() != null) {
            long[] syncSamples = this.origTrack.getSyncSamples();
            int length = syncSamples.length;
            int i = 0;
            while (i < syncSamples.length && syncSamples[i] < this.fromSample) {
                i++;
            }
            while (length > 0 && this.toSample < syncSamples[length - 1]) {
                length--;
            }
            int i2 = length - i;
            long[] jArr = new long[i2];
            System.arraycopy(this.origTrack.getSyncSamples(), i, jArr, 0, i2);
            for (int i3 = 0; i3 < i2; i3++) {
                jArr[i3] = jArr[i3] - this.fromSample;
            }
            return jArr;
        }
        return null;
    }

    public CroppedTrack(Track track, long j, long j2) {
        super(O.C("crop(", track.getName(), ")"));
        this.origTrack = track;
        this.fromSample = (int) j;
        this.toSample = (int) j2;
    }

    public static List<CompositionTimeToSample.Entry> getCompositionTimeEntries(List<CompositionTimeToSample.Entry> list, long j, long j2) {
        CompositionTimeToSample.Entry next;
        if (list != null && !list.isEmpty()) {
            ListIterator<CompositionTimeToSample.Entry> listIterator = list.listIterator();
            ArrayList arrayList = new ArrayList();
            long count = 0;
            while (true) {
                next = listIterator.next();
                if (next.getCount() + count > j) {
                    break;
                }
                count += next.getCount();
            }
            if (next.getCount() + count >= j2) {
                arrayList.add(new CompositionTimeToSample.Entry((int) (j2 - j), next.getOffset()));
                return arrayList;
            }
            arrayList.add(new CompositionTimeToSample.Entry((int) ((next.getCount() + count) - j), next.getOffset()));
            int count2 = next.getCount();
            while (true) {
                count += count2;
                if (!listIterator.hasNext()) {
                    break;
                }
                next = listIterator.next();
                if (next.getCount() + count >= j2) {
                    break;
                }
                arrayList.add(next);
                count2 = next.getCount();
            }
            arrayList.add(new CompositionTimeToSample.Entry((int) (j2 - count), next.getOffset()));
            return arrayList;
        }
        return null;
    }

    public static List<TimeToSampleBox.Entry> getDecodingTimeEntries(List<TimeToSampleBox.Entry> list, long j, long j2) {
        TimeToSampleBox.Entry next;
        if (list != null && !list.isEmpty()) {
            ListIterator<TimeToSampleBox.Entry> listIterator = list.listIterator();
            LinkedList linkedList = new LinkedList();
            long count = 0;
            while (true) {
                next = listIterator.next();
                if (next.getCount() + count > j) {
                    break;
                }
                count += next.getCount();
            }
            if (next.getCount() + count >= j2) {
                linkedList.add(new TimeToSampleBox.Entry(j2 - j, next.getDelta()));
                return linkedList;
            }
            linkedList.add(new TimeToSampleBox.Entry((next.getCount() + count) - j, next.getDelta()));
            long count2 = next.getCount();
            while (true) {
                count += count2;
                if (!listIterator.hasNext()) {
                    break;
                }
                next = listIterator.next();
                if (next.getCount() + count >= j2) {
                    break;
                }
                linkedList.add(next);
                count2 = next.getCount();
            }
            linkedList.add(new TimeToSampleBox.Entry(j2 - count, next.getDelta()));
            return linkedList;
        }
        return null;
    }
}
