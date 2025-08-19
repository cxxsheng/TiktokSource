package com.googlecode.mp4parser.authoring;

import O.O;
import com.coremedia.iso.IsoFile;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.ChunkOffsetBox;
import com.coremedia.iso.boxes.Container;
import com.coremedia.iso.boxes.TrackBox;
import com.coremedia.iso.boxes.fragment.MovieExtendsBox;
import com.coremedia.iso.boxes.fragment.MovieFragmentBox;
import com.coremedia.iso.boxes.fragment.TrackFragmentBox;
import com.coremedia.iso.boxes.fragment.TrackRunBox;
import com.googlecode.mp4parser.AbstractContainerBox;
import com.googlecode.mp4parser.BasicContainer;
import com.googlecode.mp4parser.authoring.tracks.CencEncryptedTrack;
import com.googlecode.mp4parser.boxes.AbstractTrackEncryptionBox;
import com.googlecode.mp4parser.util.Path;
import com.mp4parser.iso14496.part12.SampleAuxiliaryInformationOffsetsBox;
import com.mp4parser.iso14496.part12.SampleAuxiliaryInformationSizesBox;
import com.mp4parser.iso23001.part7.CencSampleAuxiliaryDataFormat;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/* loaded from: classes41.dex */
public class CencMp4TrackImplImpl extends Mp4TrackImpl implements CencEncryptedTrack {
    public static final /* synthetic */ boolean $assertionsDisabled = false;
    public UUID defaultKeyId;
    public List<CencSampleAuxiliaryDataFormat> sampleEncryptionEntries;

    @Override // com.googlecode.mp4parser.authoring.tracks.CencEncryptedTrack
    public boolean hasSubSampleEncryption() {
        return false;
    }

    public class FindSaioSaizPair {
        public static final /* synthetic */ boolean $assertionsDisabled = false;
        public Container container;
        public SampleAuxiliaryInformationOffsetsBox saio;
        public SampleAuxiliaryInformationSizesBox saiz;

        public SampleAuxiliaryInformationOffsetsBox getSaio() {
            return this.saio;
        }

        public SampleAuxiliaryInformationSizesBox getSaiz() {
            return this.saiz;
        }

        public FindSaioSaizPair invoke() {
            List boxes = this.container.getBoxes(SampleAuxiliaryInformationSizesBox.class);
            List boxes2 = this.container.getBoxes(SampleAuxiliaryInformationOffsetsBox.class);
            this.saiz = null;
            this.saio = null;
            for (int i = 0; i < boxes.size(); i++) {
                if ((this.saiz != null || ((SampleAuxiliaryInformationSizesBox) boxes.get(i)).getAuxInfoType() != null) && !"cenc".equals(((SampleAuxiliaryInformationSizesBox) boxes.get(i)).getAuxInfoType())) {
                    SampleAuxiliaryInformationSizesBox sampleAuxiliaryInformationSizesBox = this.saiz;
                    if (sampleAuxiliaryInformationSizesBox != null && sampleAuxiliaryInformationSizesBox.getAuxInfoType() == null && "cenc".equals(((SampleAuxiliaryInformationSizesBox) boxes.get(i)).getAuxInfoType())) {
                        this.saiz = (SampleAuxiliaryInformationSizesBox) boxes.get(i);
                    } else {
                        throw new RuntimeException("Are there two cenc labeled saiz?");
                    }
                } else {
                    this.saiz = (SampleAuxiliaryInformationSizesBox) boxes.get(i);
                }
                if ((this.saio != null || ((SampleAuxiliaryInformationOffsetsBox) boxes2.get(i)).getAuxInfoType() != null) && !"cenc".equals(((SampleAuxiliaryInformationOffsetsBox) boxes2.get(i)).getAuxInfoType())) {
                    SampleAuxiliaryInformationOffsetsBox sampleAuxiliaryInformationOffsetsBox = this.saio;
                    if (sampleAuxiliaryInformationOffsetsBox != null && sampleAuxiliaryInformationOffsetsBox.getAuxInfoType() == null && "cenc".equals(((SampleAuxiliaryInformationOffsetsBox) boxes2.get(i)).getAuxInfoType())) {
                        this.saio = (SampleAuxiliaryInformationOffsetsBox) boxes2.get(i);
                    } else {
                        throw new RuntimeException("Are there two cenc labeled saio?");
                    }
                } else {
                    this.saio = (SampleAuxiliaryInformationOffsetsBox) boxes2.get(i);
                }
            }
            return this;
        }

        public FindSaioSaizPair(Container container) {
            this.container = container;
        }
    }

    @Override // com.googlecode.mp4parser.authoring.tracks.CencEncryptedTrack
    public UUID getDefaultKeyId() {
        return this.defaultKeyId;
    }

    @Override // com.googlecode.mp4parser.authoring.tracks.CencEncryptedTrack
    public List<CencSampleAuxiliaryDataFormat> getSampleEncryptionEntries() {
        return this.sampleEncryptionEntries;
    }

    @Override // com.googlecode.mp4parser.authoring.AbstractTrack, com.googlecode.mp4parser.authoring.Track
    public String getName() {
        return O.C("enc(", super.getName(), ")");
    }

    public String toString() {
        return O.C("CencMp4TrackImpl{handler='", getHandler(), "'}");
    }

    private CencSampleAuxiliaryDataFormat parseCencAuxDataFormat(int i, ByteBuffer byteBuffer, long j) {
        CencSampleAuxiliaryDataFormat cencSampleAuxiliaryDataFormat = new CencSampleAuxiliaryDataFormat();
        if (j > 0) {
            byte[] bArr = new byte[i];
            cencSampleAuxiliaryDataFormat.iv = bArr;
            byteBuffer.get(bArr);
            if (j > i) {
                cencSampleAuxiliaryDataFormat.pairs = new CencSampleAuxiliaryDataFormat.Pair[IsoTypeReader.readUInt16(byteBuffer)];
                int i2 = 0;
                while (true) {
                    CencSampleAuxiliaryDataFormat.Pair[] pairArr = cencSampleAuxiliaryDataFormat.pairs;
                    if (i2 >= pairArr.length) {
                        break;
                    }
                    pairArr[i2] = cencSampleAuxiliaryDataFormat.createPair(IsoTypeReader.readUInt16(byteBuffer), IsoTypeReader.readUInt32(byteBuffer));
                    i2++;
                }
            }
        }
        return cencSampleAuxiliaryDataFormat;
    }

    public CencMp4TrackImplImpl(String str, TrackBox trackBox, IsoFile... isoFileArr) {
        long size;
        long j;
        int sampleCount;
        Container parent;
        long baseDataOffset;
        int i;
        super(str, trackBox, isoFileArr);
        Path.getPath((AbstractContainerBox) trackBox, "mdia[0]/minf[0]/stbl[0]/stsd[0]/enc.[0]/sinf[0]/schm[0]");
        this.sampleEncryptionEntries = new ArrayList();
        long trackId = trackBox.getTrackHeaderBox().getTrackId();
        if (trackBox.getParent().getBoxes(MovieExtendsBox.class).size() > 0) {
            for (BasicContainer basicContainer : ((Box) trackBox.getParent()).getParent().getBoxes(MovieFragmentBox.class)) {
                for (TrackFragmentBox trackFragmentBox : basicContainer.getBoxes(TrackFragmentBox.class)) {
                    if (trackFragmentBox.getTrackFragmentHeaderBox().getTrackId() == trackId) {
                        AbstractTrackEncryptionBox abstractTrackEncryptionBox = (AbstractTrackEncryptionBox) Path.getPath((AbstractContainerBox) trackBox, "mdia[0]/minf[0]/stbl[0]/stsd[0]/enc.[0]/sinf[0]/schi[0]/tenc[0]");
                        this.defaultKeyId = abstractTrackEncryptionBox.getDefault_KID();
                        if (trackFragmentBox.getTrackFragmentHeaderBox().hasBaseDataOffset()) {
                            parent = ((Box) trackBox.getParent()).getParent();
                            baseDataOffset = trackFragmentBox.getTrackFragmentHeaderBox().getBaseDataOffset();
                        } else {
                            parent = basicContainer;
                            baseDataOffset = 0;
                        }
                        FindSaioSaizPair findSaioSaizPair = new FindSaioSaizPair(trackFragmentBox);
                        findSaioSaizPair.invoke();
                        SampleAuxiliaryInformationOffsetsBox saio = findSaioSaizPair.getSaio();
                        SampleAuxiliaryInformationSizesBox saiz = findSaioSaizPair.getSaiz();
                        long[] offsets = saio.getOffsets();
                        List boxes = trackFragmentBox.getBoxes(TrackRunBox.class);
                        int i2 = 0;
                        int i3 = 0;
                        while (i2 < offsets.length) {
                            int size2 = ((TrackRunBox) boxes.get(i2)).getEntries().size();
                            long j2 = offsets[i2];
                            int i4 = i3;
                            long size3 = 0;
                            while (true) {
                                i = i3 + size2;
                                if (i4 >= i) {
                                    break;
                                }
                                size3 += saiz.getSize(i4);
                                i4++;
                            }
                            ByteBuffer byteBuffer = parent.getByteBuffer(baseDataOffset + j2, size3);
                            while (i3 < i) {
                                this.sampleEncryptionEntries.add(parseCencAuxDataFormat(abstractTrackEncryptionBox.getDefaultIvSize(), byteBuffer, saiz.getSize(i3)));
                                i3++;
                            }
                            i2++;
                            i3 = i;
                        }
                    }
                }
            }
            return;
        }
        AbstractTrackEncryptionBox abstractTrackEncryptionBox2 = (AbstractTrackEncryptionBox) Path.getPath((AbstractContainerBox) trackBox, "mdia[0]/minf[0]/stbl[0]/stsd[0]/enc.[0]/sinf[0]/schi[0]/tenc[0]");
        this.defaultKeyId = abstractTrackEncryptionBox2.getDefault_KID();
        ChunkOffsetBox chunkOffsetBox = (ChunkOffsetBox) Path.getPath((AbstractContainerBox) trackBox, "mdia[0]/minf[0]/stbl[0]/stco[0]");
        long[] jArrBlowup = trackBox.getSampleTableBox().getSampleToChunkBox().blowup((chunkOffsetBox == null ? (ChunkOffsetBox) Path.getPath((AbstractContainerBox) trackBox, "mdia[0]/minf[0]/stbl[0]/co64[0]") : chunkOffsetBox).getChunkOffsets().length);
        FindSaioSaizPair findSaioSaizPair2 = new FindSaioSaizPair((Container) Path.getPath((AbstractContainerBox) trackBox, "mdia[0]/minf[0]/stbl[0]"));
        findSaioSaizPair2.invoke();
        SampleAuxiliaryInformationOffsetsBox sampleAuxiliaryInformationOffsetsBox = findSaioSaizPair2.saio;
        SampleAuxiliaryInformationSizesBox sampleAuxiliaryInformationSizesBox = findSaioSaizPair2.saiz;
        Container parent2 = ((AbstractContainerBox) trackBox.getParent()).getParent();
        if (sampleAuxiliaryInformationOffsetsBox.getOffsets().length == 1) {
            long j3 = sampleAuxiliaryInformationOffsetsBox.getOffsets()[0];
            if (sampleAuxiliaryInformationSizesBox.getDefaultSampleInfoSize() > 0) {
                sampleCount = sampleAuxiliaryInformationSizesBox.getSampleCount() * sampleAuxiliaryInformationSizesBox.getDefaultSampleInfoSize();
            } else {
                sampleCount = 0;
                for (int i5 = 0; i5 < sampleAuxiliaryInformationSizesBox.getSampleCount(); i5++) {
                    sampleCount += sampleAuxiliaryInformationSizesBox.getSampleInfoSizes()[i5];
                }
            }
            ByteBuffer byteBuffer2 = parent2.getByteBuffer(j3, sampleCount);
            for (int i6 = 0; i6 < sampleAuxiliaryInformationSizesBox.getSampleCount(); i6++) {
                this.sampleEncryptionEntries.add(parseCencAuxDataFormat(abstractTrackEncryptionBox2.getDefaultIvSize(), byteBuffer2, sampleAuxiliaryInformationSizesBox.getSize(i6)));
            }
            return;
        }
        if (sampleAuxiliaryInformationOffsetsBox.getOffsets().length == jArrBlowup.length) {
            int i7 = 0;
            for (int i8 = 0; i8 < jArrBlowup.length; i8++) {
                long j4 = sampleAuxiliaryInformationOffsetsBox.getOffsets()[i8];
                if (sampleAuxiliaryInformationSizesBox.getDefaultSampleInfoSize() > 0) {
                    size = (sampleAuxiliaryInformationSizesBox.getSampleCount() * jArrBlowup[i8]) + 0;
                } else {
                    size = 0;
                    for (int i9 = 0; i9 < jArrBlowup[i8]; i9++) {
                        size += sampleAuxiliaryInformationSizesBox.getSize(i7 + i9);
                    }
                }
                ByteBuffer byteBuffer3 = parent2.getByteBuffer(j4, size);
                int i10 = 0;
                while (true) {
                    long j5 = i10;
                    j = jArrBlowup[i8];
                    if (j5 >= j) {
                        break;
                    }
                    this.sampleEncryptionEntries.add(parseCencAuxDataFormat(abstractTrackEncryptionBox2.getDefaultIvSize(), byteBuffer3, sampleAuxiliaryInformationSizesBox.getSize(i7 + i10)));
                    i10++;
                }
                i7 = (int) (i7 + j);
            }
            return;
        }
        throw new RuntimeException("Number of saio offsets must be either 1 or number of chunks");
    }
}
