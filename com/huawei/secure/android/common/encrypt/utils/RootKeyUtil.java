package com.huawei.secure.android.common.encrypt.utils;

import android.os.Build;

/* loaded from: classes3.dex */
public class RootKeyUtil {
    public byte[] a = null;

    public String getRootKeyHex() {
        return HexUtil.byteArray2HexStr(this.a);
    }

    public byte[] getRootKey() {
        return (byte[]) this.a.clone();
    }

    private void a(String str, String str2, String str3, String str4) {
        a(str, str2, str3, HexUtil.hexStr2ByteArray(str4));
    }

    public static RootKeyUtil newInstance(String str, String str2, String str3, byte[] bArr) {
        RootKeyUtil rootKeyUtil = new RootKeyUtil();
        rootKeyUtil.a(str, str2, str3, bArr);
        return rootKeyUtil;
    }

    public static RootKeyUtil newInstance(String str, String str2, String str3, String str4) {
        RootKeyUtil rootKeyUtil = new RootKeyUtil();
        rootKeyUtil.a(str, str2, str3, str4);
        return rootKeyUtil;
    }

    private void a(String str, String str2, String str3, byte[] bArr) {
        if (Build.VERSION.SDK_INT < 26) {
            b.c("RootKeyUtil", "initRootKey: sha1");
            this.a = BaseKeyUtil.exportRootKey(str, str2, str3, bArr, false);
        } else {
            b.c("RootKeyUtil", "initRootKey: sha256");
            this.a = BaseKeyUtil.exportRootKey(str, str2, str3, bArr, true);
        }
    }
}
