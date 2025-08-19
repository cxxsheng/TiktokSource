package com.bytedance.mt.protector.impl;

import X.C1259090ilE;
import X.C1277540jEz;
import X.C1277560jF1;
import X.C1277570jF2;
import X.InterfaceC1259130ilI;

/* loaded from: classes21.dex */
public class CastLongProtectorUtils {
    public static long parseLong(String str) {
        if (C1259090ilE.LIZIZ()) {
            try {
                return Long.parseLong(str);
            } catch (Throwable th) {
                InterfaceC1259130ilI interfaceC1259130ilI = C1259090ilE.LJ;
                if (interfaceC1259130ilI != null) {
                    C1277540jEz.LIZIZ(CastLongProtectorUtils.class, th);
                    interfaceC1259130ilI.LJ(th);
                    return 0L;
                }
                return 0L;
            }
        }
        return Long.parseLong(str);
    }

    public static Long valueOf(String str) {
        if (C1259090ilE.LIZIZ()) {
            try {
                return Long.valueOf(str);
            } catch (Throwable th) {
                InterfaceC1259130ilI interfaceC1259130ilI = C1259090ilE.LJ;
                if (interfaceC1259130ilI != null) {
                    C1277540jEz.LIZIZ(CastLongProtectorUtils.class, th);
                    interfaceC1259130ilI.LJ(th);
                }
                return 0L;
            }
        }
        return Long.valueOf(str);
    }

    public static long parseUnsignedLong(String str) {
        int i;
        long j;
        long j2;
        long j3;
        long j4 = 0;
        if (C1259090ilE.LIZIZ()) {
            try {
                return C1277570jF2.LIZ(str);
            } catch (Throwable th) {
                InterfaceC1259130ilI interfaceC1259130ilI = C1259090ilE.LJ;
                if (interfaceC1259130ilI != null) {
                    C1277540jEz.LIZIZ(CastLongProtectorUtils.class, th);
                    interfaceC1259130ilI.LJ(th);
                }
                return 0L;
            }
        }
        int length = str.length();
        if (length != 0) {
            int i2 = 10;
            long j5 = 10;
            int i3 = 0;
            if (j5 < 0) {
                if (Long.MAX_VALUE < (j5 ^ Long.MIN_VALUE)) {
                    j = 0;
                } else {
                    j = 1;
                }
            } else {
                long j6 = (Long.MAX_VALUE / j5) << 1;
                if ((((-1) - (j6 * j5)) ^ Long.MIN_VALUE) >= (j5 ^ Long.MIN_VALUE)) {
                    i = 1;
                } else {
                    i = 0;
                }
                j = j6 + i;
            }
            if (str.charAt(0) == '+' && length > 1) {
                i3 = 1;
            }
            long j7 = 0;
            while (i3 < length) {
                int iDigit = Character.digit(str.charAt(i3), i2);
                if (iDigit != -1) {
                    if (j7 >= j4 && j7 <= j) {
                        if (j7 == j) {
                            if (j5 < 0) {
                                if (Long.MAX_VALUE < (j5 ^ Long.MIN_VALUE)) {
                                    j3 = -1;
                                } else {
                                    j3 = (-1) - j5;
                                }
                            } else {
                                long j8 = (-1) - (((Long.MAX_VALUE / j5) << 1) * j5);
                                if ((j8 ^ Long.MIN_VALUE) >= (j5 ^ Long.MIN_VALUE)) {
                                    j2 = j5;
                                } else {
                                    j2 = 0;
                                }
                                j3 = j8 - j2;
                            }
                            if (iDigit <= ((int) j3)) {
                            }
                        }
                        j7 = (j7 * j5) + iDigit;
                        i3++;
                        j4 = 0;
                        i2 = 10;
                    }
                    throw new NumberFormatException("Too large for unsigned long: ".concat(str));
                }
                throw new NumberFormatException(str);
            }
            return j7;
        }
        throw new NumberFormatException("empty string");
    }

    public static long parseLong(String str, int i) {
        if (C1259090ilE.LIZIZ()) {
            try {
                return Long.parseLong(str, i);
            } catch (Throwable th) {
                InterfaceC1259130ilI interfaceC1259130ilI = C1259090ilE.LJ;
                if (interfaceC1259130ilI != null) {
                    C1277540jEz.LIZIZ(CastLongProtectorUtils.class, th);
                    interfaceC1259130ilI.LJ(th);
                    return 0L;
                }
                return 0L;
            }
        }
        return Long.parseLong(str, i);
    }

    public static Long valueOf(String str, int i) {
        if (C1259090ilE.LIZIZ()) {
            try {
                return Long.valueOf(str, i);
            } catch (Throwable th) {
                InterfaceC1259130ilI interfaceC1259130ilI = C1259090ilE.LJ;
                if (interfaceC1259130ilI != null) {
                    C1277540jEz.LIZIZ(CastLongProtectorUtils.class, th);
                    interfaceC1259130ilI.LJ(th);
                }
                return 0L;
            }
        }
        return Long.valueOf(str, i);
    }

    public static long parseUnsignedLong(String str, int i) {
        int i2;
        long j;
        long j2;
        long j3;
        long j4 = 0;
        if (C1259090ilE.LIZIZ()) {
            try {
                return C1277560jF1.LIZ(i, str);
            } catch (Throwable th) {
                InterfaceC1259130ilI interfaceC1259130ilI = C1259090ilE.LJ;
                if (interfaceC1259130ilI != null) {
                    C1277540jEz.LIZIZ(CastLongProtectorUtils.class, th);
                    interfaceC1259130ilI.LJ(th);
                }
                return 0L;
            }
        }
        int length = str.length();
        if (length != 0) {
            if (i >= 2 && i <= 36) {
                long j5 = i;
                int i3 = 0;
                if (j5 < 0) {
                    if (Long.MAX_VALUE < (j5 ^ Long.MIN_VALUE)) {
                        j = 0;
                    } else {
                        j = 1;
                    }
                } else {
                    long j6 = (Long.MAX_VALUE / j5) << 1;
                    if ((((-1) - (j6 * j5)) ^ Long.MIN_VALUE) >= (j5 ^ Long.MIN_VALUE)) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    j = j6 + i2;
                }
                if (str.charAt(0) == '+' && length > 1) {
                    i3 = 1;
                }
                long j7 = 0;
                while (i3 < length) {
                    int iDigit = Character.digit(str.charAt(i3), i);
                    if (iDigit != -1) {
                        if (j7 >= j4 && j7 <= j) {
                            if (j7 == j) {
                                if (j5 < 0) {
                                    if (Long.MAX_VALUE < (j5 ^ Long.MIN_VALUE)) {
                                        j3 = -1;
                                    } else {
                                        j3 = (-1) - j5;
                                    }
                                } else {
                                    long j8 = (-1) - (((Long.MAX_VALUE / j5) << 1) * j5);
                                    if ((j8 ^ Long.MIN_VALUE) >= (j5 ^ Long.MIN_VALUE)) {
                                        j2 = j5;
                                    } else {
                                        j2 = 0;
                                    }
                                    j3 = j8 - j2;
                                }
                                if (iDigit <= ((int) j3)) {
                                }
                            }
                            j7 = (j7 * j5) + iDigit;
                            i3++;
                            j4 = 0;
                        }
                        throw new NumberFormatException("Too large for unsigned long: ".concat(str));
                    }
                    throw new NumberFormatException(str);
                }
                return j7;
            }
            throw new NumberFormatException("illegal radix: ".concat(String.valueOf(i)));
        }
        throw new NumberFormatException("empty string");
    }
}
