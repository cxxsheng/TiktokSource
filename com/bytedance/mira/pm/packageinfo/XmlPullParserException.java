package com.bytedance.mira.pm.packageinfo;

import X.C1258100ijd;
import X.C459330Ht2;
import X.InterfaceC459320Ht1;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.PrintStream;

/* loaded from: classes3.dex */
public class XmlPullParserException extends Exception {
    public int column;
    public Throwable detail;
    public int row;

    @Override // java.lang.Throwable
    public void printStackTrace() {
        if (this.detail == null) {
            INVOKESPECIAL_com_bytedance_mira_pm_packageinfo_XmlPullParserException_com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(this);
            return;
        }
        synchronized (System.err) {
            PrintStream printStream = System.err;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(super.getMessage());
            sb.append("; nested exception is:");
            printStream.println(StringBuilderCache.release(sb));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(this.detail);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_mira_pm_packageinfo_XmlPullParserException_com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(Exception exc) {
        if (!C1258100ijd.LIZ) {
            super.printStackTrace();
        }
    }

    public XmlPullParserException(String str) {
        super(str);
        this.row = -1;
        this.column = -1;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public XmlPullParserException(String str, InterfaceC459320Ht1 interfaceC459320Ht1, Throwable th) {
        String strRelease;
        String strRelease2;
        StringBuilder sb = StringBuilderCache.get();
        String strRelease3 = "";
        if (str == null) {
            strRelease = "";
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append(" ");
            strRelease = StringBuilderCache.release(sb2);
        }
        sb.append(strRelease);
        if (interfaceC459320Ht1 == null) {
            strRelease2 = "";
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("(position:");
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("XML line #");
            sb4.append(((C459330Ht2) interfaceC459320Ht1).LJI);
            sb3.append(StringBuilderCache.release(sb4));
            sb3.append(") ");
            strRelease2 = StringBuilderCache.release(sb3);
        }
        sb.append(strRelease2);
        if (th != null) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("caused by: ");
            sb5.append(th);
            strRelease3 = StringBuilderCache.release(sb5);
        }
        sb.append(strRelease3);
        super(StringBuilderCache.release(sb));
        this.row = -1;
        this.column = -1;
        if (interfaceC459320Ht1 != null) {
            this.row = ((C459330Ht2) interfaceC459320Ht1).LJI;
            this.column = -1;
        }
        this.detail = th;
    }
}
