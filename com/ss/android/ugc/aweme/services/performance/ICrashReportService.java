package com.ss.android.ugc.aweme.services.performance;

import androidx.fragment.app.FragmentManager;

/* loaded from: classes21.dex */
public interface ICrashReportService {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
    }

    void addCrashCustomTagListener(ICrashCustomTagListener iCrashCustomTagListener);

    void append(int i, String str, Object obj);

    void remove(int i, String str);

    void report(int i);

    void setCustomTag(String str, String str2);

    void showEcgDialog(FragmentManager fragmentManager, String str);
}
