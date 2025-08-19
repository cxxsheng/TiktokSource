package com.ss.android.ugc.aweme.im.test.test_util;

import com.ss.android.ugc.aweme.im.service.model.IMUser;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class IMUserUCMigrateDebugDefault implements IIMUserUCMigrateDebug {
    public void appendUCLog(String log) {
        Intrinsics.checkNotNullParameter(log, "log");
    }

    public void compareIMUserAndLog(IMUser iMUser, IMUser iMUser2, String source) {
        Intrinsics.checkNotNullParameter(source, "source");
    }
}
