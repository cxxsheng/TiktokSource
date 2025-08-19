package com.ss.android.ugc.aweme.utils;

import com.ss.android.ugc.aweme.service.RelationService;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class RelationLog {
    static {
        new RelationLog();
    }

    @JvmStatic
    public static final void LIZ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        RelationService.INSTANCE.getLogService().e(tag, msg);
    }

    @JvmStatic
    public static final void i(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        RelationService.INSTANCE.getLogService().i(tag, msg);
    }
}
