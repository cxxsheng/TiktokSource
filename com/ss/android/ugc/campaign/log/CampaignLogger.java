package com.ss.android.ugc.campaign.log;

import X.InterfaceC2309991FNi;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class CampaignLogger implements InterfaceC2309991FNi {
    public static final CampaignLogger INSTANCE = new CampaignLogger();
    public static InterfaceC2309991FNi sLogger = new InterfaceC2309991FNi() { // from class: X.0p5B
        @Override // X.InterfaceC2309991FNi
        public final void e(String tag, String msg) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(msg, "msg");
            ALog.e(tag, msg);
        }

        @Override // X.InterfaceC2309991FNi
        public final void i(String tag, String msg) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(msg, "msg");
            ALog.i(tag, msg);
        }

        @Override // X.InterfaceC2309991FNi
        public final void v(String tag, String msg) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(msg, "msg");
            ALog.v(tag, msg);
        }

        @Override // X.InterfaceC2309991FNi
        public final void w(String tag, String msg) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(msg, "msg");
            ALog.w(tag, msg);
        }

        @Override // X.InterfaceC2309991FNi
        public final void e(String tag, String msg, Throwable tr) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(msg, "msg");
            Intrinsics.checkNotNullParameter(tr, "tr");
            ALog.e(tag, msg, tr);
        }

        @Override // X.InterfaceC2309991FNi
        public final void w(String tag, String msg, Throwable tr) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(msg, "msg");
            Intrinsics.checkNotNullParameter(tr, "tr");
            ALog.w(tag, msg, tr);
        }
    };
    public static InterfaceC2309991FNi ugLogger;

    public final void setLogger(InterfaceC2309991FNi logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        sLogger = logger;
    }

    public final void setUgLogger(InterfaceC2309991FNi logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        ugLogger = logger;
    }

    public void d(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        sLogger.i(tag, msg);
        InterfaceC2309991FNi interfaceC2309991FNi = ugLogger;
        if (interfaceC2309991FNi != null) {
            interfaceC2309991FNi.i(tag, msg);
        }
    }

    @Override // X.InterfaceC2309991FNi
    public void e(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        sLogger.e(tag, msg);
        InterfaceC2309991FNi interfaceC2309991FNi = ugLogger;
        if (interfaceC2309991FNi != null) {
            interfaceC2309991FNi.e(tag, msg);
        }
    }

    @Override // X.InterfaceC2309991FNi
    public void i(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        sLogger.i(tag, msg);
        InterfaceC2309991FNi interfaceC2309991FNi = ugLogger;
        if (interfaceC2309991FNi != null) {
            interfaceC2309991FNi.i(tag, msg);
        }
    }

    @Override // X.InterfaceC2309991FNi
    public void v(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        sLogger.v(tag, msg);
        InterfaceC2309991FNi interfaceC2309991FNi = ugLogger;
        if (interfaceC2309991FNi != null) {
            interfaceC2309991FNi.v(tag, msg);
        }
    }

    @Override // X.InterfaceC2309991FNi
    public void w(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        sLogger.w(tag, msg);
        InterfaceC2309991FNi interfaceC2309991FNi = ugLogger;
        if (interfaceC2309991FNi != null) {
            interfaceC2309991FNi.w(tag, msg);
        }
    }

    @Override // X.InterfaceC2309991FNi
    public void e(String tag, String msg, Throwable tr) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(tr, "tr");
        sLogger.e(tag, msg, tr);
        InterfaceC2309991FNi interfaceC2309991FNi = ugLogger;
        if (interfaceC2309991FNi != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("msg=");
            sb.append(msg);
            sb.append(", tr=");
            sb.append(tr);
            interfaceC2309991FNi.e(tag, StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC2309991FNi
    public void w(String tag, String msg, Throwable tr) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(tr, "tr");
        sLogger.w(tag, msg, tr);
        InterfaceC2309991FNi interfaceC2309991FNi = ugLogger;
        if (interfaceC2309991FNi != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("msg=");
            sb.append(msg);
            sb.append(", tr=");
            sb.append(tr);
            interfaceC2309991FNi.w(tag, StringBuilderCache.release(sb));
        }
    }
}
