package com.google.zxing.aztec.decoder;

import X.C1779220wI9;
import X.C1779310wII;
import X.C1780040wJT;
import X.C1780050wJU;
import X.C1780080wJX;
import com.amap.api.col.s.cj;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.google.zxing.FormatException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Arrays;

/* loaded from: classes30.dex */
public final class Decoder {
    public static final String[] LIZIZ = {"CTRL_PS", " ", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "CTRL_LL", "CTRL_ML", "CTRL_DL", "CTRL_BS"};
    public static final String[] LIZJ = {"CTRL_PS", " ", "a", "b", "c", "d", "e", "f", "g", "h", "i", "j", cj.k, "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", "v", "w", "x", "y", "z", "CTRL_US", "CTRL_ML", "CTRL_DL", "CTRL_BS"};
    public static final String[] LIZLLL = {"CTRL_PS", " ", "\u0001", "\u0002", "\u0003", "\u0004", "\u0005", "\u0006", "\u0007", "\b", "\t", "\n", "\u000b", "\f", "\r", "\u001b", "\u001c", "\u001d", "\u001e", "\u001f", "@", "\\", "^", "_", "`", "|", Constants.WAVE_SEPARATOR, "\u007f", "CTRL_LL", "CTRL_UL", "CTRL_PL", "CTRL_BS"};
    public static final String[] LJ = {"", "\r", "\r\n", ". ", ", ", ": ", "!", "\"", "#", "$", "%", "&", "'", "(", ")", "*", "+", Constants.ACCEPT_TIME_SEPARATOR_SP, Constants.ACCEPT_TIME_SEPARATOR_SERVER, ".", "/", Constants.COLON_SEPARATOR, ";", "<", "=", ">", "?", "[", "]", "{", "}", "CTRL_UL"};
    public static final String[] LJFF = {"CTRL_PS", " ", "0", ProfileManager.VERSION, "2", "3", "4", "5", "6", "7", "8", GeckoXAdapter.DEFAULT_BUCKET_ID, Constants.ACCEPT_TIME_SEPARATOR_SP, ".", "CTRL_UL", "CTRL_US"};
    public C1779310wII LIZ;

    public enum Table {
        UPPER,
        LOWER,
        MIXED,
        DIGIT,
        PUNCT,
        BINARY
    }

    public final C1779220wI9 LIZ(C1779310wII c1779310wII) throws FormatException {
        int i;
        int i2;
        int i3;
        C1780050wJU c1780050wJU;
        int i4;
        String str;
        int iLIZIZ;
        boolean z;
        boolean z2;
        this.LIZ = c1779310wII;
        BitMatrix bitMatrix = c1779310wII.LIZ;
        boolean z3 = c1779310wII.LIZJ;
        int i5 = c1779310wII.LJ;
        if (z3) {
            i = 11;
        } else {
            i = 14;
        }
        int i6 = i + (i5 << 2);
        int[] iArr = new int[i6];
        if (z3) {
            i2 = 88;
        } else {
            i2 = 112;
        }
        int i7 = (i2 + (i5 << 4)) * i5;
        boolean[] zArr = new boolean[i7];
        int i8 = 2;
        if (z3) {
            for (int i9 = 0; i9 < i6; i9++) {
                iArr[i9] = i9;
            }
        } else {
            int i10 = i6 / 2;
            int i11 = ((i6 + 1) + (((i10 - 1) / 15) * 2)) / 2;
            for (int i12 = 0; i12 < i10; i12++) {
                iArr[(i10 - i12) - 1] = (i11 - r12) - 1;
                iArr[i10 + i12] = (i12 / 15) + i12 + i11 + 1;
            }
        }
        int i13 = 0;
        int i14 = 0;
        while (true) {
            i3 = 12;
            if (i13 >= i5) {
                break;
            }
            int i15 = (i5 - i13) << i8;
            if (z3) {
                i3 = 9;
            }
            int i16 = i15 + i3;
            int i17 = i13 << 1;
            int i18 = (i6 - 1) - i17;
            for (int i19 = 0; i19 < i16; i19++) {
                int i20 = i19 << 1;
                int i21 = 0;
                do {
                    int i22 = i17 + i21;
                    int i23 = i17 + i19;
                    zArr[i14 + i20 + i21] = bitMatrix.get(iArr[i22], iArr[i23]);
                    int i24 = iArr[i23];
                    int i25 = i18 - i21;
                    zArr[(i16 * 2) + i14 + i20 + i21] = bitMatrix.get(i24, iArr[i25]);
                    int i26 = iArr[i25];
                    int i27 = i18 - i19;
                    zArr[(i16 * 4) + i14 + i20 + i21] = bitMatrix.get(i26, iArr[i27]);
                    zArr[(i16 * 6) + i14 + i20 + i21] = bitMatrix.get(iArr[i27], iArr[i22]);
                    i21++;
                    i8 = 2;
                } while (i21 < 2);
            }
            i14 += i16 << 3;
            i13++;
        }
        C1779310wII c1779310wII2 = this.LIZ;
        int i28 = c1779310wII2.LJ;
        if (i28 <= i8) {
            c1780050wJU = C1780050wJU.LJIIIZ;
            i3 = 6;
        } else if (i28 <= 8) {
            c1780050wJU = C1780050wJU.LJIILIIL;
            i3 = 8;
        } else if (i28 <= 22) {
            c1780050wJU = C1780050wJU.LJIIIIZZ;
            i3 = 10;
        } else {
            c1780050wJU = C1780050wJU.LJII;
        }
        int i29 = c1779310wII2.LIZLLL;
        int i30 = i7 / i3;
        if (i30 >= i29) {
            int i31 = i7 % i3;
            int[] iArr2 = new int[i30];
            int i32 = 0;
            while (i32 < i30) {
                iArr2[i32] = LIZIZ(zArr, i31, i3);
                i32++;
                i31 += i3;
            }
            try {
                new C1780080wJX(c1780050wJU).LIZ(iArr2, i30 - i29);
                int i33 = 1;
                int i34 = (1 << i3) - 1;
                int i35 = 0;
                int i36 = 0;
                while (i35 < i29) {
                    int i37 = iArr2[i35];
                    if (i37 != 0 && i37 != i34) {
                        if (i37 == i33 || i37 == i34 - 1) {
                            i36++;
                        }
                        i35++;
                        i33 = 1;
                    } else {
                        throw FormatException.getFormatInstance();
                    }
                }
                int i38 = (i29 * i3) - i36;
                boolean[] zArr2 = new boolean[i38];
                int i39 = 0;
                for (int i40 = 0; i40 < i29; i40++) {
                    int i41 = iArr2[i40];
                    int i42 = 1;
                    if (i41 != 1 && i41 != i34 - 1) {
                        int i43 = i3 - 1;
                        while (i43 >= 0) {
                            int i44 = i39 + 1;
                            if (((i42 << i43) & i41) != 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            zArr2[i39] = z2;
                            i43--;
                            i42 = 1;
                            i39 = i44;
                        }
                    } else {
                        int i45 = (i39 + i3) - 1;
                        if (i41 > 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        Arrays.fill(zArr2, i39, i45, z);
                        i39 += i3 - 1;
                    }
                }
                int i46 = (i38 + 7) / 8;
                byte[] bArr = new byte[i46];
                for (int i47 = 0; i47 < i46; i47++) {
                    int i48 = i47 << 3;
                    int i49 = i38 - i48;
                    if (i49 >= 8) {
                        iLIZIZ = LIZIZ(zArr2, i48, 8);
                    } else {
                        iLIZIZ = LIZIZ(zArr2, i48, i49) << (8 - i49);
                    }
                    bArr[i47] = (byte) iLIZIZ;
                }
                Table table = Table.UPPER;
                StringBuilder sb = new StringBuilder(20);
                int i50 = 0;
                int i51 = 8;
                Table table2 = table;
                while (i50 < i38) {
                    Table table3 = Table.BINARY;
                    if (table == table3) {
                        if (i38 - i50 < 5) {
                            break;
                        }
                        int iLIZIZ2 = LIZIZ(zArr2, i50, 5);
                        i50 += 5;
                        if (iLIZIZ2 == 0) {
                            if (i38 - i50 < 11) {
                                break;
                            }
                            iLIZIZ2 = LIZIZ(zArr2, i50, 11) + 31;
                            i50 += 11;
                        }
                        int i52 = 0;
                        while (true) {
                            if (i52 >= iLIZIZ2) {
                                break;
                            }
                            if (i38 - i50 < i51) {
                                i50 = i38;
                                break;
                            }
                            sb.append((char) LIZIZ(zArr2, i50, i51));
                            i50 += 8;
                            i52++;
                        }
                        i51 = 8;
                        table = table2;
                    } else {
                        Table table4 = Table.DIGIT;
                        if (table == table4) {
                            i4 = 4;
                        } else {
                            i4 = 5;
                        }
                        if (i38 - i50 < i4) {
                            break;
                        }
                        int iLIZIZ3 = LIZIZ(zArr2, i50, i4);
                        i50 += i4;
                        int i53 = C1780040wJT.LIZ[table.ordinal()];
                        if (i53 != 1) {
                            if (i53 != 2) {
                                if (i53 != 3) {
                                    if (i53 != 4) {
                                        if (i53 == 5) {
                                            str = LJFF[iLIZIZ3];
                                        } else {
                                            throw new IllegalStateException("Bad table");
                                        }
                                    } else {
                                        str = LJ[iLIZIZ3];
                                    }
                                } else {
                                    str = LIZLLL[iLIZIZ3];
                                }
                            } else {
                                str = LIZJ[iLIZIZ3];
                            }
                        } else {
                            str = LIZIZ[iLIZIZ3];
                        }
                        if (str.startsWith("CTRL_")) {
                            char cCharAt = str.charAt(5);
                            if (cCharAt != 'B') {
                                if (cCharAt != 'D') {
                                    if (cCharAt != 'P') {
                                        if (cCharAt != 'L') {
                                            if (cCharAt != 'M') {
                                                table2 = Table.UPPER;
                                            } else {
                                                table2 = Table.MIXED;
                                            }
                                        } else {
                                            table2 = Table.LOWER;
                                        }
                                    } else {
                                        table2 = Table.PUNCT;
                                    }
                                } else {
                                    table2 = table4;
                                }
                            } else {
                                table2 = table3;
                            }
                            if (str.charAt(6) != 'L') {
                                i51 = 8;
                                Table table5 = table2;
                                table2 = table;
                                table = table5;
                            }
                        } else {
                            sb.append(str);
                        }
                        i51 = 8;
                        table = table2;
                    }
                }
                return new C1779220wI9(bArr, sb.toString(), null, null);
            } catch (ReedSolomonException e) {
                throw FormatException.getFormatInstance(e);
            }
        }
        throw FormatException.getFormatInstance();
    }

    public static int LIZIZ(boolean[] zArr, int i, int i2) {
        int i3 = 0;
        for (int i4 = i; i4 < i + i2; i4++) {
            i3 <<= 1;
            if (zArr[i4]) {
                i3 |= 1;
            }
        }
        return i3;
    }
}
