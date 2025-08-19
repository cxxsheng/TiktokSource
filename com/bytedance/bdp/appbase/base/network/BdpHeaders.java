package com.bytedance.bdp.appbase.base.network;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

/* loaded from: classes21.dex */
public final class BdpHeaders {
    public final String[] LIZ;

    public static final class Builder {
        public final List<String> LIZ = new ArrayList(20);

        public BdpHeaders build() {
            return new BdpHeaders(this);
        }

        public Builder add(String str) {
            int iIndexOf = str.indexOf(Constants.COLON_SEPARATOR);
            if (iIndexOf != -1) {
                add(str.substring(0, iIndexOf).trim(), str.substring(iIndexOf + 1));
                return this;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unexpected header: ");
            sb.append(str);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }

        public String get(String str) {
            for (int size = ((ArrayList) this.LIZ).size() - 2; size >= 0; size -= 2) {
                if (str.equalsIgnoreCase((String) ((ArrayList) this.LIZ).get(size))) {
                    return (String) ((ArrayList) this.LIZ).get(size + 1);
                }
            }
            return null;
        }

        public Builder removeAll(String str) {
            int i = 0;
            while (i < ((ArrayList) this.LIZ).size()) {
                if (str.equalsIgnoreCase((String) ((ArrayList) this.LIZ).get(i))) {
                    ((ArrayList) this.LIZ).remove(i);
                    ((ArrayList) this.LIZ).remove(i);
                    i -= 2;
                }
                i += 2;
            }
            return this;
        }

        public Builder add(String str, String str2) {
            LIZ(str, str2);
            ((ArrayList) this.LIZ).add(str);
            ((ArrayList) this.LIZ).add(str2.trim());
            return this;
        }

        public Builder set(String str, String str2) {
            LIZ(str, str2);
            removeAll(str);
            ((ArrayList) this.LIZ).add(str);
            ((ArrayList) this.LIZ).add(str2.trim());
            return this;
        }

        public static void LIZ(String str, String str2) {
            if (str != null) {
                if (!str.isEmpty()) {
                    int length = str.length();
                    for (int i = 0; i < length; i++) {
                        char cCharAt = str.charAt(i);
                        if (cCharAt <= ' ' || cCharAt >= 127) {
                            throw new IllegalArgumentException(String.format("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i), str));
                        }
                    }
                    if (str2 != null) {
                        int length2 = str2.length();
                        for (int i2 = 0; i2 < length2; i2++) {
                            char cCharAt2 = str2.charAt(i2);
                            if (cCharAt2 <= 31) {
                                if (cCharAt2 != '\t') {
                                    throw new IllegalArgumentException(String.format("Unexpected char %#04x at %d in %s value: %s", Integer.valueOf(cCharAt2), Integer.valueOf(i2), str, str2));
                                }
                            } else {
                                if (cCharAt2 >= 127) {
                                    throw new IllegalArgumentException(String.format("Unexpected char %#04x at %d in %s value: %s", Integer.valueOf(cCharAt2), Integer.valueOf(i2), str, str2));
                                }
                            }
                        }
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("value for name ");
                    sb.append(str);
                    sb.append(" == null");
                    throw new NullPointerException(StringBuilderCache.release(sb));
                }
                throw new IllegalArgumentException("name is empty");
            }
            throw new NullPointerException("name == null");
        }
    }

    public int hashCode() {
        return Arrays.hashCode(this.LIZ);
    }

    public int size() {
        return this.LIZ.length / 2;
    }

    public Builder newBuilder() {
        Builder builder = new Builder();
        Collections.addAll(builder.LIZ, this.LIZ);
        return builder;
    }

    public long byteCount() {
        String[] strArr = this.LIZ;
        long length = strArr.length * 2;
        for (int i = 0; i < strArr.length; i++) {
            length += this.LIZ[i].length();
        }
        return length;
    }

    public Set<String> names() {
        TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
        int size = size();
        for (int i = 0; i < size; i++) {
            treeSet.add(name(i));
        }
        return Collections.unmodifiableSet(treeSet);
    }

    public Map<String, List<String>> toMultimap() {
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        int size = size();
        for (int i = 0; i < size; i++) {
            String lowerCase = name(i).toLowerCase(Locale.US);
            List arrayList = (List) treeMap.get(lowerCase);
            if (arrayList == null) {
                arrayList = new ArrayList(2);
                treeMap.put(lowerCase, arrayList);
            }
            arrayList.add(value(i));
        }
        return treeMap;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int size = size();
        for (int i = 0; i < size; i++) {
            sb.append(name(i));
            sb.append(": ");
            sb.append(value(i));
            sb.append("\n");
        }
        return sb.toString();
    }

    public BdpHeaders(String[] strArr) {
        this.LIZ = strArr;
    }

    public String name(int i) {
        return this.LIZ[i * 2];
    }

    public String value(int i) {
        return this.LIZ[(i * 2) + 1];
    }

    public BdpHeaders(Builder builder) {
        List<String> list = builder.LIZ;
        this.LIZ = (String[]) ((ArrayList) list).toArray(new String[((ArrayList) list).size()]);
    }

    public boolean equals(Object obj) {
        if ((obj instanceof BdpHeaders) && Arrays.equals(((BdpHeaders) obj).LIZ, this.LIZ)) {
            return true;
        }
        return false;
    }

    public String get(String str) {
        String[] strArr = this.LIZ;
        int length = strArr.length;
        do {
            length -= 2;
            if (length < 0) {
                return null;
            }
        } while (!str.equalsIgnoreCase(strArr[length]));
        return strArr[length + 1];
    }

    public List<String> values(String str) {
        int size = size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            if (str.equalsIgnoreCase(name(i))) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(value(i));
            }
        }
        if (arrayList != null) {
            return Collections.unmodifiableList(arrayList);
        }
        return Collections.emptyList();
    }

    public static BdpHeaders of(String... strArr) {
        if (strArr != null) {
            if (strArr.length % 2 == 0) {
                String[] strArr2 = (String[]) strArr.clone();
                for (int i = 0; i < strArr2.length; i++) {
                    String str = strArr2[i];
                    if (str != null) {
                        strArr2[i] = str.trim();
                    } else {
                        throw new IllegalArgumentException("Headers cannot be null");
                    }
                }
                for (int i2 = 1; i2 < strArr2.length; i2 += 2) {
                    String str2 = strArr2[i2 - 1];
                    String str3 = strArr2[i2];
                    if (str2.length() == 0 || str2.indexOf(0) != -1 || str3.indexOf(0) != -1) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Unexpected header: ");
                        sb.append(str2);
                        sb.append(": ");
                        sb.append(str3);
                        throw new IllegalArgumentException(StringBuilderCache.release(sb));
                    }
                }
                return new BdpHeaders(strArr2);
            }
            throw new IllegalArgumentException("Expected alternating header names and values");
        }
        throw new NullPointerException("namesAndValues == null");
    }

    public static BdpHeaders of(Map<String, String> map) {
        if (map != null) {
            String[] strArr = new String[map.size() * 2];
            int i = 0;
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry.getKey() != null && entry.getValue() != null) {
                    String strTrim = entry.getKey().trim();
                    String strTrim2 = entry.getValue().trim();
                    if (strTrim.length() != 0 && strTrim.indexOf(0) == -1 && strTrim2.indexOf(0) == -1) {
                        strArr[i] = strTrim;
                        strArr[i + 1] = strTrim2;
                        i += 2;
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Unexpected header: ");
                        sb.append(strTrim);
                        sb.append(": ");
                        sb.append(strTrim2);
                        throw new IllegalArgumentException(StringBuilderCache.release(sb));
                    }
                } else {
                    throw new IllegalArgumentException("Headers cannot be null");
                }
            }
            return new BdpHeaders(strArr);
        }
        throw new NullPointerException("headers == null");
    }
}
