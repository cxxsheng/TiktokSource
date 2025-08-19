package com.ss.android.socialbase.appdownloader.util.package_info;

import X.C1258100ijd;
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
            INVOKESPECIAL_com_ss_android_socialbase_appdownloader_util_package_info_XmlPullParserException_com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(this);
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

    public static void INVOKESPECIAL_com_ss_android_socialbase_appdownloader_util_package_info_XmlPullParserException_com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(Exception exc) {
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
    public XmlPullParserException(String str, XmlPullParser xmlPullParser, Throwable th) {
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
        if (xmlPullParser == null) {
            strRelease2 = "";
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("(position:");
            sb3.append(xmlPullParser.getPositionDescription());
            sb3.append(") ");
            strRelease2 = StringBuilderCache.release(sb3);
        }
        sb.append(strRelease2);
        if (th != null) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("caused by: ");
            sb4.append(th);
            strRelease3 = StringBuilderCache.release(sb4);
        }
        sb.append(strRelease3);
        super(StringBuilderCache.release(sb));
        this.row = -1;
        this.column = -1;
        if (xmlPullParser != null) {
            this.row = xmlPullParser.getLineNumber();
            this.column = xmlPullParser.getColumnNumber();
        }
        this.detail = th;
    }
}
