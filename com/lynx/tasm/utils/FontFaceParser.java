package com.lynx.tasm.utils;

import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.fontface.FontFace;
import java.util.Map;

/* loaded from: classes21.dex */
public class FontFaceParser {
    public static boolean checkIsWoffFormat(String str) {
        if (!str.endsWith(".woff") && !str.endsWith(".woff2")) {
            return false;
        }
        return true;
    }

    public static String trimSrc(String str) {
        int i;
        if (str == null) {
            return null;
        }
        int length = str.length();
        if (!str.startsWith("'") && !str.startsWith("\"")) {
            i = 0;
        } else {
            i = 1;
        }
        if (str.endsWith("'") || str.endsWith("\"")) {
            length--;
        }
        if (i > length) {
            return null;
        }
        return str.substring(i, length);
    }

    public static String trim(String str) {
        if (str == null) {
            return null;
        }
        int i = 0;
        while (i < str.length() && (str.charAt(i) == ' ' || str.charAt(i) == '\"' || str.charAt(i) == '\'')) {
            i++;
        }
        if (i >= str.length()) {
            return null;
        }
        int length = str.length() - 1;
        while (length > i && (str.charAt(length) == ' ' || str.charAt(length) == '\"' || str.charAt(length) == '\'')) {
            length--;
        }
        return str.substring(i, length + 1);
    }

    public static FontFace parse(LynxContext lynxContext, String str) {
        String strTrim = trim(str);
        if (strTrim == null) {
            reportSrcFormatError(lynxContext, "Font-family is empty", "");
            return null;
        }
        Map fontFaces = lynxContext.getFontFaces(strTrim);
        if (fontFaces == null) {
            return null;
        }
        FontFace fontFace = new FontFace();
        fontFace.setFontFamily(strTrim);
        boolean z = false;
        for (Object obj : fontFaces.values()) {
            if (!(obj instanceof String)) {
                reportSrcFormatError(lynxContext, "Src is not string", obj.toString());
            } else {
                String str2 = (String) obj;
                int length = str2.length();
                int i = 0;
                while (i < length) {
                    int iIndexOf = str2.indexOf("url(", i);
                    int iIndexOf2 = str2.indexOf("local(", i);
                    if (iIndexOf != -1 || iIndexOf2 != -1) {
                        if (iIndexOf != -1) {
                            if (iIndexOf2 != -1) {
                                if (iIndexOf < iIndexOf2) {
                                    int iIndexOf3 = str2.indexOf(")", iIndexOf);
                                    if (iIndexOf3 != -1) {
                                        i = iIndexOf3 + 2;
                                        String strTrimSrc = trimSrc(str2.substring(iIndexOf + 4, iIndexOf3));
                                        if (strTrimSrc != null) {
                                            if (!checkIsWoffFormat(strTrimSrc)) {
                                                fontFace.addUrl(strTrimSrc);
                                            } else {
                                                z = true;
                                            }
                                        }
                                    }
                                    reportSrcFormatError(lynxContext, "Src format error", str2);
                                    break;
                                }
                                int iIndexOf4 = str2.indexOf(")", iIndexOf2);
                                if (iIndexOf4 != -1) {
                                    i = iIndexOf4 + 2;
                                    String strTrimSrc2 = trimSrc(str2.substring(iIndexOf2 + 6, iIndexOf4));
                                    if (strTrimSrc2 != null) {
                                        if (!checkIsWoffFormat(strTrimSrc2)) {
                                            fontFace.addLocal(strTrimSrc2);
                                        } else {
                                            z = true;
                                        }
                                    }
                                }
                                reportSrcFormatError(lynxContext, "Src format error", str2);
                                break;
                            }
                            if (iIndexOf != -1) {
                                int iIndexOf5 = str2.indexOf(")", iIndexOf);
                                if (iIndexOf5 != -1) {
                                    i = iIndexOf5 + 2;
                                    String strTrimSrc3 = trimSrc(str2.substring(iIndexOf + 4, iIndexOf5));
                                    if (strTrimSrc3 != null) {
                                        if (!checkIsWoffFormat(strTrimSrc3)) {
                                            fontFace.addUrl(strTrimSrc3);
                                        } else {
                                            z = true;
                                        }
                                    }
                                }
                                reportSrcFormatError(lynxContext, "Src format error", str2);
                                break;
                            }
                        }
                        int iIndexOf6 = str2.indexOf(")", iIndexOf2);
                        if (iIndexOf6 != -1) {
                            i = iIndexOf6 + 2;
                            String strTrimSrc4 = trimSrc(str2.substring(iIndexOf2 + 6, iIndexOf6));
                            if (strTrimSrc4 != null) {
                                if (!checkIsWoffFormat(strTrimSrc4)) {
                                    fontFace.addLocal(strTrimSrc4);
                                } else {
                                    z = true;
                                }
                            }
                        }
                        reportSrcFormatError(lynxContext, "Src format error", str2);
                        break;
                    }
                    break;
                }
                if (z && fontFace.getSrc().isEmpty()) {
                    reportFontFileFormatError(lynxContext, "The woff file format is not supported on Android", str2);
                }
            }
        }
        return fontFace;
    }

    public static void reportFontFileFormatError(LynxContext lynxContext, String str, String str2) {
        lynxContext.reportResourceError(str2, "font", new LynxError(30204, str));
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(",src:");
        sb.append(str2);
        LLog.e("FontFaceParser", StringBuilderCache.release(sb));
    }

    public static void reportSrcFormatError(LynxContext lynxContext, String str, String str2) {
        lynxContext.reportResourceError(str2, "font", new LynxError(30201, str));
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(",src:");
        sb.append(str2);
        LLog.e("FontFaceParser", StringBuilderCache.release(sb));
    }
}
