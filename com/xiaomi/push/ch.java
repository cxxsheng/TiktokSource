package com.xiaomi.push;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public abstract class ch {

    public static class a extends cg {
        public a() {
            super(1);
        }

        @Override // com.xiaomi.push.cg
        public String a(Context context, String str, List<as> list) {
            if (list == null) {
                return at.a(context, new URL(str));
            }
            Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
            for (as asVar : list) {
                builderBuildUpon.appendQueryParameter(asVar.a(), asVar.b());
            }
            return at.a(context, new URL(builderBuildUpon.toString()));
        }
    }

    public static int a(List<as> list) {
        int length = 0;
        for (as asVar : list) {
            if (!TextUtils.isEmpty(asVar.a())) {
                length += asVar.a().length();
            }
            if (!TextUtils.isEmpty(asVar.b())) {
                length += asVar.b().length();
            }
        }
        return length * 2;
    }

    public static int a(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            return str.getBytes("UTF-8").length;
        } catch (UnsupportedEncodingException unused) {
            return 0;
        }
    }

    public static int a(int i, int i2) {
        return (((i2 + 243) / 1448) * 132) + 1080 + i + i2;
    }

    public static String a(Context context, String str, List<as> list) {
        return a(context, str, list, new a(), true);
    }

    public static int a(int i, int i2, int i3) {
        return (((i2 + CameraPositionSearchWaitTime.DEFAULT) / 1448) * 132) + 1011 + i2 + i + i3;
    }

    public static int a(cg cgVar, String str, List<as> list, String str2) {
        if (cgVar.a() == 1) {
            return a(str.length(), a(str2));
        }
        if (cgVar.a() == 2) {
            return a(str.length(), a(list), a(str2));
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.xiaomi.push.cg] */
    /* JADX WARN: Type inference failed for: r2v4, types: [com.xiaomi.push.cg] */
    public static String a(Context context, String str, List<as> list, cg cgVar, boolean z) {
        cb cbVarM1303a;
        ArrayList arrayList;
        if (at.m1225a(context)) {
            try {
                ArrayList<String> arrayList2 = new ArrayList<>();
                if (!z) {
                    cbVarM1303a = null;
                } else {
                    cbVarM1303a = cf.a().m1303a(str);
                    if (cbVarM1303a != null) {
                        arrayList2 = cbVarM1303a.a(str);
                    }
                }
                if (!arrayList2.contains(str)) {
                    arrayList2.add(str);
                }
                Iterator<String> it = arrayList2.iterator();
                String strA = null;
                while (it.hasNext()) {
                    String next = it.next();
                    ?? r2 = list;
                    if (r2 != 0) {
                        arrayList = new ArrayList((Collection) r2);
                    } else {
                        arrayList = null;
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    try {
                        r2 = cgVar;
                    } catch (IOException e) {
                        e = e;
                    }
                    if (!r2.m1313a(context, next, arrayList)) {
                        break;
                    }
                    strA = r2.a(context, next, arrayList);
                    try {
                    } catch (IOException e2) {
                        e = e2;
                    }
                    if (!TextUtils.isEmpty(strA)) {
                        if (cbVarM1303a == null) {
                            break;
                        }
                        try {
                            cbVarM1303a.a(next, System.currentTimeMillis() - jCurrentTimeMillis, a(r2, next, arrayList, strA));
                            return strA;
                        } catch (IOException e3) {
                            e = e3;
                        }
                    } else if (cbVarM1303a != null) {
                        try {
                            cbVarM1303a.a(next, System.currentTimeMillis() - jCurrentTimeMillis, a(r2, next, arrayList, strA), null);
                        } catch (IOException e4) {
                            e = e4;
                        }
                    }
                    if (cbVarM1303a != null) {
                        cbVarM1303a.a(next, System.currentTimeMillis() - jCurrentTimeMillis, a(r2, next, arrayList, strA), e);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                return strA;
            } catch (MalformedURLException e5) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
            }
        }
        return null;
    }
}
