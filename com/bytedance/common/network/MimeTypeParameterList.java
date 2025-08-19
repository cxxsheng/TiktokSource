package com.bytedance.common.network;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Locale;

/* loaded from: classes41.dex */
public class MimeTypeParameterList {
    public Hashtable parameters = new Hashtable();

    public Enumeration getNames() {
        return this.parameters.keys();
    }

    public boolean isEmpty() {
        return this.parameters.isEmpty();
    }

    public int size() {
        return this.parameters.size();
    }

    public MimeTypeParameterList() {
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.ensureCapacity(this.parameters.size() * 16);
        Enumeration enumerationKeys = this.parameters.keys();
        while (enumerationKeys.hasMoreElements()) {
            String str = (String) enumerationKeys.nextElement();
            stringBuffer.append("; ");
            stringBuffer.append(str);
            stringBuffer.append('=');
            stringBuffer.append(quote((String) this.parameters.get(str)));
        }
        return stringBuffer.toString();
    }

    public MimeTypeParameterList(String str) throws MimeTypeParseException {
        parse(str);
    }

    public void remove(String str) {
        this.parameters.remove(str.trim().toLowerCase(Locale.ENGLISH));
    }

    public static boolean isTokenChar(char c) {
        if (c > ' ' && c < 127 && "()<>@,;:/[]?=\\\"".indexOf(c) < 0) {
            return true;
        }
        return false;
    }

    public String get(String str) {
        return (String) this.parameters.get(str.trim().toLowerCase(Locale.ENGLISH));
    }

    public static String unquote(String str) {
        int length = str.length();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.ensureCapacity(length);
        boolean z = false;
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (!z) {
                if (cCharAt != '\\') {
                    stringBuffer.append(cCharAt);
                } else {
                    z = true;
                }
            } else {
                stringBuffer.append(cCharAt);
                z = false;
            }
        }
        return stringBuffer.toString();
    }

    public static String quote(String str) {
        int length = str.length();
        int i = 0;
        boolean z = false;
        while (true) {
            if (i < length) {
                if (z) {
                    break;
                }
                z = !isTokenChar(str.charAt(i));
                i++;
            } else if (!z) {
                return str;
            }
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.ensureCapacity((int) (length * 1.5d));
        stringBuffer.append('\"');
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt == '\\' || cCharAt == '\"') {
                stringBuffer.append('\\');
            }
            stringBuffer.append(cCharAt);
        }
        stringBuffer.append('\"');
        return stringBuffer.toString();
    }

    public void parse(String str) throws MimeTypeParseException {
        int length;
        int i;
        String strSubstring;
        if (str == null || (length = str.length()) <= 0) {
            return;
        }
        int iSkipWhiteSpace = skipWhiteSpace(str, 0);
        while (iSkipWhiteSpace < length && str.charAt(iSkipWhiteSpace) == ';') {
            int iSkipWhiteSpace2 = skipWhiteSpace(str, iSkipWhiteSpace + 1);
            if (iSkipWhiteSpace2 >= length) {
                return;
            }
            int i2 = iSkipWhiteSpace2;
            while (i2 < length && isTokenChar(str.charAt(i2))) {
                i2++;
            }
            String lowerCase = str.substring(iSkipWhiteSpace2, i2).toLowerCase(Locale.ENGLISH);
            int iSkipWhiteSpace3 = skipWhiteSpace(str, i2);
            if (iSkipWhiteSpace3 < length && str.charAt(iSkipWhiteSpace3) == '=') {
                int iSkipWhiteSpace4 = skipWhiteSpace(str, iSkipWhiteSpace3 + 1);
                if (iSkipWhiteSpace4 < length) {
                    char cCharAt = str.charAt(iSkipWhiteSpace4);
                    if (cCharAt == '\"') {
                        int i3 = iSkipWhiteSpace4 + 1;
                        if (i3 < length) {
                            int i4 = i3;
                            while (true) {
                                if (i4 < length) {
                                    cCharAt = str.charAt(i4);
                                    if (cCharAt == '\"') {
                                        break;
                                    }
                                    if (cCharAt == '\\') {
                                        i4++;
                                    }
                                    i4++;
                                } else if (cCharAt != '\"') {
                                    throw new MimeTypeParseException("Encountered unterminated quoted parameter value.");
                                }
                            }
                            strSubstring = unquote(str.substring(i3, i4));
                            i = i4 + 1;
                        } else {
                            throw new MimeTypeParseException("Encountered unterminated quoted parameter value.");
                        }
                    } else if (isTokenChar(cCharAt)) {
                        i = iSkipWhiteSpace4;
                        while (i < length && isTokenChar(str.charAt(i))) {
                            i++;
                        }
                        strSubstring = str.substring(iSkipWhiteSpace4, i);
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Unexpected character encountered at index ");
                        sb.append(iSkipWhiteSpace4);
                        throw new MimeTypeParseException(StringBuilderCache.release(sb));
                    }
                    this.parameters.put(lowerCase, strSubstring);
                    iSkipWhiteSpace = skipWhiteSpace(str, i);
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Couldn't find a value for parameter named ");
                    sb2.append(lowerCase);
                    throw new MimeTypeParseException(StringBuilderCache.release(sb2));
                }
            } else {
                throw new MimeTypeParseException("Couldn't find the '=' that separates a parameter name from its value.");
            }
        }
        if (iSkipWhiteSpace >= length) {
        } else {
            throw new MimeTypeParseException("More characters encountered in input than expected.");
        }
    }

    public void set(String str, String str2) {
        this.parameters.put(str.trim().toLowerCase(Locale.ENGLISH), str2);
    }

    public static int skipWhiteSpace(String str, int i) {
        int length = str.length();
        while (i < length && Character.isWhitespace(str.charAt(i))) {
            i++;
        }
        return i;
    }
}
