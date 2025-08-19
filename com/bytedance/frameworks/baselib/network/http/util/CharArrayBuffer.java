package com.bytedance.frameworks.baselib.network.http.util;

import X.C0HKZ;

/* loaded from: classes3.dex */
public final class CharArrayBuffer {
    public char[] buffer;
    public int len;

    public void clear() {
        this.len = 0;
    }

    public int capacity() {
        return this.buffer.length;
    }

    public char[] buffer() {
        return this.buffer;
    }

    public int length() {
        return this.len;
    }

    public boolean isEmpty() {
        if (this.len == 0) {
            return true;
        }
        return false;
    }

    public boolean isFull() {
        if (this.len == this.buffer.length) {
            return true;
        }
        return false;
    }

    public char[] toCharArray() {
        int i = this.len;
        char[] cArr = new char[i];
        if (i > 0) {
            System.arraycopy(this.buffer, 0, cArr, 0, i);
        }
        return cArr;
    }

    public String toString() {
        return new String(this.buffer, 0, this.len);
    }

    public void append(Object obj) {
        append(String.valueOf(obj));
    }

    public char charAt(int i) {
        return this.buffer[i];
    }

    public int indexOf(int i) {
        return indexOf(i, 0, this.len);
    }

    public void append(CharArrayBuffer charArrayBuffer) {
        if (charArrayBuffer == null) {
            return;
        }
        append(charArrayBuffer.buffer, 0, charArrayBuffer.len);
    }

    public void ensureCapacity(int i) {
        int length = this.buffer.length;
        int i2 = this.len;
        if (i > length - i2) {
            expand(i2 + i);
        }
    }

    public void setLength(int i) {
        if (i >= 0 && i <= this.buffer.length) {
            this.len = i;
            return;
        }
        throw new IndexOutOfBoundsException();
    }

    public CharArrayBuffer(int i) {
        if (i >= 0) {
            this.buffer = new char[i];
            return;
        }
        throw new IllegalArgumentException("Buffer capacity may not be negative");
    }

    private void expand(int i) {
        char[] cArr = new char[Math.max(this.buffer.length << 1, i)];
        System.arraycopy(this.buffer, 0, cArr, 0, this.len);
        this.buffer = cArr;
    }

    public void append(char c) {
        int i = this.len + 1;
        if (i > this.buffer.length) {
            expand(i);
        }
        this.buffer[this.len] = c;
        this.len = i;
    }

    public void append(String str) {
        if (str == null) {
            str = "null";
        }
        int length = str.length();
        int i = this.len + length;
        if (i > this.buffer.length) {
            expand(i);
        }
        str.getChars(0, length, this.buffer, this.len);
        this.len = i;
    }

    public String substring(int i, int i2) {
        if (i >= 0) {
            if (i2 <= this.len) {
                if (i <= i2) {
                    return new String(this.buffer, i, i2 - i);
                }
                throw new IndexOutOfBoundsException();
            }
            throw new IndexOutOfBoundsException();
        }
        throw new IndexOutOfBoundsException();
    }

    public String substringTrimmed(int i, int i2) {
        if (i >= 0) {
            if (i2 <= this.len) {
                if (i > i2) {
                    throw new IndexOutOfBoundsException();
                }
                while (i < i2 && UrlUtils.isWhitespace(this.buffer[i])) {
                    i++;
                }
                while (i2 > i && UrlUtils.isWhitespace(this.buffer[i2 - 1])) {
                    i2--;
                }
                return new String(this.buffer, i, i2 - i);
            }
            throw new IndexOutOfBoundsException();
        }
        throw new IndexOutOfBoundsException();
    }

    public int indexOf(int i, int i2, int i3) {
        if (i2 < 0) {
            i2 = 0;
        }
        int i4 = this.len;
        if (i3 > i4) {
            i3 = i4;
        }
        if (i2 > i3) {
            return -1;
        }
        while (i2 < i3) {
            if (this.buffer[i2] == i) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    public void append(char[] cArr, int i, int i2) {
        int i3;
        if (cArr == null) {
            return;
        }
        if (i >= 0 && i <= cArr.length && i2 >= 0 && (i3 = i + i2) >= 0 && i3 <= cArr.length) {
            if (i2 == 0) {
                return;
            }
            int i4 = this.len + i2;
            if (i4 > this.buffer.length) {
                expand(i4);
            }
            System.arraycopy(cArr, i, this.buffer, this.len, i2);
            this.len = i4;
            return;
        }
        throw new IndexOutOfBoundsException();
    }

    public void append(byte[] bArr, int i, int i2) {
        int i3;
        if (bArr == 0) {
            return;
        }
        if (i >= 0 && i <= bArr.length && i2 >= 0 && (i3 = i + i2) >= 0 && i3 <= bArr.length) {
            if (i2 == 0) {
                return;
            }
            int i4 = this.len;
            int i5 = i2 + i4;
            if (i5 > this.buffer.length) {
                expand(i5);
            }
            while (i4 < i5) {
                int i6 = bArr[i];
                if (i6 < 0) {
                    i6 += 256;
                }
                this.buffer[i4] = (char) i6;
                i++;
                i4++;
            }
            this.len = i5;
            return;
        }
        throw new IndexOutOfBoundsException();
    }

    public void append(CharArrayBuffer charArrayBuffer, int i, int i2) {
        if (charArrayBuffer == null) {
            return;
        }
        append(charArrayBuffer.buffer, i, i2);
    }

    public void append(C0HKZ c0hkz, int i, int i2) {
        if (c0hkz == null) {
            return;
        }
        append(c0hkz.LIZ, i, i2);
    }
}
