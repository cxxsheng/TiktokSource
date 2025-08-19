package org.bouncycastle.asn1;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.util.io.Streams;

/* loaded from: classes41.dex */
public class DefiniteLengthInputStream extends LimitedInputStream {
    public static final byte[] EMPTY_BYTES = new byte[0];
    public final int _originalLength;
    public int _remaining;

    public DefiniteLengthInputStream(InputStream inputStream, int i, int i2) {
        super(inputStream, i2);
        if (i < 0) {
            throw new IllegalArgumentException("negative lengths not allowed");
        }
        this._originalLength = i;
        this._remaining = i;
        if (i == 0) {
            setParentEofDetect(true);
        }
    }

    public int getRemaining() {
        return this._remaining;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this._remaining == 0) {
            return -1;
        }
        int i = this._in.read();
        if (i >= 0) {
            int i2 = this._remaining - 1;
            this._remaining = i2;
            if (i2 == 0) {
                setParentEofDetect(true);
            }
            return i;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DEF length ");
        sb.append(this._originalLength);
        sb.append(" object truncated by ");
        sb.append(this._remaining);
        throw new EOFException(StringBuilderCache.release(sb));
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this._remaining;
        if (i3 == 0) {
            return -1;
        }
        int i4 = this._in.read(bArr, i, Math.min(i2, i3));
        if (i4 >= 0) {
            int i5 = this._remaining - i4;
            this._remaining = i5;
            if (i5 == 0) {
                setParentEofDetect(true);
            }
            return i4;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DEF length ");
        sb.append(this._originalLength);
        sb.append(" object truncated by ");
        sb.append(this._remaining);
        throw new EOFException(StringBuilderCache.release(sb));
    }

    public void readAllIntoByteArray(byte[] bArr) throws IOException {
        int i = this._remaining;
        if (i != bArr.length) {
            throw new IllegalArgumentException("buffer length not right for data");
        }
        if (i == 0) {
            return;
        }
        int limit = getLimit();
        int i2 = this._remaining;
        if (i2 >= limit) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("corrupted stream - out of bounds length found: ");
            sb.append(this._remaining);
            sb.append(" >= ");
            sb.append(limit);
            throw new IOException(StringBuilderCache.release(sb));
        }
        int fully = i2 - Streams.readFully(this._in, bArr);
        this._remaining = fully;
        if (fully == 0) {
            setParentEofDetect(true);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("DEF length ");
        sb2.append(this._originalLength);
        sb2.append(" object truncated by ");
        sb2.append(this._remaining);
        throw new EOFException(StringBuilderCache.release(sb2));
    }

    public byte[] toByteArray() throws IOException {
        if (this._remaining == 0) {
            return EMPTY_BYTES;
        }
        int limit = getLimit();
        int i = this._remaining;
        if (i >= limit) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("corrupted stream - out of bounds length found: ");
            sb.append(this._remaining);
            sb.append(" >= ");
            sb.append(limit);
            throw new IOException(StringBuilderCache.release(sb));
        }
        byte[] bArr = new byte[i];
        int fully = i - Streams.readFully(this._in, bArr);
        this._remaining = fully;
        if (fully == 0) {
            setParentEofDetect(true);
            return bArr;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("DEF length ");
        sb2.append(this._originalLength);
        sb2.append(" object truncated by ");
        sb2.append(this._remaining);
        throw new EOFException(StringBuilderCache.release(sb2));
    }
}
