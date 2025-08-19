package com.googlecode.mp4parser;

import O.O;
import com.coremedia.iso.BoxParser;
import com.coremedia.iso.Hex;
import com.coremedia.iso.IsoFile;
import com.coremedia.iso.IsoTypeWriter;
import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.Container;
import com.coremedia.iso.boxes.UserBox;
import com.googlecode.mp4parser.util.CastUtils;
import com.googlecode.mp4parser.util.Logger;
import com.googlecode.mp4parser.util.Path;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* loaded from: classes41.dex */
public abstract class AbstractBox implements Box {
    public static final /* synthetic */ boolean $assertionsDisabled = false;
    public static Logger LOG = Logger.getLogger(AbstractBox.class);
    public ByteBuffer content;
    public DataSource dataSource;
    public ByteBuffer deadBytes;
    public boolean isParsed = true;
    public long offset;
    public Container parent;
    public String type;
    public byte[] userType;

    public abstract void _parseDetails(ByteBuffer byteBuffer);

    public abstract void getContent(ByteBuffer byteBuffer);

    public abstract long getContentSize();

    @Override // com.coremedia.iso.boxes.Box
    public long getOffset() {
        return this.offset;
    }

    @Override // com.coremedia.iso.boxes.Box
    public Container getParent() {
        return this.parent;
    }

    @Override // com.coremedia.iso.boxes.Box
    public String getType() {
        return this.type;
    }

    public byte[] getUserType() {
        return this.userType;
    }

    public boolean isParsed() {
        return this.isParsed;
    }

    public String getPath() {
        return Path.createPath(this);
    }

    public final synchronized void parseDetails() {
        LOG.logDebug(O.C("parsing details of ", getType()));
        ByteBuffer byteBuffer = this.content;
        if (byteBuffer != null) {
            this.isParsed = true;
            byteBuffer.rewind();
            _parseDetails(byteBuffer);
            if (byteBuffer.remaining() > 0) {
                this.deadBytes = byteBuffer.slice();
            }
            this.content = null;
        }
    }

    private boolean isSmallBox() {
        int i;
        int iLimit;
        if (UserBox.TYPE.equals(getType())) {
            i = 24;
        } else {
            i = 8;
        }
        if (this.isParsed) {
            long contentSize = getContentSize();
            ByteBuffer byteBuffer = this.deadBytes;
            if (byteBuffer != null) {
                iLimit = byteBuffer.limit();
            } else {
                iLimit = 0;
            }
            if (contentSize + iLimit + i < 4294967296L) {
                return true;
            }
            return false;
        }
        if (this.content.limit() + i < 4294967296L) {
            return true;
        }
        return false;
    }

    @Override // com.coremedia.iso.boxes.Box
    public long getSize() {
        int iLimit;
        long contentSize;
        int i;
        int i2;
        int iLimit2 = 0;
        if (this.isParsed) {
            contentSize = getContentSize();
        } else {
            ByteBuffer byteBuffer = this.content;
            if (byteBuffer != null) {
                iLimit = byteBuffer.limit();
            } else {
                iLimit = 0;
            }
            contentSize = iLimit;
        }
        if (contentSize >= 4294967288L) {
            i = 8;
        } else {
            i = 0;
        }
        int i3 = i + 8;
        if (UserBox.TYPE.equals(getType())) {
            i2 = 16;
        } else {
            i2 = 0;
        }
        long j = contentSize + i3 + i2;
        ByteBuffer byteBuffer2 = this.deadBytes;
        if (byteBuffer2 != null) {
            iLimit2 = byteBuffer2.limit();
        }
        return j + iLimit2;
    }

    @Override // com.coremedia.iso.boxes.Box
    public void setParent(Container container) {
        this.parent = container;
    }

    public AbstractBox(String str) {
        this.type = str;
    }

    private void getHeader(ByteBuffer byteBuffer) {
        if (isSmallBox()) {
            IsoTypeWriter.writeUInt32(byteBuffer, getSize());
            byteBuffer.put(IsoFile.fourCCtoBytes(getType()));
        } else {
            IsoTypeWriter.writeUInt32(byteBuffer, 1L);
            byteBuffer.put(IsoFile.fourCCtoBytes(getType()));
            IsoTypeWriter.writeUInt64(byteBuffer, getSize());
        }
        if (UserBox.TYPE.equals(getType())) {
            byteBuffer.put(getUserType());
        }
    }

    @Override // com.coremedia.iso.boxes.Box
    public void getBox(WritableByteChannel writableByteChannel) throws IOException {
        int i;
        if (this.isParsed) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(CastUtils.l2i(getSize()));
            getHeader(byteBufferAllocate);
            getContent(byteBufferAllocate);
            ByteBuffer byteBuffer = this.deadBytes;
            if (byteBuffer != null) {
                byteBuffer.rewind();
                while (this.deadBytes.remaining() > 0) {
                    byteBufferAllocate.put(this.deadBytes);
                }
            }
            writableByteChannel.write((ByteBuffer) byteBufferAllocate.rewind());
            return;
        }
        int i2 = 16;
        if (isSmallBox()) {
            i = 8;
        } else {
            i = 16;
        }
        if (!UserBox.TYPE.equals(getType())) {
            i2 = 0;
        }
        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(i + i2);
        getHeader(byteBufferAllocate2);
        writableByteChannel.write((ByteBuffer) byteBufferAllocate2.rewind());
        writableByteChannel.write((ByteBuffer) this.content.position(0));
    }

    private boolean verify(ByteBuffer byteBuffer) {
        int iLimit;
        long contentSize = getContentSize();
        ByteBuffer byteBuffer2 = this.deadBytes;
        if (byteBuffer2 != null) {
            iLimit = byteBuffer2.limit();
        } else {
            iLimit = 0;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(CastUtils.l2i(contentSize + iLimit));
        getContent(byteBufferAllocate);
        ByteBuffer byteBuffer3 = this.deadBytes;
        if (byteBuffer3 != null) {
            byteBuffer3.rewind();
            while (this.deadBytes.remaining() > 0) {
                byteBufferAllocate.put(this.deadBytes);
            }
        }
        byteBuffer.rewind();
        byteBufferAllocate.rewind();
        if (byteBuffer.remaining() != byteBufferAllocate.remaining()) {
            System.err.print(String.valueOf(getType()) + ": remaining differs " + byteBuffer.remaining() + " vs. " + byteBufferAllocate.remaining());
            LOG.logError(String.valueOf(getType()) + ": remaining differs " + byteBuffer.remaining() + " vs. " + byteBufferAllocate.remaining());
            return false;
        }
        int iPosition = byteBuffer.position();
        int iLimit2 = byteBuffer.limit() - 1;
        int iLimit3 = byteBufferAllocate.limit() - 1;
        while (iLimit2 >= iPosition) {
            byte b = byteBuffer.get(iLimit2);
            byte b2 = byteBufferAllocate.get(iLimit3);
            if (b != b2) {
                LOG.logError(String.format("%s: buffers differ at %d: %2X/%2X", getType(), Integer.valueOf(iLimit2), Byte.valueOf(b), Byte.valueOf(b2)));
                byte[] bArr = new byte[byteBuffer.remaining()];
                byte[] bArr2 = new byte[byteBufferAllocate.remaining()];
                byteBuffer.get(bArr);
                byteBufferAllocate.get(bArr2);
                System.err.println("original      : " + Hex.encodeHex(bArr, 4));
                System.err.println("reconstructed : " + Hex.encodeHex(bArr2, 4));
                return false;
            }
            iLimit2--;
            iLimit3--;
        }
        return true;
    }

    public AbstractBox(String str, byte[] bArr) {
        this.type = str;
        this.userType = bArr;
    }

    @Override // com.coremedia.iso.boxes.Box
    public void parse(DataSource dataSource, ByteBuffer byteBuffer, long j, BoxParser boxParser) {
        this.offset = dataSource.position() - byteBuffer.remaining();
        this.dataSource = dataSource;
        this.content = ByteBuffer.allocate(CastUtils.l2i(j));
        while (this.content.remaining() > 0) {
            dataSource.read(this.content);
        }
        this.content.position(0);
        this.isParsed = false;
    }
}
