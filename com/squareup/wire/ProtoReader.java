package com.squareup.wire;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import okio.BufferedSource;
import okio.ByteString;

/* loaded from: classes47.dex */
public final class ProtoReader {
    public FieldEncoding nextFieldEncoding;
    public long pos;
    public int recursionDepth;
    public final BufferedSource source;
    public long limit = Long.MAX_VALUE;
    public int state = 2;
    public int tag = -1;
    public long pushedLimit = -1;

    public FieldEncoding peekFieldEncoding() {
        return this.nextFieldEncoding;
    }

    public ByteString readBytes() throws ProtocolException {
        long jBeforeLengthDelimitedScalar = beforeLengthDelimitedScalar();
        this.source.require(jBeforeLengthDelimitedScalar);
        return this.source.readByteString(jBeforeLengthDelimitedScalar);
    }

    public String readString() throws ProtocolException {
        long jBeforeLengthDelimitedScalar = beforeLengthDelimitedScalar();
        this.source.require(jBeforeLengthDelimitedScalar);
        return this.source.readUtf8(jBeforeLengthDelimitedScalar);
    }

    private long beforeLengthDelimitedScalar() throws ProtocolException {
        if (this.state == 2) {
            long j = this.limit - this.pos;
            this.source.require(j);
            this.state = 6;
            this.pos = this.limit;
            this.limit = this.pushedLimit;
            this.pushedLimit = -1L;
            return j;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Expected LENGTH_DELIMITED but was ");
        sb.append(this.state);
        throw new ProtocolException(StringBuilderCache.release(sb));
    }

    public long beginMessage() {
        if (this.state == 2) {
            int i = this.recursionDepth + 1;
            this.recursionDepth = i;
            if (i <= 65) {
                long j = this.pushedLimit;
                this.pushedLimit = -1L;
                this.state = 6;
                return j;
            }
            throw new IOException("Wire recursion limit exceeded");
        }
        throw new IllegalStateException("Unexpected call to beginMessage()");
    }

    public int readFixed32() throws IOException {
        int i = this.state;
        if (i != 5 && i != 2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Expected FIXED32 or LENGTH_DELIMITED but was ");
            sb.append(this.state);
            throw new ProtocolException(StringBuilderCache.release(sb));
        }
        this.source.require(4L);
        this.pos += 4;
        int intLe = this.source.readIntLe();
        afterPackableScalar(5);
        return intLe;
    }

    public long readFixed64() throws IOException {
        int i = this.state;
        if (i != 1 && i != 2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Expected FIXED64 or LENGTH_DELIMITED but was ");
            sb.append(this.state);
            throw new ProtocolException(StringBuilderCache.release(sb));
        }
        this.source.require(8L);
        this.pos += 8;
        long longLe = this.source.readLongLe();
        afterPackableScalar(1);
        return longLe;
    }

    public int readVarint32() {
        int i = this.state;
        if (i != 0 && i != 2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Expected VARINT or LENGTH_DELIMITED but was ");
            sb.append(this.state);
            throw new ProtocolException(StringBuilderCache.release(sb));
        }
        int iInternalReadVarint32 = internalReadVarint32();
        afterPackableScalar(0);
        return iInternalReadVarint32;
    }

    public void skip() {
        int i = this.state;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 5) {
                        readFixed32();
                        return;
                    }
                    throw new IllegalStateException("Unexpected call to skip()");
                }
                this.source.skip(beforeLengthDelimitedScalar());
                return;
            }
            readFixed64();
            return;
        }
        readVarint64();
    }

    public long readVarint64() throws IOException {
        int i = this.state;
        if (i != 0 && i != 2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Expected VARINT or LENGTH_DELIMITED but was ");
            sb.append(this.state);
            throw new ProtocolException(StringBuilderCache.release(sb));
        }
        long j = 0;
        int i2 = 0;
        do {
            this.source.require(1L);
            this.pos++;
            j |= (r2 & Byte.MAX_VALUE) << i2;
            if ((this.source.readByte() & 128) == 0) {
                afterPackableScalar(0);
                return j;
            }
            i2 += 7;
        } while (i2 < 64);
        throw new ProtocolException("WireInput encountered a malformed varint");
    }

    private int internalReadVarint32() throws ProtocolException {
        int i;
        this.source.require(1L);
        this.pos++;
        byte b = this.source.readByte();
        if (b >= 0) {
            return b;
        }
        int i2 = b & Byte.MAX_VALUE;
        this.source.require(1L);
        this.pos++;
        byte b2 = this.source.readByte();
        if (b2 >= 0) {
            i = b2 << 7;
        } else {
            i2 |= (b2 & Byte.MAX_VALUE) << 7;
            this.source.require(1L);
            this.pos++;
            byte b3 = this.source.readByte();
            if (b3 >= 0) {
                i = b3 << 14;
            } else {
                i2 |= (b3 & Byte.MAX_VALUE) << 14;
                this.source.require(1L);
                this.pos++;
                byte b4 = this.source.readByte();
                if (b4 >= 0) {
                    i = b4 << 21;
                } else {
                    this.source.require(1L);
                    this.pos++;
                    byte b5 = this.source.readByte();
                    int i3 = i2 | ((b4 & Byte.MAX_VALUE) << 21) | (b5 << 28);
                    if (b5 >= 0) {
                        return i3;
                    }
                    int i4 = 0;
                    do {
                        this.source.require(1L);
                        this.pos++;
                        if (this.source.readByte() >= 0) {
                            return i3;
                        }
                        i4++;
                    } while (i4 < 5);
                    throw new ProtocolException("Malformed VARINT");
                }
            }
        }
        return i2 | i;
    }

    public int nextTag() {
        int i = this.state;
        if (i == 7) {
            this.state = 2;
            return this.tag;
        }
        if (i != 6) {
            throw new IllegalStateException("Unexpected call to nextTag()");
        }
        while (this.pos < this.limit && !this.source.exhausted()) {
            int iInternalReadVarint32 = internalReadVarint32();
            if (iInternalReadVarint32 != 0) {
                int i2 = iInternalReadVarint32 >> 3;
                this.tag = i2;
                int i3 = iInternalReadVarint32 & 7;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 != 3) {
                                if (i3 != 4) {
                                    if (i3 == 5) {
                                        this.nextFieldEncoding = FieldEncoding.FIXED32;
                                        this.state = 5;
                                        return i2;
                                    }
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("Unexpected field encoding: ");
                                    sb.append(i3);
                                    throw new ProtocolException(StringBuilderCache.release(sb));
                                }
                                throw new ProtocolException("Unexpected end group");
                            }
                            skipGroup(i2);
                        } else {
                            this.nextFieldEncoding = FieldEncoding.LENGTH_DELIMITED;
                            this.state = 2;
                            int iInternalReadVarint322 = internalReadVarint32();
                            if (iInternalReadVarint322 >= 0) {
                                if (this.pushedLimit == -1) {
                                    long j = this.limit;
                                    this.pushedLimit = j;
                                    long j2 = this.pos + iInternalReadVarint322;
                                    this.limit = j2;
                                    if (j2 <= j) {
                                        return this.tag;
                                    }
                                    throw new EOFException();
                                }
                                throw new IllegalStateException();
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("Negative length: ");
                            sb2.append(iInternalReadVarint322);
                            throw new ProtocolException(StringBuilderCache.release(sb2));
                        }
                    } else {
                        this.nextFieldEncoding = FieldEncoding.FIXED64;
                        this.state = 1;
                        return i2;
                    }
                } else {
                    this.nextFieldEncoding = FieldEncoding.VARINT;
                    this.state = 0;
                    return i2;
                }
            } else {
                throw new ProtocolException("Unexpected tag 0");
            }
        }
        return -1;
    }

    public ProtoReader(BufferedSource bufferedSource) {
        this.source = bufferedSource;
    }

    private void afterPackableScalar(int i) throws IOException {
        if (this.state == i) {
            this.state = 6;
            return;
        }
        long j = this.pos;
        long j2 = this.limit;
        if (j <= j2) {
            if (j == j2) {
                this.limit = this.pushedLimit;
                this.pushedLimit = -1L;
                this.state = 6;
                return;
            }
            this.state = 7;
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Expected to end at ");
        sb.append(this.limit);
        sb.append(" but was ");
        sb.append(this.pos);
        throw new IOException(StringBuilderCache.release(sb));
    }

    public void endMessage(long j) {
        if (this.state == 6) {
            int i = this.recursionDepth - 1;
            this.recursionDepth = i;
            if (i >= 0 && this.pushedLimit == -1) {
                if (this.pos != this.limit && i != 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Expected to end at ");
                    sb.append(this.limit);
                    sb.append(" but was ");
                    sb.append(this.pos);
                    throw new IOException(StringBuilderCache.release(sb));
                }
                this.limit = j;
                return;
            }
            throw new IllegalStateException("No corresponding call to beginMessage()");
        }
        throw new IllegalStateException("Unexpected call to endMessage()");
    }

    private void skipGroup(int i) throws IOException {
        while (this.pos < this.limit && !this.source.exhausted()) {
            int iInternalReadVarint32 = internalReadVarint32();
            if (iInternalReadVarint32 != 0) {
                int i2 = iInternalReadVarint32 >> 3;
                int i3 = iInternalReadVarint32 & 7;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 != 3) {
                                if (i3 != 4) {
                                    if (i3 == 5) {
                                        this.state = 5;
                                        readFixed32();
                                    } else {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("Unexpected field encoding: ");
                                        sb.append(i3);
                                        throw new ProtocolException(StringBuilderCache.release(sb));
                                    }
                                } else if (i2 == i) {
                                    return;
                                } else {
                                    throw new ProtocolException("Unexpected end group");
                                }
                            } else {
                                skipGroup(i2);
                            }
                        } else {
                            long jInternalReadVarint32 = internalReadVarint32();
                            this.pos += jInternalReadVarint32;
                            this.source.skip(jInternalReadVarint32);
                        }
                    } else {
                        this.state = 1;
                        readFixed64();
                    }
                } else {
                    this.state = 0;
                    readVarint64();
                }
            } else {
                throw new ProtocolException("Unexpected tag 0");
            }
        }
        throw new EOFException();
    }
}
