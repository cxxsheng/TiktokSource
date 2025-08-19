package com.ss.android.ugc.aweme.legoImp.task.publishtest;

import com.bytedance.crash.Ensure;

/* loaded from: classes16.dex */
public class HotFixTestHelper {
    public static void uploadLog() {
        Ensure.ensureNotReachHereWithLogType("LOG_TYPE_PUBLISH_FUSED_TEST", new RuntimeException("PUBLISH_FUSED_TEST_EXCEPTION"), "PUBLISH_FUSED_TEST_EXCEPTION");
    }
}
