package com.coremedia.iso.boxes.sampleentry;

import com.coremedia.iso.BoxParser;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.coremedia.iso.Utf8;
import com.googlecode.mp4parser.DataSource;
import com.googlecode.mp4parser.util.CastUtils;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* loaded from: classes41.dex */
public final class VisualSampleEntry extends AbstractSampleEntry {
    public static final /* synthetic */ boolean $assertionsDisabled = false;
    public String compressorname;
    public int depth;
    public int frameCount;
    public int height;
    public double horizresolution;
    public long[] predefined;
    public double vertresolution;
    public int width;

    public String getCompressorname() {
        return this.compressorname;
    }

    public int getDepth() {
        return this.depth;
    }

    public int getFrameCount() {
        return this.frameCount;
    }

    public int getHeight() {
        return this.height;
    }

    public double getHorizresolution() {
        return this.horizresolution;
    }

    public double getVertresolution() {
        return this.vertresolution;
    }

    public int getWidth() {
        return this.width;
    }

    @Override // com.googlecode.mp4parser.AbstractContainerBox, com.coremedia.iso.boxes.Box
    public long getSize() {
        int i;
        long containerSize = getContainerSize() + 78;
        if (!this.largeBox && 8 + containerSize < 4294967296L) {
            i = 8;
        } else {
            i = 16;
        }
        return containerSize + i;
    }

    public VisualSampleEntry() {
        super("avc1");
        this.horizresolution = 72.0d;
        this.vertresolution = 72.0d;
        this.frameCount = 1;
        this.compressorname = "";
        this.depth = 24;
        this.predefined = new long[3];
    }

    public void setCompressorname(String str) {
        this.compressorname = str;
    }

    public void setDepth(int i) {
        this.depth = i;
    }

    public void setFrameCount(int i) {
        this.frameCount = i;
    }

    public void setHeight(int i) {
        this.height = i;
    }

    public void setHorizresolution(double d) {
        this.horizresolution = d;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setVertresolution(double d) {
        this.vertresolution = d;
    }

    public void setWidth(int i) {
        this.width = i;
    }

    public VisualSampleEntry(String str) {
        super(str);
        this.horizresolution = 72.0d;
        this.vertresolution = 72.0d;
        this.frameCount = 1;
        this.compressorname = "";
        this.depth = 24;
        this.predefined = new long[3];
    }

    @Override // com.coremedia.iso.boxes.sampleentry.AbstractSampleEntry, com.googlecode.mp4parser.AbstractContainerBox, com.coremedia.iso.boxes.Box
    public void getBox(WritableByteChannel writableByteChannel) throws IOException {
        writableByteChannel.write(getHeader());
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(78);
        byteBufferAllocate.position(6);
        IsoTypeWriter.writeUInt16(byteBufferAllocate, this.dataReferenceIndex);
        IsoTypeWriter.writeUInt16(byteBufferAllocate, 0);
        IsoTypeWriter.writeUInt16(byteBufferAllocate, 0);
        IsoTypeWriter.writeUInt32(byteBufferAllocate, this.predefined[0]);
        IsoTypeWriter.writeUInt32(byteBufferAllocate, this.predefined[1]);
        IsoTypeWriter.writeUInt32(byteBufferAllocate, this.predefined[2]);
        IsoTypeWriter.writeUInt16(byteBufferAllocate, getWidth());
        IsoTypeWriter.writeUInt16(byteBufferAllocate, getHeight());
        IsoTypeWriter.writeFixedPoint1616(byteBufferAllocate, getHorizresolution());
        IsoTypeWriter.writeFixedPoint1616(byteBufferAllocate, getVertresolution());
        IsoTypeWriter.writeUInt32(byteBufferAllocate, 0L);
        IsoTypeWriter.writeUInt16(byteBufferAllocate, getFrameCount());
        IsoTypeWriter.writeUInt8(byteBufferAllocate, Utf8.utf8StringLengthInBytes(getCompressorname()));
        byteBufferAllocate.put(Utf8.convert(getCompressorname()));
        int iUtf8StringLengthInBytes = Utf8.utf8StringLengthInBytes(getCompressorname());
        while (iUtf8StringLengthInBytes < 31) {
            iUtf8StringLengthInBytes++;
            byteBufferAllocate.put((byte) 0);
        }
        IsoTypeWriter.writeUInt16(byteBufferAllocate, getDepth());
        IsoTypeWriter.writeUInt16(byteBufferAllocate, 65535);
        writableByteChannel.write((ByteBuffer) byteBufferAllocate.rewind());
        writeContainer(writableByteChannel);
    }

    @Override // com.coremedia.iso.boxes.sampleentry.AbstractSampleEntry, com.googlecode.mp4parser.AbstractContainerBox, com.coremedia.iso.boxes.Box
    public void parse(final DataSource dataSource, ByteBuffer byteBuffer, long j, BoxParser boxParser) {
        final long jPosition = dataSource.position() + j;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(78);
        dataSource.read(byteBufferAllocate);
        byteBufferAllocate.position(6);
        this.dataReferenceIndex = IsoTypeReader.readUInt16(byteBufferAllocate);
        IsoTypeReader.readUInt16(byteBufferAllocate);
        IsoTypeReader.readUInt16(byteBufferAllocate);
        this.predefined[0] = IsoTypeReader.readUInt32(byteBufferAllocate);
        this.predefined[1] = IsoTypeReader.readUInt32(byteBufferAllocate);
        this.predefined[2] = IsoTypeReader.readUInt32(byteBufferAllocate);
        this.width = IsoTypeReader.readUInt16(byteBufferAllocate);
        this.height = IsoTypeReader.readUInt16(byteBufferAllocate);
        this.horizresolution = IsoTypeReader.readFixedPoint1616(byteBufferAllocate);
        this.vertresolution = IsoTypeReader.readFixedPoint1616(byteBufferAllocate);
        IsoTypeReader.readUInt32(byteBufferAllocate);
        this.frameCount = IsoTypeReader.readUInt16(byteBufferAllocate);
        int uInt8 = IsoTypeReader.readUInt8(byteBufferAllocate);
        if (uInt8 > 31) {
            uInt8 = 31;
        }
        byte[] bArr = new byte[uInt8];
        byteBufferAllocate.get(bArr);
        this.compressorname = Utf8.convert(bArr);
        if (uInt8 < 31) {
            byteBufferAllocate.get(new byte[31 - uInt8]);
        }
        this.depth = IsoTypeReader.readUInt16(byteBufferAllocate);
        IsoTypeReader.readUInt16(byteBufferAllocate);
        initContainer(new DataSource() { // from class: com.coremedia.iso.boxes.sampleentry.VisualSampleEntry.1
            @Override // com.googlecode.mp4parser.DataSource
            public long size() {
                return jPosition;
            }

            @Override // com.googlecode.mp4parser.DataSource, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                dataSource.close();
            }

            @Override // com.googlecode.mp4parser.DataSource
            public long position() {
                return dataSource.position();
            }

            @Override // com.googlecode.mp4parser.DataSource
            public void position(long j2) {
                dataSource.position(j2);
            }

            @Override // com.googlecode.mp4parser.DataSource
            public int read(ByteBuffer byteBuffer2) {
                if (jPosition == dataSource.position()) {
                    return -1;
                }
                if (byteBuffer2.remaining() > jPosition - dataSource.position()) {
                    ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(CastUtils.l2i(jPosition - dataSource.position()));
                    dataSource.read(byteBufferAllocate2);
                    byteBuffer2.put((ByteBuffer) byteBufferAllocate2.rewind());
                    return byteBufferAllocate2.capacity();
                }
                return dataSource.read(byteBuffer2);
            }

            @Override // com.googlecode.mp4parser.DataSource
            public ByteBuffer map(long j2, long j3) {
                return dataSource.map(j2, j3);
            }

            @Override // com.googlecode.mp4parser.DataSource
            public long transferTo(long j2, long j3, WritableByteChannel writableByteChannel) {
                return dataSource.transferTo(j2, j3, writableByteChannel);
            }
        }, j - 78, boxParser);
    }
}
