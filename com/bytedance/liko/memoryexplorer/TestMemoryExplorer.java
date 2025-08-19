package com.bytedance.liko.memoryexplorer;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;

/* loaded from: classes3.dex */
public class TestMemoryExplorer {
    public static void main(String[] strArr) {
        if (strArr != null) {
            try {
                if (strArr.length >= 3) {
                    new AnalyzerEngine().start(new File(strArr[0]), new File(strArr[1]), new File(strArr[2]));
                    return;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lik1.mem2.TestMemoryExplorer", "mai", "java/lang/Exception", ProfileManager.VERSION);
                System.out.println("TestMemoryExplorer main exception");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        new AnalyzerEngine().start(new File(""), new File(""), new File(""));
    }
}
