package com.ss.android.ugc.aweme.innerpush.tools;

import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class ExceptionMonitor {
    public static final ExceptionMonitor INSTANCE = new ExceptionMonitor();

    public final void report(final String method, final String str, final Throwable e, String info) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(e, "e");
        Intrinsics.checkNotNullParameter(info, "info");
        InnerPushLog2.e(InnerPushModuleTag.ERROR, "error", MapsKt__MapsKt.mapOf(TuplesKt.to("method", method), TuplesKt.to("business", str), TuplesKt.to("info", info)), e);
        Task.callInBackground(new Callable() { // from class: com.ss.android.ugc.aweme.innerpush.tools.ExceptionMonitor.report.1
            @Override // java.util.concurrent.Callable
            public /* bridge */ /* synthetic */ Object call() {
                call();
                return Unit.INSTANCE;
            }

            @Override // java.util.concurrent.Callable
            public final void call() {
                try {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("method", method);
                    String str2 = str;
                    if (str2 == null) {
                        str2 = "null";
                    }
                    linkedHashMap.put("business", str2);
                    String message = e.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    linkedHashMap.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, message);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("aweme_innerpush_exception", linkedHashMap, "com.ss.android.ugc.aweme.innerpush.tools.ExceptionMonitor", "com.ss.android.ugc.aweme.innerpush.tools.ExceptionMonitor$report$1", "call", "()V", "0");
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.inn.t.ExceptionMonitor$report$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                    InnerPushLog2.e(InnerPushModuleTag.ERROR, "mob aweme_innerpush_exception error", null, e2);
                }
            }
        });
    }
}
