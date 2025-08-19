package com.coremedia.iso.boxes;

import com.coremedia.iso.BoxParser;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractContainerBox;
import com.googlecode.mp4parser.DataSource;
import com.googlecode.mp4parser.MemoryDataSourceImpl;
import com.googlecode.mp4parser.util.CastUtils;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* loaded from: classes41.dex */
public class MetaBox extends AbstractContainerBox {
    public static final String TYPE = "meta";
    public int flags;
    public boolean isFullBox;
    public int version;

    public int getFlags() {
        return this.flags;
    }

    public int getVersion() {
        return this.version;
    }

    public MetaBox() {
        super(TYPE);
        this.isFullBox = true;
    }

    @Override // com.googlecode.mp4parser.AbstractContainerBox, com.coremedia.iso.boxes.Box
    public long getSize() {
        long j;
        int i;
        long containerSize = getContainerSize();
        if (this.isFullBox) {
            j = 4;
        } else {
            j = 0;
        }
        long j2 = containerSize + j;
        if (!this.largeBox && j2 < 4294967296L) {
            i = 8;
        } else {
            i = 16;
        }
        return j2 + i;
    }

    public void setFlags(int i) {
        this.flags = i;
    }

    public void setVersion(int i) {
        this.version = i;
    }

    public final long parseVersionAndFlags(ByteBuffer byteBuffer) {
        this.version = IsoTypeReader.readUInt8(byteBuffer);
        this.flags = IsoTypeReader.readUInt24(byteBuffer);
        return 4L;
    }

    public final void writeVersionAndFlags(ByteBuffer byteBuffer) {
        IsoTypeWriter.writeUInt8(byteBuffer, this.version);
        IsoTypeWriter.writeUInt24(byteBuffer, this.flags);
    }

    @Override // com.googlecode.mp4parser.AbstractContainerBox, com.coremedia.iso.boxes.Box
    public void getBox(WritableByteChannel writableByteChannel) throws IOException {
        writableByteChannel.write(getHeader());
        if (this.isFullBox) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
            writeVersionAndFlags(byteBufferAllocate);
            writableByteChannel.write((ByteBuffer) byteBufferAllocate.rewind());
        }
        writeContainer(writableByteChannel);
    }

    @Override // com.googlecode.mp4parser.AbstractContainerBox, com.coremedia.iso.boxes.Box
    public void parse(DataSource dataSource, ByteBuffer byteBuffer, long j, BoxParser boxParser) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(CastUtils.l2i(j));
        dataSource.read(byteBufferAllocate);
        byteBufferAllocate.position(4);
        if (HandlerBox.TYPE.equals(IsoTypeReader.read4cc(byteBufferAllocate))) {
            this.isFullBox = false;
            initContainer(new MemoryDataSourceImpl((ByteBuffer) byteBufferAllocate.rewind()), j, boxParser);
        } else {
            this.isFullBox = true;
            parseVersionAndFlags((ByteBuffer) byteBufferAllocate.rewind());
            initContainer(new MemoryDataSourceImpl(byteBufferAllocate), j - 4, boxParser);
        }
    }
}
