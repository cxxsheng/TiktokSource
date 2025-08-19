package com.bytedance.android.livesdkapi.service;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

@ServiceLookup("com.bytedance.android.livesdkapi.service.ILiveUxTracer")
/* loaded from: classes50.dex */
public interface ILiveUxTracer extends IService {
    public static final Companion Companion = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
    }

    Object getArgument(String str);

    long getDirectDuration(String str);

    long getSceneDurationMs(String str, String str2, String str3);

    long getSingleTimeStamp(String str);

    long getTimeStamp(String str, String str2);

    void markDurationForReport(String str, String str2, String str3, String str4, String str5);

    void recordSingleTimeStamp(String str);

    void recordTimeStamp(String str, String str2);

    void report();

    void reset();

    void setArgument(String str, Object obj);

    void setBeforeReportCallback(Function0<Unit> function0);

    void traceDirectDuration(String str, long j);
}
