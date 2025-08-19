package com.ss.android.ugc.aweme.plugin.util;

import X.C0HQ8;
import X.C446201hh;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class SoConfigUtil {
    static {
        new SoConfigUtil();
    }

    @JvmStatic
    public static final boolean canLoadBySelf(String pathOrName, String packageName) {
        Intrinsics.checkNotNullParameter(pathOrName, "pathOrName");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        try {
            List list = (List) ((HashMap) C446201hh.LIZIZ).get(C0HQ8.LJIILJJIL(pathOrName));
            if (list != null && !list.isEmpty()) {
                if (list.size() != 1) {
                    return false;
                }
                if (!Intrinsics.areEqual(CollectionsKt___CollectionsKt.firstOrNull(list), packageName)) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.plu.uti.SoConfigUtil", "canlobsel2", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }
}
