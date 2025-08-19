package com.google.gson.internal;

/* loaded from: classes21.dex */
public final class JavaVersion {
    public static final int majorJavaVersion = determineMajorJavaVersion();

    public static int getMajorJavaVersion() {
        return majorJavaVersion;
    }

    public static int determineMajorJavaVersion() {
        return getMajorJavaVersion(System.getProperty("java.version"));
    }

    public static boolean isJava9OrLater() {
        if (majorJavaVersion >= 9) {
            return true;
        }
        return false;
    }

    public static int getMajorJavaVersion(String str) throws NumberFormatException {
        int dotted = parseDotted(str);
        if (dotted == -1) {
            dotted = extractBeginningInt(str);
        }
        if (dotted == -1) {
            return 6;
        }
        return dotted;
    }

    public static int parseDotted(String str) throws NumberFormatException {
        try {
            String[] strArrSplit = str.split("[._]");
            int i = Integer.parseInt(strArrSplit[0]);
            if (i == 1 && strArrSplit.length > 1) {
                return Integer.parseInt(strArrSplit[1]);
            }
            return i;
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    public static int extractBeginningInt(String str) {
        try {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < str.length(); i++) {
                char cCharAt = str.charAt(i);
                if (!Character.isDigit(cCharAt)) {
                    break;
                }
                sb.append(cCharAt);
            }
            return Integer.parseInt(sb.toString());
        } catch (NumberFormatException unused) {
            return -1;
        }
    }
}
