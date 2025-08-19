package com.ss.android.socialbase.appdownloader.util.parser.manifest;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.StandardCharsets;
import java.util.logging.Logger;

/* loaded from: classes41.dex */
public class StringBlock {
    public static final Logger LOGGER = Logger.getLogger(StringBlock.class.getName());
    public boolean mIsUtf8;
    public int[] mStringOffsets;
    public byte[] mStrings;
    public int[] mStyleOffsets;
    public int[] mStyles;
    public final CharsetDecoder UTF16LE_DECODER = StandardCharsets.UTF_16LE.newDecoder();
    public final CharsetDecoder UTF8_DECODER = StandardCharsets.UTF_8.newDecoder();
    public final CharsetDecoder CESU8_DECODER = Charset.forName("CESU8").newDecoder();

    public static StringBlock readWithChunk(ExtCountingDataInput extCountingDataInput) throws IOException {
        int iPosition = extCountingDataInput.position();
        extCountingDataInput.skipCheckShort((short) 1);
        return readWithoutChunk(extCountingDataInput, iPosition, extCountingDataInput.readShort(), extCountingDataInput.readInt());
    }

    private int[] getStyle(int i) {
        int i2;
        int[] iArr = this.mStyleOffsets;
        int[] iArr2 = null;
        if (iArr != null && this.mStyles != null && i < iArr.length) {
            int i3 = iArr[i] / 4;
            int i4 = 0;
            int i5 = i3;
            int i6 = 0;
            while (true) {
                int[] iArr3 = this.mStyles;
                if (i5 >= iArr3.length || iArr3[i5] == -1) {
                    break;
                }
                i6++;
                i5++;
            }
            if (i6 != 0 && i6 % 3 == 0) {
                iArr2 = new int[i6];
                while (true) {
                    int[] iArr4 = this.mStyles;
                    if (i3 >= iArr4.length || (i2 = iArr4[i3]) == -1) {
                        break;
                    }
                    i3++;
                    iArr2[i4] = i2;
                    i4++;
                }
            }
        }
        return iArr2;
    }

    public int find(String str) {
        if (str == null) {
            return -1;
        }
        int i = 0;
        while (true) {
            int[] iArr = this.mStringOffsets;
            if (i == iArr.length) {
                return -1;
            }
            int i2 = iArr[i];
            int i3 = getShort(this.mStrings, i2);
            if (i3 == str.length()) {
                int i4 = 0;
                while (i4 != i3) {
                    i2 += 2;
                    if (str.charAt(i4) != getShort(this.mStrings, i2)) {
                        break;
                    }
                    i4++;
                }
                if (i4 == i3) {
                    return i;
                }
            }
            i++;
        }
    }

    public String getString(int i) {
        int[] iArr;
        int[] utf16;
        int i2;
        if (i >= 0 && (iArr = this.mStringOffsets) != null && i < iArr.length) {
            int i3 = iArr[i];
            if (this.mIsUtf8) {
                utf16 = getUtf8(this.mStrings, i3);
                i2 = utf16[0];
            } else {
                utf16 = getUtf16(this.mStrings, i3);
                i2 = i3 + utf16[0];
            }
            return decodeString(i2, utf16[1]);
        }
        return null;
    }

    public static int getShort(byte[] bArr, int i) {
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8);
    }

    public static int[] getUtf16(byte[] bArr, int i) {
        int i2 = ((bArr[i + 1] & 255) << 8) | (bArr[i] & 255);
        if ((32768 & i2) != 0) {
            return new int[]{4, (((i2 & 32767) << 16) + ((bArr[i + 3] & 255) << 8) + (bArr[i + 2] & 255)) * 2};
        }
        return new int[]{2, i2 * 2};
    }

    public static int[] getUtf8(byte[] bArr, int i) {
        int i2;
        if ((bArr[i] & 128) != 0) {
            i2 = i + 2;
        } else {
            i2 = i + 1;
        }
        int i3 = bArr[i2];
        int i4 = i2 + 1;
        if ((i3 & 128) != 0) {
            i3 = ((i3 & NitaOptAB.OPEN_ALL) << 8) + (bArr[i4] & 255);
            i4++;
        }
        return new int[]{i4, i3};
    }

    public String decodeString(int i, int i2) {
        CharsetDecoder charsetDecoder;
        try {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(this.mStrings, i, i2);
            if (this.mIsUtf8) {
                charsetDecoder = this.UTF8_DECODER;
            } else {
                charsetDecoder = this.UTF16LE_DECODER;
            }
            return charsetDecoder.decode(byteBufferWrap).toString();
        } catch (IndexOutOfBoundsException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.uti.par.manifest.StringBlock", "decodeString", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
            if (!this.mIsUtf8) {
                LOGGER.warning("String extends outside of pool at  " + i + " of length " + i2);
                return null;
            }
            try {
                return this.CESU8_DECODER.decode(ByteBuffer.wrap(this.mStrings, i, i2)).toString();
            } catch (CharacterCodingException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.soc26.app16.uti.par.manifest.StringBlock", "decodeString", "java/nio/charset/CharacterCodingException", ProfileManager.VERSION);
                LOGGER.warning("Failed to decode a string with CESU-8 decoder.");
                return null;
            }
        } catch (CharacterCodingException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.soc26.app16.uti.par.manifest.StringBlock", "decodeString", "java/nio/charset/CharacterCodingException", ProfileManager.VERSION);
            if (!this.mIsUtf8) {
                LOGGER.warning("Failed to decode a string at offset " + i + " of length " + i2);
                return null;
            }
            return this.CESU8_DECODER.decode(ByteBuffer.wrap(this.mStrings, i, i2)).toString();
        }
    }

    public static StringBlock readWithoutChunk(ExtCountingDataInput extCountingDataInput, int i, int i2, int i3) throws IOException {
        boolean z;
        int i4 = extCountingDataInput.readInt();
        int i5 = extCountingDataInput.readInt();
        int i6 = extCountingDataInput.readInt();
        int i7 = extCountingDataInput.readInt();
        int i8 = extCountingDataInput.readInt();
        if (i2 > 28) {
            extCountingDataInput.skipBytes(i2 - 28);
        }
        StringBlock stringBlock = new StringBlock();
        boolean z2 = false;
        if ((i6 & 256) != 0) {
            z = true;
        } else {
            z = false;
        }
        stringBlock.mIsUtf8 = z;
        stringBlock.mStringOffsets = extCountingDataInput.readSafeIntArray(i4, i + i7);
        if (i5 != 0) {
            stringBlock.mStyleOffsets = extCountingDataInput.readSafeIntArray(i5, i + i8);
        }
        if (i8 != 0 && i5 != 0) {
            z2 = true;
        }
        int i9 = i3 - i7;
        if (i5 > 0) {
            i9 = i8 - i7;
        }
        byte[] bArr = new byte[i9];
        stringBlock.mStrings = bArr;
        extCountingDataInput.readFully(bArr);
        if (z2) {
            i9 = i3 - i8;
            stringBlock.mStyles = extCountingDataInput.readIntArray(i9 / 4);
        }
        int i10 = i9 % 4;
        if (i10 >= 1) {
            while (true) {
                int i11 = i10 - 1;
                if (i10 <= 0) {
                    break;
                }
                extCountingDataInput.readByte();
                i10 = i11;
            }
        }
        return stringBlock;
    }
}
