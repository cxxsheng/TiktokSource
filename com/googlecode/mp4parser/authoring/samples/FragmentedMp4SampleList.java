package com.googlecode.mp4parser.authoring.samples;

import com.coremedia.iso.IsoFile;
import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.Container;
import com.coremedia.iso.boxes.TrackBox;
import com.coremedia.iso.boxes.fragment.MovieFragmentBox;
import com.coremedia.iso.boxes.fragment.TrackExtendsBox;
import com.coremedia.iso.boxes.fragment.TrackFragmentBox;
import com.coremedia.iso.boxes.fragment.TrackFragmentHeaderBox;
import com.coremedia.iso.boxes.fragment.TrackRunBox;
import com.googlecode.mp4parser.AbstractContainerBox;
import com.googlecode.mp4parser.BasicContainer;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.util.CastUtils;
import com.googlecode.mp4parser.util.Path;
import java.io.IOException;
import java.lang.ref.SoftReference;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes41.dex */
public class FragmentedMp4SampleList extends AbstractList<Sample> {
    public List<TrackFragmentBox> allTrafs;
    public int[] firstSamples;
    public IsoFile[] fragments;
    public SoftReference<Sample>[] sampleCache;
    public Container topLevel;
    public TrackBox trackBox;
    public TrackExtendsBox trex;
    public Map<TrackRunBox, SoftReference<ByteBuffer>> trunDataCache = new HashMap();
    public int size_ = -1;

    private List<TrackFragmentBox> initAllFragments() {
        List<TrackFragmentBox> list = this.allTrafs;
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = this.topLevel.getBoxes(MovieFragmentBox.class).iterator();
        while (it.hasNext()) {
            for (TrackFragmentBox trackFragmentBox : ((BasicContainer) it.next()).getBoxes(TrackFragmentBox.class)) {
                if (trackFragmentBox.getTrackFragmentHeaderBox().getTrackId() == this.trackBox.getTrackHeaderBox().getTrackId()) {
                    arrayList.add(trackFragmentBox);
                }
            }
        }
        IsoFile[] isoFileArr = this.fragments;
        if (isoFileArr != null) {
            for (IsoFile isoFile : isoFileArr) {
                Iterator it2 = isoFile.getBoxes(MovieFragmentBox.class).iterator();
                while (it2.hasNext()) {
                    for (TrackFragmentBox trackFragmentBox2 : ((BasicContainer) it2.next()).getBoxes(TrackFragmentBox.class)) {
                        if (trackFragmentBox2.getTrackFragmentHeaderBox().getTrackId() == this.trackBox.getTrackHeaderBox().getTrackId()) {
                            arrayList.add(trackFragmentBox2);
                        }
                    }
                }
            }
        }
        this.allTrafs = arrayList;
        this.firstSamples = new int[arrayList.size()];
        int trafSize = 1;
        for (int i = 0; i < this.allTrafs.size(); i++) {
            this.firstSamples[i] = trafSize;
            trafSize += getTrafSize(this.allTrafs.get(i));
        }
        return arrayList;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        int i = this.size_;
        if (i != -1) {
            return i;
        }
        Iterator it = this.topLevel.getBoxes(MovieFragmentBox.class).iterator();
        int sampleCount = 0;
        while (it.hasNext()) {
            for (TrackFragmentBox trackFragmentBox : ((BasicContainer) it.next()).getBoxes(TrackFragmentBox.class)) {
                if (trackFragmentBox.getTrackFragmentHeaderBox().getTrackId() == this.trackBox.getTrackHeaderBox().getTrackId()) {
                    Iterator it2 = trackFragmentBox.getBoxes(TrackRunBox.class).iterator();
                    while (it2.hasNext()) {
                        sampleCount = (int) (sampleCount + ((TrackRunBox) it2.next()).getSampleCount());
                    }
                }
            }
        }
        for (IsoFile isoFile : this.fragments) {
            Iterator it3 = isoFile.getBoxes(MovieFragmentBox.class).iterator();
            while (it3.hasNext()) {
                for (TrackFragmentBox trackFragmentBox2 : ((BasicContainer) it3.next()).getBoxes(TrackFragmentBox.class)) {
                    if (trackFragmentBox2.getTrackFragmentHeaderBox().getTrackId() == this.trackBox.getTrackHeaderBox().getTrackId()) {
                        Iterator it4 = trackFragmentBox2.getBoxes(TrackRunBox.class).iterator();
                        while (it4.hasNext()) {
                            sampleCount = (int) (sampleCount + ((TrackRunBox) it4.next()).getSampleCount());
                        }
                    }
                }
            }
        }
        this.size_ = sampleCount;
        return sampleCount;
    }

    private int getTrafSize(TrackFragmentBox trackFragmentBox) {
        List<Box> boxes = trackFragmentBox.getBoxes();
        int iL2i = 0;
        for (int i = 0; i < boxes.size(); i++) {
            Box box = boxes.get(i);
            if (box instanceof TrackRunBox) {
                iL2i += CastUtils.l2i(((TrackRunBox) box).getSampleCount());
            }
        }
        return iL2i;
    }

    @Override // java.util.AbstractList, java.util.List
    public Sample get(int i) {
        final long sampleSize;
        final ByteBuffer byteBuffer;
        long sampleSize2;
        Sample sample;
        SoftReference<Sample> softReference = this.sampleCache[i];
        if (softReference != null && (sample = softReference.get()) != null) {
            return sample;
        }
        int i2 = i + 1;
        int length = this.firstSamples.length - 1;
        while (i2 - this.firstSamples[length] < 0) {
            length--;
        }
        TrackFragmentBox trackFragmentBox = this.allTrafs.get(length);
        int i3 = i2 - this.firstSamples[length];
        AbstractContainerBox abstractContainerBox = (AbstractContainerBox) trackFragmentBox.getParent();
        int size = 0;
        for (Box box : trackFragmentBox.getBoxes()) {
            if (box instanceof TrackRunBox) {
                TrackRunBox trackRunBox = (TrackRunBox) box;
                int i4 = i3 - size;
                if (trackRunBox.getEntries().size() <= i4) {
                    size += trackRunBox.getEntries().size();
                } else {
                    List<TrackRunBox.Entry> entries = trackRunBox.getEntries();
                    TrackFragmentHeaderBox trackFragmentHeaderBox = trackFragmentBox.getTrackFragmentHeaderBox();
                    boolean zIsSampleSizePresent = trackRunBox.isSampleSizePresent();
                    boolean zHasDefaultSampleSize = trackFragmentHeaderBox.hasDefaultSampleSize();
                    long dataOffset = 0;
                    if (!zIsSampleSizePresent) {
                        if (zHasDefaultSampleSize) {
                            sampleSize = trackFragmentHeaderBox.getDefaultSampleSize();
                        } else {
                            TrackExtendsBox trackExtendsBox = this.trex;
                            if (trackExtendsBox != null) {
                                sampleSize = trackExtendsBox.getDefaultSampleSize();
                            } else {
                                throw new RuntimeException("File doesn't contain trex box but track fragments aren't fully self contained. Cannot determine sample size.");
                            }
                        }
                    } else {
                        sampleSize = 0;
                    }
                    SoftReference<ByteBuffer> softReference2 = this.trunDataCache.get(trackRunBox);
                    if (softReference2 == null || (byteBuffer = softReference2.get()) == null) {
                        Container parent = abstractContainerBox;
                        if (trackFragmentHeaderBox.hasBaseDataOffset()) {
                            dataOffset = 0 + trackFragmentHeaderBox.getBaseDataOffset();
                            parent = abstractContainerBox.getParent();
                        }
                        if (trackRunBox.isDataOffsetPresent()) {
                            dataOffset += trackRunBox.getDataOffset();
                        }
                        int sampleSize3 = 0;
                        for (TrackRunBox.Entry entry : entries) {
                            if (zIsSampleSizePresent) {
                                sampleSize3 = (int) (sampleSize3 + entry.getSampleSize());
                            } else {
                                sampleSize3 = (int) (sampleSize3 + sampleSize);
                            }
                        }
                        try {
                            byteBuffer = parent.getByteBuffer(dataOffset, sampleSize3);
                            this.trunDataCache.put(trackRunBox, new SoftReference<>(byteBuffer));
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }
                    }
                    int i5 = 0;
                    for (int i6 = 0; i6 < i4; i6++) {
                        if (zIsSampleSizePresent) {
                            sampleSize2 = i5 + entries.get(i6).getSampleSize();
                        } else {
                            sampleSize2 = i5 + sampleSize;
                        }
                        i5 = (int) sampleSize2;
                    }
                    if (zIsSampleSizePresent) {
                        sampleSize = entries.get(i4).getSampleSize();
                    }
                    final int i7 = i5;
                    Sample sample2 = new Sample() { // from class: com.googlecode.mp4parser.authoring.samples.FragmentedMp4SampleList.1
                        @Override // com.googlecode.mp4parser.authoring.Sample
                        public long getSize() {
                            return sampleSize;
                        }

                        @Override // com.googlecode.mp4parser.authoring.Sample
                        public ByteBuffer asByteBuffer() {
                            return (ByteBuffer) ((ByteBuffer) byteBuffer.position(i7)).slice().limit(CastUtils.l2i(sampleSize));
                        }

                        @Override // com.googlecode.mp4parser.authoring.Sample
                        public void writeTo(WritableByteChannel writableByteChannel) throws IOException {
                            writableByteChannel.write(asByteBuffer());
                        }
                    };
                    this.sampleCache[i] = new SoftReference<>(sample2);
                    return sample2;
                }
            }
        }
        throw new RuntimeException("Couldn't find sample in the traf I was looking");
    }

    public FragmentedMp4SampleList(long j, Container container, IsoFile... isoFileArr) {
        this.topLevel = container;
        this.fragments = isoFileArr;
        for (TrackBox trackBox : Path.getPaths(container, "moov[0]/trak")) {
            if (trackBox.getTrackHeaderBox().getTrackId() == j) {
                this.trackBox = trackBox;
            }
        }
        if (this.trackBox != null) {
            for (TrackExtendsBox trackExtendsBox : Path.getPaths(container, "moov[0]/mvex[0]/trex")) {
                if (trackExtendsBox.getTrackId() == this.trackBox.getTrackHeaderBox().getTrackId()) {
                    this.trex = trackExtendsBox;
                }
            }
            this.sampleCache = (SoftReference[]) Array.newInstance((Class<?>) SoftReference.class, size());
            initAllFragments();
            return;
        }
        throw new RuntimeException("This MP4 does not contain track " + j);
    }
}
