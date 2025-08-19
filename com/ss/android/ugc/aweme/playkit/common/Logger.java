package com.ss.android.ugc.aweme.playkit.common;

import X.C20059413Tx;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class Logger {
    public static final Logger INSTANCE = new Logger();

    public final void d(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        C20059413Tx.LIZIZ().isDebug();
    }
}
