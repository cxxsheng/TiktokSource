package com.ss.android.socialbase.appdownloader.util.parser.manifest;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes21.dex */
public class TypedValue {
    public int type;
    public static final float[] RADIX_MULTS = {0.00390625f, 3.0517578E-5f, 1.1920929E-7f, 4.656613E-10f};
    public static final String[] DIMENSION_UNIT_STRS = {"px", "dip", "sp", "pt", "in", "mm"};
    public static final String[] FRACTION_UNIT_STRS = {"%", "%p"};

    public static float complexToFloat(int i) {
        return (i & (-256)) * RADIX_MULTS[(i >> 4) & 3];
    }

    public static String coerceToString(int i, int i2) {
        if (i == 0) {
            return null;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 4) {
                    if (i != 5) {
                        if (i != 6) {
                            if (i != 17) {
                                if (i != 18) {
                                    if (i >= 28) {
                                        if (i > 31) {
                                            return null;
                                        }
                                        String strSubstring = String.format("%08x", Integer.valueOf(i2));
                                        char[] charArray = strSubstring.toCharArray();
                                        switch (i) {
                                            case 29:
                                                strSubstring = strSubstring.substring(2);
                                                break;
                                            case 30:
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append(String.valueOf(charArray[0]));
                                                sb.append(charArray[2]);
                                                sb.append(charArray[4]);
                                                sb.append(charArray[6]);
                                                strSubstring = StringBuilderCache.release(sb);
                                                break;
                                            case 31:
                                                StringBuilder sb2 = StringBuilderCache.get();
                                                sb2.append(String.valueOf(charArray[2]));
                                                sb2.append(charArray[4]);
                                                sb2.append(charArray[6]);
                                                strSubstring = StringBuilderCache.release(sb2);
                                                break;
                                        }
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("#");
                                        sb3.append(strSubstring);
                                        return StringBuilderCache.release(sb3);
                                    }
                                    if (i < 16 || i > 31 || i != 16) {
                                        return null;
                                    }
                                    return Integer.toString(i2);
                                }
                                if (i2 != 0) {
                                    return "true";
                                }
                                return "false";
                            }
                            return String.format("0x%08X", Integer.valueOf(i2));
                        }
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(complexToFloat(i2) * 100.0f);
                        sb4.append(FRACTION_UNIT_STRS[(i2 >> 0) & 15]);
                        return StringBuilderCache.release(sb4);
                    }
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(complexToFloat(i2));
                    sb5.append(DIMENSION_UNIT_STRS[(i2 >> 0) & 15]);
                    return StringBuilderCache.release(sb5);
                }
                return Float.toString(Float.intBitsToFloat(i2));
            }
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("?");
            sb6.append(i2);
            return StringBuilderCache.release(sb6);
        }
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("@");
        sb7.append(i2);
        return StringBuilderCache.release(sb7);
    }
}
