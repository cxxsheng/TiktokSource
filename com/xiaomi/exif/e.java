package com.xiaomi.exif;

import O.O;
import com.xiaomi.mipush.sdk.Constants;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes41.dex */
public final class e {
    public final int a;
    public final int b;
    public final long c;
    public final byte[] d;

    public final String c(ByteOrder byteOrder) {
        Object objD = d(byteOrder);
        if (objD == null) {
            return null;
        }
        if (objD instanceof String) {
            return (String) objD;
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        if (objD instanceof long[]) {
            long[] jArr = (long[]) objD;
            while (i < jArr.length) {
                sb.append(jArr[i]);
                i++;
                if (i != jArr.length) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
            return sb.toString();
        }
        if (objD instanceof int[]) {
            int[] iArr = (int[]) objD;
            while (i < iArr.length) {
                sb.append(iArr[i]);
                i++;
                if (i != iArr.length) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
            return sb.toString();
        }
        if (objD instanceof double[]) {
            double[] dArr = (double[]) objD;
            while (i < dArr.length) {
                sb.append(dArr[i]);
                i++;
                if (i != dArr.length) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
            return sb.toString();
        }
        if (!(objD instanceof g[])) {
            return null;
        }
        g[] gVarArr = (g[]) objD;
        while (i < gVarArr.length) {
            sb.append(gVarArr[i].a);
            sb.append('/');
            sb.append(gVarArr[i].b);
            i++;
            if (i != gVarArr.length) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
        }
        return sb.toString();
    }

    public final String toString() {
        return O.C("(", i.Q[this.a], ", data length:", Integer.valueOf(this.d.length), ")");
    }

    public static e b(String str) {
        byte[] bytes = str.concat("\u0000").getBytes(i.a0);
        return new e(-1L, bytes, 2, bytes.length);
    }

    public final double a(ByteOrder byteOrder) {
        Object objD = d(byteOrder);
        if (objD != null) {
            if (objD instanceof String) {
                return Double.parseDouble((String) objD);
            }
            if (objD instanceof long[]) {
                if (((long[]) objD).length == 1) {
                    return r4[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objD instanceof int[]) {
                if (((int[]) objD).length == 1) {
                    return r4[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objD instanceof double[]) {
                double[] dArr = (double[]) objD;
                if (dArr.length == 1) {
                    return dArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objD instanceof g[]) {
                g[] gVarArr = (g[]) objD;
                if (gVarArr.length == 1) {
                    g gVar = gVarArr[0];
                    return gVar.a / gVar.b;
                }
                throw new NumberFormatException("There are more than one component");
            }
            throw new NumberFormatException("Couldn't find a double value");
        }
        throw new NumberFormatException("NULL can't be converted to a double value");
    }

    public final int b(ByteOrder byteOrder) {
        Object objD = d(byteOrder);
        if (objD != null) {
            if (objD instanceof String) {
                return Integer.parseInt((String) objD);
            }
            if (objD instanceof long[]) {
                long[] jArr = (long[]) objD;
                if (jArr.length == 1) {
                    return (int) jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objD instanceof int[]) {
                int[] iArr = (int[]) objD;
                if (iArr.length == 1) {
                    return iArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            throw new NumberFormatException("Couldn't find a integer value");
        }
        throw new NumberFormatException("NULL can't be converted to a integer value");
    }

    /* JADX WARN: Type inference failed for: r1v6, types: [int[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r1v7, types: [int[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r1v8, types: [int[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.io.Serializable, long[]] */
    /* JADX WARN: Type inference failed for: r2v7, types: [double[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r2v8, types: [double[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.xiaomi.exif.g[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.xiaomi.exif.g[], java.io.Serializable] */
    public final Serializable d(ByteOrder byteOrder) {
        c cVar;
        byte b;
        byte b2;
        c cVar2 = null;
        try {
            cVar = new c(new ByteArrayInputStream(this.d), ByteOrder.BIG_ENDIAN);
            try {
                cVar.c = byteOrder;
                int length = 0;
                switch (this.a) {
                    case 1:
                    case 6:
                        byte[] bArr = this.d;
                        if (bArr.length == 1 && (b = bArr[0]) >= 0 && b <= 1) {
                            String str = new String(new char[]{(char) (b + 48)});
                            l.a(cVar);
                            return str;
                        }
                        String str2 = new String(bArr, i.a0);
                        l.a(cVar);
                        return str2;
                    case 2:
                    case 7:
                        if (this.b >= i.S.length) {
                            int i = 0;
                            while (true) {
                                byte[] bArr2 = i.S;
                                if (i < bArr2.length) {
                                    if (this.d[i] == bArr2[i]) {
                                        i++;
                                    }
                                } else {
                                    length = bArr2.length;
                                }
                            }
                        }
                        StringBuilder sb = new StringBuilder();
                        while (length < this.b && (b2 = this.d[length]) != 0) {
                            if (b2 >= 32) {
                                sb.append((char) b2);
                            } else {
                                sb.append('?');
                            }
                            length++;
                        }
                        String string = sb.toString();
                        l.a(cVar);
                        return string;
                    case 3:
                        ?? r1 = new int[this.b];
                        while (length < this.b) {
                            r1[length] = cVar.readUnsignedShort();
                            length++;
                        }
                        l.a(cVar);
                        return r1;
                    case 4:
                        ?? r2 = new long[this.b];
                        while (length < this.b) {
                            r2[length] = cVar.readInt() & 4294967295L;
                            length++;
                        }
                        l.a(cVar);
                        return r2;
                    case 5:
                        ?? r7 = new g[this.b];
                        while (length < this.b) {
                            r7[length] = new g(cVar.readInt() & 4294967295L, cVar.readInt() & 4294967295L);
                            length++;
                        }
                        l.a(cVar);
                        return r7;
                    case 8:
                        ?? r12 = new int[this.b];
                        while (length < this.b) {
                            r12[length] = cVar.readShort();
                            length++;
                        }
                        l.a(cVar);
                        return r12;
                    case 9:
                        ?? r13 = new int[this.b];
                        while (length < this.b) {
                            r13[length] = cVar.readInt();
                            length++;
                        }
                        l.a(cVar);
                        return r13;
                    case 10:
                        ?? r72 = new g[this.b];
                        while (length < this.b) {
                            r72[length] = new g(cVar.readInt(), cVar.readInt());
                            length++;
                        }
                        l.a(cVar);
                        return r72;
                    case 11:
                        ?? r22 = new double[this.b];
                        while (length < this.b) {
                            r22[length] = Float.intBitsToFloat(cVar.readInt());
                            length++;
                        }
                        l.a(cVar);
                        return r22;
                    case 12:
                        ?? r23 = new double[this.b];
                        while (length < this.b) {
                            r23[length] = Double.longBitsToDouble(cVar.readLong());
                            length++;
                        }
                        l.a(cVar);
                        return r23;
                    default:
                        l.a(cVar);
                        return null;
                }
            } catch (IOException unused) {
                l.a(cVar);
                return null;
            } catch (Throwable th) {
                th = th;
                cVar2 = cVar;
                l.a(cVar2);
                throw th;
            }
        } catch (IOException unused2) {
            cVar = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static e a(String str) {
        if (str.length() == 1 && str.charAt(0) >= '0' && str.charAt(0) <= '1') {
            return new e(-1L, new byte[]{(byte) (str.charAt(0) - '0')}, 1, 1);
        }
        byte[] bytes = str.getBytes(i.a0);
        return new e(-1L, bytes, 1, bytes.length);
    }

    public static e a(long[] jArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[i.R[4] * jArr.length]);
        byteBufferWrap.order(byteOrder);
        for (long j : jArr) {
            byteBufferWrap.putInt((int) j);
        }
        return new e(-1L, byteBufferWrap.array(), 4, jArr.length);
    }

    public static e a(g[] gVarArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[i.R[5] * gVarArr.length]);
        byteBufferWrap.order(byteOrder);
        for (g gVar : gVarArr) {
            byteBufferWrap.putInt((int) gVar.a);
            byteBufferWrap.putInt((int) gVar.b);
        }
        return new e(-1L, byteBufferWrap.array(), 5, gVarArr.length);
    }

    public static e a(int[] iArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[i.R[3] * iArr.length]);
        byteBufferWrap.order(byteOrder);
        for (int i : iArr) {
            byteBufferWrap.putShort((short) i);
        }
        return new e(-1L, byteBufferWrap.array(), 3, iArr.length);
    }

    public e(long j, byte[] bArr, int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = bArr;
    }
}
