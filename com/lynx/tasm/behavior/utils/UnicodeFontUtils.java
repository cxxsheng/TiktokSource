package com.lynx.tasm.behavior.utils;

import java.lang.Character;

/* loaded from: classes37.dex */
public class UnicodeFontUtils {

    /* loaded from: classes22.dex */
    public static class InsertCharContext {
        public boolean mBreakCharBefore;
        public boolean mCjkBefore;
        public boolean mHighSurrogateBefore;

        public InsertCharContext() {
        }

        public static boolean isCJK(int i) {
            Character.UnicodeBlock unicodeBlockOf = Character.UnicodeBlock.of(i);
            if (unicodeBlockOf != Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS && unicodeBlockOf != Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS_EXTENSION_A && unicodeBlockOf != Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS_EXTENSION_B && unicodeBlockOf != Character.UnicodeBlock.CJK_RADICALS_SUPPLEMENT && unicodeBlockOf != Character.UnicodeBlock.CJK_COMPATIBILITY_IDEOGRAPHS && unicodeBlockOf != Character.UnicodeBlock.KATAKANA && unicodeBlockOf != Character.UnicodeBlock.HIRAGANA && unicodeBlockOf != Character.UnicodeBlock.KATAKANA_PHONETIC_EXTENSIONS && unicodeBlockOf != Character.UnicodeBlock.HANGUL_JAMO && unicodeBlockOf != Character.UnicodeBlock.HANGUL_SYLLABLES) {
                return false;
            }
            return true;
        }

        public static boolean isLatinOrSymbol(int i) {
            Character.UnicodeBlock unicodeBlockOf = Character.UnicodeBlock.of(i);
            if (unicodeBlockOf != Character.UnicodeBlock.BASIC_LATIN && unicodeBlockOf != Character.UnicodeBlock.LATIN_1_SUPPLEMENT && unicodeBlockOf != Character.UnicodeBlock.LATIN_EXTENDED_A && unicodeBlockOf != Character.UnicodeBlock.LATIN_EXTENDED_B && unicodeBlockOf != Character.UnicodeBlock.GENERAL_PUNCTUATION && unicodeBlockOf != Character.UnicodeBlock.CURRENCY_SYMBOLS && unicodeBlockOf != Character.UnicodeBlock.MATHEMATICAL_OPERATORS) {
                return false;
            }
            return true;
        }

        public void InsertExtraChar(StringBuilder sb, int i) {
            int i2;
            if (sb.length() == 0) {
                return;
            }
            if (Character.isHighSurrogate(sb.charAt(sb.length() - 1))) {
                this.mHighSurrogateBefore = true;
                return;
            }
            int length = sb.length();
            if (this.mHighSurrogateBefore) {
                i2 = 2;
            } else {
                i2 = 1;
            }
            int i3 = length - i2;
            int iCodePointAt = sb.codePointAt(i3);
            if (i == 1) {
                boolean zIsLatinOrSymbol = isLatinOrSymbol(iCodePointAt);
                if (zIsLatinOrSymbol || this.mBreakCharBefore) {
                    sb.delete(i3, sb.length());
                    sb.append((char) 8203);
                    sb.appendCodePoint(iCodePointAt);
                    this.mBreakCharBefore = zIsLatinOrSymbol;
                }
            } else if (i == 2) {
                if (isCJK(iCodePointAt)) {
                    if (this.mCjkBefore) {
                        sb.delete(i3, sb.length());
                        sb.append((char) 8288);
                        sb.appendCodePoint(iCodePointAt);
                    } else {
                        this.mCjkBefore = true;
                    }
                } else {
                    this.mCjkBefore = false;
                }
            }
            this.mHighSurrogateBefore = false;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public static int decodeEntity(String str) {
        char c;
        str.getClass();
        switch (str.hashCode()) {
            case -1419323836:
                if (!str.equals("agrave")) {
                }
                break;
            case -1368034367:
                if (!str.equals("cacute")) {
                }
                break;
            case -1339299958:
                if (!str.equals("dagger")) {
                }
                break;
            case -1220935388:
                if (str.equals("hellip")) {
                    c = 3;
                    switch (c) {
                    }
                }
                break;
            case -1196259461:
                if (!str.equals("iacute")) {
                }
                break;
            case -1190290628:
                if (!str.equals("igrave")) {
                }
                break;
            case -1093812015:
                if (!str.equals("lsaquo")) {
                }
                break;
            case -1074341375:
                if (!str.equals("middot")) {
                }
                break;
            case -991722477:
                if (!str.equals("permil")) {
                }
                break;
            case -922037109:
                if (!str.equals("rsaquo")) {
                }
                break;
            case -874702154:
                if (!str.equals("thinsp")) {
                }
                break;
            case 3294:
                if (!str.equals("ge")) {
                }
                break;
            case 3309:
                if (!str.equals("gt")) {
                }
                break;
            case 3449:
                if (!str.equals("le")) {
                }
                break;
            case 3464:
                if (!str.equals("lt")) {
                }
                break;
            case 96708:
                if (!str.equals("amp")) {
                }
                break;
            case 107431:
                if (!str.equals("lrm")) {
                }
                break;
            case 113011:
                if (!str.equals("rlm")) {
                }
                break;
            case 121037:
                if (!str.equals("zwj")) {
                }
                break;
            case 3035411:
                if (!str.equals("bull")) {
                }
                break;
            case 3059573:
                if (!str.equals("copy")) {
                }
                break;
            case 3075965:
                if (!str.equals("darr")) {
                }
                break;
            case 3117317:
                if (!str.equals("emsp")) {
                }
                break;
            case 3118278:
                if (!str.equals("ensp")) {
                }
                break;
            case 3354221:
                if (str.equals("mldr")) {
                    c = 24;
                    switch (c) {
                    }
                }
                break;
            case 3374865:
                if (!str.equals("nbsp")) {
                }
                break;
            case 3482377:
                if (!str.equals("quot")) {
                }
                break;
            case 3752377:
                if (!str.equals("zwnj")) {
                }
                break;
            case 77382239:
                if (!str.equals("Prime")) {
                }
                break;
            case 92925156:
                if (!str.equals("amacr")) {
                }
                break;
            case 93596489:
                if (!str.equals("bdquo")) {
                }
                break;
            case 94431411:
                if (!str.equals("caron")) {
                }
                break;
            case 96619240:
                if (!str.equals("emacr")) {
                }
                break;
            case 97692206:
                if (!str.equals("frasl")) {
                }
                break;
            case 100313324:
                if (!str.equals("imacr")) {
                }
                break;
            case 102831699:
                if (!str.equals("ldquo")) {
                }
                break;
            case 103278564:
                if (!str.equals("lsquo")) {
                }
                break;
            case 103739775:
                if (!str.equals("mdash")) {
                }
                break;
            case 104663296:
                if (!str.equals("ndash")) {
                }
                break;
            case 105832675:
                if (!str.equals("oline")) {
                }
                break;
            case 106934911:
                if (!str.equals("prime")) {
                }
                break;
            case 108372825:
                if (!str.equals("rdquo")) {
                }
                break;
            case 108819690:
                if (!str.equals("rsquo")) {
                }
                break;
            case 109236764:
                if (!str.equals("sbquo")) {
                }
                break;
            case 110364486:
                if (!str.equals("times")) {
                }
                break;
            case 2039534506:
                if (!str.equals("Dagger")) {
                }
                break;
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String decode(String str, int i) throws NumberFormatException {
        int i2;
        int i3;
        int i4;
        int i5;
        InsertCharContext insertCharContext = null;
        Object[] objArr = 0;
        if (str == null) {
            return null;
        }
        if (i == 0 && str.indexOf(38) < 0) {
            return str;
        }
        int length = str.length();
        StringBuilder sb = new StringBuilder(length);
        if (i != 0) {
            insertCharContext = new InsertCharContext();
        }
        int i6 = 0;
        while (i6 < length) {
            if (str.charAt(i6) == '&' && (i4 = i6 + 1) < length && str.charAt(i4) == '#') {
                int i7 = i6 + 2;
                i3 = i7;
                while (i3 < length && i3 < i7 + 10 + 1) {
                    if (str.charAt(i3) == ';') {
                        break;
                    }
                    i3++;
                }
                i3 = -1;
                if (i3 == -1) {
                    sb.append(str.charAt(i6));
                } else {
                    try {
                        if (str.charAt(i7) == 'x') {
                            i5 = Integer.parseInt(str.subSequence(i6 + 3, i3).toString(), 16);
                        } else {
                            i5 = Integer.parseInt(str.subSequence(i7, i3).toString(), 10);
                        }
                        sb.appendCodePoint(i5);
                        i6 = i3;
                    } catch (Exception unused) {
                        sb.append(str.charAt(i6));
                    }
                }
            } else if (str.charAt(i6) == '&' && (i2 = i6 + 1) < length) {
                i3 = i2;
                while (i3 < length && i3 < i6 + 7 + 1) {
                    char cCharAt = str.charAt(i3);
                    if (cCharAt == ';') {
                        break;
                    }
                    if ((cCharAt < 'A' || cCharAt > 'Z') && (cCharAt < 'a' || cCharAt > 'z')) {
                        break;
                    }
                    i3++;
                }
                i3 = -1;
                if (i3 == -1) {
                    sb.append(str.charAt(i6));
                } else {
                    int iDecodeEntity = decodeEntity(str.subSequence(i2, i3).toString());
                    if (iDecodeEntity > 0) {
                        sb.append((char) iDecodeEntity);
                        i6 = i3;
                    }
                }
            } else {
                sb.append(str.charAt(i6));
            }
            if (i != 0) {
                insertCharContext.InsertExtraChar(sb, i);
            }
            i6++;
        }
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String decodeCSSContent(String str, int i) {
        int i2;
        InsertCharContext insertCharContext = null;
        Object[] objArr = 0;
        if (str == null) {
            return null;
        }
        if (i == 0 && str.indexOf(92) < 0) {
            return str;
        }
        int length = str.length();
        StringBuilder sb = new StringBuilder(length);
        if (i != 0) {
            insertCharContext = new InsertCharContext();
        }
        int length2 = 0;
        while (length2 < length) {
            if (str.charAt(length2) == '\\' && (i2 = length2 + 1) < length) {
                StringBuilder sb2 = new StringBuilder();
                for (i2 = length2 + 1; i2 < length && i2 < length2 + 5; i2++) {
                    char cCharAt = str.charAt(i2);
                    if ((cCharAt >= '0' && cCharAt <= '9') || ((cCharAt >= 'A' && cCharAt <= 'Z') || (cCharAt >= 'a' && cCharAt <= 'z'))) {
                        sb2.append(cCharAt);
                    }
                }
                try {
                    sb.append((char) Integer.parseInt(sb2.toString(), 16));
                    length2 += sb2.length();
                } catch (Exception unused) {
                    sb.append(str.charAt(length2));
                }
            } else {
                sb.append(str.charAt(length2));
            }
            if (i != 0) {
                insertCharContext.InsertExtraChar(sb, i);
            }
            length2++;
        }
        return sb.toString();
    }
}
