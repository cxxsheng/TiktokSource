package org.bouncycastle.crypto.generators;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.ByteArrayOutputStream;
import java.util.HashSet;
import java.util.Set;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Strings;

/* loaded from: classes30.dex */
public class OpenBSDBCrypt {
    public static final Set<String> allowedVersions;
    public static final byte[] encodingTable = {46, 47, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57};
    public static final byte[] decodingTable = new byte[128];

    static {
        HashSet hashSet = new HashSet();
        allowedVersions = hashSet;
        hashSet.add("2");
        hashSet.add("2x");
        hashSet.add("2a");
        hashSet.add("2y");
        hashSet.add("2b");
        int i = 0;
        int i2 = 0;
        while (true) {
            byte[] bArr = decodingTable;
            if (i2 >= bArr.length) {
                break;
            }
            bArr[i2] = -1;
            i2++;
        }
        while (true) {
            byte[] bArr2 = encodingTable;
            if (i >= bArr2.length) {
                return;
            }
            decodingTable[bArr2[i]] = (byte) i;
            i++;
        }
    }

    public static boolean checkPassword(String str, byte[] bArr) {
        if (bArr != null) {
            return doCheckPassword(str, Arrays.clone(bArr));
        }
        throw new IllegalArgumentException("Missing password.");
    }

    public static boolean checkPassword(String str, char[] cArr) {
        if (cArr != null) {
            return doCheckPassword(str, Strings.toUTF8ByteArray(cArr));
        }
        throw new IllegalArgumentException("Missing password.");
    }

    public static String createBcryptString(String str, byte[] bArr, byte[] bArr2, int i) {
        String string;
        if (!allowedVersions.contains(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Version ");
            sb.append(str);
            sb.append(" is not accepted by this implementation.");
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = new StringBuilder(60);
        sb2.append('$');
        sb2.append(str);
        sb2.append('$');
        if (i < 10) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("0");
            sb3.append(i);
            string = StringBuilderCache.release(sb3);
        } else {
            string = Integer.toString(i);
        }
        sb2.append(string);
        sb2.append('$');
        encodeData(sb2, bArr2);
        encodeData(sb2, BCrypt.generate(bArr, bArr2, i));
        return sb2.toString();
    }

    public static byte[] decodeSaltString(String str) {
        char[] charArray = str.toCharArray();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16);
        if (charArray.length != 22) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Invalid base64 salt length: ");
            sb.append(charArray.length);
            sb.append(" , 22 required.");
            throw new DataLengthException(StringBuilderCache.release(sb));
        }
        for (char c : charArray) {
            if (c > 'z' || c < '.' || (c > '9' && c < 'A')) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Salt string contains invalid character: ");
                sb2.append((int) c);
                throw new IllegalArgumentException(StringBuilderCache.release(sb2));
            }
        }
        char[] cArr = new char[24];
        System.arraycopy(charArray, 0, cArr, 0, charArray.length);
        int i = 0;
        do {
            byte[] bArr = decodingTable;
            byte b = bArr[cArr[i]];
            byte b2 = bArr[cArr[i + 1]];
            byte b3 = bArr[cArr[i + 2]];
            byte b4 = bArr[cArr[i + 3]];
            byteArrayOutputStream.write((b << 2) | (b2 >> 4));
            byteArrayOutputStream.write((b2 << 4) | (b3 >> 2));
            byteArrayOutputStream.write(b4 | (b3 << 6));
            i += 4;
        } while (i < 24);
        byte[] bArr2 = new byte[16];
        System.arraycopy(byteArrayOutputStream.toByteArray(), 0, bArr2, 0, 16);
        return bArr2;
    }

    public static boolean doCheckPassword(String str, byte[] bArr) throws NumberFormatException {
        String strSubstring;
        if (str == null) {
            throw new IllegalArgumentException("Missing bcryptString.");
        }
        if (str.charAt(1) != '2') {
            throw new IllegalArgumentException("not a Bcrypt string");
        }
        int length = str.length();
        if (length != 60 && (length != 59 || str.charAt(2) != '$')) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Bcrypt String length: ");
            sb.append(length);
            sb.append(", 60 required.");
            throw new DataLengthException(StringBuilderCache.release(sb));
        }
        int i = 3;
        if (str.charAt(2) == '$') {
            if (str.charAt(0) != '$' || str.charAt(5) != '$') {
                throw new IllegalArgumentException("Invalid Bcrypt String format.");
            }
        } else if (str.charAt(0) != '$' || str.charAt(3) != '$' || str.charAt(6) != '$') {
            throw new IllegalArgumentException("Invalid Bcrypt String format.");
        }
        if (str.charAt(2) == '$') {
            strSubstring = str.substring(1, 2);
        } else {
            strSubstring = str.substring(1, 3);
            i = 4;
        }
        if (!allowedVersions.contains(strSubstring)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Bcrypt version '");
            sb2.append(strSubstring);
            sb2.append("' is not supported by this implementation");
            throw new IllegalArgumentException(StringBuilderCache.release(sb2));
        }
        String strSubstring2 = str.substring(i, i + 2);
        try {
            int i2 = Integer.parseInt(strSubstring2);
            if (i2 < 4 || i2 > 31) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Invalid cost factor: ");
                sb3.append(i2);
                sb3.append(", 4 < cost < 31 expected.");
                throw new IllegalArgumentException(StringBuilderCache.release(sb3));
            }
            String strDoGenerate = doGenerate(strSubstring, bArr, decodeSaltString(str.substring(str.lastIndexOf(36) + 1, length - 31)), i2);
            boolean z = length == strDoGenerate.length();
            int i3 = 0;
            do {
                z &= str.charAt(i3) == strDoGenerate.charAt(i3);
                i3++;
            } while (i3 != length);
            return z;
        } catch (NumberFormatException unused) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("Invalid cost factor: ");
            sb4.append(strSubstring2);
            throw new IllegalArgumentException(StringBuilderCache.release(sb4));
        }
    }

    public static String doGenerate(String str, byte[] bArr, byte[] bArr2, int i) {
        if (!allowedVersions.contains(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Version ");
            sb.append(str);
            sb.append(" is not accepted by this implementation.");
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        if (bArr2 == null) {
            throw new IllegalArgumentException("Salt required.");
        }
        if (bArr2.length != 16) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("16 byte salt required: ");
            sb2.append(bArr2.length);
            throw new DataLengthException(StringBuilderCache.release(sb2));
        }
        if (i < 4 || i > 31) {
            throw new IllegalArgumentException("Invalid cost factor.");
        }
        int length = bArr.length < 72 ? bArr.length + 1 : 72;
        byte[] bArr3 = new byte[length];
        if (length > bArr.length) {
            length = bArr.length;
        }
        System.arraycopy(bArr, 0, bArr3, 0, length);
        Arrays.fill(bArr, (byte) 0);
        String strCreateBcryptString = createBcryptString(str, bArr3, bArr2, i);
        Arrays.fill(bArr3, (byte) 0);
        return strCreateBcryptString;
    }

    public static void encodeData(StringBuilder sb, byte[] bArr) {
        boolean z;
        if (bArr.length != 24 && bArr.length != 16) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Invalid length: ");
            sb2.append(bArr.length);
            sb2.append(", 24 for key or 16 for salt expected");
            throw new DataLengthException(StringBuilderCache.release(sb2));
        }
        if (bArr.length == 16) {
            byte[] bArr2 = new byte[18];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            bArr = bArr2;
            z = true;
        } else {
            bArr[bArr.length - 1] = 0;
            z = false;
        }
        int length = bArr.length;
        for (int i = 0; i < length; i += 3) {
            int i2 = bArr[i] & 255;
            int i3 = bArr[i + 1] & 255;
            int i4 = bArr[i + 2] & 255;
            byte[] bArr3 = encodingTable;
            sb.append((char) bArr3[(i2 >>> 2) & 63]);
            sb.append((char) bArr3[((i2 << 4) | (i3 >>> 4)) & 63]);
            sb.append((char) bArr3[((i3 << 2) | (i4 >>> 6)) & 63]);
            sb.append((char) bArr3[i4 & 63]);
        }
        int length2 = sb.length();
        sb.setLength(z ? length2 - 2 : length2 - 1);
    }

    public static String generate(String str, byte[] bArr, byte[] bArr2, int i) {
        if (bArr != null) {
            return doGenerate(str, Arrays.clone(bArr), bArr2, i);
        }
        throw new IllegalArgumentException("Password required.");
    }

    public static String generate(String str, char[] cArr, byte[] bArr, int i) {
        if (cArr != null) {
            return doGenerate(str, Strings.toUTF8ByteArray(cArr), bArr, i);
        }
        throw new IllegalArgumentException("Password required.");
    }

    public static String generate(byte[] bArr, byte[] bArr2, int i) {
        return generate("2y", bArr, bArr2, i);
    }

    public static String generate(char[] cArr, byte[] bArr, int i) {
        return generate("2y", cArr, bArr, i);
    }
}
