package com.bytedance.pangle.e;

import O.O;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes41.dex */
public final class h implements Closeable {
    public final FileInputStream a;
    public a b;
    public b[] c;
    public c[] d;
    public final Map<String, c> e = new HashMap();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.a.close();
        this.e.clear();
        this.c = null;
        this.d = null;
    }

    public static boolean a(File file) throws IOException {
        try {
            com.bytedance.pangle.util.g.a(new h(file));
            return true;
        } catch (IOException unused) {
            com.bytedance.pangle.util.g.a((Closeable) null);
            return false;
        } catch (Throwable th) {
            com.bytedance.pangle.util.g.a((Closeable) null);
            throw th;
        }
    }

    public static String a(ByteBuffer byteBuffer) {
        byte[] bArrArray = byteBuffer.array();
        int iPosition = byteBuffer.position();
        while (byteBuffer.hasRemaining() && bArrArray[byteBuffer.position()] != 0) {
            byteBuffer.position(byteBuffer.position() + 1);
        }
        byteBuffer.position(byteBuffer.position() + 1);
        return new String(bArrArray, iPosition, (byteBuffer.position() - iPosition) - 1, Charset.forName("ASCII"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public h(File file) throws IOException {
        ByteOrder byteOrder;
        c[] cVarArr;
        FileInputStream fileInputStream = new FileInputStream(file);
        this.a = fileInputStream;
        FileChannel channel = fileInputStream.getChannel();
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        this.b = new a(channel, 0 == true ? 1 : 0);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(128);
        byteBufferAllocate.limit(this.b.j);
        if (this.b.a[5] == 1) {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        } else {
            byteOrder = ByteOrder.BIG_ENDIAN;
        }
        byteBufferAllocate.order(byteOrder);
        channel.position(this.b.f);
        this.c = new b[this.b.k];
        for (int i = 0; i < this.c.length; i++) {
            b(channel, byteBufferAllocate, "failed to read phdr.");
            this.c[i] = new b(byteBufferAllocate, this.b.a[4], objArr2 == true ? 1 : 0);
        }
        channel.position(this.b.g);
        byteBufferAllocate.limit(this.b.l);
        this.d = new c[this.b.f8096m];
        int i2 = 0;
        while (true) {
            cVarArr = this.d;
            if (i2 >= cVarArr.length) {
                break;
            }
            b(channel, byteBufferAllocate, "failed to read shdr.");
            this.d[i2] = new c(byteBufferAllocate, this.b.a[4], objArr == true ? 1 : 0);
            i2++;
        }
        short s = this.b.n;
        if (s > 0) {
            c cVar = cVarArr[s];
            ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate((int) cVar.f);
            this.a.getChannel().position(cVar.e);
            b(this.a.getChannel(), byteBufferAllocate2, O.C("failed to read section: ", cVar.k));
            for (c cVar2 : this.d) {
                byteBufferAllocate2.position(cVar2.a);
                String strA = a(byteBufferAllocate2);
                cVar2.k = strA;
                this.e.put(strA, cVar2);
            }
        }
    }

    public static class a {
        public final byte[] a;
        public final short b;
        public final short c;
        public final int d;
        public final long e;
        public final long f;
        public final long g;
        public final int h;
        public final short i;
        public final short j;
        public final short k;
        public final short l;

        /* renamed from: m, reason: collision with root package name */
        public final short f8096m;
        public final short n;

        public a(FileChannel fileChannel) throws IOException {
            int i;
            ByteOrder byteOrder;
            byte[] bArr = new byte[16];
            this.a = bArr;
            fileChannel.position(0L);
            fileChannel.read(ByteBuffer.wrap(bArr));
            if (bArr[0] == Byte.MAX_VALUE && bArr[1] == 69 && bArr[2] == 76 && bArr[3] == 70) {
                h.a(bArr[4], 2, "bad elf class: " + ((int) bArr[4]));
                h.a(bArr[5], 2, "bad elf data encoding: " + ((int) bArr[5]));
                if (bArr[4] == 1) {
                    i = 36;
                } else {
                    i = 48;
                }
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i);
                if (bArr[5] == 1) {
                    byteOrder = ByteOrder.LITTLE_ENDIAN;
                } else {
                    byteOrder = ByteOrder.BIG_ENDIAN;
                }
                byteBufferAllocate.order(byteOrder);
                h.b(fileChannel, byteBufferAllocate, "failed to read rest part of ehdr.");
                this.b = byteBufferAllocate.getShort();
                this.c = byteBufferAllocate.getShort();
                int i2 = byteBufferAllocate.getInt();
                this.d = i2;
                h.a(i2, 1, "bad elf version: " + i2);
                byte b = bArr[4];
                if (b != 1) {
                    if (b == 2) {
                        this.e = byteBufferAllocate.getLong();
                        this.f = byteBufferAllocate.getLong();
                        this.g = byteBufferAllocate.getLong();
                    } else {
                        throw new IOException("Unexpected elf class: " + ((int) bArr[4]));
                    }
                } else {
                    this.e = byteBufferAllocate.getInt();
                    this.f = byteBufferAllocate.getInt();
                    this.g = byteBufferAllocate.getInt();
                }
                this.h = byteBufferAllocate.getInt();
                this.i = byteBufferAllocate.getShort();
                this.j = byteBufferAllocate.getShort();
                this.k = byteBufferAllocate.getShort();
                this.l = byteBufferAllocate.getShort();
                this.f8096m = byteBufferAllocate.getShort();
                this.n = byteBufferAllocate.getShort();
                return;
            }
            throw new IOException(String.format("bad elf magic: %x %x %x %x.", Byte.valueOf(bArr[0]), Byte.valueOf(bArr[1]), Byte.valueOf(bArr[2]), Byte.valueOf(bArr[3])));
        }

        public /* synthetic */ a(FileChannel fileChannel, byte b) {
            this(fileChannel);
        }
    }

    public static class b {
        public final int a;
        public final int b;
        public final long c;
        public final long d;
        public final long e;
        public final long f;
        public final long g;
        public final long h;

        public b(ByteBuffer byteBuffer, int i) throws IOException {
            if (i != 1) {
                if (i == 2) {
                    this.a = byteBuffer.getInt();
                    this.b = byteBuffer.getInt();
                    this.c = byteBuffer.getLong();
                    this.d = byteBuffer.getLong();
                    this.e = byteBuffer.getLong();
                    this.f = byteBuffer.getLong();
                    this.g = byteBuffer.getLong();
                    this.h = byteBuffer.getLong();
                    return;
                }
                throw new IOException("Unexpected elf class: ".concat(String.valueOf(i)));
            }
            this.a = byteBuffer.getInt();
            this.c = byteBuffer.getInt();
            this.d = byteBuffer.getInt();
            this.e = byteBuffer.getInt();
            this.f = byteBuffer.getInt();
            this.g = byteBuffer.getInt();
            this.b = byteBuffer.getInt();
            this.h = byteBuffer.getInt();
        }

        public /* synthetic */ b(ByteBuffer byteBuffer, int i, byte b) {
            this(byteBuffer, i);
        }
    }

    public static class c {
        public final int a;
        public final int b;
        public final long c;
        public final long d;
        public final long e;
        public final long f;
        public final int g;
        public final int h;
        public final long i;
        public final long j;
        public String k;

        public c(ByteBuffer byteBuffer, int i) throws IOException {
            if (i != 1) {
                if (i == 2) {
                    this.a = byteBuffer.getInt();
                    this.b = byteBuffer.getInt();
                    this.c = byteBuffer.getLong();
                    this.d = byteBuffer.getLong();
                    this.e = byteBuffer.getLong();
                    this.f = byteBuffer.getLong();
                    this.g = byteBuffer.getInt();
                    this.h = byteBuffer.getInt();
                    this.i = byteBuffer.getLong();
                    this.j = byteBuffer.getLong();
                } else {
                    throw new IOException("Unexpected elf class: ".concat(String.valueOf(i)));
                }
            } else {
                this.a = byteBuffer.getInt();
                this.b = byteBuffer.getInt();
                this.c = byteBuffer.getInt();
                this.d = byteBuffer.getInt();
                this.e = byteBuffer.getInt();
                this.f = byteBuffer.getInt();
                this.g = byteBuffer.getInt();
                this.h = byteBuffer.getInt();
                this.i = byteBuffer.getInt();
                this.j = byteBuffer.getInt();
            }
            this.k = null;
        }

        public /* synthetic */ c(ByteBuffer byteBuffer, int i, byte b) {
            this(byteBuffer, i);
        }
    }

    public static /* synthetic */ void a(int i, int i2, String str) throws IOException {
        if (i > 0 && i <= i2) {
        } else {
            throw new IOException(str);
        }
    }

    public static void b(FileChannel fileChannel, ByteBuffer byteBuffer, String str) throws IOException {
        byteBuffer.rewind();
        int i = fileChannel.read(byteBuffer);
        if (i == byteBuffer.limit()) {
            byteBuffer.flip();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" Rest bytes insufficient, expect to read ");
        sb.append(byteBuffer.limit());
        sb.append(" bytes but only ");
        sb.append(i);
        sb.append(" bytes were read.");
        throw new IOException(StringBuilderCache.release(sb));
    }
}
