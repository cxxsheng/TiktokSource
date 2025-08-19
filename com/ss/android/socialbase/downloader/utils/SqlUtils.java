package com.ss.android.socialbase.downloader.utils;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes35.dex */
public class SqlUtils {
    public static StringBuilder appendColumn(StringBuilder sb, String str) {
        sb.append('\"');
        sb.append(str);
        sb.append('\"');
        return sb;
    }

    public static StringBuilder appendColumns(StringBuilder sb, String[] strArr) {
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            sb.append('\"');
            sb.append(strArr[i]);
            sb.append('\"');
            if (i < length - 1) {
                sb.append(',');
            }
        }
        return sb;
    }

    public static StringBuilder appendColumnsEqualPlaceholders(StringBuilder sb, String[] strArr) {
        for (int i = 0; i < strArr.length; i++) {
            appendColumn(sb, strArr[i]);
            sb.append("=?");
            if (i < strArr.length - 1) {
                sb.append(',');
            }
        }
        return sb;
    }

    public static StringBuilder appendPlaceholders(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 < i - 1) {
                sb.append("?,");
            } else {
                sb.append('?');
            }
        }
        return sb;
    }

    public static String createSqlDelete(String str, String[] strArr) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('\"');
        sb.append(str);
        sb.append('\"');
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = new StringBuilder("DELETE FROM ");
        sb2.append(strRelease);
        if (strArr != null && strArr.length > 0) {
            sb2.append(" WHERE ");
            appendColumnsEqValue(sb2, strRelease, strArr);
        }
        return sb2.toString();
    }

    public static StringBuilder appendColumn(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(".\"");
        sb.append(str2);
        sb.append('\"');
        return sb;
    }

    public static StringBuilder appendColumnsEqValue(StringBuilder sb, String str, String[] strArr) {
        for (int i = 0; i < strArr.length; i++) {
            appendColumn(sb, str, strArr[i]);
            sb.append("=?");
            if (i < strArr.length - 1) {
                sb.append(',');
            }
        }
        return sb;
    }

    public static String createSqlInsert(String str, String str2, String[] strArr) {
        StringBuilder sb = new StringBuilder(str);
        sb.append('\"');
        sb.append(str2);
        sb.append("\" (");
        appendColumns(sb, strArr);
        sb.append(") VALUES (");
        appendPlaceholders(sb, strArr.length);
        sb.append(')');
        return sb.toString();
    }

    public static String createSqlInsertOrReplace(String str, String[] strArr, String[] strArr2) {
        StringBuilder sb = new StringBuilder("INSERT OR REPLACE INTO ");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append('\"');
        sb2.append(str);
        sb2.append('\"');
        sb.append(StringBuilderCache.release(sb2));
        sb.append(" (");
        appendColumns(sb, strArr);
        sb.append(") VALUES (");
        appendPlaceholders(sb, strArr.length);
        sb.append(')');
        return sb.toString();
    }

    public static String createSqlUpdate(String str, String[] strArr, String[] strArr2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('\"');
        sb.append(str);
        sb.append('\"');
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = new StringBuilder("UPDATE ");
        sb2.append(strRelease);
        sb2.append(" SET ");
        appendColumnsEqualPlaceholders(sb2, strArr);
        if (strArr2 != null && strArr2.length > 0) {
            sb2.append(" WHERE ");
            appendColumnsEqValue(sb2, strRelease, strArr2);
        }
        return sb2.toString();
    }
}
