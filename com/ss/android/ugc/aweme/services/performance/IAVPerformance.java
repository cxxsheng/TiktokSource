package com.ss.android.ugc.aweme.services.performance;

import android.content.Context;
import com.ss.android.ugc.aweme.performance.PerformanceMonitor;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function0;

/* loaded from: classes22.dex */
public interface IAVPerformance {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
    }

    /* loaded from: classes5.dex */
    public static final class DefaultImpls {
    }

    void end(PerformanceMonitor performanceMonitor, String str);

    void end(PerformanceMonitor performanceMonitor, String str, String str2);

    void end(String str, String str2);

    void end(String str, String str2, String str3);

    void end(String str, String str2, Map<String, String> map);

    @Deprecated(message = "use AVPerformanceMonitor instead")
    void enter(Context context, String str);

    @Deprecated(message = "use AVPerformanceMonitor instead")
    void leave(Context context, String str);

    @Deprecated(message = "use AVPerformanceMonitor instead")
    void pause(Context context, String str, String str2, String str3);

    @Deprecated(message = "use AVPerformanceMonitor instead")
    void recordPerformanceLog(String str, Function0<? extends Map<String, String>> function0);

    void start(PerformanceMonitor performanceMonitor, String str);

    void start(String str, String str2);

    void step(PerformanceMonitor performanceMonitor, String str);

    void step(String str, String str2);
}
