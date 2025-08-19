package com.googlecode.mp4parser.authoring.samples;

import com.coremedia.iso.boxes.Container;
import com.coremedia.iso.boxes.MovieBox;
import com.coremedia.iso.boxes.SampleSizeBox;
import com.coremedia.iso.boxes.SampleToChunkBox;
import com.coremedia.iso.boxes.TrackBox;
import com.googlecode.mp4parser.BasicContainer;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.util.CastUtils;
import com.googlecode.mp4parser.util.Logger;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.ref.SoftReference;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes41.dex */
public class DefaultMp4SampleList extends AbstractList<Sample> {
    public static final Logger LOG = Logger.getLogger(DefaultMp4SampleList.class);
    public SoftReference<ByteBuffer>[] cache;
    public int[] chunkNumsStartSampleNum;
    public long[] chunkOffsets;
    public long[] chunkSizes;
    public int lastChunk;
    public long[][] sampleOffsetsWithinChunks;
    public SampleSizeBox ssb;
    public Container topLevel;
    public TrackBox trackBox;

    public class SampleImpl implements Sample {
        public int index;

        @Override // com.googlecode.mp4parser.authoring.Sample
        public long getSize() {
            return DefaultMp4SampleList.this.ssb.getSampleSizeAtIndex(this.index);
        }

        public String toString() {
            return "Sample(index: " + this.index + " size: " + DefaultMp4SampleList.this.ssb.getSampleSizeAtIndex(this.index) + ")";
        }

        @Override // com.googlecode.mp4parser.authoring.Sample
        public synchronized ByteBuffer asByteBuffer() {
            long j;
            ByteBuffer byteBuffer;
            int chunkForSample = DefaultMp4SampleList.this.getChunkForSample(this.index);
            DefaultMp4SampleList defaultMp4SampleList = DefaultMp4SampleList.this;
            SoftReference<ByteBuffer> softReference = defaultMp4SampleList.cache[chunkForSample];
            int i = this.index - (defaultMp4SampleList.chunkNumsStartSampleNum[chunkForSample] - 1);
            long j2 = chunkForSample;
            long[] jArr = defaultMp4SampleList.sampleOffsetsWithinChunks[CastUtils.l2i(j2)];
            j = jArr[i];
            if (softReference == null || (byteBuffer = softReference.get()) == null) {
                try {
                    DefaultMp4SampleList defaultMp4SampleList2 = DefaultMp4SampleList.this;
                    byteBuffer = defaultMp4SampleList2.topLevel.getByteBuffer(defaultMp4SampleList2.chunkOffsets[CastUtils.l2i(j2)], jArr[jArr.length - 1] + DefaultMp4SampleList.this.ssb.getSampleSizeAtIndex((r11 + jArr.length) - 1));
                    DefaultMp4SampleList.this.cache[chunkForSample] = new SoftReference<>(byteBuffer);
                } catch (IOException e) {
                    StringWriter stringWriter = new StringWriter();
                    e.printStackTrace(new PrintWriter(stringWriter));
                    DefaultMp4SampleList.LOG.logError(stringWriter.toString());
                    throw new IndexOutOfBoundsException(e.getMessage());
                }
            }
            return (ByteBuffer) ((ByteBuffer) byteBuffer.duplicate().position(CastUtils.l2i(j))).slice().limit(CastUtils.l2i(DefaultMp4SampleList.this.ssb.getSampleSizeAtIndex(this.index)));
        }

        @Override // com.googlecode.mp4parser.authoring.Sample
        public void writeTo(WritableByteChannel writableByteChannel) throws IOException {
            writableByteChannel.write(asByteBuffer());
        }

        public SampleImpl(int i) {
            this.index = i;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return CastUtils.l2i(this.trackBox.getSampleTableBox().getSampleSizeBox().getSampleCount());
    }

    @Override // java.util.AbstractList, java.util.List
    public Sample get(int i) {
        if (i < this.ssb.getSampleCount()) {
            return new SampleImpl(i);
        }
        throw new IndexOutOfBoundsException();
    }

    public synchronized int getChunkForSample(int i) {
        int i2 = i + 1;
        int[] iArr = this.chunkNumsStartSampleNum;
        int i3 = this.lastChunk;
        int i4 = iArr[i3];
        if (i2 >= i4 && i2 < iArr[i3 + 1]) {
            return i3;
        }
        if (i2 < i4) {
            this.lastChunk = 0;
            while (true) {
                int[] iArr2 = this.chunkNumsStartSampleNum;
                int i5 = this.lastChunk;
                if (iArr2[i5 + 1] <= i2) {
                    this.lastChunk = i5 + 1;
                } else {
                    return i5;
                }
            }
        } else {
            this.lastChunk = i3 + 1;
            while (true) {
                int[] iArr3 = this.chunkNumsStartSampleNum;
                int i6 = this.lastChunk;
                if (iArr3[i6 + 1] <= i2) {
                    this.lastChunk = i6 + 1;
                } else {
                    return i6;
                }
            }
        }
    }

    public DefaultMp4SampleList(long j, Container container) {
        int i;
        this.topLevel = container;
        int i2 = 0;
        for (TrackBox trackBox : ((BasicContainer) container.getBoxes(MovieBox.class).get(0)).getBoxes(TrackBox.class)) {
            if (trackBox.getTrackHeaderBox().getTrackId() == j) {
                this.trackBox = trackBox;
            }
        }
        TrackBox trackBox2 = this.trackBox;
        if (trackBox2 != null) {
            long[] chunkOffsets = trackBox2.getSampleTableBox().getChunkOffsetBox().getChunkOffsets();
            this.chunkOffsets = chunkOffsets;
            this.chunkSizes = new long[chunkOffsets.length];
            SoftReference<ByteBuffer>[] softReferenceArr = new SoftReference[chunkOffsets.length];
            this.cache = softReferenceArr;
            Arrays.fill(softReferenceArr, new SoftReference(null));
            this.sampleOffsetsWithinChunks = new long[this.chunkOffsets.length][];
            this.ssb = this.trackBox.getSampleTableBox().getSampleSizeBox();
            List<SampleToChunkBox.Entry> entries = this.trackBox.getSampleTableBox().getSampleToChunkBox().getEntries();
            SampleToChunkBox.Entry[] entryArr = (SampleToChunkBox.Entry[]) entries.toArray(new SampleToChunkBox.Entry[entries.size()]);
            SampleToChunkBox.Entry entry = entryArr[0];
            long firstChunk = entry.getFirstChunk();
            int iL2i = CastUtils.l2i(entry.getSamplesPerChunk());
            int size = size();
            int i3 = 0;
            int i4 = 0;
            int i5 = 1;
            int i6 = 1;
            do {
                i3++;
                if (i3 == firstChunk) {
                    if (entryArr.length > i5) {
                        SampleToChunkBox.Entry entry2 = entryArr[i5];
                        int iL2i2 = CastUtils.l2i(entry2.getSamplesPerChunk());
                        firstChunk = entry2.getFirstChunk();
                        i4 = iL2i;
                        iL2i = iL2i2;
                        i5++;
                    } else {
                        i4 = iL2i;
                        iL2i = -1;
                        firstChunk = Long.MAX_VALUE;
                    }
                }
                this.sampleOffsetsWithinChunks[i3 - 1] = new long[i4];
                i6 += i4;
            } while (i6 <= size);
            this.chunkNumsStartSampleNum = new int[i3 + 1];
            SampleToChunkBox.Entry entry3 = entryArr[0];
            long firstChunk2 = entry3.getFirstChunk();
            int iL2i3 = CastUtils.l2i(entry3.getSamplesPerChunk());
            int i7 = 0;
            int i8 = 0;
            int i9 = 1;
            int i10 = 1;
            while (true) {
                i = i7 + 1;
                this.chunkNumsStartSampleNum[i7] = i9;
                if (i == firstChunk2) {
                    if (entryArr.length > i10) {
                        SampleToChunkBox.Entry entry4 = entryArr[i10];
                        int iL2i4 = CastUtils.l2i(entry4.getSamplesPerChunk());
                        firstChunk2 = entry4.getFirstChunk();
                        i8 = iL2i3;
                        iL2i3 = iL2i4;
                        i10++;
                    } else {
                        i8 = iL2i3;
                        iL2i3 = -1;
                        firstChunk2 = Long.MAX_VALUE;
                    }
                }
                i9 += i8;
                if (i9 > size) {
                    break;
                } else {
                    i7 = i;
                }
            }
            this.chunkNumsStartSampleNum[i] = Integer.MAX_VALUE;
            long sampleSizeAtIndex = 0;
            for (int i11 = 1; i11 <= this.ssb.getSampleCount(); i11++) {
                while (i11 == this.chunkNumsStartSampleNum[i2]) {
                    i2++;
                    sampleSizeAtIndex = 0;
                }
                long[] jArr = this.chunkSizes;
                int i12 = i2 - 1;
                int i13 = i11 - 1;
                jArr[i12] = jArr[i12] + this.ssb.getSampleSizeAtIndex(i13);
                this.sampleOffsetsWithinChunks[i12][i11 - this.chunkNumsStartSampleNum[i12]] = sampleSizeAtIndex;
                sampleSizeAtIndex += this.ssb.getSampleSizeAtIndex(i13);
            }
            return;
        }
        throw new RuntimeException("This MP4 does not contain track " + j);
    }
}
