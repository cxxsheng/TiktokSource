package com.ss.ttffmpeg;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public final class FFmpegLibLoaderWrapper {
    public static boolean LIZ;

    public static synchronized String getFFmpegVersion() {
        return "3.1.236.10";
    }

    public static List<String> LIZ() {
        ArrayList arrayList = new ArrayList();
        try {
            arrayList.add("ttcrypto");
            arrayList.add("ttboringssl");
            arrayList.add("ttffmpeg");
            return arrayList;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.ttffmpeg.FFmpegLibLoaderWrapper", "getFFmpegLibs", "java/lang/Exception", ProfileManager.VERSION);
            return arrayList;
        }
    }
}
