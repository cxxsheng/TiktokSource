package ms.bd.c;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.lego.experiment.EnvExperiment;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes21.dex */
public final class c {

    public static final class a<A, B> {
        public final A a;
        public final B b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(ByteBuffer byteBuffer, Long l) {
            this.a = byteBuffer;
            this.b = l;
        }

        public static a a(ByteBuffer byteBuffer, Long l) {
            return new a(byteBuffer, l);
        }

        public final A a() {
            return this.a;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            A a = this.a;
            if (a == null) {
                if (aVar.a != null) {
                    return false;
                }
            } else if (!a.equals(aVar.a)) {
                return false;
            }
            B b = this.b;
            B b2 = aVar.b;
            return b == null ? b2 == null : b.equals(b2);
        }

        public final int hashCode() {
            A a = this.a;
            int iHashCode = ((a == null ? 0 : a.hashCode()) + 31) * 31;
            B b = this.b;
            return iHashCode + (b != null ? b.hashCode() : 0);
        }
    }

    public static class b extends Exception {
        public b(String str) {
            super(str);
        }
    }

    public static HashMap a(String str) {
        RandomAccessFile randomAccessFile = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        HashMap map = new HashMap();
        try {
            try {
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(str, (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "d1fceb", new byte[]{103}));
                try {
                    a<ByteBuffer, Long> aVarA = a(randomAccessFile2.getChannel());
                    if (aVarA != null) {
                        for (Map.Entry entry : a(aVarA.a()).entrySet()) {
                            if (entry != null && entry.getKey() != null && ((Integer) entry.getKey()).intValue() != 1896449818) {
                                try {
                                    ByteBuffer byteBuffer = (ByteBuffer) entry.getValue();
                                    byte[] bArrArray = byteBuffer.array();
                                    int iArrayOffset = byteBuffer.arrayOffset();
                                    map.put((Integer) entry.getKey(), new String(Arrays.copyOfRange(bArrArray, byteBuffer.position() + iArrayOffset, byteBuffer.limit() + iArrayOffset)));
                                } catch (Throwable unused) {
                                }
                            }
                        }
                    }
                    randomAccessFile2.close();
                    return map;
                } catch (Throwable unused2) {
                    randomAccessFile = randomAccessFile2;
                    if (randomAccessFile != null) {
                        randomAccessFile.close();
                    }
                    return map;
                }
            } catch (Throwable unused3) {
            }
        } catch (Throwable unused4) {
        }
    }

    public static LinkedHashMap a(ByteBuffer byteBuffer) throws b {
        if (byteBuffer.order() == ByteOrder.LITTLE_ENDIAN) {
            int iCapacity = byteBuffer.capacity() - 24;
            if (iCapacity >= 8) {
                byteBuffer.capacity();
                if (iCapacity <= byteBuffer.capacity()) {
                    int iLimit = byteBuffer.limit();
                    int iPosition = byteBuffer.position();
                    try {
                        byteBuffer.position(0);
                        byteBuffer.limit(iCapacity);
                        byteBuffer.position(8);
                        ByteBuffer byteBufferSlice = byteBuffer.slice();
                        byteBufferSlice.order(byteBuffer.order());
                        byteBuffer.position(0);
                        byteBuffer.limit(iLimit);
                        byteBuffer.position(iPosition);
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        while (byteBufferSlice.hasRemaining()) {
                            if (byteBufferSlice.remaining() >= 8) {
                                long j = byteBufferSlice.getLong();
                                if (j >= 4 && j <= 2147483647L) {
                                    int i = (int) j;
                                    int iPosition2 = byteBufferSlice.position() + i;
                                    if (i <= byteBufferSlice.remaining()) {
                                        Integer numValueOf = Integer.valueOf(byteBufferSlice.getInt());
                                        int i2 = i - 4;
                                        if (i2 >= 0) {
                                            int iLimit2 = byteBufferSlice.limit();
                                            int iPosition3 = byteBufferSlice.position();
                                            int i3 = i2 + iPosition3;
                                            if (i3 >= iPosition3 && i3 <= iLimit2) {
                                                byteBufferSlice.limit(i3);
                                                try {
                                                    ByteBuffer byteBufferSlice2 = byteBufferSlice.slice();
                                                    byteBufferSlice2.order(byteBufferSlice.order());
                                                    byteBufferSlice.position(i3);
                                                    byteBufferSlice.limit(iLimit2);
                                                    linkedHashMap.put(numValueOf, byteBufferSlice2);
                                                    byteBufferSlice.position(iPosition2);
                                                } catch (Throwable th) {
                                                    byteBufferSlice.limit(iLimit2);
                                                    throw th;
                                                }
                                            } else {
                                                throw new BufferUnderflowException();
                                            }
                                        } else {
                                            throw new IllegalArgumentException((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "fe0ff6", new byte[]{37}));
                                        }
                                    } else {
                                        throw new b((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "7a0cd5", new byte[]{126}));
                                    }
                                } else {
                                    throw new b((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "0af810", new byte[]{118}));
                                }
                            } else {
                                throw new b((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "21c536", new byte[]{117}));
                            }
                        }
                        return linkedHashMap;
                    } catch (Throwable th2) {
                        byteBuffer.position(0);
                        byteBuffer.limit(iLimit);
                        byteBuffer.position(iPosition);
                        throw th2;
                    }
                }
                throw new IllegalArgumentException((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "6d2a5c", new byte[]{114}));
            }
            throw new IllegalArgumentException((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "7858ce", new byte[]{114}));
        }
        throw new IllegalArgumentException((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "5a4480", new byte[]{117}));
    }

    public static a<ByteBuffer, Long> a(FileChannel fileChannel) throws b, IOException {
        long size = fileChannel.size();
        if (size >= 22) {
            long j = size - 22;
            long jMin = Math.min(j, EnvExperiment.INTERVAL_MASK);
            int i = 0;
            while (true) {
                long j2 = i;
                if (j2 <= jMin) {
                    long j3 = j - j2;
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
                    fileChannel.position(j3);
                    fileChannel.read(byteBufferAllocate);
                    ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                    byteBufferAllocate.order(byteOrder);
                    if (byteBufferAllocate.getInt(0) == 101010256) {
                        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(2);
                        fileChannel.position(j3 + 20);
                        fileChannel.read(byteBufferAllocate2);
                        byteBufferAllocate2.order(byteOrder);
                        short s = byteBufferAllocate2.getShort(0);
                        if (s == i) {
                            ByteBuffer byteBufferAllocate3 = ByteBuffer.allocate(4);
                            byteBufferAllocate3.order(byteOrder);
                            fileChannel.position((fileChannel.size() - s) - 6);
                            fileChannel.read(byteBufferAllocate3);
                            long j4 = byteBufferAllocate3.getInt(0);
                            if (j4 >= 32) {
                                fileChannel.position(j4 - 24);
                                ByteBuffer byteBufferAllocate4 = ByteBuffer.allocate(24);
                                fileChannel.read(byteBufferAllocate4);
                                byteBufferAllocate4.order(byteOrder);
                                if (byteBufferAllocate4.getLong(8) == 2334950737559900225L && byteBufferAllocate4.getLong(16) == 3617552046287187010L) {
                                    long j5 = byteBufferAllocate4.getLong(0);
                                    if (j5 >= byteBufferAllocate4.capacity() && j5 <= 2147483639) {
                                        int i2 = (int) (8 + j5);
                                        long j6 = j4 - i2;
                                        if (j6 >= 0) {
                                            fileChannel.position(j6);
                                            ByteBuffer byteBufferAllocate5 = ByteBuffer.allocate(i2);
                                            fileChannel.read(byteBufferAllocate5);
                                            byteBufferAllocate5.order(byteOrder);
                                            if (byteBufferAllocate5.getLong(0) == j5) {
                                                return a.a(byteBufferAllocate5, Long.valueOf(j6));
                                            }
                                            return null;
                                        }
                                        return null;
                                    }
                                    return null;
                                }
                                return null;
                            }
                            throw new b((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "fd42c0", new byte[]{46}));
                        }
                    }
                    i++;
                } else {
                    throw new IOException((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "95804c", new byte[]{121, 103}));
                }
            }
        } else {
            throw new IOException((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "b31f03", new byte[]{34, 96}));
        }
    }
}
