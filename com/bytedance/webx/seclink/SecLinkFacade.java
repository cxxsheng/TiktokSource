package com.bytedance.webx.seclink;

import X.C1557180qW1;
import X.C1557190qW2;
import X.C1557220qW5;
import X.C1557320qWF;
import X.C1570160qqx;
import X.C1571320qsp;
import X.C1571330qsq;
import X.C1571500qt7;
import X.C1571600qtH;
import X.C1571630qtK;
import X.InterfaceC1274130j9U;
import X.InterfaceC1557240qW7;
import X.InterfaceC1557250qW8;
import X.InterfaceC900103Wy;
import X.RunnableC1571570qtE;
import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.webx.seclink.base.ISecLinkStrategy;
import com.bytedance.webx.seclink.util.ReportUtil;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes26.dex */
public class SecLinkFacade {
    public static Context LIZ;
    public static C1557180qW1 LIZIZ;
    public static boolean LIZJ;
    public static boolean LIZLLL;

    public static boolean isSafeLinkEnable() {
        return LIZJ;
    }

    public static void LIZ(List<String> list) {
        C1557180qW1 c1557180qW1 = LIZIZ;
        if (c1557180qW1 != null) {
            if (c1557180qW1.LJI == null) {
                c1557180qW1.LJI = new ArrayList();
            }
            c1557180qW1.LJI.addAll(list);
        }
    }

    public static void LIZLLL(C1557180qW1 c1557180qW1) {
        if (!TextUtils.isEmpty(c1557180qW1.LIZ)) {
            LIZIZ.LIZ = c1557180qW1.LIZ;
        }
        if (!TextUtils.isEmpty(c1557180qW1.LIZIZ)) {
            LIZIZ.LIZIZ = c1557180qW1.LIZIZ;
        }
        if (!TextUtils.isEmpty(c1557180qW1.LJFF)) {
            LIZIZ.LIZIZ(c1557180qW1.LJFF);
        }
        if (!TextUtils.isEmpty(c1557180qW1.LIZLLL)) {
            LIZIZ.LIZLLL = c1557180qW1.LIZLLL;
        }
        if (!TextUtils.isEmpty(c1557180qW1.LJ)) {
            LIZIZ.LJ = c1557180qW1.LJ;
        }
        if (!TextUtils.isEmpty(c1557180qW1.LIZ())) {
            LIZIZ.LIZJ = c1557180qW1.LIZ();
        }
        InterfaceC1557240qW7 interfaceC1557240qW7 = c1557180qW1.LJIIIZ;
        if (interfaceC1557240qW7 != null) {
            LIZIZ.LJIIIZ = interfaceC1557240qW7;
        }
        InterfaceC900103Wy interfaceC900103Wy = c1557180qW1.LJIIIIZZ;
        if (interfaceC900103Wy != null) {
            LIZIZ.LJIIIIZZ = interfaceC900103Wy;
        }
        long j = c1557180qW1.LJII;
        if (j > 0) {
            LIZIZ.LJII = j;
        }
        InterfaceC1274130j9U interfaceC1274130j9U = c1557180qW1.LJIIJJI;
        if (interfaceC1274130j9U != null) {
            LIZIZ.LJIIJJI = interfaceC1274130j9U;
        }
        InterfaceC1557250qW8 interfaceC1557250qW8 = c1557180qW1.LJIIJ;
        if (interfaceC1557250qW8 != null) {
            LIZIZ.LJIIJ = interfaceC1557250qW8;
        }
        List<String> list = c1557180qW1.LJI;
        if (list != null && list.size() > 0) {
            List<String> list2 = LIZIZ.LJI;
            if (list2 != null && list2.size() > 0) {
                for (int i = 0; i < list.size(); i++) {
                    String str = list.get(i);
                    if (!list2.contains(str)) {
                        list2.add(str);
                    }
                }
                return;
            }
            LIZIZ.LJI = list;
        }
    }

    public static ISecLinkStrategy generateAsyncStrategy(WebView webView, String str) {
        C1571630qtK c1571630qtK;
        boolean z;
        C1571500qt7 c1571500qt7LIZJ = C1571500qt7.LIZJ();
        C1571600qtH c1571600qtHLIZLLL = c1571500qt7LIZJ.LIZLLL(str);
        if (c1571600qtHLIZLLL != null) {
            z = c1571600qtHLIZLLL.LIZLLL;
        } else {
            C1557320qWF c1557320qWFLIZIZ = c1571500qt7LIZJ.LIZIZ();
            if (c1557320qWFLIZIZ != null && (c1571630qtK = c1557320qWFLIZIZ.LIZJ) != null) {
                z = c1571630qtK.LIZJ;
            }
            return new C1571320qsp(webView, str);
        }
        if (!z) {
            return new C1571330qsq(webView, str);
        }
        return new C1571320qsp(webView, str);
    }

    public static void LIZJ(Context context, C1557180qW1 c1557180qW1) {
        boolean z;
        if (context != null) {
            if (!TextUtils.isEmpty(c1557180qW1.LIZ)) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (!TextUtils.isEmpty(null)) {
                    c1557180qW1.LIZIZ(null);
                }
                if (LIZIZ != null) {
                    z = true;
                    LIZLLL(c1557180qW1);
                } else {
                    z = false;
                    LIZ = context.getApplicationContext();
                    LIZIZ = c1557180qW1;
                    LIZJ = true;
                }
                C1571500qt7 c1571500qt7LIZJ = C1571500qt7.LIZJ();
                if (!c1571500qt7LIZJ.LJIIJ) {
                    C1570160qqx c1570160qqx = C1557220qW5.LIZ;
                    RunnableC1571570qtE runnableC1571570qtE = new RunnableC1571570qtE(c1571500qt7LIZJ);
                    TransmitHandler transmitHandler = c1570160qqx.LIZIZ;
                    if (transmitHandler != null) {
                        transmitHandler.post(runnableC1571570qtE);
                    }
                    c1571500qt7LIZJ.LJIIJ = true;
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateCfg=");
                sb.append(z);
                ReportUtil.LJFF(jCurrentTimeMillis2, "init", StringBuilderCache.release(sb));
                return;
            }
            throw new RuntimeException("app_id can not be empty.");
        }
        throw new RuntimeException("context can not be null.");
    }

    public static void LIZIZ(Context context, String str, String str2) {
        C1557190qW2 c1557190qW2 = new C1557190qW2();
        c1557190qW2.LIZ = str;
        c1557190qW2.LIZIZ = str2;
        c1557190qW2.LJ = "https://link.wtturl.cn";
        LIZJ(context, new C1557180qW1(c1557190qW2));
    }
}
