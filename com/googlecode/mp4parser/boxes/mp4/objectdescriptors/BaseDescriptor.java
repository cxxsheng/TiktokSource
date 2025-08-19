package com.googlecode.mp4parser.boxes.mp4.objectdescriptors;

import com.coremedia.iso.IsoTypeReader;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.nio.ByteBuffer;

@Descriptor(tags = {0})
/* loaded from: classes41.dex */
public abstract class BaseDescriptor {
    public static final /* synthetic */ boolean $assertionsDisabled = false;
    public int sizeBytes;
    public int sizeOfInstance;
    public int tag;

    public abstract int getContentSize();

    public abstract void parseDetail(ByteBuffer byteBuffer);

    public abstract ByteBuffer serialize();

    public int getTag() {
        return this.tag;
    }

    public int getSize() {
        return getContentSize() + getSizeSize() + 1;
    }

    public int getSizeSize() {
        int contentSize = getContentSize();
        int i = 0;
        while (true) {
            if (contentSize <= 0 && i >= this.sizeBytes) {
                return i;
            }
            contentSize >>>= 7;
            i++;
        }
    }

    public String toString() {
        return "BaseDescriptor{tag=" + this.tag + ", sizeOfInstance=" + this.sizeOfInstance + '}';
    }

    public final void parse(int i, ByteBuffer byteBuffer) {
        this.tag = i;
        int uInt8 = IsoTypeReader.readUInt8(byteBuffer);
        this.sizeOfInstance = uInt8 & NitaOptAB.OPEN_ALL;
        int i2 = 1;
        while ((uInt8 >>> 7) == 1) {
            uInt8 = IsoTypeReader.readUInt8(byteBuffer);
            i2++;
            this.sizeOfInstance = (this.sizeOfInstance << 7) | (uInt8 & NitaOptAB.OPEN_ALL);
        }
        this.sizeBytes = i2;
        ByteBuffer byteBufferSlice = byteBuffer.slice();
        byteBufferSlice.limit(this.sizeOfInstance);
        parseDetail(byteBufferSlice);
        byteBuffer.position(byteBuffer.position() + this.sizeOfInstance);
    }

    public void writeSize(ByteBuffer byteBuffer, int i) {
        int iPosition = byteBuffer.position();
        int i2 = 0;
        while (true) {
            if (i <= 0 && i2 >= this.sizeBytes) {
                byteBuffer.position(iPosition + getSizeSize());
                return;
            }
            i2++;
            if (i > 0) {
                byteBuffer.put((getSizeSize() + iPosition) - i2, (byte) (i & NitaOptAB.OPEN_ALL));
            } else {
                byteBuffer.put((getSizeSize() + iPosition) - i2, Byte.MIN_VALUE);
            }
            i >>>= 7;
        }
    }
}
