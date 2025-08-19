package com.ss.android.ugc.aweme.services.performance;

import androidx.fragment.app.FragmentManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class CrashReportServiceDefault implements ICrashReportService {
    @Override // com.ss.android.ugc.aweme.services.performance.ICrashReportService
    public void addCrashCustomTagListener(ICrashCustomTagListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.ss.android.ugc.aweme.services.performance.ICrashReportService
    public void append(int i, String key, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
    }

    @Override // com.ss.android.ugc.aweme.services.performance.ICrashReportService
    public void remove(int i, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
    }

    @Override // com.ss.android.ugc.aweme.services.performance.ICrashReportService
    public void report(int i) {
    }

    @Override // com.ss.android.ugc.aweme.services.performance.ICrashReportService
    public void setCustomTag(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
    }

    @Override // com.ss.android.ugc.aweme.services.performance.ICrashReportService
    public void showEcgDialog(FragmentManager fm, String tag) {
        Intrinsics.checkNotNullParameter(fm, "fm");
        Intrinsics.checkNotNullParameter(tag, "tag");
    }
}
