package com.ss.android.ugc.aweme.qrcode.monitor;

import com.ss.android.agilelogger.ALog;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class QRCodeLog {
    static {
        new QRCodeLog();
    }

    @JvmStatic
    public static final void e(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.e("qrcode_", msg);
    }
}
