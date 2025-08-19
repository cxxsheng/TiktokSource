package com.huawei.secure.android.common;

import android.content.Context;

/* loaded from: classes3.dex */
public abstract class HiPkgSignManager {
    public static byte[] getInstalledAPPSignature(Context context, String str) {
        return com.huawei.secure.android.common.sign.HiPkgSignManager.getInstalledAPPSignature(context, str);
    }

    public static String getInstalledAppHash(Context context, String str) {
        return com.huawei.secure.android.common.sign.HiPkgSignManager.getInstalledAppHash(context, str);
    }

    public static byte[] getUnInstalledAPPSignature(Context context, String str) {
        return com.huawei.secure.android.common.sign.HiPkgSignManager.getUnInstalledAPPSignature(context, str);
    }

    public static String getUnInstalledAppHash(Context context, String str) {
        return com.huawei.secure.android.common.sign.HiPkgSignManager.getUnInstalledAppHash(context, str);
    }

    public static boolean doCheckInstalled(Context context, String str, String str2) {
        return com.huawei.secure.android.common.sign.HiPkgSignManager.doCheckInstalled(context, str, str2);
    }

    public static boolean doCheckArchiveApk(Context context, String str, String str2, String str3) {
        return com.huawei.secure.android.common.sign.HiPkgSignManager.doCheckArchiveApk(context, str, str2, str3);
    }
}
