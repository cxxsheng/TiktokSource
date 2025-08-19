package com.googlecode.mp4parser.authoring.tracks;

import com.coremedia.iso.boxes.SampleDescriptionBox;
import com.coremedia.iso.boxes.sampleentry.AudioSampleEntry;
import com.googlecode.mp4parser.DataSource;
import com.googlecode.mp4parser.authoring.AbstractTrack;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.SampleImpl;
import com.googlecode.mp4parser.authoring.TrackMetaData;
import com.googlecode.mp4parser.boxes.mp4.ESDescriptorBox;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BitReaderBuffer;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.DecoderConfigDescriptor;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.ESDescriptor;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.SLConfigDescriptor;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes41.dex */
public class MP3TrackImpl extends AbstractTrack {
    public long avgBitRate;
    public final DataSource dataSource;
    public long[] durations;
    public MP3Header firstHeader;
    public long maxBitRate;
    public SampleDescriptionBox sampleDescriptionBox;
    public List<Sample> samples;
    public TrackMetaData trackMetaData;
    public static final int[] SAMPLE_RATE = {44100, 48000, 32000, 0};
    public static final int[] BIT_RATE = {0, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 0};

    @Override // com.googlecode.mp4parser.authoring.Track
    public String getHandler() {
        return "soun";
    }

    public String toString() {
        return "MP3TrackImpl";
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public SampleDescriptionBox getSampleDescriptionBox() {
        return this.sampleDescriptionBox;
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public long[] getSampleDurations() {
        return this.durations;
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public List<Sample> getSamples() {
        return this.samples;
    }

    @Override // com.googlecode.mp4parser.authoring.Track
    public TrackMetaData getTrackMetaData() {
        return this.trackMetaData;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.dataSource.close();
    }

    public class MP3Header {
        public int bitRate;
        public int bitRateIndex;
        public int channelCount;
        public int channelMode;
        public int layer;
        public int mpegVersion;
        public int padding;
        public int protectionAbsent;
        public int sampleFrequencyIndex;
        public int sampleRate;

        public int getFrameLength() {
            return ((this.bitRate * 144) / this.sampleRate) + this.padding;
        }

        public MP3Header() {
        }
    }

    public MP3TrackImpl(DataSource dataSource) {
        this(dataSource, "eng");
    }

    private MP3Header readSamples(DataSource dataSource) throws IOException {
        MP3Header mP3Header = null;
        while (true) {
            long jPosition = dataSource.position();
            MP3Header mP3Header2 = readMP3Header(dataSource);
            if (mP3Header2 == null) {
                return mP3Header;
            }
            if (mP3Header == null) {
                mP3Header = mP3Header2;
            }
            dataSource.position(jPosition);
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(mP3Header2.getFrameLength());
            dataSource.read(byteBufferAllocate);
            byteBufferAllocate.rewind();
            this.samples.add(new SampleImpl(byteBufferAllocate));
        }
    }

    private MP3Header readMP3Header(DataSource dataSource) throws IOException {
        MP3Header mP3Header = new MP3Header();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        while (byteBufferAllocate.position() < 4) {
            if (dataSource.read(byteBufferAllocate) == -1) {
                return null;
            }
        }
        int i = 2;
        if (byteBufferAllocate.get(0) == 84 && byteBufferAllocate.get(1) == 65 && byteBufferAllocate.get(2) == 71) {
            return null;
        }
        BitReaderBuffer bitReaderBuffer = new BitReaderBuffer((ByteBuffer) byteBufferAllocate.rewind());
        if (bitReaderBuffer.readBits(11) == 2047) {
            int bits = bitReaderBuffer.readBits(2);
            mP3Header.mpegVersion = bits;
            if (bits == 3) {
                int bits2 = bitReaderBuffer.readBits(2);
                mP3Header.layer = bits2;
                if (bits2 == 1) {
                    mP3Header.protectionAbsent = bitReaderBuffer.readBits(1);
                    int bits3 = bitReaderBuffer.readBits(4);
                    mP3Header.bitRateIndex = bits3;
                    int i2 = BIT_RATE[bits3];
                    mP3Header.bitRate = i2;
                    if (i2 != 0) {
                        int bits4 = bitReaderBuffer.readBits(2);
                        mP3Header.sampleFrequencyIndex = bits4;
                        int i3 = SAMPLE_RATE[bits4];
                        mP3Header.sampleRate = i3;
                        if (i3 != 0) {
                            mP3Header.padding = bitReaderBuffer.readBits(1);
                            bitReaderBuffer.readBits(1);
                            int bits5 = bitReaderBuffer.readBits(2);
                            mP3Header.channelMode = bits5;
                            if (bits5 == 3) {
                                i = 1;
                            }
                            mP3Header.channelCount = i;
                            return mP3Header;
                        }
                        throw new IOException("Unexpected (reserved) sample rate frequency");
                    }
                    throw new IOException("Unexpected (free/bad) bit rate");
                }
                throw new IOException("Expected Layer III");
            }
            throw new IOException("Expected MPEG Version 1 (ISO/IEC 11172-3)");
        }
        throw new IOException("Expected Start Word 0x7ff");
    }

    public MP3TrackImpl(DataSource dataSource, String str) throws IOException {
        super(dataSource.toString());
        this.trackMetaData = new TrackMetaData();
        this.dataSource = dataSource;
        this.samples = new LinkedList();
        this.firstHeader = readSamples(dataSource);
        double d = r0.sampleRate / 1152.0d;
        double size = this.samples.size() / d;
        LinkedList linkedList = new LinkedList();
        Iterator<Sample> it = this.samples.iterator();
        long j = 0;
        while (true) {
            int iIntValue = 0;
            if (!it.hasNext()) {
                this.avgBitRate = (int) ((j * 8) / size);
                this.sampleDescriptionBox = new SampleDescriptionBox();
                AudioSampleEntry audioSampleEntry = new AudioSampleEntry("mp4a");
                audioSampleEntry.setChannelCount(this.firstHeader.channelCount);
                audioSampleEntry.setSampleRate(this.firstHeader.sampleRate);
                audioSampleEntry.setDataReferenceIndex(1);
                audioSampleEntry.setSampleSize(16);
                ESDescriptorBox eSDescriptorBox = new ESDescriptorBox();
                ESDescriptor eSDescriptor = new ESDescriptor();
                eSDescriptor.setEsId(0);
                SLConfigDescriptor sLConfigDescriptor = new SLConfigDescriptor();
                sLConfigDescriptor.setPredefined(2);
                eSDescriptor.setSlConfigDescriptor(sLConfigDescriptor);
                DecoderConfigDescriptor decoderConfigDescriptor = new DecoderConfigDescriptor();
                decoderConfigDescriptor.setObjectTypeIndication(107);
                decoderConfigDescriptor.setStreamType(5);
                decoderConfigDescriptor.setMaxBitRate(this.maxBitRate);
                decoderConfigDescriptor.setAvgBitRate(this.avgBitRate);
                eSDescriptor.setDecoderConfigDescriptor(decoderConfigDescriptor);
                eSDescriptorBox.setData(eSDescriptor.serialize());
                audioSampleEntry.addBox(eSDescriptorBox);
                this.sampleDescriptionBox.addBox(audioSampleEntry);
                this.trackMetaData.setCreationTime(new Date());
                this.trackMetaData.setModificationTime(new Date());
                this.trackMetaData.setLanguage(str);
                this.trackMetaData.setVolume(1.0f);
                this.trackMetaData.setTimescale(this.firstHeader.sampleRate);
                long[] jArr = new long[this.samples.size()];
                this.durations = jArr;
                Arrays.fill(jArr, 1152L);
                return;
            }
            int size2 = (int) it.next().getSize();
            j += size2;
            linkedList.add(Integer.valueOf(size2));
            while (linkedList.size() > d) {
                linkedList.pop();
            }
            if (linkedList.size() == ((int) d)) {
                Iterator it2 = linkedList.iterator();
                while (it2.hasNext()) {
                    iIntValue += ((Integer) it2.next()).intValue();
                }
                if (((iIntValue * 8.0d) / linkedList.size()) * d > this.maxBitRate) {
                    this.maxBitRate = (int) r2;
                }
            }
        }
    }
}
