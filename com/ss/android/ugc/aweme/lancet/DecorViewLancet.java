package com.ss.android.ugc.aweme.lancet;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.AttachUserData;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.ICrashCallback;
import com.bytedance.crash.Npth;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import me.ele.lancet.base.Origin;

/* loaded from: classes21.dex */
public class DecorViewLancet {
    public static Thread sMainThread = ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
    public static volatile long sCallTime = 0;
    public static volatile boolean sHasCrashCallbackRegistered = false;
    public static volatile String sPossibleCrashReason = "";
    public static volatile boolean isEnable = false;

    public View getDecorView() {
        Thread threadCurrentThread;
        View view = (View) Origin.call();
        if (isEnable && (threadCurrentThread = ThreadMethodProxy.currentThread()) != sMainThread) {
            generateDebugInfo(threadCurrentThread, "getDecorView");
        }
        return view;
    }

    public boolean hasWindowFocus() {
        Thread threadCurrentThread;
        boolean zBooleanValue = ((Boolean) Origin.call()).booleanValue();
        if (isEnable && (threadCurrentThread = ThreadMethodProxy.currentThread()) != sMainThread) {
            generateDebugInfo(threadCurrentThread, "hasWindowFocus");
        }
        return zBooleanValue;
    }

    public static void generateDebugInfo(Thread thread, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Thread ");
        sb.append(thread.getId());
        sb.append(" invokes ");
        sb.append(str);
        sb.append(" in non main thread! Backtrace: ");
        sb.append(Arrays.toString(thread.getStackTrace()).replace(',', '\n'));
        String strRelease = StringBuilderCache.release(sb);
        if (!sHasCrashCallbackRegistered) {
            ALog.w("DecorViewCrashDebug", strRelease);
            synchronized (DecorViewLancet.class) {
                if (!sHasCrashCallbackRegistered) {
                    ICrashCallback iCrashCallback = new ICrashCallback() { // from class: com.ss.android.ugc.aweme.lancet.DecorViewLancet.1
                        @Override // com.bytedance.crash.ICrashCallback
                        public void onCrash(CrashType crashType, String str2, Thread thread2) {
                            if (str2 != null) {
                                try {
                                    if (str2.contains("Unable to start activity")) {
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append(System.currentTimeMillis() - DecorViewLancet.sCallTime);
                                        sb2.append(" ms ago, ");
                                        sb2.append(DecorViewLancet.sPossibleCrashReason);
                                        String strRelease2 = StringBuilderCache.release(sb2);
                                        ALog.w("DecorViewCrashDebug", strRelease2);
                                        final HashMap map = new HashMap();
                                        map.put("DecorViewCrashDebug", strRelease2);
                                        AttachUserData attachUserData = new AttachUserData() { // from class: com.ss.android.ugc.aweme.lancet.DecorViewLancet.1.1
                                            @Override // com.bytedance.crash.AttachUserData
                                            public Map<? extends String, ? extends String> getUserData(CrashType crashType2) {
                                                return map;
                                            }
                                        };
                                        Npth.addAttachLongUserData(attachUserData, CrashType.JAVA);
                                        Npth.addAttachLongUserData(attachUserData, CrashType.LAUNCH);
                                        Npth.addTag("DecorViewCrashDebug", "true");
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("DecorViewLancet\n");
                                        sb3.append(strRelease2);
                                        QssReportUtil.findChildThreadDoViewReport(StringBuilderCache.release(sb3));
                                    }
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.DecorViewLancet$1", "ocra", "java/lang/Throwable", ProfileManager.VERSION);
                                    ALog.e("DecorViewCrashDebug", "", th);
                                }
                            }
                        }
                    };
                    Npth.registerCrashCallback(iCrashCallback, CrashType.JAVA);
                    Npth.registerCrashCallback(iCrashCallback, CrashType.LAUNCH);
                    sHasCrashCallbackRegistered = true;
                }
            }
        }
        sPossibleCrashReason = strRelease;
        sCallTime = System.currentTimeMillis();
    }
}
