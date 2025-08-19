package com.googlecode.mp4parser.boxes.apple;

import com.coremedia.iso.BoxParser;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.sampleentry.AbstractSampleEntry;
import com.googlecode.mp4parser.DataSource;
import com.googlecode.mp4parser.util.CastUtils;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.List;

/* loaded from: classes41.dex */
public class QuicktimeTextSampleEntry extends AbstractSampleEntry {
    public static final String TYPE = "text";
    public int backgroundB;
    public int backgroundG;
    public int backgroundR;
    public int dataReferenceIndex;
    public long defaultTextBox;
    public int displayFlags;
    public short fontFace;
    public String fontName;
    public short fontNumber;
    public int foregroundB;
    public int foregroundG;
    public int foregroundR;
    public long reserved1;
    public byte reserved2;
    public short reserved3;
    public int textJustification;

    public int getBackgroundB() {
        return this.backgroundB;
    }

    public int getBackgroundG() {
        return this.backgroundG;
    }

    public int getBackgroundR() {
        return this.backgroundR;
    }

    public long getDefaultTextBox() {
        return this.defaultTextBox;
    }

    public int getDisplayFlags() {
        return this.displayFlags;
    }

    public short getFontFace() {
        return this.fontFace;
    }

    public String getFontName() {
        return this.fontName;
    }

    public short getFontNumber() {
        return this.fontNumber;
    }

    public int getForegroundB() {
        return this.foregroundB;
    }

    public int getForegroundG() {
        return this.foregroundG;
    }

    public int getForegroundR() {
        return this.foregroundR;
    }

    public long getReserved1() {
        return this.reserved1;
    }

    public byte getReserved2() {
        return this.reserved2;
    }

    public short getReserved3() {
        return this.reserved3;
    }

    public int getTextJustification() {
        return this.textJustification;
    }

    public QuicktimeTextSampleEntry() {
        super("text");
        this.foregroundR = 65535;
        this.foregroundG = 65535;
        this.foregroundB = 65535;
        this.fontName = "";
    }

    @Override // com.googlecode.mp4parser.AbstractContainerBox, com.coremedia.iso.boxes.Box
    public long getSize() {
        int length;
        int i;
        long containerSize = getContainerSize() + 52;
        String str = this.fontName;
        if (str != null) {
            length = str.length();
        } else {
            length = 0;
        }
        long j = containerSize + length;
        if (!this.largeBox && 8 + j < 4294967296L) {
            i = 8;
        } else {
            i = 16;
        }
        return j + i;
    }

    public void setBackgroundB(int i) {
        this.backgroundB = i;
    }

    public void setBackgroundG(int i) {
        this.backgroundG = i;
    }

    public void setBackgroundR(int i) {
        this.backgroundR = i;
    }

    public void setDefaultTextBox(long j) {
        this.defaultTextBox = j;
    }

    public void setDisplayFlags(int i) {
        this.displayFlags = i;
    }

    public void setFontFace(short s) {
        this.fontFace = s;
    }

    public void setFontName(String str) {
        this.fontName = str;
    }

    public void setFontNumber(short s) {
        this.fontNumber = s;
    }

    public void setForegroundB(int i) {
        this.foregroundB = i;
    }

    public void setForegroundG(int i) {
        this.foregroundG = i;
    }

    public void setForegroundR(int i) {
        this.foregroundR = i;
    }

    public void setReserved1(long j) {
        this.reserved1 = j;
    }

    public void setReserved2(byte b) {
        this.reserved2 = b;
    }

    public void setReserved3(short s) {
        this.reserved3 = s;
    }

    public void setTextJustification(int i) {
        this.textJustification = i;
    }

    @Override // com.googlecode.mp4parser.BasicContainer
    public void addBox(Box box) {
        throw new RuntimeException("QuicktimeTextSampleEntries may not have child boxes");
    }

    @Override // com.googlecode.mp4parser.BasicContainer, com.coremedia.iso.boxes.Container
    public void setBoxes(List<Box> list) {
        throw new RuntimeException("QuicktimeTextSampleEntries may not have child boxes");
    }

    @Override // com.coremedia.iso.boxes.sampleentry.AbstractSampleEntry, com.googlecode.mp4parser.AbstractContainerBox, com.coremedia.iso.boxes.Box
    public void getBox(WritableByteChannel writableByteChannel) throws IOException {
        int length;
        writableByteChannel.write(getHeader());
        String str = this.fontName;
        if (str != null) {
            length = str.length();
        } else {
            length = 0;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length + 52);
        byteBufferAllocate.position(6);
        IsoTypeWriter.writeUInt16(byteBufferAllocate, this.dataReferenceIndex);
        byteBufferAllocate.putInt(this.displayFlags);
        byteBufferAllocate.putInt(this.textJustification);
        IsoTypeWriter.writeUInt16(byteBufferAllocate, this.backgroundR);
        IsoTypeWriter.writeUInt16(byteBufferAllocate, this.backgroundG);
        IsoTypeWriter.writeUInt16(byteBufferAllocate, this.backgroundB);
        IsoTypeWriter.writeUInt64(byteBufferAllocate, this.defaultTextBox);
        IsoTypeWriter.writeUInt64(byteBufferAllocate, this.reserved1);
        byteBufferAllocate.putShort(this.fontNumber);
        byteBufferAllocate.putShort(this.fontFace);
        byteBufferAllocate.put(this.reserved2);
        byteBufferAllocate.putShort(this.reserved3);
        IsoTypeWriter.writeUInt16(byteBufferAllocate, this.foregroundR);
        IsoTypeWriter.writeUInt16(byteBufferAllocate, this.foregroundG);
        IsoTypeWriter.writeUInt16(byteBufferAllocate, this.foregroundB);
        String str2 = this.fontName;
        if (str2 != null) {
            IsoTypeWriter.writeUInt8(byteBufferAllocate, str2.length());
            byteBufferAllocate.put(this.fontName.getBytes());
        }
        writableByteChannel.write((ByteBuffer) byteBufferAllocate.rewind());
    }

    @Override // com.coremedia.iso.boxes.sampleentry.AbstractSampleEntry, com.googlecode.mp4parser.AbstractContainerBox, com.coremedia.iso.boxes.Box
    public void parse(DataSource dataSource, ByteBuffer byteBuffer, long j, BoxParser boxParser) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(CastUtils.l2i(j));
        dataSource.read(byteBufferAllocate);
        byteBufferAllocate.position(6);
        this.dataReferenceIndex = IsoTypeReader.readUInt16(byteBufferAllocate);
        this.displayFlags = byteBufferAllocate.getInt();
        this.textJustification = byteBufferAllocate.getInt();
        this.backgroundR = IsoTypeReader.readUInt16(byteBufferAllocate);
        this.backgroundG = IsoTypeReader.readUInt16(byteBufferAllocate);
        this.backgroundB = IsoTypeReader.readUInt16(byteBufferAllocate);
        this.defaultTextBox = IsoTypeReader.readUInt64(byteBufferAllocate);
        this.reserved1 = IsoTypeReader.readUInt64(byteBufferAllocate);
        this.fontNumber = byteBufferAllocate.getShort();
        this.fontFace = byteBufferAllocate.getShort();
        this.reserved2 = byteBufferAllocate.get();
        this.reserved3 = byteBufferAllocate.getShort();
        this.foregroundR = IsoTypeReader.readUInt16(byteBufferAllocate);
        this.foregroundG = IsoTypeReader.readUInt16(byteBufferAllocate);
        this.foregroundB = IsoTypeReader.readUInt16(byteBufferAllocate);
        if (byteBufferAllocate.remaining() > 0) {
            byte[] bArr = new byte[IsoTypeReader.readUInt8(byteBufferAllocate)];
            byteBufferAllocate.get(bArr);
            this.fontName = new String(bArr);
            return;
        }
        this.fontName = null;
    }
}
