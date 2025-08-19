package com.ss.android.socialbase.appdownloader.util.package_info;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes3.dex */
public class IntReader {
    public boolean m_bigEndian;
    public int m_position;
    public InputStream m_stream;

    public IntReader() {
    }

    public final int getPosition() {
        return this.m_position;
    }

    public final InputStream getStream() {
        return this.m_stream;
    }

    public final boolean isBigEndian() {
        return this.m_bigEndian;
    }

    public final int available() {
        return this.m_stream.available();
    }

    public final int readByte() {
        return readInt(1);
    }

    public final int readInt() {
        return readInt(4);
    }

    public final int readShort() {
        return readInt(2);
    }

    public final void skipInt() throws IOException {
        skip(4);
    }

    public final void close() throws IOException {
        InputStream inputStream = this.m_stream;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.uti.pac4.IntReader", "clo", "java/io/IOException", ProfileManager.VERSION);
            }
            reset(null, false);
        }
    }

    public final void setBigEndian(boolean z) {
        this.m_bigEndian = z;
    }

    public final int[] readIntArray(int i) {
        int[] iArr = new int[i];
        readIntArray(iArr, 0, i);
        return iArr;
    }

    public final byte[] readByteArray(int i) throws IOException {
        byte[] bArr = new byte[i];
        int i2 = this.m_stream.read(bArr);
        this.m_position += i2;
        if (i2 == i) {
            return bArr;
        }
        throw new EOFException();
    }

    public final void skip(int i) throws IOException {
        if (i > 0) {
            long j = i;
            long jSkip = this.m_stream.skip(j);
            this.m_position = (int) (this.m_position + jSkip);
            if (jSkip != j) {
                throw new EOFException();
            }
        }
    }

    public final int readInt(int i) throws IOException {
        if (i >= 0 && i <= 4) {
            int i2 = 0;
            if (this.m_bigEndian) {
                for (int i3 = (i - 1) * 8; i3 >= 0; i3 -= 8) {
                    int i4 = this.m_stream.read();
                    if (i4 != -1) {
                        this.m_position++;
                        i2 |= i4 << i3;
                    } else {
                        throw new EOFException();
                    }
                }
                return i2;
            }
            int i5 = i * 8;
            int i6 = 0;
            while (i2 != i5) {
                int i7 = this.m_stream.read();
                if (i7 != -1) {
                    this.m_position++;
                    i6 |= i7 << i2;
                    i2 += 8;
                } else {
                    throw new EOFException();
                }
            }
            return i6;
        }
        throw new IllegalArgumentException();
    }

    public IntReader(InputStream inputStream, boolean z) {
        reset(inputStream, z);
    }

    public final void reset(InputStream inputStream, boolean z) {
        this.m_stream = inputStream;
        this.m_bigEndian = z;
        this.m_position = 0;
    }

    public final void readIntArray(int[] iArr, int i, int i2) {
        while (i2 > 0) {
            iArr[i] = readInt();
            i2--;
            i++;
        }
    }
}
