package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.monitor;

import X.C03B5;
import X.C8175031e;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public /* synthetic */ class C2FeedMonitor$sendC2MonitorEvent$sendEvent$params$1 extends FunctionReferenceImpl implements Function1<String, Boolean> {
    public C2FeedMonitor$sendC2MonitorEvent$sendEvent$params$1(Object obj) {
        super(1, obj, C03B5.class, "enableEventReport", "enableEventReport(Lcom/ss/android/ugc/aweme/c2page/common/newarchitecture/config/page/MonitorSampleConfig;Ljava/lang/String;)Z", 1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Boolean.valueOf(C03B5.LIZ((C8175031e) this.receiver, p0));
    }
}
