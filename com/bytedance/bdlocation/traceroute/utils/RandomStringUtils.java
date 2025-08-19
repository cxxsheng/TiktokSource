package com.bytedance.bdlocation.traceroute.utils;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.Random;

/* loaded from: classes49.dex */
public class RandomStringUtils {
    public static final Random RANDOM = new Random();

    public RandomStringUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static String randomAlphabetic(int i) {
        return random(i, true, false);
    }

    public static String randomAlphanumeric(int i) {
        return random(i, true, true);
    }

    public static String randomNumeric(int i) {
        return random(i, false, true);
    }

    public static String random(int i) {
        return random(i, false, false);
    }

    public static String randomAscii(int i) {
        return random(i, 32, NitaOptAB.OPEN_ALL, false, false);
    }

    public static String randomGraph(int i) {
        return random(i, 33, 126, false, false);
    }

    public static String randomPrint(int i) {
        return random(i, 32, 126, false, false);
    }

    public static String randomAlphabetic(int i, int i2) {
        return randomAlphabetic(nextInt(i, i2));
    }

    public static String randomAlphanumeric(int i, int i2) {
        return randomAlphanumeric(nextInt(i, i2));
    }

    public static String randomNumeric(int i, int i2) {
        return randomNumeric(nextInt(i, i2));
    }

    public static int nextInt(int i, int i2) {
        if (i2 >= i) {
            if (i >= 0) {
                if (i == i2) {
                    return i;
                }
                return i + RANDOM.nextInt(i2 - i);
            }
            throw new IllegalArgumentException("Both range values must be non-negative.");
        }
        throw new IllegalArgumentException("Start value must be smaller or equal to end value.");
    }

    public static String random(int i, char... cArr) {
        if (cArr == null) {
            return random(i, 0, 0, false, false, null, RANDOM);
        }
        return random(i, 0, cArr.length, false, false, cArr, RANDOM);
    }

    public static String randomAscii(int i, int i2) {
        return randomAscii(nextInt(i, i2));
    }

    public static String randomGraph(int i, int i2) {
        return randomGraph(nextInt(i, i2));
    }

    public static String randomPrint(int i, int i2) {
        return randomPrint(nextInt(i, i2));
    }

    public static String random(int i, String str) {
        if (str == null) {
            return random(i, 0, 0, false, false, null, RANDOM);
        }
        return random(i, str.toCharArray());
    }

    public static String random(int i, boolean z, boolean z2) {
        return random(i, 0, 0, z, z2);
    }

    public static String random(int i, int i2, int i3, boolean z, boolean z2) {
        return random(i, i2, i3, z, z2, null, RANDOM);
    }

    public static String random(int i, int i2, int i3, boolean z, boolean z2, char... cArr) {
        return random(i, i2, i3, z, z2, cArr, RANDOM);
    }

    public static String random(int i, int i2, int i3, boolean z, boolean z2, char[] cArr, Random random) {
        int i4;
        if (i == 0) {
            return "";
        }
        if (i >= 0) {
            if (cArr != null && cArr.length == 0) {
                throw new IllegalArgumentException("The chars array must not be empty");
            }
            if (i2 == 0 && i3 == 0) {
                if (cArr != null) {
                    i3 = cArr.length;
                } else if (!z && !z2) {
                    i3 = 1114111;
                } else {
                    i3 = 123;
                    i2 = 32;
                    if (z2) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Parameter end (");
                        sb.append(i3);
                        sb.append(") must be greater then (");
                        sb.append(48);
                        sb.append(") for generating digits or greater then (");
                        sb.append(65);
                        sb.append(") for generating letters.");
                        throw new IllegalArgumentException(StringBuilderCache.release(sb));
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Parameter end (");
                    sb2.append(i3);
                    sb2.append(") must be greater then (");
                    sb2.append(48);
                    sb2.append(") for generating digits or greater then (");
                    sb2.append(65);
                    sb2.append(") for generating letters.");
                    throw new IllegalArgumentException(StringBuilderCache.release(sb2));
                }
            } else if (i3 > i2) {
                if (cArr == null) {
                    if ((z2 && i3 <= 48) || (z && i3 <= 65)) {
                        StringBuilder sb22 = StringBuilderCache.get();
                        sb22.append("Parameter end (");
                        sb22.append(i3);
                        sb22.append(") must be greater then (");
                        sb22.append(48);
                        sb22.append(") for generating digits or greater then (");
                        sb22.append(65);
                        sb22.append(") for generating letters.");
                        throw new IllegalArgumentException(StringBuilderCache.release(sb22));
                    }
                }
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Parameter end (");
                sb3.append(i3);
                sb3.append(") must be greater than start (");
                sb3.append(i2);
                sb3.append(")");
                throw new IllegalArgumentException(StringBuilderCache.release(sb3));
            }
            StringBuilder sb4 = new StringBuilder(i);
            int i5 = i3 - i2;
            while (true) {
                int i6 = i - 1;
                if (i != 0) {
                    if (cArr == null) {
                        int iNextInt = random.nextInt(i5) + i2;
                        int type = Character.getType(iNextInt);
                        if (type != 0 && type != 18) {
                            i4 = iNextInt;
                            if (type != 19) {
                            }
                        }
                        i = i6 + 1;
                    } else {
                        i4 = cArr[random.nextInt(i5) + i2];
                    }
                    int iCharCount = Character.charCount(i4);
                    if (i6 == 0 && iCharCount > 1) {
                        i = i6 + 1;
                    } else {
                        if ((z && Character.isLetter(i4)) || ((z2 && Character.isDigit(i4)) || (!z && !z2))) {
                            sb4.appendCodePoint(i4);
                            if (iCharCount == 2) {
                                i6--;
                            }
                        } else {
                            i6++;
                        }
                        i = i6;
                    }
                } else {
                    return sb4.toString();
                }
            }
        } else {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("Requested random string length ");
            sb5.append(i);
            sb5.append(" is less than 0.");
            throw new IllegalArgumentException(StringBuilderCache.release(sb5));
        }
    }
}
