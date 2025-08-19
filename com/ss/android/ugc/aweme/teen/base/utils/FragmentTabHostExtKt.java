package com.ss.android.ugc.aweme.teen.base.utils;

import android.os.Bundle;
import android.widget.TabHost;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.tabhost.FragmentTabHost;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class FragmentTabHostExtKt {
    public static void addFragmentClass$default(FragmentTabHost fragmentTabHost, Class cls, String str, Bundle bundle, int i, Object obj) {
        String str2;
        if ((i & 4) != 0) {
            bundle = null;
        }
        Intrinsics.checkNotNullParameter(fragmentTabHost, "<this>");
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        TabHost.TabSpec tabSpecNewTabSpec = fragmentTabHost.newTabSpec(str2);
        Intrinsics.checkNotNullExpressionValue(tabSpecNewTabSpec, "newTabSpec(...)");
        tabSpecNewTabSpec.setIndicator(str);
        try {
            fragmentTabHost.addTab(tabSpecNewTabSpec, cls, bundle);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.ba.ut.fra17", "afrcla", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
        }
    }
}
