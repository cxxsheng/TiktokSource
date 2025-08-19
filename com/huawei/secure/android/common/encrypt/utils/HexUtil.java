package com.huawei.secure.android.common.encrypt.utils;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.UnsupportedEncodingException;
import java.util.Locale;

/* loaded from: classes3.dex */
public final class HexUtil {
    public static String byteArray2HexStr(byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            StringBuilder sb = new StringBuilder();
            for (byte b : bArr) {
                String hexString = Integer.toHexString(b & 255);
                if (hexString.length() == 1) {
                    sb.append('0');
                }
                sb.append(hexString);
            }
            return sb.toString();
        }
        return "";
    }

    public static String byteArray2HexStr(String str) {
        String strByteArray2HexStr = "";
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            strByteArray2HexStr = byteArray2HexStr(str.getBytes("UTF-8"));
            return strByteArray2HexStr;
        } catch (UnsupportedEncodingException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("byte array 2 hex string exception : ");
            sb.append(e.getMessage());
            b.b("HexUtil", StringBuilderCache.release(sb));
            return strByteArray2HexStr;
        }
    }

    public static byte[] hexStr2ByteArray(String str) throws UnsupportedEncodingException {
        if (TextUtils.isEmpty(str)) {
            return new byte[0];
        }
        String upperCase = str.toUpperCase(Locale.ENGLISH);
        int length = upperCase.length() / 2;
        byte[] bArr = new byte[length];
        try {
            byte[] bytes = upperCase.getBytes("UTF-8");
            for (int i = 0; i < length; i++) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("0x");
                int i2 = i * 2;
                sb.append(new String(new byte[]{bytes[i2]}, "UTF-8"));
                byte bByteValue = (byte) (Byte.decode(StringBuilderCache.release(sb)).byteValue() << 4);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("0x");
                sb2.append(new String(new byte[]{bytes[i2 + 1]}, "UTF-8"));
                bArr[i] = (byte) (bByteValue ^ Byte.decode(StringBuilderCache.release(sb2)).byteValue());
            }
        } catch (UnsupportedEncodingException | NumberFormatException e) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("hex string 2 byte array exception : ");
            sb3.append(e.getMessage());
            b.b("HexUtil", StringBuilderCache.release(sb3));
        }
        return bArr;
    }
}
