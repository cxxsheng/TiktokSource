package com.ss.android.ugc.aweme.bugreport;

import X.C1264220itV;
import X.C1278270jGA;
import X.C701902hq;
import Y.AConsumerS114S0100000_27;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.Npth;
import com.bytedance.crash.entity.CrashBody;
import com.bytedance.crash.upload.CrashUploader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS385S0000000_27;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class BugReportCrashUtil {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str) {
        if (C701902hq.LIZ >= 1) {
            if (str == null) {
                return;
            }
            Observable.just(str).subscribeOn(Schedulers.io()).subscribe(new AConsumerS114S0100000_27((Function1) AFLambdaS385S0000000_27.get$arr$(45), 24), new AConsumerS114S0100000_27((Function1) AFLambdaS385S0000000_27.get$arr$(46), 24));
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("can't report:");
            sb.append(str);
            CrashlyticsWrapper.log(6, "BugReportCrashUtil", StringBuilderCache.release(sb));
        }
    }

    public static void LIZIZ(String str) {
        try {
            if (!Npth.isInit()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Npth is not init, report abort:");
                sb.append(str);
                CrashlyticsWrapper.log(6, "BugReportCrashUtil", StringBuilderCache.release(sb));
                return;
            }
            C1264220itV c1264220itVLIZIZ = C1264220itV.LIZIZ();
            CrashType crashType = CrashType.JAVA;
            CrashBody crashBody = new CrashBody(new JSONObject());
            crashBody.put("data", C1278270jGA.LIZ(new BugReportException(str)));
            crashBody.put("isOOM", Boolean.FALSE);
            crashBody.put("crash_time", Long.valueOf(System.currentTimeMillis()));
            c1264220itVLIZIZ.LIZ(crashType, crashBody);
            CrashUploader.uploadJavaCrashLog(CrashUploader.getJavaUploadUrl(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(crashBody.getJson()));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bug.bug1", "safrtsla", "java/lang/Throwable", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(th);
        }
    }
}
