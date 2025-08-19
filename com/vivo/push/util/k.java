package com.vivo.push.util;

import O.O;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.vivo.push.model.InsideNotificationItem;

/* loaded from: classes37.dex */
public final class k implements BaseNotifyDataAdapter {
    public static int e;
    public static int f;
    public Resources a;
    public String b;
    public String c;
    public String d;

    public static boolean a(int i) {
        return (i == -1 || i == 0) ? false : true;
    }

    @Override // com.vivo.push.util.BaseNotifyDataAdapter
    public final int getNotifyMode(InsideNotificationItem insideNotificationItem) {
        return 2;
    }

    @Override // com.vivo.push.util.BaseNotifyDataAdapter
    public final int getDefaultNotifyIcon() throws NumberFormatException {
        int iA;
        if (a(e)) {
            return e;
        }
        String str = this.d;
        if (!a(str)) {
            t.d("DefaultNotifyDataAdapter", "getNotifyIconByArdVersion isSystemCodeUsable is false ");
            iA = -1;
        } else {
            iA = a(str, "_notifyicon");
        }
        e = iA;
        if (a(iA)) {
            return e;
        }
        String strSubstring = this.c;
        while (true) {
            t.d("DefaultNotifyDataAdapter", "getNotifyIconByRomVersion codeReg = ".concat(String.valueOf(strSubstring)));
            if (TextUtils.isEmpty(strSubstring)) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(this.a, "vivo_push_notifyicon", "drawable", this.b);
            }
            int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(this.a, O.C("vivo_push_rom", strSubstring, "_notifyicon"), "drawable", this.b);
            if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0) {
                t.d("DefaultNotifyDataAdapter", O.C("getNotifyIconByRomVersion find notifyicon = vivo_push_rom", strSubstring, "_notifyicon"));
                return iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier;
            }
            strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
        }
    }

    @Override // com.vivo.push.util.BaseNotifyDataAdapter
    public final int getDefaultSmallIconId() throws NumberFormatException {
        int iA;
        if (a(f)) {
            return f;
        }
        String str = this.d;
        if (!a(str)) {
            t.d("DefaultNotifyDataAdapter", "getSmallIconByArdVersion isSystemCodeUsable is false ");
            iA = -1;
        } else {
            iA = a(str, "_icon");
        }
        f = iA;
        if (a(iA)) {
            return f;
        }
        String strSubstring = this.c;
        while (true) {
            t.d("DefaultNotifyDataAdapter", "getSmallIconByRomVersion codeReg = ".concat(String.valueOf(strSubstring)));
            if (TextUtils.isEmpty(strSubstring)) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(this.a, "vivo_push_icon", "drawable", this.b);
            }
            int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(this.a, O.C("vivo_push_rom", strSubstring, "_icon"), "drawable", this.b);
            if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0) {
                t.d("DefaultNotifyDataAdapter", O.C("getSmallIconByRomVersion find smallIcon = vivo_push_rom", strSubstring, "_icon"));
                return iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier;
            }
            strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
        }
    }

    public static boolean a(String str) {
        if (Build.VERSION.SDK_INT < 26) {
            return false;
        }
        if (TextUtils.isEmpty(str)) {
            t.d("DefaultNotifyDataAdapter", "systemVersion is not suit ");
            return false;
        }
        return true;
    }

    @Override // com.vivo.push.util.BaseNotifyDataAdapter
    public final void init(Context context) {
        this.b = context.getPackageName();
        this.a = context.getResources();
        this.c = m.a();
        this.d = Build.VERSION.RELEASE;
    }

    private int a(String str, String str2) throws NumberFormatException {
        t.d("DefaultNotifyDataAdapter", "getIcon systemVersion = " + str + " suffix= " + str2);
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            String[] strArrSplit = str.split("\\.");
            if (strArrSplit != null && strArrSplit.length > 0) {
                str = strArrSplit[0];
            }
            try {
                for (int i = Integer.parseInt(str); i > 0; i--) {
                    String str3 = "vivo_push_ard" + i + str2;
                    t.c("DefaultNotifyDataAdapter", "get notify icon : ".concat(String.valueOf(str3)));
                    int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(this.a, str3, "drawable", this.b);
                    if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0) {
                        t.c("DefaultNotifyDataAdapter", "find notify icon : ".concat(String.valueOf(str3)));
                        return iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier;
                    }
                }
            } catch (Exception e2) {
                t.a("DefaultNotifyDataAdapter", e2);
            }
        }
        return -1;
    }
}
