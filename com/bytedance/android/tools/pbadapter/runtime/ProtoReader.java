package com.bytedance.android.tools.pbadapter.runtime;

import X.C12XG;
import X.C12XI;
import X.C2334191GIk;
import X.InterfaceC2334201GIl;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;

/* loaded from: classes47.dex */
public final class ProtoReader {
    public boolean buffered;
    public final C2334191GIk initialState;
    public long limit;
    public int nextFieldEncoding;
    public long pos;
    public long pushedLimit;
    public int recursionDepth;
    public InterfaceC2334201GIl source;
    public int state;
    public int tag;

    public long getPos() {
        return this.pos;
    }

    public int peekFieldEncoding() {
        return this.nextFieldEncoding;
    }

    public byte[] readByteArray() throws ProtocolException {
        return this.source.readByteArray(beforeLengthDelimitedScalar());
    }

    public String readString() throws ProtocolException {
        return this.source.readUtf8(beforeLengthDelimitedScalar());
    }

    public void skipByteArray() throws ProtocolException {
        this.source.LIZIZ(beforeLengthDelimitedScalar());
    }

    public ProtoReader() {
        this.limit = Long.MAX_VALUE;
        this.state = 2;
        this.tag = -1;
        this.pushedLimit = -1L;
        this.nextFieldEncoding = -1;
    }

    public ProtoReader buffered() {
        if (!this.buffered) {
            InterfaceC2334201GIl interfaceC2334201GIl = this.source;
            if (interfaceC2334201GIl instanceof C12XG) {
                this.source = new C12XI((C12XG<?>) interfaceC2334201GIl);
            }
            this.buffered = true;
        }
        return new ProtoReader(this);
    }

    public C2334191GIk getCurrentState() {
        long j = this.pos;
        long j2 = this.limit;
        return new C2334191GIk(this.recursionDepth, this.state, j, j2, this.pushedLimit, this.tag, this.nextFieldEncoding);
    }

    public void skipFixed32() throws IOException {
        this.pos += 4;
        this.source.LIZIZ(4L);
        afterPackableScalar(5);
    }

    public void skipFixed64() throws IOException {
        this.pos += 8;
        this.source.LIZIZ(8L);
        afterPackableScalar(1);
    }

    private long beforeLengthDelimitedScalar() throws ProtocolException {
        if (this.state == 2) {
            long j = this.limit;
            long j2 = j - this.pos;
            this.state = 6;
            this.pos = j;
            this.limit = this.pushedLimit;
            this.pushedLimit = -1L;
            return j2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Expected LENGTH_DELIMITED but was ");
        sb.append(this.state);
        throw new ProtocolException(StringBuilderCache.release(sb));
    }

    public long beginMessage() throws IOException {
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
        this.pos += 8;
        long longLe = this.source.readLongLe();
        afterPackableScalar(1);
        return longLe;
    }

    public int readVarint32() throws IOException {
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

    public void reread() {
        this.source.LIZ();
        C2334191GIk c2334191GIk = this.initialState;
        this.pos = c2334191GIk.LIZ;
        this.limit = c2334191GIk.LIZIZ;
        this.recursionDepth = c2334191GIk.LIZJ;
        this.state = c2334191GIk.LIZLLL;
        this.tag = c2334191GIk.LJ;
        this.pushedLimit = c2334191GIk.LJFF;
        this.nextFieldEncoding = c2334191GIk.LJI;
    }

    private int internalReadVarint32() throws ProtocolException {
        int i;
        this.pos++;
        byte b = this.source.readByte();
        if (b >= 0) {
            return b;
        }
        int i2 = b & Byte.MAX_VALUE;
        this.pos++;
        byte b2 = this.source.readByte();
        if (b2 >= 0) {
            i = b2 << 7;
        } else {
            i2 |= (b2 & Byte.MAX_VALUE) << 7;
            this.pos++;
            byte b3 = this.source.readByte();
            if (b3 >= 0) {
                i = b3 << 14;
            } else {
                i2 |= (b3 & Byte.MAX_VALUE) << 14;
                this.pos++;
                byte b4 = this.source.readByte();
                if (b4 >= 0) {
                    i = b4 << 21;
                } else {
                    this.pos++;
                    byte b5 = this.source.readByte();
                    int i3 = i2 | ((b4 & Byte.MAX_VALUE) << 21) | (b5 << 28);
                    if (b5 >= 0) {
                        return i3;
                    }
                    int i4 = 0;
                    do {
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

    public int nextTag() throws IOException {
        int i = this.state;
        if (i == 7) {
            this.state = 2;
            return this.tag;
        }
        if (i != 6) {
            throw new IllegalStateException("Unexpected call to nextTag()");
        }
        while (this.pos < this.limit && this.source.LIZLLL()) {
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
                                        this.nextFieldEncoding = 5;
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
                            this.nextFieldEncoding = 2;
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
                        this.nextFieldEncoding = 1;
                        this.state = 1;
                        return i2;
                    }
                } else {
                    this.nextFieldEncoding = 0;
                    this.state = 0;
                    return i2;
                }
            } else {
                throw new ProtocolException("Unexpected tag 0");
            }
        }
        return -1;
    }

    public ProtoReader setup(InterfaceC2334201GIl interfaceC2334201GIl) {
        setup(interfaceC2334201GIl, Long.MAX_VALUE);
        return this;
    }

    public boolean setupToState(C2334191GIk c2334191GIk) {
        long j = this.pos;
        long j2 = c2334191GIk.LIZ;
        if (j >= j2) {
            return false;
        }
        this.source.LIZIZ(j2 - j);
        this.pos = c2334191GIk.LIZ;
        this.limit = c2334191GIk.LIZIZ;
        this.recursionDepth = c2334191GIk.LIZJ;
        this.state = c2334191GIk.LIZLLL;
        this.tag = c2334191GIk.LJ;
        this.pushedLimit = c2334191GIk.LJFF;
        this.nextFieldEncoding = c2334191GIk.LJI;
        return true;
    }

    public ProtoReader(ProtoReader protoReader) {
        this.limit = Long.MAX_VALUE;
        this.state = 2;
        this.tag = -1;
        this.pushedLimit = -1L;
        this.nextFieldEncoding = -1;
        this.pos = protoReader.pos;
        this.limit = protoReader.limit;
        this.recursionDepth = protoReader.recursionDepth;
        this.state = protoReader.state;
        this.tag = protoReader.tag;
        this.pushedLimit = protoReader.pushedLimit;
        this.nextFieldEncoding = protoReader.nextFieldEncoding;
        this.buffered = true;
        this.source = protoReader.source.LIZJ();
        long j = this.pos;
        long j2 = this.limit;
        this.initialState = new C2334191GIk(this.recursionDepth, this.state, j, j2, this.pushedLimit, this.tag, this.nextFieldEncoding);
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

    public void endMessage(long j) throws IOException {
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
        while (this.pos < this.limit && this.source.LIZLLL()) {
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

    public ProtoReader setup(InterfaceC2334201GIl interfaceC2334201GIl, long j) {
        this.source = interfaceC2334201GIl;
        this.pos = 0L;
        this.limit = j;
        this.recursionDepth = 0;
        this.state = 2;
        this.tag = -1;
        this.pushedLimit = j;
        this.nextFieldEncoding = -1;
        return this;
    }
}
